# tools/srg2official —— 把发布版主模组重映射进 userdev

森罗厨房的发布版 jar 是 **SRG 命名**（`m_49874_` 之类），而 ForgeGradle 的 userdev 运行时是
**official 命名**（`getDrops`）。直接把它丢进 `run/mods` 会因为两件事全部失败：

1. mixin 目标找不到：`@Inject annotation on onGetDrops could not find any targets matching 'Lnet/minecraft/world/level/block/Block;m_49874_(...)'`
2. 直接调用报 `NoSuchMethodError / NoSuchFieldError`：例如 `FoodProperties$Builder.m_38760_(int)`

所以 GameTest 想真实验证「本模组 + 主模组」的联动，必须先把主模组 jar 从 SRG 重映射成 official。

## 用法

```powershell
$javac = "C:\Program Files\Java\jdk-17\bin\javac.exe"
$java  = "C:\Program Files\Java\jdk-17\bin\java.exe"
$asm = "C:\Users\<你>\.gradle\caches\modules-2\files-2.1\org.ow2.asm"
$cp = @(
  "$asm\asm\9.7\<hash>\asm-9.7.jar",
  "$asm\asm-tree\9.7\<hash>\asm-tree-9.7.jar",
  "$asm\asm-commons\9.7\<hash>\asm-commons-9.7.jar",
  "$asm\asm-analysis\9.7\<hash>\asm-analysis-9.7.jar",
  "$asm\asm-util\9.7\<hash>\asm-util-9.7.jar"
) -join ';'

& $javac -encoding UTF-8 -cp $cp -d tools\srg2official\out tools\srg2official\src\S2R.java
& $java -cp "tools\srg2official\out;$cp" S2R `
    build\createSrgToMcp\output.srg `
    kaleidoscopecookery-1.7.0-forge+mc1.20.1.jar `
    tools\srg2official\kc-official.jar

Copy-Item tools\srg2official\kc-official.jar run\mods\kaleidoscopecookery-official.jar -Force
gradlew.bat runGameTestServer
```

`build/createSrgToMcp/output.srg` 由 `gradlew build` 生成（ForgeGradle 的 reobf 映射表），
格式为 `CL:` / `MD:` / `FD:` 三列；1.20.1 里 SRG 成员名全局唯一，所以按原名查表即可安全重命名。

**注意**：`run/mods` 里只放这份重映射后的 jar；`runGameTestServer` 结束前会占用它，
若要正常游玩（真实客户端），请用它旁边的原始发布版 jar。这属于本地测试脚手架，不进交付 jar。
