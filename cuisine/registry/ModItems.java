package com.henan.cuisine.registry;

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


    // ================= 已有菜品 =================

    // 胡辣汤：Hulatang
    public static final RegistryObject<Item> HULATANG = ITEMS.register("hulatang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.6F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "hulatang"));

    // 烩面：Huimian
    public static final RegistryObject<Item> HUIMIAN = ITEMS.register("huimian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "huimian"));

    // 道口烧鸡：Daokao Roast Chicken
    public static final RegistryObject<Item> DAOKAO_CHAIJI = ITEMS.register("daokao_chaiji",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(12).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "daokao_chaiji"));

    // 安阳煎血：Anyang Fried Blood Tofu
    public static final RegistryObject<Item> ANYANG_JIANXUE = ITEMS.register("anyang_jianxue",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 600, 0), 1.0F)
                .build()
        ), "anyang_jianxue"));

    // 扁粉菜：Bianfen Cai
    public static final RegistryObject<Item> BIANFENCAI = ITEMS.register("bianfencai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.7F).build()
        ), "bianfencai"));

    // 老庙牛肉：Laomiao Braised Beef
    public static final RegistryObject<Item> LAOMIAO_NIUROU = ITEMS.register("laomiao_niurou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "laomiao_niurou"));

    // 热特奶：Retenai
    public static final RegistryObject<Item> RETENAI = ITEMS.register("retenai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.5F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.POISON, 60 * 20, 0), 1.0F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.HUNGER, 60 * 20, 0), 1.0F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.WEAKNESS, 60 * 20, 0), 1.0F)
                .build()
        ), "retenai"));

    // 安阳皮渣：Anyang Pi Zha
    public static final RegistryObject<Item> ANYANG_PIZHA = ITEMS.register("anyang_pizha",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.6F).build()
        ), "anyang_pizha"));

    // 安阳三不沾：Anyang Sanbugan
    public static final RegistryObject<Item> ANYANG_SANBUGAN = ITEMS.register("anyang_sanbugan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "anyang_sanbugan"));

    // 内黄灌肠：Neihuang Guan Chang
    public static final RegistryObject<Item> NEIHUANG_GUANCHANG = ITEMS.register("neihuang_guanchang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "neihuang_guanchang"));

    // 安阳三熏：Anyang San Xun
    public static final RegistryObject<Item> ANYANG_SANXUN = ITEMS.register("anyang_sanxun",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "anyang_sanxun"));

    // 水冶酥烧饼：Shuiye Crispy Sesame Cake
    public static final RegistryObject<Item> SHUIYE_SUSHAOBING = ITEMS.register("shuiye_sushaobing",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build()
        ), "shuiye_sushaobing"));

    // 五香豆沫：Wuxiang Doumo
    public static final RegistryObject<Item> WUXIANG_DOUMO = ITEMS.register("wuxiang_doumo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "wuxiang_doumo"));

    // 葛记焖饼：Geji Menbing
    public static final RegistryObject<Item> GEJI_MENBING = ITEMS.register("geji_menbing",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "geji_menbing"));

    // 桶子鸡：Tongzi Ji
    public static final RegistryObject<Item> TONGZI_JI = ITEMS.register("tongzi_ji",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(12).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "tongzi_ji"));

    // 油馍头：Youmotou
    public static final RegistryObject<Item> YOUMOTOU = ITEMS.register("youmotou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.6F).build()
        ), "youmotou"));

    // 登封焦盖烧饼：Dengfeng Jiaogai Shaobing
    public static final RegistryObject<Item> DENGFENG_JIAOGAI_SHAOBING = ITEMS.register("dengfeng_jiaogai_shaobing",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "dengfeng_jiaogai_shaobing"));

    // 猪血：Pig Blood（食材，不能直接吃）
    public static final RegistryObject<Item> PIG_BLOOD = ITEMS.register("pig_blood",
        () -> new HenanFoodItem(new Item.Properties(), "pig_blood"));

    // 猪肠：Pig Intestine（食材，不能直接吃）
    public static final RegistryObject<Item> PIG_INTESTINE = ITEMS.register("pig_intestine",
        () -> new HenanFoodItem(new Item.Properties(), "pig_intestine"));

    // ================= 开封（Kaifeng） =================

    // 开封灌汤包（开封）7/0.7 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> KAIFENG_SOUPDUMPLING = ITEMS.register("kaifeng_soupdumpling",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "kaifeng_soupdumpling"));

    // 羊肉炕馍（开封）8/0.8 + 温暖 8 分钟
    public static final RegistryObject<Item> KAIFENG_YANGROU_KANGMO = ITEMS.register("kaifeng_yangrou_kangmo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "kaifeng_yangrou_kangmo"));

    // 炒凉粉（开封）6/0.6 + 迅捷 20 秒
    public static final RegistryObject<Item> KAIFENG_CHAO_LIANGFEN = ITEMS.register("kaifeng_chao_liangfen",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "kaifeng_chao_liangfen"));

    // 花生糕（开封）5/0.7 + 迅捷 20 秒
    public static final RegistryObject<Item> KAIFENG_HUASHENG_GAO = ITEMS.register("kaifeng_huasheng_gao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "kaifeng_huasheng_gao"));

    // 黄焖鱼（开封）9/0.85 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> KAIFENG_HUANGMEN_YU = ITEMS.register("kaifeng_huangmen_yu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "kaifeng_huangmen_yu"));
    // ================= 洛阳（Luoyang） =================

    // 洛阳牛肉汤（洛阳）8/0.8 + 温暖 8 分钟
    public static final RegistryObject<Item> LUOYANG_NIUROU_TANG = ITEMS.register("luoyang_niurou_tang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "luoyang_niurou_tang"));

    // 浆面条（洛阳）7/0.7 + 生机 8 分钟
    public static final RegistryObject<Item> LUOYANG_JIANG_MIANTIAO = ITEMS.register("luoyang_jiang_miantiao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "luoyang_jiang_miantiao"));

    // 小街锅贴（洛阳）6/0.7
    public static final RegistryObject<Item> LUOYANG_XIAOJIE_GUOTIE = ITEMS.register("luoyang_xiaojie_guotie",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F).build()
        ), "luoyang_xiaojie_guotie"));

    // 新安烫面角（洛阳）6/0.65
    public static final RegistryObject<Item> LUOYANG_TANGMIANJIAO = ITEMS.register("luoyang_tangmianjiao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F).build()
        ), "luoyang_tangmianjiao"));

    // 果子油茶（洛阳）6/0.7 + 生机 8 分钟
    public static final RegistryObject<Item> LUOYANG_GUOZI_YOUCHA = ITEMS.register("luoyang_guozi_youcha",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "luoyang_guozi_youcha"));
    // ================= 平顶山（Pingdingshan） =================

    // 郏县饸络面（平顶山）8/0.8 + 活力 8 分钟
    public static final RegistryObject<Item> JIAXIAN_HELUO_MIAN = ITEMS.register("jiaxian_heluo_mian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "jiaxian_heluo_mian"));

    // 揽锅菜（平顶山）10/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> LANGUOCAI = ITEMS.register("languocai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "languocai"));

    // 羊肉冲汤（平顶山）8/0.85 + 温暖 8 分钟
    public static final RegistryObject<Item> YANGROU_CHONGTANG = ITEMS.register("yangrou_chongtang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "yangrou_chongtang"));

    // 汝州锅盔（平顶山）7/0.8 + 饱和 2 秒
    public static final RegistryObject<Item> RUZHOU_GUOKUI = ITEMS.register("ruzhou_guokui",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.SATURATION, 40, 0), 1.0F)
                .build()
        ), "ruzhou_guokui"));

    // 烙馍卷菜（平顶山）7/0.75
    public static final RegistryObject<Item> LUOMO_JUAN_CAI = ITEMS.register("luomo_juan_cai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "luomo_juan_cai"));
    // ================= 鹤壁（Hebi） =================

    // 石子馍（鹤壁）6/0.6
    public static final RegistryObject<Item> SHIZI_MO = ITEMS.register("shizi_mo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build()
        ), "shizi_mo"));

    // 缠丝鸡蛋（鹤壁）5/0.6 + 迅捷 20 秒
    public static final RegistryObject<Item> CHANSI_JIDAN = ITEMS.register("chansi_jidan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.6F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "chansi_jidan"));

    // 鹤壁糊涂（鹤壁）6/0.7 + 生机 8 分钟
    public static final RegistryObject<Item> HEBI_HUTU = ITEMS.register("hebi_hutu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "hebi_hutu"));

    // 淇河鲫鱼（鹤壁）9/0.85 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> QIHE_JIYU = ITEMS.register("qihe_jiyu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "qihe_jiyu"));
    // ================= 新乡（Xinxiang） =================

    // 红焖羊肉（新乡）10/0.9 + 活力 8 分钟
    public static final RegistryObject<Item> HONGMEN_YANGROU = ITEMS.register("hongmen_yangrou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "hongmen_yangrou"));

    // 获嘉饸络条（新乡）8/0.8 + 活力 8 分钟
    public static final RegistryObject<Item> HUOJIA_HELUOTIAO = ITEMS.register("huojia_heluotiao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "huojia_heluotiao"));

    // 卷尖（新乡）8/0.8 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> JUANJIAN = ITEMS.register("juanjian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "juanjian"));

    // 烧饼夹菜（新乡）7/0.75
    public static final RegistryObject<Item> SHAOBING_JIA_CAI = ITEMS.register("shaobing_jia_cai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "shaobing_jia_cai"));

    // 司马怀府烧鸡（新乡）11/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> SIMA_SHAOHONGJI = ITEMS.register("sima_shaohongji",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "sima_shaohongji"));
    // ================= 焦作（Jiaozuo） =================

    // 武陟油茶（焦作）6/0.7 + 温暖 8 分钟
    public static final RegistryObject<Item> WUZHI_YOUCHA = ITEMS.register("wuzhi_youcha",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "wuzhi_youcha"));

    // 闹汤驴肉（焦作）10/0.85 + 活力 8 分钟
    public static final RegistryObject<Item> NAOTANG_LUROU = ITEMS.register("naotang_lurou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "naotang_lurou"));

    // 孟州炒面（焦作）8/0.8 + 生机 8 分钟
    public static final RegistryObject<Item> MENGZHOU_CHAOMIAN = ITEMS.register("mengzhou_chaomian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "mengzhou_chaomian"));

    // 马村烧鸡（焦作）11/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> MACUN_SHAOHONGJI = ITEMS.register("macun_shaohongji",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "macun_shaohongji"));

    // 怀府芝麻糖（焦作）5/0.7 + 迅捷 20 秒
    public static final RegistryObject<Item> HUAIFU_ZHIMATANG = ITEMS.register("huaifu_zhimatang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "huaifu_zhimatang"));
    // ================= 濮阳（Puyang） =================

    // 濮阳壮馍（濮阳）8/0.8
    public static final RegistryObject<Item> PUYANG_ZHUANGMO = ITEMS.register("puyang_zhuangmo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).build()
        ), "puyang_zhuangmo"));

    // 裹凉皮（濮阳）6/0.7 + 迅捷 20 秒
    public static final RegistryObject<Item> GUO_LIANGPI = ITEMS.register("guo_liangpi",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "guo_liangpi"));

    // 濮城滑脊汤（濮阳）8/0.8 + 温暖 8 分钟
    public static final RegistryObject<Item> PUCHENG_HUAJI_TANG = ITEMS.register("pucheng_huaji_tang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "pucheng_huaji_tang"));

    // 六百居香肠（濮阳）7/0.75 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> LIUBAI_XIANGCHANG = ITEMS.register("liubai_xiangchang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "liubai_xiangchang"));

    // 双庙凉粉（濮阳）6/0.65
    public static final RegistryObject<Item> SHUANGMIAO_LIANGFEN = ITEMS.register("shuangmiao_liangfen",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F).build()
        ), "shuangmiao_liangfen"));
    // ================= 许昌（Xuchang） =================

    // 王洛红烧猪蹄（许昌）11/0.9 + 活力 8 分钟
    public static final RegistryObject<Item> WANGLUO_ZHUTI = ITEMS.register("wangluo_zhuti",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "wangluo_zhuti"));

    // 襄城焖面（许昌）9/0.85 + 生机 8 分钟
    public static final RegistryObject<Item> XIANGCHENG_MENMIAN = ITEMS.register("xiangcheng_menmian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "xiangcheng_menmian"));

    // 石象豆腐（许昌）7/0.75
    public static final RegistryObject<Item> SHIXIANG_DOUFU = ITEMS.register("shixiang_doufu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "shixiang_doufu"));

    // 许昌大锅菜（许昌）10/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> XUCHANG_DAGUOCAI = ITEMS.register("xuchang_daguocai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "xuchang_daguocai"));

    // 禹州焖子（许昌）7/0.7
    public static final RegistryObject<Item> YUZHOU_MENZI = ITEMS.register("yuzhou_menzi",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.7F).build()
        ), "yuzhou_menzi"));
    // ================= 漯河（Luohe） =================

    // 北舞渡胡辣汤（漯河）8/0.75 + 温暖 8 分钟
    public static final RegistryObject<Item> BEIWUDU_HULATANG = ITEMS.register("beiwudu_hulatang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "beiwudu_hulatang"));

    // 杠子馍（漯河）6/0.6
    public static final RegistryObject<Item> GANGZI_MO = ITEMS.register("gangzi_mo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build()
        ), "gangzi_mo"));

    // 临颍油旋（漯河）6/0.65
    public static final RegistryObject<Item> LINYING_YOUXUAN = ITEMS.register("linying_youxuan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F).build()
        ), "linying_youxuan"));

    // 漯河砂锅面（漯河）9/0.85 + 生机 8 分钟
    public static final RegistryObject<Item> LUOHE_SHAGUO_MIAN = ITEMS.register("luohe_shaguo_mian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "luohe_shaguo_mian"));

    // 繁城牛肉（漯河）10/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> FANCHENG_NIUROU = ITEMS.register("fancheng_niurou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "fancheng_niurou"));
    // ================= 三门峡（Sanmenxia） =================

    // 灵宝羊肉汤（三门峡）8/0.85 + 温暖 8 分钟
    public static final RegistryObject<Item> LINGBAO_YANGROU_TANG = ITEMS.register("lingbao_yangrou_tang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "lingbao_yangrou_tang"));

    // 陕州石子馍（三门峡）6/0.6
    public static final RegistryObject<Item> SHANZHOU_SHIZI_MO = ITEMS.register("shanzhou_shizi_mo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build()
        ), "shanzhou_shizi_mo"));

    // 陕州糟蛋（三门峡）5/0.65 + 迅捷 20 秒
    public static final RegistryObject<Item> SHANZHOU_ZAODAN = ITEMS.register("shanzhou_zaodan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.65F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "shanzhou_zaodan"));

    // 灵宝肉夹馍（三门峡）8/0.8 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> LINGBAO_ROUJIAMO = ITEMS.register("lingbao_roujiamo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "lingbao_roujiamo"));

    // 水花佛手糖糕（三门峡）5/0.7 + 迅捷 20 秒
    public static final RegistryObject<Item> SHUIHUA_TANGGAO = ITEMS.register("shuihua_tanggao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(5).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "shuihua_tanggao"));
    // ================= 南阳（Nanyang） =================

    // 新野板面（南阳）8/0.8 + 活力 8 分钟
    public static final RegistryObject<Item> XINYE_BANMIAN = ITEMS.register("xinye_banmian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "xinye_banmian"));

    // 方城烩面（南阳）9/0.85 + 生机 8 分钟
    public static final RegistryObject<Item> FANGCHENG_HUIMIAN = ITEMS.register("fangcheng_huimian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "fangcheng_huimian"));

    // 邓州窝子面（南阳）8/0.8 + 活力 8 分钟
    public static final RegistryObject<Item> DENGZHOU_WOZI_MIAN = ITEMS.register("dengzhou_wozi_mian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "dengzhou_wozi_mian"));

    // 南阳大锅卤肉（南阳）10/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> NANYANG_DAGUO_LUROU = ITEMS.register("nanyang_daguo_lurou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "nanyang_daguo_lurou"));

    // 蒸菜（南阳）6/0.7 + 生机 8 分钟
    public static final RegistryObject<Item> ZHENGCAI = ITEMS.register("zhengcai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "zhengcai"));
    // ================= 商丘（Shangqiu） =================

    // 永城水煎包（商丘）7/0.75
    public static final RegistryObject<Item> YONGCHENG_SHUIJIANBAO = ITEMS.register("yongcheng_shuijianbao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "yongcheng_shuijianbao"));

    // 水激馍（商丘）6/0.65 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> SHUIJI_MO = ITEMS.register("shuiji_mo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "shuiji_mo"));

    // 宁陵哨子汤（商丘）8/0.8 + 温暖 8 分钟
    public static final RegistryObject<Item> NINGLING_SHAOZITANG = ITEMS.register("ningling_shaozitang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "ningling_shaozitang"));

    // 夏邑啥汤（商丘）7/0.75 + 温暖 8 分钟
    public static final RegistryObject<Item> XIAYI_SHATANG = ITEMS.register("xiayi_shatang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "xiayi_shatang"));

    // 虞城麦仁驴肉（商丘）9/0.85 + 活力 8 分钟
    public static final RegistryObject<Item> YUCHENG_LVROU = ITEMS.register("yucheng_lvrou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "yucheng_lvrou"));
    // ================= 信阳（Xinyang） =================

    // 固始鹅块（信阳）10/0.9 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> GUSHI_EKUAI = ITEMS.register("gushi_ekuai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "gushi_ekuai"));

    // 焖罐肉（信阳）10/0.9 + 活力 8 分钟
    public static final RegistryObject<Item> MENJUAN_ROU = ITEMS.register("menjuan_rou",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(10).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "menjuan_rou"));

    // 信阳糍粑（信阳）6/0.7 + 迅捷 20 秒
    public static final RegistryObject<Item> XINYANG_CIBA = ITEMS.register("xinyang_ciba",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "xinyang_ciba"));

    // 南湾鱼块（信阳）9/0.85 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> NANWAN_YUKUAI = ITEMS.register("nanwan_yukuai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "nanwan_yukuai"));

    // 热干面（信阳）9/0.85 + 活力 8 分钟
    public static final RegistryObject<Item> REGANMIAN = ITEMS.register("reganmian",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(9).saturationMod(0.85F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "reganmian"));
    // ================= 周口（Zhoukou） =================

    // 逍遥镇胡辣汤（周口）8/0.8 + 温暖 8 分钟
    public static final RegistryObject<Item> XIAOYAOZHEN_HULATANG = ITEMS.register("xiaoyaozhen_hulatang",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "xiaoyaozhen_hulatang"));

    // 邓城猪蹄（周口）11/0.9 + 活力 8 分钟
    public static final RegistryObject<Item> DENGCHENG_ZHUTI = ITEMS.register("dengcheng_zhuti",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(11).saturationMod(0.9F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "dengcheng_zhuti"));

    // 淮阳馄饨（周口）7/0.75 + 生机 8 分钟
    public static final RegistryObject<Item> HUAIYANG_HUNTUN = ITEMS.register("huaiyang_huntun",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "huaiyang_huntun"));

    // 淮阳酱蒲菜（周口）6/0.7
    public static final RegistryObject<Item> HUAIYANG_PUCAI = ITEMS.register("huaiyang_pucai",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F).build()
        ), "huaiyang_pucai"));

    // 顾家馍（周口）6/0.65
    public static final RegistryObject<Item> GUJIA_MO = ITEMS.register("gujia_mo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F).build()
        ), "gujia_mo"));
    // ================= 驻马店（Zhumadian） =================

    // 驻马店涮牛肚（驻马店）7/0.75 + 温暖 8 分钟
    public static final RegistryObject<Item> SHUAN_NIUDU = ITEMS.register("shuan_niudu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.WARMTH_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "shuan_niudu"));

    // 芝麻叶面条（驻马店）8/0.8 + 生机 8 分钟
    public static final RegistryObject<Item> ZHIMAYE_MIANTIAO = ITEMS.register("zhimaye_miantiao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VITALITY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "zhimaye_miantiao"));

    // 确山凉粉（驻马店）6/0.65 + 迅捷 20 秒
    public static final RegistryObject<Item> QUESHAN_LIANGFEN = ITEMS.register("queshan_liangfen",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.65F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)
                .build()
        ), "queshan_liangfen"));

    // 汝南涮豆腐皮（驻马店）7/0.7
    public static final RegistryObject<Item> RUNAN_DOUPIFU = ITEMS.register("runan_doupifu",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.7F).build()
        ), "runan_doupifu"));

    // 焦馍（驻马店）6/0.6
    public static final RegistryObject<Item> JIAOMO = ITEMS.register("jiaomo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build()
        ), "jiaomo"));
    // ================= 济源（Jiyuan） =================

    // 鸡蛋不翻（济源）6/0.7 + 跳跃提升 30 秒
    public static final RegistryObject<Item> JIDAN_BUFAN = ITEMS.register("jidan_bufan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.7F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.JUMP, 600, 0), 1.0F)
                .build()
        ), "jidan_bufan"));

    // 王屋山土馍（济源）6/0.6 + 伤害吸收 60 秒
    public static final RegistryObject<Item> WANGWUSHAN_TUMO = ITEMS.register("wangwushan_tumo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(6).saturationMod(0.6F)
                .effect(() -> new MobEffectInstance(net.minecraft.world.effect.MobEffects.ABSORPTION, 1200, 0), 1.0F)
                .build()
        ), "wangwushan_tumo"));

    // 济源牛肉丸（济源）8/0.8 + 活力 8 分钟
    public static final RegistryObject<Item> JIYUAN_NIUROU_WAN = ITEMS.register("jiyuan_niurou_wan",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.VIGOR_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "jiyuan_niurou_wan"));

    // 下街水煎包（济源）7/0.75
    public static final RegistryObject<Item> XIAJIE_SHUIJIANBAO = ITEMS.register("xiajie_shuijianbao",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(7).saturationMod(0.75F).build()
        ), "xiajie_shuijianbao"));

    // 芥腐肉夹馍（济源）8/0.8 + 饱腹代偿 8 分钟
    public static final RegistryObject<Item> JIEFU_ROUJIAMO = ITEMS.register("jiefu_roujiamo",
        () -> new HenanFoodItem(new Item.Properties().food(
            new FoodProperties.Builder().nutrition(8).saturationMod(0.8F)
                .effect(() -> new MobEffectInstance(kcEffect(ModEffects.SATIETY_ID), EFFECT_TICKS, 0), 1.0F)
                .build()
        ), "jiefu_roujiamo"));

    private ModItems() {}

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
