import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/**
 * Re-obfuscates an SRG-named Minecraft mod jar into official (Mojang) names,
 * so a production mod jar can be loaded inside a ForgeGradle userdev runtime.
 */
public class S2R {

    static Map<String, String> cls = new HashMap<>();
    static Map<String, String> mth = new HashMap<>();
    static Map<String, String> fld = new HashMap<>();

    // SimpleRemapper resolves these per owner+name+sig; we pre-load global maps
    // because SRG member names are globally unique in 1.20.1.
    static class Mapper extends Remapper {
        final Map<String, String> c, m, f;
        Mapper(Map<String, String> c, Map<String, String> m, Map<String, String> f) {
            this.c = c; this.m = m; this.f = f;
        }
        @Override public String map(String internalName) {
            String v = c.get(internalName);
            return v != null ? v : internalName;
        }
        @Override public String mapMethodName(String owner, String name, String desc) {
            String v = m.get(name);
            return v != null ? v : name;
        }
        @Override public String mapFieldName(String owner, String name, String desc) {
            String v = f.get(name);
            return v != null ? v : name;
        }
        @Override public String mapRecordComponentName(String owner, String name, String desc) {
            return mapFieldName(owner, name, desc);
        }
        @Override public String mapInvokeDynamicMethodName(String name, String desc) {
            String v = m.get(name);
            return v != null ? v : name;
        }
    }

    static void loadSrg(Path p) throws IOException {
        for (String line : Files.readAllLines(p)) {
            String[] t = line.split(" ");
            if (line.startsWith("CL: ")) {
                cls.put(t[1], t[2]);
            } else if (line.startsWith("MD: ")) {
                String on = t[1].substring(t[1].lastIndexOf('/') + 1);
                String nn = t[3].substring(t[3].lastIndexOf('/') + 1);
                mth.putIfAbsent(on, nn);
            } else if (line.startsWith("FD: ")) {
                String on = t[1].substring(t[1].lastIndexOf('/') + 1);
                String nn = t[2].substring(t[2].lastIndexOf('/') + 1);
                fld.putIfAbsent(on, nn);
            }
        }
    }

    public static void main(String[] a) throws Exception {
        Path srg = Paths.get(a[0]);
        Path in = Paths.get(a[1]);
        Path out = Paths.get(a[2]);
        loadSrg(srg);
        System.err.println("srg loaded: cls=" + cls.size() + " mth=" + mth.size() + " fld=" + fld.size());

        Remapper mapper = new Mapper(cls, mth, fld);
        int remapped = 0, copied = 0;

        try (ZipInputStream zin = new ZipInputStream(Files.newInputStream(in));
             ZipOutputStream zout = new ZipOutputStream(Files.newOutputStream(out))) {

            ZipEntry e;
            while ((e = zin.getNextEntry()) != null) {
                if (e.isDirectory()) continue;
                String name = e.getName();
                byte[] data = zin.readAllBytes();

                if (name.endsWith(".class")) {
                    try {
                        ClassReader cr = new ClassReader(data);
                        ClassWriter cw = new ClassWriter(0);
                        ClassRemapper cr2 = new ClassRemapper(cw, mapper);
                        cr.accept(cr2, 0);
                        data = cw.toByteArray();
                        remapped++;
                    } catch (Throwable t) {
                        System.err.println("skip (unreadable) " + name + " : " + t);
                    }
                } else if (name.endsWith(".json")) {
                    try {
                        String txt = new String(data, "UTF-8");
                        String txt2 = rewriteJson(txt);
                        if (!txt2.equals(txt)) data = txt2.getBytes("UTF-8");
                    } catch (Throwable t) {
                        System.err.println("json fail " + name);
                    }
                } else {
                    copied++;
                }

                ZipEntry ne = new ZipEntry(name);
                ne.setTime(0L);
                zout.putNextEntry(ne);
                zout.write(data);
                zout.closeEntry();
            }
        }
        System.out.println("classes remapped = " + remapped + ", resources copied = " + copied);
    }

    /** Rewrite mixin refmap + mixins.json entries from SRG to official names. */
    static String rewriteJson(String s) {
        // Build a placeholder-based single pass over known srg tokens.
        StringBuilder sb = new StringBuilder(s.length() + 64);
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            if (ch == 'm' && i + 1 < s.length() && (s.charAt(i + 1) == '_')) {
                int j = i + 2;
                while (j < s.length() && (Character.isLetterOrDigit(s.charAt(j)) || s.charAt(j) == '_')) j++;
                String token = s.substring(i, j);
                String repl = mth.get(token);
                if (repl != null) { sb.append(repl); i = j; continue; }
            } else if (ch == 'f' && i + 1 < s.length() && (s.charAt(i + 1) == '_')) {
                int j = i + 2;
                while (j < s.length() && (Character.isLetterOrDigit(s.charAt(j)) || s.charAt(j) == '_')) j++;
                String token = s.substring(i, j);
                String repl = fld.get(token);
                if (repl != null) { sb.append(repl); i = j; continue; }
            }
            sb.append(ch);
            i++;
        }
        return sb.toString();
    }
}
