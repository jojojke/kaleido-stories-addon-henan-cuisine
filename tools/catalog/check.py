# -*- coding: utf-8 -*-
"""自检：物品注册唯一性 / 贴图模型配方成就一一对应 / lang 覆盖。"""
import glob
import json
import os
import re

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
RES = os.path.join(ROOT, "src", "main", "resources")
JAVA = os.path.join(ROOT, "src", "main", "java", "com", "henan", "cuisine")

src = open(os.path.join(JAVA, "registry", "ModItems.java"), encoding="utf-8").read()
ids = re.findall(r'ITEMS\.register\("([a-z0-9_]+)"', src)
dups = sorted({i for i in ids if ids.count(i) > 1})
print("items:", len(ids), "unique:", len(set(ids)), "dups:", dups)

tabs = open(os.path.join(JAVA, "registry", "ModCreativeTabs.java"), encoding="utf-8").read()
accepted = re.findall(r"output\.accept\(ModItems\.([A-Z0-9_]+)\.get\(\)\)", tabs)
fields = re.findall(r"RegistryObject<Item> ([A-Z0-9_]+) = ITEMS\.register", src)
print("tabs entries:", len(accepted), "fields:", len(fields),
      "missing in tab:", sorted(set(fields) - set(accepted)),
      "unknown in tab:", sorted(set(accepted) - set(fields)))

tex = {os.path.basename(p)[:-4] for p in glob.glob(os.path.join(RES, "assets", "henan_cuisine", "textures", "item", "*.png"))}
mod = {os.path.basename(p)[:-5] for p in glob.glob(os.path.join(RES, "assets", "henan_cuisine", "models", "item", "*.json"))}
rec = {os.path.basename(p)[:-5] for p in glob.glob(os.path.join(RES, "data", "henan_cuisine", "recipes", "*.json"))}
print("textures:", len(tex), "models:", len(mod), "recipes:", len(rec))
print("no texture:", sorted(set(ids) - tex))
print("no model:", sorted(set(ids) - mod))
print("no recipe:", sorted(set(ids) - rec))
print("orphan texture:", sorted(tex - set(ids)))
print("orphan model:", sorted(mod - set(ids)))
print("orphan recipe:", sorted(rec - set(ids)))

zh = json.load(open(os.path.join(RES, "assets", "henan_cuisine", "lang", "zh_cn.json"), encoding="utf-8"))
en = json.load(open(os.path.join(RES, "assets", "henan_cuisine", "lang", "en_us.json"), encoding="utf-8"))
miss_zh = [i for i in ids if "item.henan_cuisine." + i not in zh]
miss_en = [i for i in ids if "item.henan_cuisine." + i not in en]
print("lang zh missing:", miss_zh, "en missing:", miss_en)
print("lang zh keys:", len(zh), "en keys:", len(en), "diff:", sorted(set(zh) ^ set(en)))
miss_desc = [i for i in ids if "tooltip.henan_cuisine.%s.desc" % i not in zh]
print("tooltip desc missing:", miss_desc)

advs = sorted(glob.glob(os.path.join(RES, "data", "henan_cuisine", "advancements", "*.json")))
bad = []
for p in advs:
    d = json.load(open(p, encoding="utf-8"))
    if d.get("parent") and d["parent"].split(":")[1] not in {os.path.basename(x)[:-5] for x in advs}:
        bad.append((os.path.basename(p), d["parent"]))
    for c in d.get("criteria", {}).values():
        rid = c.get("conditions", {}).get("recipe_id")
        if rid and rid.split(":")[1] not in rec:
            bad.append((os.path.basename(p), rid))
        it = c.get("conditions", {}).get("item", {}).get("items", [])
        for x in it:
            if x.split(":")[1] not in ids:
                bad.append((os.path.basename(p), x))
print("advancements:", len(advs), "problems:", bad)

for p in glob.glob(os.path.join(RES, "data", "henan_cuisine", "recipes", "*.json")):
    try:
        json.load(open(p, encoding="utf-8"))
    except Exception as e:
        print("BAD RECIPE JSON", p, e)
for p in glob.glob(os.path.join(RES, "assets", "henan_cuisine", "models", "item", "*.json")):
    try:
        json.load(open(p, encoding="utf-8"))
    except Exception as e:
        print("BAD MODEL JSON", p, e)
print("json syntax ok")
