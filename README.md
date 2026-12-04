# 森罗物语：河南美食

**Kaleido Stories Addon: Henan Cuisine** —— 森罗厨房（Kaleidoscope Cookery）的食品类附属模组，Forge 1.20.1。
把河南**十八个地市**的招牌吃食做成可食用物品——**94 道菜 + 2 样食材**，全部通过森罗厨房 1.7.0 的炒锅 / 汤锅 / 蒸笼制作，并复用其原生状态效果；同时附带一套 **21 个成就** 的美食收集树。

## 依赖

- **必需**：Forge 47.4.x（已用 47.4.5 构建）+ Minecraft 1.20.1
- **必需**：`kaleidoscope_cookery` 1.7.0（版本范围 `[1.7.0,1.8.0)`，`mandatory=true`）—— 本模组的全部配方与状态效果都依赖森罗厨房，未安装时游戏会在启动阶段直接提示缺失依赖

## 玩起来是什么样

1. 先按森罗厨房自己的流程拿到灶台、炒锅、汤锅、蒸笼；
2. 按下面每个地市的表做菜——所有配方都写了真实的厨具类型（`pot` / `stockpot` / `steamer`），没有原版合成兜底，没有灶具就做不出来；
3. 每做出一道菜，对应地市的成就进度 +1；一个地市的全套做完，「XX 特色美食」成就点亮；十八个地市全部集齐，拿到挑战成就「河南美食全席」。

## 悬停提示（Tooltip）

每个物品鼠标悬停都会显示三段信息，和森罗厨房自家的 tooltip 排在一起毫无违和：

```
胡辣汤
胡椒与辣椒熬出的浓汤，牛肉、面筋、粉条一应俱全，河南人的早晨从这里开始。

营养 7 点，饱和度 0.6
食用后获得：
· 温暖，8 分钟
  靠近炉灶、营火、熔岩等热源时缓慢恢复生命值
```

- **菜品说明**：深灰斜体一行，对应森罗厨房的 `maxim`；
- **营养 / 饱和度**：直接读 `FoodProperties`，改数值不用改文案；
- **效果列表**：不写死在 Java 里，而是遍历这个物品真实的 `FoodProperties.getEffects()`，
  逐条输出「效果名 + 时长」，下面再缩进一行解释这个效果到底做什么
  （`温暖` 回血、`生机` 留幼崽、`饱腹代偿` 拿饥饿值当血、`活力` 跑步不掉饥饿，
  迅捷 / 生命恢复 / 饱和 / 跳跃提升 / 伤害吸收 / 中毒 / 饥饿 / 虚弱 也都有一句人话释义）。
  效果带等级时会显示 `II` 这类罗马数字。

真实渲染效果见仓库根目录的 `preview_tooltip.png`（用真实 lang 文案与真实 16×16 贴图拼出的悬停预览）。

实现是 `com.henan.cuisine.item.HenanFoodItem`：所有食物与两种食材都注册成这个类，
说明文案走 `tooltip.henan_cuisine.<物品 id>.desc`，效果释义走 `tooltip.henan_cuisine.effect.<效果路径>`，
中英双语齐全。GameTest `tooltipsRegistered` 会遍历 `ModItems` 的每个注册项，
校验首行确实是菜品说明、行数与真实效果条数对得上。

## 成就系统

| 成就 | 触发条件 | 类型 |
| --- | --- | --- |
| 森罗物语：河南美食（根） | 拿到一碗胡辣汤 | 普通 |
| 朋友推荐的？？ | 喝掉一份热特奶（中毒 + 饥饿 + 虚弱，各 1 分钟） | 普通 |
| 安阳特色美食 / 郑州特色美食 / …… 共 18 个 | 用厨具做出**该地市全部菜品**（`recipe_crafted` 逐个判定，缺一不可） | 普通 |
| 河南美食全席 | 十八个地市的全部菜品都做过一遍 | 挑战 |

成就链挂在同一个根节点下，背景是陶瓦（`minecraft:textures/block/terracotta.png`），全部中英双语。

## 内容总表

效果说明：`温暖` / `生机` / `饱腹代偿` / `活力` 是森罗厨房原生效果，时长统一 **8 分钟（9600 tick）**；
少量菜额外点一个原版短效果——`迅捷 20 秒`、`生命恢复 30 秒`、`饱和 2 秒`、`跳跃提升 30 秒`、`伤害吸收 60 秒`——
只给凉粉、糖糕、馍类这类「吃了立刻有感觉」的吃食，其余菜保持只有营养值和主模组效果。

**食材**（非食物，用于做菜）：

- `henan_cuisine:pig_blood`（猪血）——汤锅：红石粉 + 猪肉类，水为汤底，300 tick，产出 3 个，**不用碗接**。用于安阳煎血、扁粉菜、内黄灌肠。
- `henan_cuisine:pig_intestine`（猪肠）——汤锅：猪肉类×2 + 面粉，水为汤底，300 tick，产出 2 段，**不用碗接**。用于内黄灌肠、六百居香肠。

## 十八地市菜品表

### 安阳（Anyang）· 10 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:daokao_chaiji` | 道口烧鸡 | 12 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：鸡肉类×1 + 糖 + 苹果 + 干茶叶，水为汤底，300 tick |
| `henan_cuisine:anyang_jianxue` | 安阳煎血 | 8 | 0.7 | 温暖 8 分钟 + 生命恢复 30 秒 | 炒锅：猪血 + 生面条 + 辣椒，翻炒 3 次，220 tick |
| `henan_cuisine:bianfencai` | 扁粉菜 | 8 | 0.7 | — | 汤锅：生菜 + 猪血 + 辣椒 + 面粉，水为汤底，300 tick |
| `henan_cuisine:laomiao_niurou` | 老庙牛肉 | 10 | 0.85 | 活力 8 分钟 | 炒锅：牛肉类×2 + 糖 + 干茶叶 + 辣椒，翻炒 3 次，220 tick |
| `henan_cuisine:anyang_pizha` | 安阳皮渣 | 9 | 0.6 | — | 汤锅：生面条 + 面粉，水为汤底，300 tick，产出 2 份 |
| `henan_cuisine:anyang_sanbugan` | 安阳三不沾 | 7 | 0.8 | 饱腹代偿 8 分钟 + 迅捷 20 秒 | 炒锅：蛋类×2 + 糖 + 面粉 + 油脂，翻炒 3 次，260 tick |
| `henan_cuisine:neihuang_guanchang` | 内黄灌肠 | 9 | 0.75 | 温暖 8 分钟 | 炒锅：猪肠×2 + 猪血×2 + 面粉×2 + 辣椒，翻炒 3 次，240 tick |
| `henan_cuisine:anyang_sanxun` | 安阳三熏 | 11 | 0.85 | 饱腹代偿 8 分钟 | 炒锅：鸡肉类×3 + 蛋类×2 + 木炭 + 干茶叶，翻炒 3 次，260 tick |
| `henan_cuisine:shuiye_sushaobing` | 水冶酥烧饼 | 6 | 0.6 | — | 炒锅：面粉×2 + 油脂 + 糖，翻炒 3 次，200 tick，直接出餐 |
| `henan_cuisine:wuxiang_doumo` | 五香豆沫 | 7 | 0.7 | 生机 8 分钟 | 汤锅：面粉×2 + 生面条 + 糖 + 棕色染料，水为汤底，300 tick |

### 郑州（Zhengzhou）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:huimian` | 烩面 | 9 | 0.75 | 生机 8 分钟 | 汤锅：羊肉类 + 生面条 + 干海带，水为汤底，300 tick |
| `henan_cuisine:geji_menbing` | 葛记焖饼 | 11 | 0.9 | 活力 8 分钟 | 炒锅：猪肉类×2 + 生面条×2 + 面粉 + 棕色蘑菇，翻炒 3 次，240 tick |
| `henan_cuisine:tongzi_ji` | 桶子鸡 | 12 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：鸡肉类×3 + 糖 + 棕色染料 + 苹果，水为汤底，300 tick |
| `henan_cuisine:youmotou` | 油馍头 | 5 | 0.6 | — | 炒锅：生面团×2 + 油脂，翻炒 3 次，180 tick，产出 3 个 |
| `henan_cuisine:dengfeng_jiaogai_shaobing` | 登封焦盖烧饼 | 7 | 0.75 | — | 炒锅：面粉×2 + 糖 + 棕色染料，翻炒 3 次，200 tick，直接出餐 |

### 开封（Kaifeng）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:kaifeng_soupdumpling` | 开封灌汤包 | 7 | 0.7 | 饱腹代偿 8 分钟 | 汤锅：包馅面坯 + 猪血 + 面粉，水为汤底，300 tick，碗装 |
| `henan_cuisine:kaifeng_yangrou_kangmo` | 羊肉炕馍 | 8 | 0.8 | 温暖 8 分钟 | 炒锅：羊肉类×2 + 小麦×2 + 辣椒，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:kaifeng_chao_liangfen` | 炒凉粉 | 6 | 0.6 | 迅捷 20 秒 | 炒锅：面粉×3 + 辣椒 + 油脂，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:kaifeng_huasheng_gao` | 花生糕 | 5 | 0.7 | 迅捷 20 秒 | 炒锅：小麦×2 + 糖×2 + 油脂，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:kaifeng_huangmen_yu` | 黄焖鱼 | 9 | 0.85 | 饱腹代偿 8 分钟 | 汤锅：鱼类×2 + 面粉 + 棕色染料 + 辣椒，水为汤底，300 tick，碗装 |

### 洛阳（Luoyang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:luoyang_niurou_tang` | 洛阳牛肉汤 | 8 | 0.8 | 温暖 8 分钟 | 汤锅：牛肉类×2 + 生面条 + 辣椒 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:luoyang_jiang_miantiao` | 浆面条 | 7 | 0.7 | 生机 8 分钟 | 汤锅：生面条×2 + 生菜 + 棕色蘑菇，水为汤底，300 tick，碗装 |
| `henan_cuisine:luoyang_xiaojie_guotie` | 小街锅贴 | 6 | 0.7 | — | 炒锅：生面团×2 + 猪肉类×2 + 油脂 + 棕色蘑菇，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:luoyang_tangmianjiao` | 新安烫面角 | 6 | 0.65 | — | 炒锅：面粉×2 + 蛋类 + 猪肉类，翻炒 3 次，200 tick，直接出餐 |
| `henan_cuisine:luoyang_guozi_youcha` | 果子油茶 | 6 | 0.7 | 生机 8 分钟 | 汤锅：面粉×2 + 小麦×2 + 糖×2 + 油脂，水为汤底，300 tick，碗装 |

### 平顶山（Pingdingshan）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:jiaxian_heluo_mian` | 郏县饸络面 | 8 | 0.8 | 活力 8 分钟 | 汤锅：生面条×2 + 羊肉类×2 + 生菜，水为汤底，300 tick，碗装 |
| `henan_cuisine:languocai` | 揽锅菜 | 10 | 0.9 | 饱腹代偿 8 分钟 | 炒锅：猪肉类×2 + 生菜×2 + 马铃薯 + 胡萝卜 + 面粉，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:yangrou_chongtang` | 羊肉冲汤 | 8 | 0.85 | 温暖 8 分钟 | 汤锅：羊肉类×2 + 生面条×2 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:ruzhou_guokui` | 汝州锅盔 | 7 | 0.8 | 饱和 2 秒 | 炒锅：面粉×3 + 油脂，翻炒 3 次，200 tick，直接出餐 |
| `henan_cuisine:luomo_juan_cai` | 烙馍卷菜 | 7 | 0.75 | — | 炒锅：面粉×2 + 生菜×2 + 胡萝卜，翻炒 3 次，220 tick，碗装 |

### 鹤壁（Hebi）· 4 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:shizi_mo` | 石子馍 | 6 | 0.6 | — | 炒锅：面粉×2 + 砂砾 + 油脂，翻炒 3 次，200 tick，直接出餐 |
| `henan_cuisine:chansi_jidan` | 缠丝鸡蛋 | 5 | 0.6 | 迅捷 20 秒 | 汤锅：蛋类×3 + 干茶叶 + 棕色染料，水为汤底，300 tick，不用碗接，产出 3 份 |
| `henan_cuisine:hebi_hutu` | 鹤壁糊涂 | 6 | 0.7 | 生机 8 分钟 | 汤锅：面粉×2 + 小麦 + 棕色蘑菇，水为汤底，300 tick，碗装 |
| `henan_cuisine:qihe_jiyu` | 淇河鲫鱼 | 9 | 0.85 | 饱腹代偿 8 分钟 | 汤锅：鱼类×2 + 辣椒 + 胡萝卜 + 油脂，水为汤底，300 tick，碗装 |

### 新乡（Xinxiang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:hongmen_yangrou` | 红焖羊肉 | 10 | 0.9 | 活力 8 分钟 | 炒锅：羊肉类×3 + 棕色染料 + 辣椒 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:huojia_heluotiao` | 获嘉饸络条 | 8 | 0.8 | 活力 8 分钟 | 炒锅：生面条×2 + 猪肉类×2 + 棕色蘑菇，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:juanjian` | 卷尖 | 8 | 0.8 | 饱腹代偿 8 分钟 | 炒锅：猪肉类×2 + 蛋类×2 + 面粉 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:shaobing_jia_cai` | 烧饼夹菜 | 7 | 0.75 | — | 炒锅：面粉×2 + 生菜×2 + 辣椒，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:sima_shaohongji` | 司马怀府烧鸡 | 11 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：鸡肉类×3 + 糖 + 干茶叶 + 苹果，水为汤底，300 tick，碗装 |

### 焦作（Jiaozuo）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:wuzhi_youcha` | 武陟油茶 | 6 | 0.7 | 温暖 8 分钟 | 汤锅：面粉×2 + 小麦×2 + 油脂×2 + 糖，水为汤底，300 tick，碗装 |
| `henan_cuisine:naotang_lurou` | 闹汤驴肉 | 10 | 0.85 | 活力 8 分钟 | 汤锅：牛肉类×3 + 棕色染料 + 干茶叶 + 辣椒，水为汤底，300 tick，碗装 |
| `henan_cuisine:mengzhou_chaomian` | 孟州炒面 | 8 | 0.8 | 生机 8 分钟 | 炒锅：生面条×2 + 生菜 + 蛋类 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:macun_shaohongji` | 马村烧鸡 | 11 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：鸡肉类×3 + 棕色染料 + 干茶叶 + 糖，水为汤底，300 tick，碗装 |
| `henan_cuisine:huaifu_zhimatang` | 怀府芝麻糖 | 5 | 0.7 | 迅捷 20 秒 | 炒锅：糖×3 + 小麦 + 油脂，翻炒 3 次，220 tick，直接出餐 |

### 濮阳（Puyang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:puyang_zhuangmo` | 濮阳壮馍 | 8 | 0.8 | — | 炒锅：面粉×3 + 猪肉类×2 + 油脂，翻炒 3 次，240 tick，直接出餐 |
| `henan_cuisine:guo_liangpi` | 裹凉皮 | 6 | 0.7 | 迅捷 20 秒 | 炒锅：面粉×2 + 生菜 + 辣椒，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:pucheng_huaji_tang` | 濮城滑脊汤 | 8 | 0.8 | 温暖 8 分钟 | 汤锅：猪肉类×2 + 面粉×2 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:liubai_xiangchang` | 六百居香肠 | 7 | 0.75 | 饱腹代偿 8 分钟 | 炒锅：猪肉类×2 + 猪肠 + 棕色染料 + 面粉，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:shuangmiao_liangfen` | 双庙凉粉 | 6 | 0.65 | — | 炒锅：面粉×2 + 棕色蘑菇 + 辣椒，翻炒 3 次，220 tick，碗装 |

### 许昌（Xuchang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:wangluo_zhuti` | 王洛红烧猪蹄 | 11 | 0.9 | 活力 8 分钟 | 炒锅：猪肉类×3 + 棕色染料 + 糖 + 油脂，翻炒 3 次，260 tick，碗装 |
| `henan_cuisine:xiangcheng_menmian` | 襄城焖面 | 9 | 0.85 | 生机 8 分钟 | 炒锅：生面条×2 + 猪肉类×2 + 生菜，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:shixiang_doufu` | 石象豆腐 | 7 | 0.75 | — | 炒锅：面粉×2 + 棕色蘑菇 + 油脂 + 胡萝卜，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:xuchang_daguocai` | 许昌大锅菜 | 10 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：猪肉类×2 + 生菜×2 + 马铃薯 + 干海带，水为汤底，300 tick，碗装 |
| `henan_cuisine:yuzhou_menzi` | 禹州焖子 | 7 | 0.7 | — | 炒锅：面粉×2 + 猪肉类 + 辣椒，翻炒 3 次，240 tick，碗装 |

### 漯河（Luohe）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:beiwudu_hulatang` | 北舞渡胡辣汤 | 8 | 0.75 | 温暖 8 分钟 | 汤锅：牛肉类×2 + 辣椒×2 + 黑色染料 + 生面条，水为汤底，300 tick，碗装 |
| `henan_cuisine:gangzi_mo` | 杠子馍 | 6 | 0.6 | — | 炒锅：面粉×3 + 小麦，翻炒 3 次，240 tick，直接出餐 |
| `henan_cuisine:linying_youxuan` | 临颍油旋 | 6 | 0.65 | — | 炒锅：面粉×2 + 油脂×2 + 糖，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:luohe_shaguo_mian` | 漯河砂锅面 | 9 | 0.85 | 生机 8 分钟 | 汤锅：生面条×2 + 猪肉类×2 + 棕色蘑菇 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:fancheng_niurou` | 繁城牛肉 | 10 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：牛肉类×3 + 棕色染料 + 干茶叶 + 糖，水为汤底，300 tick，碗装 |

### 三门峡（Sanmenxia）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:lingbao_yangrou_tang` | 灵宝羊肉汤 | 8 | 0.85 | 温暖 8 分钟 | 汤锅：羊肉类×4 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:shanzhou_shizi_mo` | 陕州石子馍 | 6 | 0.6 | — | 炒锅：面粉×2 + 砂砾×2 + 糖，翻炒 3 次，200 tick，直接出餐 |
| `henan_cuisine:shanzhou_zaodan` | 陕州糟蛋 | 5 | 0.65 | 迅捷 20 秒 | 汤锅：蛋类×2 + 糖 + 干茶叶，水为汤底，300 tick，不用碗接，产出 2 份 |
| `henan_cuisine:lingbao_roujiamo` | 灵宝肉夹馍 | 8 | 0.8 | 饱腹代偿 8 分钟 | 炒锅：面粉×2 + 猪肉类×2 + 辣椒，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:shuihua_tanggao` | 水花佛手糖糕 | 5 | 0.7 | 迅捷 20 秒 | 炒锅：糖×3 + 面粉×2 + 油脂，翻炒 3 次，220 tick，直接出餐 |

### 南阳（Nanyang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:xinye_banmian` | 新野板面 | 8 | 0.8 | 活力 8 分钟 | 炒锅：生面条×2 + 牛肉类×2 + 辣椒，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:fangcheng_huimian` | 方城烩面 | 9 | 0.85 | 生机 8 分钟 | 汤锅：生面条×2 + 羊肉类×2 + 干海带，水为汤底，300 tick，碗装 |
| `henan_cuisine:dengzhou_wozi_mian` | 邓州窝子面 | 8 | 0.8 | 活力 8 分钟 | 汤锅：生面条×2 + 猪肉类×2 + 生菜，水为汤底，300 tick，碗装 |
| `henan_cuisine:nanyang_daguo_lurou` | 南阳大锅卤肉 | 10 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：猪肉类×3 + 棕色染料 + 干茶叶 + 糖，水为汤底，300 tick，碗装 |
| `henan_cuisine:zhengcai` | 蒸菜 | 6 | 0.7 | 生机 8 分钟 | 蒸笼：生菜，1200 tick |

### 商丘（Shangqiu）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:yongcheng_shuijianbao` | 永城水煎包 | 7 | 0.75 | — | 炒锅：生面团×2 + 猪肉类×2 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:shuiji_mo` | 水激馍 | 6 | 0.65 | 饱腹代偿 8 分钟 | 汤锅：生面团×2 + 糖×2 + 油脂，水为汤底，300 tick，碗装 |
| `henan_cuisine:ningling_shaozitang` | 宁陵哨子汤 | 8 | 0.8 | 温暖 8 分钟 | 汤锅：鸡肉类×2 + 面粉×2 + 棕色蘑菇，水为汤底，300 tick，碗装 |
| `henan_cuisine:xiayi_shatang` | 夏邑啥汤 | 7 | 0.75 | 温暖 8 分钟 | 汤锅：蛋类×2 + 面粉×2 + 鸡肉类，水为汤底，300 tick，碗装 |
| `henan_cuisine:yucheng_lvrou` | 虞城麦仁驴肉 | 9 | 0.85 | 活力 8 分钟 | 汤锅：牛肉类×2 + 小麦×2 + 棕色染料 + 干茶叶，水为汤底，300 tick，碗装 |

### 信阳（Xinyang）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:gushi_ekuai` | 固始鹅块 | 10 | 0.9 | 饱腹代偿 8 分钟 | 汤锅：鸡肉类×3 + 棕色染料 + 辣椒 + 胡萝卜，水为汤底，300 tick，碗装 |
| `henan_cuisine:menjuan_rou` | 焖罐肉 | 10 | 0.9 | 活力 8 分钟 | 炒锅：猪肉类×3 + 棕色染料 + 棕色蘑菇 + 油脂，翻炒 3 次，260 tick，碗装 |
| `henan_cuisine:xinyang_ciba` | 信阳糍粑 | 6 | 0.7 | 迅捷 20 秒 | 炒锅：面粉×2 + 糖×2，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:nanwan_yukuai` | 南湾鱼块 | 9 | 0.85 | 饱腹代偿 8 分钟 | 炒锅：鱼类×3 + 辣椒 + 面粉 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:reganmian` | 热干面 | 9 | 0.85 | 活力 8 分钟 | 炒锅：生面条×2 + 油脂×2 + 辣椒 + 糖，翻炒 3 次，220 tick，碗装 |

### 周口（Zhoukou）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:xiaoyaozhen_hulatang` | 逍遥镇胡辣汤 | 8 | 0.8 | 温暖 8 分钟 | 汤锅：牛肉类×2 + 辣椒×3 + 黑色染料 + 生面条，水为汤底，300 tick，碗装 |
| `henan_cuisine:dengcheng_zhuti` | 邓城猪蹄 | 11 | 0.9 | 活力 8 分钟 | 汤锅：猪肉类×3 + 棕色染料 + 糖 + 油脂，水为汤底，300 tick，碗装 |
| `henan_cuisine:huaiyang_huntun` | 淮阳馄饨 | 7 | 0.75 | 生机 8 分钟 | 汤锅：生面团×2 + 猪肉类×2 + 生菜，水为汤底，300 tick，碗装 |
| `henan_cuisine:huaiyang_pucai` | 淮阳酱蒲菜 | 6 | 0.7 | — | 炒锅：生菜×3 + 棕色染料 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:gujia_mo` | 顾家馍 | 6 | 0.65 | — | 炒锅：面粉×2 + 生面团×2，翻炒 3 次，220 tick，直接出餐 |

### 驻马店（Zhumadian）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:shuan_niudu` | 驻马店涮牛肚 | 7 | 0.75 | 温暖 8 分钟 | 炒锅：牛肉类×2 + 生菜 + 辣椒×2，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:zhimaye_miantiao` | 芝麻叶面条 | 8 | 0.8 | 生机 8 分钟 | 汤锅：生面条×2 + 生菜×2 + 棕色染料，水为汤底，300 tick，碗装 |
| `henan_cuisine:queshan_liangfen` | 确山凉粉 | 6 | 0.65 | 迅捷 20 秒 | 炒锅：面粉×2 + 油脂 + 辣椒，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:runan_doupifu` | 汝南涮豆腐皮 | 7 | 0.7 | — | 炒锅：面粉×2 + 干海带×2 + 辣椒，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:jiaomo` | 焦馍 | 6 | 0.6 | — | 炒锅：面粉×2 + 糖，翻炒 3 次，160 tick，直接出餐 |

### 济源（Jiyuan）· 5 道

| 物品 ID | 名称 | 营养 | 饱和度 | 效果 | 制作 |
| --- | --- | --- | --- | --- | --- |
| `henan_cuisine:jidan_bufan` | 鸡蛋不翻 | 6 | 0.7 | 跳跃提升 30 秒 | 炒锅：蛋类×2 + 面粉 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:wangwushan_tumo` | 王屋山土馍 | 6 | 0.6 | 伤害吸收 60 秒 | 炒锅：面粉×3 + 糖，翻炒 3 次，220 tick，直接出餐 |
| `henan_cuisine:jiyuan_niurou_wan` | 济源牛肉丸 | 8 | 0.8 | 活力 8 分钟 | 汤锅：牛肉类×2 + 面粉×2 + 生菜，水为汤底，300 tick，碗装 |
| `henan_cuisine:xiajie_shuijianbao` | 下街水煎包 | 7 | 0.75 | — | 炒锅：生面团×2 + 牛肉类×2 + 油脂，翻炒 3 次，220 tick，碗装 |
| `henan_cuisine:jiefu_roujiamo` | 芥腐肉夹馍 | 8 | 0.8 | 饱腹代偿 8 分钟 | 炒锅：面粉×2 + 猪肉类×2 + 生菜，翻炒 3 次，220 tick，碗装 |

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
