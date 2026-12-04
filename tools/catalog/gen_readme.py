# -*- coding: utf-8 -*-
"""从 dishes.py + build_assets 的元数据生成 README 的菜品表（markdown）。"""
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import dishes as CAT  # noqa: E402
import build_assets as BA  # noqa: E402

KC = {
    "pot": "炒锅",
    "stockpot": "汤锅",
    "steamer": "蒸笼",
}

MAT = {
    "forge:raw_beef": "牛肉类",
    "forge:raw_pork": "猪肉类",
    "forge:raw_chicken": "鸡肉类",
    "forge:raw_mutton": "羊肉类",
    "forge:raw_fishes": "鱼类",
    "forge:eggs": "蛋类",
    "forge:dough": "面团类",
    "forge:crops/chilipepper": "辣椒",
    "kaleidoscope_cookery:flour": "面粉",
    "kaleidoscope_cookery:oil": "油脂",
    "kaleidoscope_cookery:raw_dough": "生面团",
    "kaleidoscope_cookery:raw_noodles": "生面条",
    "kaleidoscope_cookery:lettuce": "生菜",
    "kaleidoscope_cookery:red_chili": "红辣椒",
    "kaleidoscope_cookery:green_chili": "青辣椒",
    "kaleidoscope_cookery:dried_tea_leaves": "干茶叶",
    "kaleidoscope_cookery:stuffed_dough_food": "包馅面坯",
    "kaleidoscope_cookery:egg": "鸡蛋",
    "minecraft:sugar": "糖",
    "minecraft:water": "水",
    "minecraft:apple": "苹果",
    "minecraft:charcoal": "木炭",
    "minecraft:brown_dye": "棕色染料",
    "minecraft:brown_mushroom": "棕色蘑菇",
    "minecraft:red_mushroom": "红蘑菇",
    "minecraft:carrot": "胡萝卜",
    "minecraft:black_dye": "黑色染料",
    "minecraft:redstone": "红石粉",
    "minecraft:wheat": "小麦",
    "minecraft:potato": "马铃薯",
    "minecraft:glass_bottle": "玻璃瓶",
    "minecraft:bowl": "碗",
    "minecraft:gravel": "砂砾",
    "minecraft:milk": "牛奶",
    "minecraft:porkchop": "生猪排",
    "minecraft:cooked_porkchop": "熟猪排",
    "minecraft:kelp": "干海带",
    "minecraft:dried_kelp": "干海带",
    "minecraft:poisonous_potato": "毒马铃薯",
    "minecraft:rotten_flesh": "腐肉",
    "minecraft:spider_eye": "蜘蛛眼",
    "minecraft:honey_bottle": "蜂蜜瓶",
    "minecraft:beetroot": "甜菜根",
    "minecraft:egg": "鸡蛋",
    "minecraft:cocoa_beans": "可可豆",
    "minecraft:sweet_berries": "甜浆果",
    "henan_cuisine:pig_blood": "猪血",
    "henan_cuisine:pig_intestine": "猪肠",
}


def ing_text(ing):
    kind, name, cnt = ing
    label = MAT.get(name) or name.split(":")[-1]
    return "%s×%d" % (label, cnt) if cnt > 1 else label


def eff_text(eff):
    if eff is None:
        return "—"
    return BA.EFFECT_LABEL.get(eff, eff)


def row(d):
    r = d["rcp"]
    parts = [ing_text(i) for i in r["ingredients"] if i[2] > 0]
    if r["type"] == "steamer":
        craft = "蒸笼：%s，%d tick" % (" + ".join(parts), r["cook_tick"])
    elif r["type"] == "stockpot":
        base = MAT.get(r["soup_base"], r["soup_base"].split(":")[-1])
        extra = "不用碗接" if r.get("empty") else "碗装"
        craft = "汤锅：%s，%s为汤底，%d tick，%s" % (" + ".join(parts), base, r["time"], extra)
        if r.get("count", 1) > 1:
            craft += "，产出 %d 份" % r["count"]
    else:
        extra = "碗装" if r.get("carrier") else "直接出餐"
        craft = "炒锅：%s，翻炒 %d 次，%d tick，%s" % (
            " + ".join(parts), r.get("stir", 3), r["time"], extra)
        if r.get("count", 1) > 1:
            craft += "，产出 %d 份" % r["count"]
    return "| `henan_cuisine:%s` | %s | %d | %s | %s | %s |" % (
        d["id"], d["zh"], d["nut"], d["sat"], eff_text(d["eff"]), craft)


def main():
    out = []
    by_city = {}
    for d in CAT.DISHES:
        by_city.setdefault(d["city"], []).append(d)
    # 已有菜品：手工描述（配方已在旧表里精确到食材名）
    legacy = {
        "anyang": [
            ("daokao_chaiji", "道口烧鸡", 12, 0.9, "饱腹代偿 8 分钟",
             "汤锅：鸡肉类×1 + 糖 + 苹果 + 干茶叶，水为汤底，300 tick"),
            ("anyang_jianxue", "安阳煎血", 8, 0.7, "温暖 8 分钟 + 生命恢复 30 秒",
             "炒锅：猪血 + 生面条 + 辣椒，翻炒 3 次，220 tick"),
            ("bianfencai", "扁粉菜", 8, 0.7, "—",
             "汤锅：生菜 + 猪血 + 辣椒 + 面粉，水为汤底，300 tick"),
            ("laomiao_niurou", "老庙牛肉", 10, 0.85, "活力 8 分钟",
             "炒锅：牛肉类×2 + 糖 + 干茶叶 + 辣椒，翻炒 3 次，220 tick"),
            ("anyang_pizha", "安阳皮渣", 9, 0.6, "—",
             "汤锅：生面条 + 面粉，水为汤底，300 tick，产出 2 份"),
            ("anyang_sanbugan", "安阳三不沾", 7, 0.8, "饱腹代偿 8 分钟 + 迅捷 20 秒",
             "炒锅：蛋类×2 + 糖 + 面粉 + 油脂，翻炒 3 次，260 tick"),
            ("neihuang_guanchang", "内黄灌肠", 9, 0.75, "温暖 8 分钟",
             "炒锅：猪肠×2 + 猪血×2 + 面粉×2 + 辣椒，翻炒 3 次，240 tick"),
            ("anyang_sanxun", "安阳三熏", 11, 0.85, "饱腹代偿 8 分钟",
             "炒锅：鸡肉类×3 + 蛋类×2 + 木炭 + 干茶叶，翻炒 3 次，260 tick"),
            ("shuiye_sushaobing", "水冶酥烧饼", 6, 0.6, "—",
             "炒锅：面粉×2 + 油脂 + 糖，翻炒 3 次，200 tick，直接出餐"),
            ("wuxiang_doumo", "五香豆沫", 7, 0.7, "生机 8 分钟",
             "汤锅：面粉×2 + 生面条 + 糖 + 棕色染料，水为汤底，300 tick"),
        ],
        "zhengzhou": [
            ("huimian", "烩面", 9, 0.75, "生机 8 分钟",
             "汤锅：羊肉类 + 生面条 + 干海带，水为汤底，300 tick"),
            ("geji_menbing", "葛记焖饼", 11, 0.9, "活力 8 分钟",
             "炒锅：猪肉类×2 + 生面条×2 + 面粉 + 棕色蘑菇，翻炒 3 次，240 tick"),
            ("tongzi_ji", "桶子鸡", 12, 0.9, "饱腹代偿 8 分钟",
             "汤锅：鸡肉类×3 + 糖 + 棕色染料 + 苹果，水为汤底，300 tick"),
            ("youmotou", "油馍头", 5, 0.6, "—",
             "炒锅：生面团×2 + 油脂，翻炒 3 次，180 tick，产出 3 个"),
            ("dengfeng_jiaogai_shaobing", "登封焦盖烧饼", 7, 0.75, "—",
             "炒锅：面粉×2 + 糖 + 棕色染料，翻炒 3 次，200 tick，直接出餐"),
        ],
    }
    for city in CAT.CITY_ORDER:
        czh, cen = CAT.CITY_NAMES[city]
        rows = []
        for ident, zh, nut, sat, eff, craft in legacy.get(city, []):
            rows.append("| `henan_cuisine:%s` | %s | %d | %s | %s | %s |" % (ident, zh, nut, sat, eff, craft))
        for d in by_city.get(city, []):
            rows.append(row(d))
        out.append("### %s（%s）· %d 道\n" % (czh, cen, len(rows)))
        out.append("| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |")
        out.append("| --- | --- | --- | --- | --- | --- |")
        out.extend(rows)
        out.append("")
    text = "\n".join(out)
    with open(os.path.join(os.path.dirname(os.path.abspath(__file__)), "readme_tables.md"), "w",
              encoding="utf-8") as f:
        f.write(text)
    print(text[:600])
    print("...")
    print("cities:", len(CAT.CITY_ORDER), "rows:", text.count("| `henan_cuisine:"))


if __name__ == "__main__":
    main()
