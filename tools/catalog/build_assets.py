# -*- coding: utf-8 -*-
"""Generate textures / models / recipes / lang / Java / advancements from dishes.py."""
import io
import json
import os
import re
import sys
import zipfile

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import dishes as CAT  # noqa: E402
import descs as DESC  # noqa: E402

from PIL import Image  # noqa: E402

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
RES = os.path.join(ROOT, "src", "main", "resources")
TEX = os.path.join(RES, "assets", "henan_cuisine", "textures", "item")
MODELS = os.path.join(RES, "assets", "henan_cuisine", "models", "item")
LANG = os.path.join(RES, "assets", "henan_cuisine", "lang")
RECIPES = os.path.join(RES, "data", "henan_cuisine", "recipes")
ADV = os.path.join(RES, "data", "henan_cuisine", "advancements")
JAVA = os.path.join(ROOT, "src", "main", "java", "com", "henan", "cuisine")
# 森罗厨房发行包不随仓库分发；放到仓库根目录，或用环境变量 KC_JAR 指定本地路径
KC_JAR = os.environ.get("KC_JAR") or os.path.join(ROOT, "kaleidoscopecookery-1.7.0-forge+mc1.20.1.jar")

# ---------------------------------------------------------------- existing items
EXISTING = [
    # id, zh, en, nut, sat, effects(list), city
    ("hulatang", "胡辣汤", "Hulatang (Spicy Pepper Soup)", 7, 0.6, ["warmth"], None),
    ("huimian", "烩面", "Huimian (Stewed Noodles)", 9, 0.75, ["vitality"], "zhengzhou"),
    ("daokao_chaiji", "道口烧鸡", "Daokao Roast Chicken", 12, 0.9, ["satiety"], "anyang"),
    ("anyang_jianxue", "安阳煎血", "Anyang Fried Blood Tofu", 8, 0.7, ["warmth", "regen"], "anyang"),
    ("bianfencai", "扁粉菜", "Bianfen Cai (Flat Noodle Soup)", 8, 0.7, [], "anyang"),
    ("laomiao_niurou", "老庙牛肉", "Laomiao Braised Beef", 10, 0.85, ["vigor"], "anyang"),
    ("retenai", "热特奶", "Retenai (Cursed Milk)", 6, 0.5, ["poison"], None),
    ("anyang_pizha", "安阳皮渣", "Anyang Pi Zha (Starch Cake)", 9, 0.6, [], "anyang"),
    ("anyang_sanbugan", "安阳三不沾", "Anyang Sanbugan (Golden Egg Custard)", 7, 0.8, ["satiety", "speed"], "anyang"),
    ("neihuang_guanchang", "内黄灌肠", "Neihuang Guan Chang (Blood Sausage)", 9, 0.75, ["warmth"], "anyang"),
    ("anyang_sanxun", "安阳三熏", "Anyang San Xun (Smoked Trio)", 11, 0.85, ["satiety"], "anyang"),
    ("shuiye_sushaobing", "水冶酥烧饼", "Shuiye Crispy Sesame Cake", 6, 0.6, [], "anyang"),
    ("wuxiang_doumo", "五香豆沫", "Wuxiang Doumo (Five-Spice Bean Broth)", 7, 0.7, ["vitality"], "anyang"),
    ("geji_menbing", "葛记焖饼", "Geji Menbing (Braised Pork on Pancake Shreds)", 11, 0.9, ["vigor"], "zhengzhou"),
    ("tongzi_ji", "桶子鸡", "Tongzi Ji (White-Braised Chicken)", 12, 0.9, ["satiety"], "zhengzhou"),
    ("youmotou", "油馍头", "Youmotou (Fried Dough Bites)", 5, 0.6, [], "zhengzhou"),
    ("dengfeng_jiaogai_shaobing", "登封焦盖烧饼", "Dengfeng Jiaogai Shaobing (Caramel-Crust Flatbread)", 7, 0.75, [], "zhengzhou"),
]

EFFECT_IDS = {
    "warmth": ("kaleidoscope_cookery:warmth", 9600),
    "vitality": ("kaleidoscope_cookery:vitality", 9600),
    "satiety": ("kaleidoscope_cookery:satiated_shield", 9600),
    "vigor": ("kaleidoscope_cookery:vigor", 9600),
}

# 原版短效果：用于「解暑 / 提神 / 开胃」这类不占 8 分钟档位的菜。
# 只在少数菜上点缀，绝大多数菜仍然靠「营养值 + 主模组 8 分钟效果」说话。
# key -> (MobEffects 字段名, 时长 tick, Java 常量表达式)
VANILLA_EFFECTS = {
    "speed": ("MOVEMENT_SPEED", 20 * 20, "net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED"),
    "regen": ("REGENERATION", 30 * 20, "net.minecraft.world.effect.MobEffects.REGENERATION"),
    "saturation": ("SATURATION", 40, "net.minecraft.world.effect.MobEffects.SATURATION"),
    "jump_boost": ("JUMP", 30 * 20, "net.minecraft.world.effect.MobEffects.JUMP"),
    "absorption": ("ABSORPTION", 60 * 20, "net.minecraft.world.effect.MobEffects.ABSORPTION"),
}

EFFECT_LABEL = {
    "warmth": "温暖 8 分钟",
    "vitality": "生机 8 分钟",
    "satiety": "饱腹代偿 8 分钟",
    "vigor": "活力 8 分钟",
    "speed": "迅捷 20 秒",
    "regen": "生命恢复 30 秒",
    "saturation": "饱和 2 秒",
    "jump_boost": "跳跃提升 30 秒",
    "absorption": "伤害吸收 60 秒",
}


# ---------------------------------------------------------------- texture recolor
def load_base(base):
    z = zipfile.ZipFile(KC_JAR)
    path = "assets/kaleidoscope_cookery/textures/item/%s.png" % base
    if path not in z.namelist():
        raise SystemExit("missing base texture: " + base)
    return Image.open(io.BytesIO(z.read(path))).convert("RGBA")


def hex2rgb(h):
    h = h.lstrip("#")
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


# 森罗厨房的「餐具」色：盘沿蓝、盘面白、灰阴影。全部保留原色，
# 这样本模组的菜端出来和主模组的菜用的是同一套盘子/碗。
PLATE_COLORS = {
    (0x3c, 0x3c, 0x35), (0xef, 0xee, 0xe3), (0xce, 0xcd, 0xc2),
    (0x44, 0x6f, 0x9c), (0x68, 0x99, 0xce), (0x94, 0x94, 0x8a),
    (0xff, 0xff, 0xff),
}


def recolor(im, pal, mirror=False):
    rgbs = [hex2rgb(c) for c in pal]
    px = im.load()
    uniq = {}
    for y in range(16):
        for x in range(16):
            p = px[x, y]
            if p[3] > 0 and p[:3] not in PLATE_COLORS:
                uniq[p[:3]] = uniq.get(p[:3], 0) + 1
    src = sorted(uniq.keys(), key=lambda c: 0.299 * c[0] + 0.587 * c[1] + 0.114 * c[2])
    n = len(src)
    mapping = {}
    for i, c in enumerate(src):
        t = 0 if n == 1 else i / (n - 1)
        idx = int(round(t * (len(rgbs) - 1)))
        mapping[c] = rgbs[idx]
    out = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    op = out.load()
    for y in range(16):
        for x in range(16):
            p = px[x, y]
            if p[3] == 0:
                continue
            rgb = p[:3] if p[:3] in PLATE_COLORS else mapping[p[:3]]
            tx = 15 - x if mirror else x
            op[tx, y] = (rgb[0], rgb[1], rgb[2], p[3])
    return out


# ---------------------------------------------------------------- recipes
def ingredient_json(ing):
    kind, name, cnt = ing
    if cnt <= 0:
        return None
    node = {"item": name} if kind == "i" else {"tag": name}
    return [dict(node) for _ in range(cnt)]


def recipe_json(dish):
    r = dish["rcp"]
    out = {}
    ings = []
    for ing in r["ingredients"]:
        part = ingredient_json(ing)
        if part:
            ings.extend(part)
    res = {"item": "henan_cuisine:" + dish["id"]}
    cnt = r.get("count")
    if cnt and cnt > 1:
        res["count"] = cnt
    if r["type"] == "steamer":
        return {
            "type": "kaleidoscope_cookery:steamer",
            "cook_tick": r["cook_tick"],
            "ingredient": dict(ings[0]) if ings else {},
            "result": res,
        }
    out["type"] = "kaleidoscope_cookery:" + r["type"]
    if r["type"] == "stockpot":
        b1, b2 = r.get("bubble", (14145430, 12419123))
        out["cooking_bubble_color"] = b1
        out["cooking_texture"] = "kaleidoscope_cookery:stockpot/default_cooking"
        out["finished_bubble_color"] = b2
        out["finished_texture"] = "kaleidoscope_cookery:stockpot/default_finished"
        if r.get("empty"):
            out["empty_carrier"] = True
        else:
            out["carrier"] = {"item": r["carrier"]}
        out["soup_base"] = r["soup_base"]
    else:
        if r.get("carrier"):
            out["carrier"] = {"item": r["carrier"]}
        out["stir_fry_count"] = r.get("stir", 3)
    out["ingredients"] = ings
    out["result"] = res
    if r["type"] == "stockpot":
        pass
    out["time"] = r["time"]
    # stable key order: type first, time last
    order = ["type", "cooking_bubble_color", "cooking_texture", "empty_carrier", "carrier",
             "finished_bubble_color", "finished_texture", "ingredients", "result",
             "soup_base", "stir_fry_count", "time"]
    return {k: out[k] for k in order if k in out}


# ---------------------------------------------------------------- java
def camel(item_id):
    return item_id.upper()


def java_effect_expr(eff):
    """Return java snippet list for one effect key."""
    if eff in EFFECT_IDS:
        return ("                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.%s_ID), "
                "EFFECT_TICKS, 0), 1.0F)\n" % eff.upper())
    if eff in VANILLA_EFFECTS:
        _, ticks, const = VANILLA_EFFECTS[eff]
        return ("                .effect(() -> new MobEffectInstance(%s, %d, 0), 1.0F)\n"
                % (const, ticks))
    return None


JAVA_HEAD = '''package com.henan.cuisine.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import com.henan.cuisine.HenanCuisine;
import com.henan.cuisine.item.HenanFoodItem;

/**
 * 河南美食物品注册。营养值一律压在原版食物档位附近，不做数值膨胀；
 * 状态效果全部借用森罗厨房（硬依赖），本模组不注册自定义效果。
 * 所有物品都是 {@link HenanFoodItem}，悬停时显示菜品说明与食用效果。
 */
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, HenanCuisine.MOD_ID);

    /** 8 分钟 = 8 * 60 * 20 ticks。所有「主模组效果」统一用这个时长。 */
    public static final int EFFECT_TICKS = 8 * 60 * 20;

    /** 取主模组的状态效果。森罗厨房是硬依赖，效果必定存在；
     *  这里保留一次空值判断，只是为了在数据包把效果移除时不至于直接崩在注册阶段。 */
    private static net.minecraft.world.effect.MobEffect kcEffect(String id) {
        ResourceLocation key = ResourceLocation.tryParse(id);
        net.minecraft.world.effect.MobEffect effect =
                ForgeRegistries.MOB_EFFECTS.getValue(key);
        if (effect == null) {
            return net.minecraft.world.effect.MobEffects.REGENERATION;
        }
        return effect;
    }
'''


def java_item_block(entry, comment):
    item_id, zh, en, nut, sat, effs, city = entry
    name = camel(item_id)
    lines = []
    if comment:
        lines.append("    // " + comment)
    lines.append('    public static final RegistryObject<Item> %s = ITEMS.register("%s",' % (name, item_id))
    lines.append('        () -> new HenanFoodItem(new Item.Properties().food(')
    if effs:
        lines.append("            new FoodProperties.Builder().nutrition(%d).saturationMod(%sF)" % (nut, sat))
        for e in effs:
            if e == "poison":
                lines.append("                .effect(() -> new MobEffectInstance("
                             "net.minecraft.world.effect.MobEffects.POISON, 60 * 20, 0), 1.0F)")
                lines.append("                .effect(() -> new MobEffectInstance("
                             "net.minecraft.world.effect.MobEffects.HUNGER, 60 * 20, 0), 1.0F)")
                lines.append("                .effect(() -> new MobEffectInstance("
                             "net.minecraft.world.effect.MobEffects.WEAKNESS, 60 * 20, 0), 1.0F)")
            else:
                snippet = java_effect_expr(e)
                if snippet is None:
                    raise SystemExit("unknown effect key %r on %s" % (e, item_id))
                lines.append(snippet.rstrip("\n"))
        lines.append("                .build()")
    else:
        lines.append("            new FoodProperties.Builder().nutrition(%d).saturationMod(%sF).build()" % (nut, sat))
    lines.append('        ), "%s"));' % item_id)
    return "\n".join(lines)


# ---------------------------------------------------------------- main
def main():
    os.makedirs(TEX, exist_ok=True)
    os.makedirs(MODELS, exist_ok=True)
    os.makedirs(RECIPES, exist_ok=True)
    os.makedirs(ADV, exist_ok=True)

    new = CAT.DISHES
    print("new dishes:", len(new))

    # ---- textures + models + recipes
    for d in new:
        base = load_base(d["base"])
        img = recolor(base, d["pal"], d.get("mirror", False))
        img.save(os.path.join(TEX, d["id"] + ".png"))
        with open(os.path.join(MODELS, d["id"] + ".json"), "w", encoding="utf-8") as f:
            json.dump({"parent": "item/generated",
                       "textures": {"layer0": "henan_cuisine:item/" + d["id"]}},
                      f, ensure_ascii=False, indent=2)
            f.write("\n")
        with open(os.path.join(RECIPES, d["id"] + ".json"), "w", encoding="utf-8") as f:
            json.dump(recipe_json(d), f, ensure_ascii=False, indent=2)
            f.write("\n")

    # ---- lang
    zh = {}
    en = {}
    for e in EXISTING:
        zh["item.henan_cuisine." + e[0]] = e[1]
        en["item.henan_cuisine." + e[0]] = e[2]
    zh["item.henan_cuisine.pig_blood"] = "猪血"
    en["item.henan_cuisine.pig_blood"] = "Pig Blood"
    zh["item.henan_cuisine.pig_intestine"] = "猪肠"
    en["item.henan_cuisine.pig_intestine"] = "Pig Intestine"
    for d in new:
        zh["item.henan_cuisine." + d["id"]] = d["zh"]
        en["item.henan_cuisine." + d["id"]] = d["en"]
    zh["itemGroup.henan_cuisine.henan_food"] = "森罗物语：河南美食"
    en["itemGroup.henan_cuisine.henan_food"] = "Kaleido Stories Addon: Henan Cuisine"

    # ---- tooltips：菜品说明 + 效果文案
    tooltip_ids = [e[0] for e in EXISTING] + [d["id"] for d in new] + ["pig_blood", "pig_intestine"]
    missing_desc = [i for i in tooltip_ids if i not in DESC.DESC]
    if missing_desc:
        raise SystemExit("dishes missing tooltip desc: %r" % missing_desc)
    for item_id, (dzh, den) in DESC.DESC.items():
        zh["tooltip.henan_cuisine.%s.desc" % item_id] = dzh
        en["tooltip.henan_cuisine.%s.desc" % item_id] = den

    zh["tooltip.henan_cuisine.nutrition"] = "营养 %s 点，饱和度 %s"
    en["tooltip.henan_cuisine.nutrition"] = "Nutrition %s, saturation %s"
    zh["tooltip.henan_cuisine.effects.header"] = "食用后获得："
    en["tooltip.henan_cuisine.effects.header"] = "On eating:"
    zh["tooltip.henan_cuisine.effect.line"] = "· %s，%s"
    en["tooltip.henan_cuisine.effect.line"] = "- %s, %s"
    zh["tooltip.henan_cuisine.effect.line_leveled"] = "· %s %s，%s"
    en["tooltip.henan_cuisine.effect.line_leveled"] = "- %s %s, %s"
    zh["tooltip.henan_cuisine.duration.minutes"] = "%s 分钟"
    en["tooltip.henan_cuisine.duration.minutes"] = "%s min"
    zh["tooltip.henan_cuisine.duration.seconds"] = "%s 秒"
    en["tooltip.henan_cuisine.duration.seconds"] = "%s s"
    for lv, (lzh, len_) in enumerate(
            [("I", "I"), ("II", "II"), ("III", "III"), ("IV", "IV"), ("V", "V")], start=1):
        zh["tooltip.henan_cuisine.level.%d" % lv] = lzh
        en["tooltip.henan_cuisine.level.%d" % lv] = len_

    # 效果释义：主模组 4 个 + 原版 8 个。tooltip 里按效果注册名取值，缺一个就会显示原始键名。
    EFFECT_DESC = {
        "warmth": ("靠近炉灶、营火、熔岩等热源时缓慢恢复生命值",
                   "Slowly regenerate health near stoves, campfires and lava"),
        "vitality": ("击杀生物时有概率让它留下幼崽，生机不绝",
                     "Killing a mob may leave its baby behind"),
        "satiated_shield": ("饥饿值当作额外生命，受伤时优先扣饥饿值",
                            "Hunger acts as extra health; damage drains hunger first"),
        "vigor": ("奔跑不再消耗饥饿值", "Sprinting no longer drains hunger"),
        "movement_speed": ("移动速度提升", "Increases movement speed"),
        "regeneration": ("持续恢复生命值", "Regenerates health over time"),
        "saturation": ("立刻补充饱和度和饥饿值", "Instantly restores saturation and hunger"),
        "jump": ("跳跃高度提升", "Increases jump height"),
        "absorption": ("获得一层可吸收伤害的额外生命", "Grants extra health that absorbs damage"),
        "poison": ("持续掉血，但不会致死", "Deals damage over time, never lethal"),
        "hunger": ("饥饿值消耗加快", "Drains hunger faster"),
        "weakness": ("近战攻击力降低", "Reduces melee damage"),
    }
    for path, (dzh, den) in EFFECT_DESC.items():
        zh["tooltip.henan_cuisine.effect." + path] = dzh
        en["tooltip.henan_cuisine.effect." + path] = den

    # ---- advancements text
    adv_zh = {}
    adv_en = {}
    adv_zh["advancements.henan_cuisine.root.title"] = "森罗物语：河南美食"
    adv_en["advancements.henan_cuisine.root.title"] = "Kaleido Stories Addon: Henan Cuisine"
    adv_zh["advancements.henan_cuisine.root.description"] = "把河南十八地市的味道搬进森罗厨房"
    adv_en["advancements.henan_cuisine.root.description"] = "Bring the flavours of Henan's 18 cities into the Kaleidoscope kitchen"
    adv_zh["advancements.henan_cuisine.friend.title"] = "朋友推荐的？？"
    adv_en["advancements.henan_cuisine.friend.title"] = "A Friend Recommended This??"
    adv_zh["advancements.henan_cuisine.friend.description"] = "喝掉一份热特奶——你已经后悔了"
    adv_en["advancements.henan_cuisine.friend.description"] = "Drink a Retenai. You already regret it."
    adv_zh["advancements.henan_cuisine.allcities.title"] = "河南美食全席"
    adv_en["advancements.henan_cuisine.allcities.title"] = "The Whole Henan Banquet"
    adv_zh["advancements.henan_cuisine.allcities.description"] = "集齐十八地市的全部特色美食"
    adv_en["advancements.henan_cuisine.allcities.description"] = "Craft every signature dish of all 18 cities"

    for city in CAT.CITY_ORDER:
        czh, cen = CAT.CITY_NAMES[city]
        adv_zh["advancements.henan_cuisine.%s.title" % city] = czh + "特色美食"
        adv_en["advancements.henan_cuisine.%s.title" % city] = cen + " Specialities"
        adv_zh["advancements.henan_cuisine.%s.description" % city] = "做出%s的全部特色美食" % czh
        adv_en["advancements.henan_cuisine.%s.description" % city] = "Craft every %s speciality" % cen

    zh.update(adv_zh)
    en.update(adv_en)
    with open(os.path.join(LANG, "zh_cn.json"), "w", encoding="utf-8") as f:
        json.dump(zh, f, ensure_ascii=False, indent=2)
        f.write("\n")
    with open(os.path.join(LANG, "en_us.json"), "w", encoding="utf-8") as f:
        json.dump(en, f, ensure_ascii=False, indent=2)
        f.write("\n")

    # ---- city groups
    groups = {}
    for e in EXISTING:
        if e[6]:
            groups.setdefault(e[6], []).append(e[0])
    for d in new:
        groups.setdefault(d["city"], []).append(d["id"])
    # 不属于任何地市的（招牌胡辣汤、热特奶）单列，保证创造分类里不漏项
    loose = [e[0] for e in EXISTING if not e[6]]

    # ---- advancements
    root = {
        "display": {
            "icon": {"item": "henan_cuisine:hulatang"},
            "title": {"translate": "advancements.henan_cuisine.root.title"},
            "description": {"translate": "advancements.henan_cuisine.root.description"},
            "background": "minecraft:textures/block/terracotta.png",
            "frame": "task",
            "show_toast": True,
            "announce_to_chat": True,
        },
        "criteria": {
            "any_dish": {
                "trigger": "minecraft:inventory_changed",
                "conditions": {"items": [{"items": ["henan_cuisine:hulatang"]}]},
            }
        },
    }
    write_json(os.path.join(ADV, "root.json"), root)

    friend = {
        "parent": "henan_cuisine:root",
        "display": {
            "icon": {"item": "henan_cuisine:retenai"},
            "title": {"translate": "advancements.henan_cuisine.friend.title"},
            "description": {"translate": "advancements.henan_cuisine.friend.description"},
            "frame": "task",
            "show_toast": True,
            "announce_to_chat": True,
        },
        "criteria": {
            "drink": {
                "trigger": "minecraft:consume_item",
                "conditions": {"item": {"items": ["henan_cuisine:retenai"]}},
            }
        },
    }
    write_json(os.path.join(ADV, "friend.json"), friend)

    for city, ids in groups.items():
        crit = {}
        order = []
        for i in ids:
            key = "make_" + i
            crit[key] = {
                "trigger": "minecraft:recipe_crafted",
                "conditions": {"recipe_id": "henan_cuisine:" + i},
            }
            order.append(key)
        czh, cen = CAT.CITY_NAMES[city]
        payload = {
            "parent": "henan_cuisine:root",
            "display": {
                "icon": {"item": "henan_cuisine:" + ids[0]},
                "title": {"translate": "advancements.henan_cuisine.%s.title" % city},
                "description": {"translate": "advancements.henan_cuisine.%s.description" % city},
                "frame": "task",
                "show_toast": True,
                "announce_to_chat": True,
            },
            "criteria": crit,
            "requirements": [order],
        }
        write_json(os.path.join(ADV, city + ".json"), payload)

    all_ids = [i for city in CAT.CITY_ORDER for i in groups.get(city, [])]
    crit = {}
    for i in all_ids:
        crit["make_" + i] = {
            "trigger": "minecraft:recipe_crafted",
            "conditions": {"recipe_id": "henan_cuisine:" + i},
        }
    write_json(os.path.join(ADV, "allcities.json"), {
        "parent": "henan_cuisine:root",
        "display": {
            "icon": {"item": "henan_cuisine:tongzi_ji"},
            "title": {"translate": "advancements.henan_cuisine.allcities.title"},
            "description": {"translate": "advancements.henan_cuisine.allcities.description"},
            "frame": "challenge",
            "show_toast": True,
            "announce_to_chat": True,
        },
        "criteria": crit,
        "requirements": [list(crit.keys())],
    })

    # ---- java: ModItems
    buf = [JAVA_HEAD]
    buf.append("\n    // ================= 已有菜品 =================")
    for e in EXISTING:
        buf.append("")
        buf.append(java_item_block(e, "%s：%s" % (e[1], e[2].split(" (")[0])))
    buf.append("""
    // 猪血：Pig Blood（食材，不能直接吃）
    public static final RegistryObject<Item> PIG_BLOOD = ITEMS.register("pig_blood",
        () -> new HenanFoodItem(new Item.Properties(), "pig_blood"));

    // 猪肠：Pig Intestine（食材，不能直接吃）
    public static final RegistryObject<Item> PIG_INTESTINE = ITEMS.register("pig_intestine",
        () -> new HenanFoodItem(new Item.Properties(), "pig_intestine"));
""")
    by_city = {}
    for d in new:
        by_city.setdefault(d["city"], []).append(d)
    for city in CAT.CITY_ORDER:
        if city not in by_city:
            continue
        czh, cen = CAT.CITY_NAMES[city]
        buf.append("    // ================= %s（%s） =================" % (czh, cen))
        for d in by_city[city]:
            buf.append("")
            buf.append(java_item_block(
                (d["id"], d["zh"], d["en"], d["nut"], d["sat"],
                 [x for x in ([d["eff"]] if d["eff"] else [])], city),
                "%s（%s）%d/%s%s" % (d["zh"], czh, d["nut"], d["sat"],
                                    "" if not d["eff"] else " + " + EFFECT_LABEL.get(d["eff"], d["eff"]))))
    buf.append("""
    private ModItems() {}

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
""")
    with open(os.path.join(JAVA, "registry", "ModItems.java"), "w", encoding="utf-8") as f:
        f.write("\n".join(buf))

    # ---- java: ModCreativeTabs
    tabs = ['''package com.henan.cuisine.registry;

import com.henan.cuisine.HenanCuisine;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** 森罗物语：河南美食专属创造模式分类，按地市顺序排列。 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HenanCuisine.MOD_ID);

    public static final RegistryObject<CreativeModeTab> HENAN_FOOD = TABS.register("henan_food",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.henan_cuisine.henan_food"))
            .icon(() -> new ItemStack(ModItems.DAOKAO_CHAIJI.get()))
            .displayItems((parameters, output) -> {''']
    for city in CAT.CITY_ORDER:
        items = groups.get(city, [])
        if not items:
            continue
        tabs.append("                // ---- %s ----" % CAT.CITY_NAMES[city][0])
        for i in items:
            tabs.append("                output.accept(ModItems.%s.get());" % i.upper())
    tabs.append("                // ---- 招牌 / 彩蛋 ----")
    for i in loose:
        tabs.append("                output.accept(ModItems.%s.get());" % i.upper())
    tabs.append("                output.accept(ModItems.PIG_BLOOD.get());")
    tabs.append("                output.accept(ModItems.PIG_INTESTINE.get());")
    tabs.append("""            })
            .build());

    private ModCreativeTabs() {}

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}""")
    with open(os.path.join(JAVA, "registry", "ModCreativeTabs.java"), "w", encoding="utf-8") as f:
        f.write("\n".join(tabs))

    # ---- java: ModGameTests
    test = ['''package com.henan.cuisine;

import com.henan.cuisine.registry.ModCreativeTabs;
import com.henan.cuisine.registry.ModEffects;
import com.henan.cuisine.registry.ModItems;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * 世界内自动化验证：十八地市 %d 道河南美食 + 两种食材（猪血、猪肠）已注册、营养/效果正确、
 * 创造分类独立；所有厨具配方真的被 RecipeManager 解析出来；成就树引用完整。
 * 状态效果必须解析到森罗厨房主模组注册的效果（硬依赖，缺席即无法启动）。
 */
@GameTestHolder("henan_cuisine")
@PrefixGameTestTemplate(false)
public final class ModGameTests {
''' % len(all_ids)]

    test.append('''    @GameTest(template = "empty3x3x3", timeoutTicks = 200)
    public static void foodItemsRegistered(GameTestHelper helper) {
''')
    for city in CAT.CITY_ORDER:
        ids = groups.get(city, [])
        if not ids:
            continue
        test.append("        // ---- %s ----" % CAT.CITY_NAMES[city][0])
        meta = {}
        for e in EXISTING:
            meta[e[0]] = (e[3], e[5])
        for d in new:
            meta[d["id"]] = (d["nut"], [d["eff"]] if d["eff"] else [])
        for i in ids:
            nut = meta[i][0]
            effs = meta[i][1]
            test.append('        checkFood(helper, ModItems.%s.get(), %d, "%s");' % (i.upper(), nut, i))
            for e in effs:
                if e in EFFECT_IDS:
                    test.append('        requireEffect(helper, ModItems.%s.get(), ModEffects.%s_ID, "%s");'
                                % (i.upper(), e.upper(), i))
                elif e in VANILLA_EFFECTS:
                    _, ticks, const = VANILLA_EFFECTS[e]
                    test.append('        requireVanillaEffect(helper, ModItems.%s.get(), '
                                '%s, %d, "%s");' % (i.upper(), const, ticks, i))
    test.append('''        // ---- 招牌 / 彩蛋 ----
        checkFood(helper, ModItems.HULATANG.get(), 7, "hulatang");
        requireEffect(helper, ModItems.HULATANG.get(), ModEffects.WARMTH_ID, "hulatang");
        checkFood(helper, ModItems.RETENAI.get(), 6, "retenai");
        if (ModItems.PIG_BLOOD.get() == null) {
            helper.fail("猪血食材未注册");
            return;
        }
        if (ModItems.PIG_INTESTINE.get() == null) {
            helper.fail("猪肠食材未注册");
            return;
        }
        if (new ItemStack(ModItems.PIG_BLOOD.get()).getFoodProperties(null) != null) {
            helper.fail("猪血是食材，不应带营养属性");
            return;
        }
        if (new ItemStack(ModItems.PIG_INTESTINE.get()).getFoodProperties(null) != null) {
            helper.fail("猪肠是食材，不应带营养属性");
            return;
        }
        if (ModCreativeTabs.HENAN_FOOD.get() == null) {
            helper.fail("创造模式分类未注册");
            return;
        }
        helper.succeed();
    }
''')

    test.append('''    /** 安阳三不沾的效果：8 分钟饱腹代偿 + 20 秒移动加速（糖分上头的短促加成）。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 100)
    public static void anyangSanbuganEffects(GameTestHelper helper) {
        requireEffect(helper, ModItems.ANYANG_SANBUGAN.get(), ModEffects.SATIETY_ID, "anyang_sanbugan");
        requireVanillaEffect(helper, ModItems.ANYANG_SANBUGAN.get(),
                net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 20 * 20, "anyang_sanbugan");
        helper.succeed();
    }

    /** 安阳煎血的专属效果：8 分钟温暖 + 30 秒生命恢复 I（猪血补血的即时体现）。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 100)
    public static void anyangJianxueEffects(GameTestHelper helper) {
        requireEffect(helper, ModItems.ANYANG_JIANXUE.get(), ModEffects.WARMTH_ID, "anyang_jianxue");
        requireVanillaEffect(helper, ModItems.ANYANG_JIANXUE.get(),
                net.minecraft.world.effect.MobEffects.REGENERATION, 30 * 20, "anyang_jianxue");
        helper.succeed();
    }

    /** 热特奶的毒性：中毒 + 饥饿 + 虚弱，各 1 分钟，这是它区别于其他食物的核心设计。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 100)
    public static void retenaiIsPoisonous(GameTestHelper helper) {
        ItemStack stack = new ItemStack(ModItems.RETENAI.get());
        FoodProperties food = stack.getFoodProperties(null);
        if (food == null || food.getEffects().isEmpty()) {
            helper.fail("热特奶缺少食用效果");
            return;
        }
        boolean poisoned = false;
        boolean hungry = false;
        boolean weak = false;
        for (var pair : food.getEffects()) {
            MobEffectInstance instance = pair.getFirst();
            if (instance == null) {
                continue;
            }
            if (instance.getDuration() != 60 * 20) {
                helper.fail("热特奶效果时长应为 1 分钟，实际=" + instance.getDuration() + " tick");
                return;
            }
            if (instance.getEffect() == net.minecraft.world.effect.MobEffects.POISON) {
                poisoned = true;
            } else if (instance.getEffect() == net.minecraft.world.effect.MobEffects.HUNGER) {
                hungry = true;
            } else if (instance.getEffect() == net.minecraft.world.effect.MobEffects.WEAKNESS) {
                weak = true;
            }
        }
        if (!poisoned) {
            helper.fail("热特奶缺少中毒效果");
            return;
        }
        if (!hungry) {
            helper.fail("热特奶缺少饥饿效果");
            return;
        }
        if (!weak) {
            helper.fail("热特奶缺少虚弱效果");
            return;
        }
        helper.succeed();
    }

    /** 全部厨具配方必须真的被 RecipeManager 解析出来（证明 data/*.json 与主模组序列化器对得上）。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 200)
    public static void recipesLoaded(GameTestHelper helper) {
        var manager = helper.getLevel().getRecipeManager();
        String[] ids = {''')
    ids_line = []
    cur = "                "
    for i in all_ids + ["pig_blood", "pig_intestine"]:
        tok = '"%s", ' % i
        if len(cur) + len(tok) > 110:
            ids_line.append(cur.rstrip())
            cur = "                "
        cur += tok
    if cur.strip():
        ids_line.append(cur.rstrip().rstrip(","))
    test.append("\n".join(ids_line).replace('", \n', '",\n'))
    test.append('''        };
        for (String id : ids) {
            ResourceLocation key = ResourceLocation.tryParse("henan_cuisine:" + id);
            if (manager.byKey(key).isEmpty()) {
                helper.fail("配方未被加载（文件缺失或序列化器不匹配）: " + key);
                return;
            }
            String type = manager.byKey(key).get().getType().toString();
            if (!type.startsWith("kaleidoscope_cookery:")) {
                helper.fail("配方类型不是森罗厨房厨具: " + key + " -> " + type);
                return;
            }
        }
        helper.succeed();
    }

    /** 成就树：18 个地市 + 根 + 热特奶 + 全收集，共 21 个，全部能被 AdvancementManager 载入。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 200)
    public static void advancementsLoaded(GameTestHelper helper) {
        var server = helper.getLevel().getServer();
        if (server == null) {
            helper.fail("拿不到服务端实例");
            return;
        }
        var advancements = server.getAdvancements();
        String[] ids = {''')
    adv_names = ["root", "friend"] + [c for c in CAT.CITY_ORDER] + ["allcities"]
    adv_line = []
    cur = "                "
    for i in adv_names:
        tok = '"%s", ' % i
        if len(cur) + len(tok) > 110:
            adv_line.append(cur.rstrip())
            cur = "                "
        cur += tok
    if cur.strip():
        adv_line.append(cur.rstrip().rstrip(","))
    test.append("\n".join(adv_line))
    test.append('''        };
        for (String id : ids) {
            ResourceLocation key = ResourceLocation.tryParse("henan_cuisine:" + id);
            if (advancements.getAdvancement(key) == null) {
                helper.fail("成就未载入: " + key);
                return;
            }
        }
        helper.succeed();
    }

    /** 悬停提示：每个物品都是 HenanFoodItem，首行是菜品说明，后面按真实效果条数展开。 */
    @GameTest(template = "empty3x3x3", timeoutTicks = 200)
    public static void tooltipsRegistered(GameTestHelper helper) {
        int checked = 0;
        for (java.lang.reflect.Field field : ModItems.class.getDeclaredFields()) {
            if (!java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            Object raw;
            try {
                raw = field.get(null);
            } catch (ReflectiveOperationException e) {
                helper.fail("读取注册字段失败: " + field.getName());
                return;
            }
            if (!(raw instanceof net.minecraftforge.registries.RegistryObject<?> holder)) {
                continue;
            }
            if (!(holder.get() instanceof com.henan.cuisine.item.HenanFoodItem item)) {
                helper.fail("物品不是 HenanFoodItem，没有 tooltip: " + field.getName());
                return;
            }
            String id = item.getTooltipId();
            if (!field.getName().toLowerCase(java.util.Locale.ROOT).equals(id)) {
                helper.fail("tooltip id 与字段名不一致: " + field.getName() + " -> " + id);
                return;
            }
            ItemStack stack = new ItemStack(item);
            java.util.List<net.minecraft.network.chat.Component> lines = new java.util.ArrayList<>();
            item.appendHoverText(stack, null, lines, net.minecraft.world.item.TooltipFlag.Default.NORMAL);
            if (lines.isEmpty()) {
                helper.fail("没有 tooltip: " + id);
                return;
            }
            if (!(lines.get(0).getContents()
                    instanceof net.minecraft.network.chat.contents.TranslatableContents tr)
                    || !("tooltip.henan_cuisine." + id + ".desc").equals(tr.getKey())) {
                helper.fail("首行不是菜品说明: " + id + " -> " + lines.get(0).getString());
                return;
            }
            FoodProperties food = stack.getFoodProperties(null);
            // 非食物（猪血、猪肠）只有一行说明；食物再加空行 + 营养；有效果再加表头与每条效果两行
            int effects = food == null ? 0 : food.getEffects().size();
            int expected;
            if (food == null) {
                expected = 1;
            } else if (effects == 0) {
                expected = 3;
            } else {
                expected = 4 + effects * 2;
            }
            if (lines.size() != expected) {
                helper.fail("tooltip 行数不对: " + id + " 期望 " + expected + " 实际 " + lines.size());
                return;
            }
            checked++;
        }
        if (checked < 90) {
            helper.fail("tooltip 覆盖的物品太少: " + checked);
            return;
        }
        helper.succeed();
    }

    /** 校验食物营养值。 */
    private static void checkFood(GameTestHelper helper, Item item, int expected, String name) {
        ItemStack stack = new ItemStack(item);
        FoodProperties food = stack.getFoodProperties(null);
        if (food == null) {
            helper.fail("食品缺少营养属性: " + name);
            return;
        }
        if (food.getNutrition() != expected) {
            helper.fail("营养值不符: " + name + " 期望=" + expected + " 实际=" + food.getNutrition());
        }
    }

    /** 校验食物带有主模组效果，且时长是 8 分钟。 */
    private static void requireEffect(GameTestHelper helper, Item item, String effectId, String name) {
        ResourceLocation target = ResourceLocation.tryParse(effectId);
        FoodProperties food = new ItemStack(item).getFoodProperties(null);
        if (food == null || food.getEffects().isEmpty()) {
            helper.fail("缺少食用效果: " + name);
            return;
        }
        if (!ForgeRegistries.MOB_EFFECTS.containsKey(target)) {
            helper.fail("主模组效果不存在: " + effectId);
            return;
        }
        for (var pair : food.getEffects()) {
            MobEffectInstance instance = pair.getFirst();
            if (instance == null) {
                continue;
            }
            MobEffect effect = instance.getEffect();
            if (target.equals(ForgeRegistries.MOB_EFFECTS.getKey(effect))) {
                if (instance.getDuration() != ModItems.EFFECT_TICKS) {
                    helper.fail("效果时长应为 8 分钟: " + name
                            + " 实际=" + instance.getDuration() + " tick");
                }
                return;
            }
        }
        helper.fail("缺少指定效果: " + name + " -> " + effectId);
    }

    /** 校验食物带有原版短效果（迅捷 / 生命恢复），时长按 tick 精确比对。 */
    private static void requireVanillaEffect(GameTestHelper helper, Item item, MobEffect effect,
                                             int duration, String name) {
        FoodProperties food = new ItemStack(item).getFoodProperties(null);
        if (food == null || food.getEffects().isEmpty()) {
            helper.fail("缺少食用效果: " + name);
            return;
        }
        for (var pair : food.getEffects()) {
            MobEffectInstance instance = pair.getFirst();
            if (instance == null) {
                continue;
            }
            if (instance.getEffect() == effect) {
                if (instance.getDuration() != duration) {
                    helper.fail("原版效果时长不符: " + name
                            + " 期望=" + duration + " 实际=" + instance.getDuration());
                }
                return;
            }
        }
        helper.fail("缺少原版效果: " + name);
    }
}''')
    with open(os.path.join(JAVA, "ModGameTests.java"), "w", encoding="utf-8") as f:
        f.write("\n".join(test))

    # ---- 地市一览（给 README 与自检用）
    with open(os.path.join(ROOT, "tools", "catalog", "cities.txt"), "w", encoding="utf-8") as f:
        for city in CAT.CITY_ORDER:
            ids = groups.get(city, [])
            f.write("%s\t%s\t%d\t%s\n" % (city, CAT.CITY_NAMES[city][0], len(ids), ", ".join(ids)))

    total = len(EXISTING) + 2 + len(new) - 1
    print("items total:", total, "cities:", len(groups), "dish-ids:", len(all_ids))
    print("lang keys:", len(zh))


def write_json(path, obj):
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, ensure_ascii=False, indent=2)
        f.write("\n")


if __name__ == "__main__":
    main()
