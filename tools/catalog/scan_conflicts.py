"""扫描本模组配方与森罗厨房原版配方之间的「同厨具 + 同食材」冲突。

冲突定义（会导致抢配方 / 随机出产物）：
- steamer（蒸笼，SingleItemRecipe）：input 完全相同的两个配方 -> 冲突
- pot / stockpot / flex_pot / flex_stockpot：同 type 且食材多重集完全相同 -> 冲突
- 也检查「本模组内部」同 type 同食材的重复
输出按严重度排序的报告。
"""
import json
import os
import sys
import zipfile
from collections import Counter

sys.stdout.reconfigure(encoding="utf-8")

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
MY = os.path.join(ROOT, "src", "main", "resources", "data", "henan_cuisine", "recipes")
KC_JAR = os.environ.get("KC_JAR") or os.path.join(ROOT, "kaleidoscopecookery-1.7.0-forge+mc1.20.1.jar")


def norm_ing(ing):
    """把单个食材条目归一成可比字符串。"""
    if "tag" in ing:
        return "tag:" + ing["tag"]
    return "item:" + ing["item"]


def ing_key(recipe):
    ings = recipe.get("ingredients") or []
    if not ings and "ingredient" in recipe:
        ings = [recipe["ingredient"]]
    return Counter(norm_ing(i) for i in ings)


def short_type(t):
    return t.split(":")[-1] if ":" in t else t


def display(counter):
    return ", ".join(f"{k}×{v}" for k, v in sorted(counter.items()))


def load_mine():
    out = []
    for name in sorted(os.listdir(MY)):
        if not name.endswith(".json"):
            continue
        with open(os.path.join(MY, name), encoding="utf-8") as f:
            data = json.load(f)
        out.append((name, data))
    return out


def load_kc():
    out = []
    with zipfile.ZipFile(KC_JAR) as z:
        for n in z.namelist():
            if not n.startswith("data/kaleidoscope_cookery/recipes/"):
                continue
            if not n.endswith(".json"):
                continue
            try:
                data = json.loads(z.read(n).decode("utf-8"))
            except Exception:
                continue
            out.append((n.split("recipes/")[-1], data))
    return out


KC_TYPES = {"pot", "stockpot", "flex_pot", "flex_stockpot", "steamer",
            "chopping_board", "millstone", "teapot", "rice_bowl", "bamboo_tray"}


def main():
    mine = load_mine()
    kc = load_kc()
    print(f"my recipes: {len(mine)}   kc recipes: {len(kc)}")

    # 只看厨具类配方
    kc_cook = [(n, d) for n, d in kc if short_type(d.get("type", "")) in KC_TYPES]
    mine_cook = [(n, d) for n, d in mine if short_type(d.get("type", "")) in KC_TYPES]
    print(f"cook recipes — mine {len(mine_cook)} / kc {len(kc_cook)}\n")

    kc_index = {}
    for n, d in kc_cook:
        key = (short_type(d["type"]), tuple(sorted(ing_key(d).items())))
        kc_index.setdefault(key, []).append(n)

    hits = []
    for n, d in mine_cook:
        key = (short_type(d["type"]), tuple(sorted(ing_key(d).items())))
        if key in kc_index:
            hits.append((n, key[0], key[1], kc_index[key]))

    # 本模组内部重复
    mine_index = {}
    for n, d in mine_cook:
        key = (short_type(d["type"]), tuple(sorted(ing_key(d).items())))
        mine_index.setdefault(key, []).append(n)
    internal = [(k, v) for k, v in mine_index.items() if len(v) > 1]

    if hits:
        print(f"=== 与原版森罗厨房冲突：{len(hits)} ===")
        for n, t, ings, others in hits:
            print(f"  {n:38s} [{t}]  {', '.join(f'{i}×{c}' for i, c in ings)}")
            for o in others:
                print(f"      <= 原版 {o}")
    else:
        print("=== 与原版森罗厨房：无冲突 ===")

    if internal:
        print(f"\n=== 本模组内部重复：{len(internal)} ===")
        for (t, ings), names in internal:
            print(f"  [{t}] {', '.join(f'{i}×{c}' for i, c in ings)} -> {names}")
    else:
        print("\n=== 本模组内部：无重复 ===")

    # 额外提示：蒸笼类物品清单（易撞车）
    print("\n--- 蒸笼配方一览 ---")
    for n, d in kc_cook:
        if short_type(d["type"]) == "steamer":
            print(f"  原版 {n:30s} ingredient={norm_ing(d['ingredient'])} coco={d.get('cook_tick')}")
    for n, d in mine_cook:
        if short_type(d["type"]) == "steamer":
            print(f"  本模组 {n:28s} ingredient={norm_ing(d['ingredient'])} coco={d.get('cook_tick')}")

    return 0


if __name__ == "__main__":
    sys.exit(main())
