## 物品贴图

全部 98 个物品都是标准 16×16 平面贴图（`item/generated` + 单层 `layer0`），与森罗厨房原生食物一致，不存在多面贴图对不齐的问题。

贴图不是手绘乱涂：**每一张都拿森罗厨房同构的原生贴图做「按亮度分档的逐色重映射」**，所以摆在一起不违和。
重映射时会自动保留主模组的餐具原色（`#3c3c35` 灰阴影 / `#efeee3` 白盘面 / `#cecdc2` 盘面暗 / `#446f9c` 青瓷盘边 / `#6899ce` 盘边亮），碗和盘子永远是森罗厨房那一套。

几个有讲究的例子：

- 安阳皮渣用与猪血同构的等距斜块构图：顶面是米白粉条层带葱花与辣油，下方是左右两个金黄色煎面侧面。
- 安阳煎血是「盘装菜」：主体沿用 `stir_fried_pork_with_peppers` 的堆叠构图（肉块→血块、青椒→焦壳的语义换色），底部三行盘子逐像素取自 `cold_cut_ham_slices_gui`。
- 安阳三不沾是金黄渐层半圆软糕（从底部深棕 `#9a641a` 到顶部亮金 `#fff5cc` 六档）、左上高光弧、一笔焦糖纹、1 像素深棕外描边，底部盘子与安阳煎血共用同一份像素。
- 桶子鸡由道口烧鸡改成白卤（皮黄肉白）；内黄灌肠由火腿片盘改成深血红；安阳三熏由辣子鸡改成酱褐熏货；五香豆沫沿用豆花汤的瓷碗只换碗内粥色。

## 配方为什么不和森罗厨房撞车

森罗厨房的厨具配方是**按「厨具类型 + 食材多重集（不分顺序）」匹配**的，蒸笼更是 `SingleItemRecipe`——只认一个输入物品。
所以最容易出的坑是：本模组的菜和主模组用同一套食材、同一种厨具，结果锅里只会出主模组那道菜。

几条硬性规避规则（`tools/catalog/scan_conflicts.py` 会逐条扫）：

- **蒸笼只给本模组独占的输入**：`steamer/mantou.json` 吃 `forge:dough`、`steamer/baozi.json` 吃 `stuffed_dough_food`，这两个输入被本模组彻底避开。蒸笼只保留「蒸菜」（生菜）。
- **`stuffed_dough_food` 不当蒸笼单输入**（原版包子就是它）；开封灌汤包改成**汤锅**：包馅面坯 + 猪血（皮冻汤汁）+ 面粉，与 `stockpot/dumpling_count_*` 的多重集完全不同。
- **`forge:dough` 不进蒸笼**：杠子馍改炒锅（面粉×3 + 小麦），顾家馍改炒锅（面粉×2 + 生面团×2）。
- **面粉配方互相拉开**：石子馍 / 陕州石子馍 用砂砾（石子烙的意象），焦馍只留糖（160 tick 快烙），水冶酥烧饼保持 面粉×2 + 油脂 + 糖，确山凉粉与炒凉粉一个加生菜、一个加碗。
- **两款羊肉汤拆开**：灵宝羊肉汤 羊肉类×4 + 胡萝卜（无面），羊肉冲汤 羊肉类×2 + 生面条×2 + 胡萝卜。
- **两款油茶拆开**：果子油茶 面粉×2 + 小麦×2 + 糖×2 + 油脂，武陟油茶 面粉×2 + 小麦×2 + 油脂×2 + 糖（且用玻璃瓶装）。

扫描结果（当前）：`=== 与原版森罗厨房：无冲突 ===`、`=== 本模组内部：无重复 ===`。

## 配方与数据位置

- 配方：`src/main/resources/data/henan_cuisine/recipes/`（98 个，全部是 `kaleidoscope_cookery:*` 厨具类型）
- 成就：`src/main/resources/data/henan_cuisine/advancements/`（21 个）
- 贴图 / 模型 / 语言：`src/main/resources/assets/henan_cuisine/`
- 表生成脚本：`tools/catalog/`（`dishes.py` 数据表 → `build_assets.py` 生成贴图/模型/配方/成就/Java，`check.py` 一致性自检，`gen_readme.py` 生成本表格）

## 开发流程（可复现）

```bash
gradlew.bat build            # 编译 + reobf，产物 build/libs/henan_cuisine-0.1.0.jar
gradlew.bat runGameTestServer # 世界内自动化测试
python tools/catalog/build_assets.py   # 改了 dishes.py 之后重生成全部资源与注册类
python tools/catalog/check.py          # 物品/贴图/模型/配方/语言/成就一一对应自检
python tools/catalog/gen_readme.py     # 刷新 README 的十八地市表格
```

## 测试

GameTest 七个测试：

| 测试 | 验证内容 |
| --- | --- |
| `henan_cuisine:foodItemsRegistered` | 94 道菜逐个校验营养值、主模组效果（温暖/生机/饱腹代偿/活力）与 9600 tick 时长、原版短效果时长；猪血与猪肠已注册且**不带**营养属性；创造分类已注册 |
| `henan_cuisine:tooltipsRegistered` | 遍历 `ModItems` 每个注册项：必须是 `HenanFoodItem`、tooltip id 与字段名一致、首行是 `tooltip.henan_cuisine.<id>.desc`、行数与真实 `FoodProperties.getEffects()` 条数严格相等（无效果 3 行 / 每条效果 +2 行 / 食材仅 1 行） |
| `henan_cuisine:anyangJianxueEffects` | 安阳煎血：温暖 8 分钟 + 生命恢复 I 30 秒，两条时长精确校验 |
| `henan_cuisine:anyangSanbuganEffects` | 安阳三不沾：饱腹代偿 8 分钟 + 迅捷 I 20 秒 |
| `henan_cuisine:retenaiIsPoisonous` | 热特奶：中毒 / 饥饿 / 虚弱三效果齐全，时长均为 60×20 tick |
| `henan_cuisine:recipesLoaded` | 98 个配方**真的被 `RecipeManager` 解析出来**，且类型都是 `kaleidoscope_cookery:` 厨具类型 |
| `henan_cuisine:advancementsLoaded` | 21 个成就全部能被 `AdvancementManager` 载入 |

最近一次结果：`7 GAME TESTS COMPLETE` / `All 7 required tests passed :)`，`gradlew.bat build` exitCode 0。

### 在 userdev 里跑通 GameTest 的关键

发布版主模组是 **SRG 命名**，userdev 运行时是 **official 命名**，直接丢进 `run/mods` 会 mixin 失败
（`@Inject annotation on getDrops could not find any targets matching '...Block;m_49874_(...)'`）。
本项目附带 `tools/srg2official/`（ASM 9.7 写的重映射工具 + 说明），把主模组 jar 按
`build/createSrgToMcp/output.srg` 重映射成 official 命名后放进 `run/mods`，GameTest 即可加载主模组并真实联动。
这份重映射 jar 只用于本地测试，不参与交付；正式游玩请用原始发布版 jar。

## 已知限制

- 没有 3D 方块/实体模型，全部是平面物品贴图（与主模组食物一致）。
- 状态效果只有「8 分钟主模组效果」与「原版短效果」两档，没有自定义效果。
- tooltip 的效果列表来自 `FoodProperties` 的静态定义，不吃「品质」加成（森罗厨房的锅具品质会动态替换效果，本模组的 tooltip 只反映基础值）。
- 真机画面未在本环境验证：userdev 只能跑 dedicated server + GameTest，客户端需你在真实 Forge 47.4.x 里同时装两个 jar 看效果。

产物：`build/libs/henan_cuisine-0.1.0.jar`
