package com.henan.cuisine;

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
 * 世界内自动化验证：十八地市 94 道河南美食 + 两种食材（猪血、猪肠）已注册、营养/效果正确、
 * 创造分类独立；所有厨具配方真的被 RecipeManager 解析出来；成就树引用完整。
 * 状态效果必须解析到森罗厨房主模组注册的效果（硬依赖，缺席即无法启动）。
 */
@GameTestHolder("henan_cuisine")
@PrefixGameTestTemplate(false)
public final class ModGameTests {

    @GameTest(template = "empty3x3x3", timeoutTicks = 200)
    public static void foodItemsRegistered(GameTestHelper helper) {

        // ---- 安阳 ----
        checkFood(helper, ModItems.DAOKAO_CHAIJI.get(), 12, "daokao_chaiji");
        requireEffect(helper, ModItems.DAOKAO_CHAIJI.get(), ModEffects.SATIETY_ID, "daokao_chaiji");
        checkFood(helper, ModItems.ANYANG_JIANXUE.get(), 8, "anyang_jianxue");
        requireEffect(helper, ModItems.ANYANG_JIANXUE.get(), ModEffects.WARMTH_ID, "anyang_jianxue");
        requireVanillaEffect(helper, ModItems.ANYANG_JIANXUE.get(), net.minecraft.world.effect.MobEffects.REGENERATION, 600, "anyang_jianxue");
        checkFood(helper, ModItems.BIANFENCAI.get(), 8, "bianfencai");
        checkFood(helper, ModItems.LAOMIAO_NIUROU.get(), 10, "laomiao_niurou");
        requireEffect(helper, ModItems.LAOMIAO_NIUROU.get(), ModEffects.VIGOR_ID, "laomiao_niurou");
        checkFood(helper, ModItems.ANYANG_PIZHA.get(), 9, "anyang_pizha");
        checkFood(helper, ModItems.ANYANG_SANBUGAN.get(), 7, "anyang_sanbugan");
        requireEffect(helper, ModItems.ANYANG_SANBUGAN.get(), ModEffects.SATIETY_ID, "anyang_sanbugan");
        requireVanillaEffect(helper, ModItems.ANYANG_SANBUGAN.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "anyang_sanbugan");
        checkFood(helper, ModItems.NEIHUANG_GUANCHANG.get(), 9, "neihuang_guanchang");
        requireEffect(helper, ModItems.NEIHUANG_GUANCHANG.get(), ModEffects.WARMTH_ID, "neihuang_guanchang");
        checkFood(helper, ModItems.ANYANG_SANXUN.get(), 11, "anyang_sanxun");
        requireEffect(helper, ModItems.ANYANG_SANXUN.get(), ModEffects.SATIETY_ID, "anyang_sanxun");
        checkFood(helper, ModItems.SHUIYE_SUSHAOBING.get(), 6, "shuiye_sushaobing");
        checkFood(helper, ModItems.WUXIANG_DOUMO.get(), 7, "wuxiang_doumo");
        requireEffect(helper, ModItems.WUXIANG_DOUMO.get(), ModEffects.VITALITY_ID, "wuxiang_doumo");
        // ---- 郑州 ----
        checkFood(helper, ModItems.HUIMIAN.get(), 9, "huimian");
        requireEffect(helper, ModItems.HUIMIAN.get(), ModEffects.VITALITY_ID, "huimian");
        checkFood(helper, ModItems.GEJI_MENBING.get(), 11, "geji_menbing");
        requireEffect(helper, ModItems.GEJI_MENBING.get(), ModEffects.VIGOR_ID, "geji_menbing");
        checkFood(helper, ModItems.TONGZI_JI.get(), 12, "tongzi_ji");
        requireEffect(helper, ModItems.TONGZI_JI.get(), ModEffects.SATIETY_ID, "tongzi_ji");
        checkFood(helper, ModItems.YOUMOTOU.get(), 5, "youmotou");
        checkFood(helper, ModItems.DENGFENG_JIAOGAI_SHAOBING.get(), 7, "dengfeng_jiaogai_shaobing");
        // ---- 开封 ----
        checkFood(helper, ModItems.KAIFENG_SOUPDUMPLING.get(), 7, "kaifeng_soupdumpling");
        requireEffect(helper, ModItems.KAIFENG_SOUPDUMPLING.get(), ModEffects.SATIETY_ID, "kaifeng_soupdumpling");
        checkFood(helper, ModItems.KAIFENG_YANGROU_KANGMO.get(), 8, "kaifeng_yangrou_kangmo");
        requireEffect(helper, ModItems.KAIFENG_YANGROU_KANGMO.get(), ModEffects.WARMTH_ID, "kaifeng_yangrou_kangmo");
        checkFood(helper, ModItems.KAIFENG_CHAO_LIANGFEN.get(), 6, "kaifeng_chao_liangfen");
        requireVanillaEffect(helper, ModItems.KAIFENG_CHAO_LIANGFEN.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "kaifeng_chao_liangfen");
        checkFood(helper, ModItems.KAIFENG_HUASHENG_GAO.get(), 5, "kaifeng_huasheng_gao");
        requireVanillaEffect(helper, ModItems.KAIFENG_HUASHENG_GAO.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "kaifeng_huasheng_gao");
        checkFood(helper, ModItems.KAIFENG_HUANGMEN_YU.get(), 9, "kaifeng_huangmen_yu");
        requireEffect(helper, ModItems.KAIFENG_HUANGMEN_YU.get(), ModEffects.SATIETY_ID, "kaifeng_huangmen_yu");
        // ---- 洛阳 ----
        checkFood(helper, ModItems.LUOYANG_NIUROU_TANG.get(), 8, "luoyang_niurou_tang");
        requireEffect(helper, ModItems.LUOYANG_NIUROU_TANG.get(), ModEffects.WARMTH_ID, "luoyang_niurou_tang");
        checkFood(helper, ModItems.LUOYANG_JIANG_MIANTIAO.get(), 7, "luoyang_jiang_miantiao");
        requireEffect(helper, ModItems.LUOYANG_JIANG_MIANTIAO.get(), ModEffects.VITALITY_ID, "luoyang_jiang_miantiao");
        checkFood(helper, ModItems.LUOYANG_XIAOJIE_GUOTIE.get(), 6, "luoyang_xiaojie_guotie");
        checkFood(helper, ModItems.LUOYANG_TANGMIANJIAO.get(), 6, "luoyang_tangmianjiao");
        checkFood(helper, ModItems.LUOYANG_GUOZI_YOUCHA.get(), 6, "luoyang_guozi_youcha");
        requireEffect(helper, ModItems.LUOYANG_GUOZI_YOUCHA.get(), ModEffects.VITALITY_ID, "luoyang_guozi_youcha");
        // ---- 平顶山 ----
        checkFood(helper, ModItems.JIAXIAN_HELUO_MIAN.get(), 8, "jiaxian_heluo_mian");
        requireEffect(helper, ModItems.JIAXIAN_HELUO_MIAN.get(), ModEffects.VIGOR_ID, "jiaxian_heluo_mian");
        checkFood(helper, ModItems.LANGUOCAI.get(), 10, "languocai");
        requireEffect(helper, ModItems.LANGUOCAI.get(), ModEffects.SATIETY_ID, "languocai");
        checkFood(helper, ModItems.YANGROU_CHONGTANG.get(), 8, "yangrou_chongtang");
        requireEffect(helper, ModItems.YANGROU_CHONGTANG.get(), ModEffects.WARMTH_ID, "yangrou_chongtang");
        checkFood(helper, ModItems.RUZHOU_GUOKUI.get(), 7, "ruzhou_guokui");
        requireVanillaEffect(helper, ModItems.RUZHOU_GUOKUI.get(), net.minecraft.world.effect.MobEffects.SATURATION, 40, "ruzhou_guokui");
        checkFood(helper, ModItems.LUOMO_JUAN_CAI.get(), 7, "luomo_juan_cai");
        // ---- 鹤壁 ----
        checkFood(helper, ModItems.SHIZI_MO.get(), 6, "shizi_mo");
        checkFood(helper, ModItems.CHANSI_JIDAN.get(), 5, "chansi_jidan");
        requireVanillaEffect(helper, ModItems.CHANSI_JIDAN.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "chansi_jidan");
        checkFood(helper, ModItems.HEBI_HUTU.get(), 6, "hebi_hutu");
        requireEffect(helper, ModItems.HEBI_HUTU.get(), ModEffects.VITALITY_ID, "hebi_hutu");
        checkFood(helper, ModItems.QIHE_JIYU.get(), 9, "qihe_jiyu");
        requireEffect(helper, ModItems.QIHE_JIYU.get(), ModEffects.SATIETY_ID, "qihe_jiyu");
        // ---- 新乡 ----
        checkFood(helper, ModItems.HONGMEN_YANGROU.get(), 10, "hongmen_yangrou");
        requireEffect(helper, ModItems.HONGMEN_YANGROU.get(), ModEffects.VIGOR_ID, "hongmen_yangrou");
        checkFood(helper, ModItems.HUOJIA_HELUOTIAO.get(), 8, "huojia_heluotiao");
        requireEffect(helper, ModItems.HUOJIA_HELUOTIAO.get(), ModEffects.VIGOR_ID, "huojia_heluotiao");
        checkFood(helper, ModItems.JUANJIAN.get(), 8, "juanjian");
        requireEffect(helper, ModItems.JUANJIAN.get(), ModEffects.SATIETY_ID, "juanjian");
        checkFood(helper, ModItems.SHAOBING_JIA_CAI.get(), 7, "shaobing_jia_cai");
        checkFood(helper, ModItems.SIMA_SHAOHONGJI.get(), 11, "sima_shaohongji");
        requireEffect(helper, ModItems.SIMA_SHAOHONGJI.get(), ModEffects.SATIETY_ID, "sima_shaohongji");
        // ---- 焦作 ----
        checkFood(helper, ModItems.WUZHI_YOUCHA.get(), 6, "wuzhi_youcha");
        requireEffect(helper, ModItems.WUZHI_YOUCHA.get(), ModEffects.WARMTH_ID, "wuzhi_youcha");
        checkFood(helper, ModItems.NAOTANG_LUROU.get(), 10, "naotang_lurou");
        requireEffect(helper, ModItems.NAOTANG_LUROU.get(), ModEffects.VIGOR_ID, "naotang_lurou");
        checkFood(helper, ModItems.MENGZHOU_CHAOMIAN.get(), 8, "mengzhou_chaomian");
        requireEffect(helper, ModItems.MENGZHOU_CHAOMIAN.get(), ModEffects.VITALITY_ID, "mengzhou_chaomian");
        checkFood(helper, ModItems.MACUN_SHAOHONGJI.get(), 11, "macun_shaohongji");
        requireEffect(helper, ModItems.MACUN_SHAOHONGJI.get(), ModEffects.SATIETY_ID, "macun_shaohongji");
        checkFood(helper, ModItems.HUAIFU_ZHIMATANG.get(), 5, "huaifu_zhimatang");
        requireVanillaEffect(helper, ModItems.HUAIFU_ZHIMATANG.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "huaifu_zhimatang");
        // ---- 濮阳 ----
        checkFood(helper, ModItems.PUYANG_ZHUANGMO.get(), 8, "puyang_zhuangmo");
        checkFood(helper, ModItems.GUO_LIANGPI.get(), 6, "guo_liangpi");
        requireVanillaEffect(helper, ModItems.GUO_LIANGPI.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "guo_liangpi");
        checkFood(helper, ModItems.PUCHENG_HUAJI_TANG.get(), 8, "pucheng_huaji_tang");
        requireEffect(helper, ModItems.PUCHENG_HUAJI_TANG.get(), ModEffects.WARMTH_ID, "pucheng_huaji_tang");
        checkFood(helper, ModItems.LIUBAI_XIANGCHANG.get(), 7, "liubai_xiangchang");
        requireEffect(helper, ModItems.LIUBAI_XIANGCHANG.get(), ModEffects.SATIETY_ID, "liubai_xiangchang");
        checkFood(helper, ModItems.SHUANGMIAO_LIANGFEN.get(), 6, "shuangmiao_liangfen");
        // ---- 许昌 ----
        checkFood(helper, ModItems.WANGLUO_ZHUTI.get(), 11, "wangluo_zhuti");
        requireEffect(helper, ModItems.WANGLUO_ZHUTI.get(), ModEffects.VIGOR_ID, "wangluo_zhuti");
        checkFood(helper, ModItems.XIANGCHENG_MENMIAN.get(), 9, "xiangcheng_menmian");
        requireEffect(helper, ModItems.XIANGCHENG_MENMIAN.get(), ModEffects.VITALITY_ID, "xiangcheng_menmian");
        checkFood(helper, ModItems.SHIXIANG_DOUFU.get(), 7, "shixiang_doufu");
        checkFood(helper, ModItems.XUCHANG_DAGUOCAI.get(), 10, "xuchang_daguocai");
        requireEffect(helper, ModItems.XUCHANG_DAGUOCAI.get(), ModEffects.SATIETY_ID, "xuchang_daguocai");
        checkFood(helper, ModItems.YUZHOU_MENZI.get(), 7, "yuzhou_menzi");
        // ---- 漯河 ----
        checkFood(helper, ModItems.BEIWUDU_HULATANG.get(), 8, "beiwudu_hulatang");
        requireEffect(helper, ModItems.BEIWUDU_HULATANG.get(), ModEffects.WARMTH_ID, "beiwudu_hulatang");
        checkFood(helper, ModItems.GANGZI_MO.get(), 6, "gangzi_mo");
        checkFood(helper, ModItems.LINYING_YOUXUAN.get(), 6, "linying_youxuan");
        checkFood(helper, ModItems.LUOHE_SHAGUO_MIAN.get(), 9, "luohe_shaguo_mian");
        requireEffect(helper, ModItems.LUOHE_SHAGUO_MIAN.get(), ModEffects.VITALITY_ID, "luohe_shaguo_mian");
        checkFood(helper, ModItems.FANCHENG_NIUROU.get(), 10, "fancheng_niurou");
        requireEffect(helper, ModItems.FANCHENG_NIUROU.get(), ModEffects.SATIETY_ID, "fancheng_niurou");
        // ---- 三门峡 ----
        checkFood(helper, ModItems.LINGBAO_YANGROU_TANG.get(), 8, "lingbao_yangrou_tang");
        requireEffect(helper, ModItems.LINGBAO_YANGROU_TANG.get(), ModEffects.WARMTH_ID, "lingbao_yangrou_tang");
        checkFood(helper, ModItems.SHANZHOU_SHIZI_MO.get(), 6, "shanzhou_shizi_mo");
        checkFood(helper, ModItems.SHANZHOU_ZAODAN.get(), 5, "shanzhou_zaodan");
        requireVanillaEffect(helper, ModItems.SHANZHOU_ZAODAN.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "shanzhou_zaodan");
        checkFood(helper, ModItems.LINGBAO_ROUJIAMO.get(), 8, "lingbao_roujiamo");
        requireEffect(helper, ModItems.LINGBAO_ROUJIAMO.get(), ModEffects.SATIETY_ID, "lingbao_roujiamo");
        checkFood(helper, ModItems.SHUIHUA_TANGGAO.get(), 5, "shuihua_tanggao");
        requireVanillaEffect(helper, ModItems.SHUIHUA_TANGGAO.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "shuihua_tanggao");
        // ---- 南阳 ----
        checkFood(helper, ModItems.XINYE_BANMIAN.get(), 8, "xinye_banmian");
        requireEffect(helper, ModItems.XINYE_BANMIAN.get(), ModEffects.VIGOR_ID, "xinye_banmian");
        checkFood(helper, ModItems.FANGCHENG_HUIMIAN.get(), 9, "fangcheng_huimian");
        requireEffect(helper, ModItems.FANGCHENG_HUIMIAN.get(), ModEffects.VITALITY_ID, "fangcheng_huimian");
        checkFood(helper, ModItems.DENGZHOU_WOZI_MIAN.get(), 8, "dengzhou_wozi_mian");
        requireEffect(helper, ModItems.DENGZHOU_WOZI_MIAN.get(), ModEffects.VIGOR_ID, "dengzhou_wozi_mian");
        checkFood(helper, ModItems.NANYANG_DAGUO_LUROU.get(), 10, "nanyang_daguo_lurou");
        requireEffect(helper, ModItems.NANYANG_DAGUO_LUROU.get(), ModEffects.SATIETY_ID, "nanyang_daguo_lurou");
        checkFood(helper, ModItems.ZHENGCAI.get(), 6, "zhengcai");
        requireEffect(helper, ModItems.ZHENGCAI.get(), ModEffects.VITALITY_ID, "zhengcai");
        // ---- 商丘 ----
        checkFood(helper, ModItems.YONGCHENG_SHUIJIANBAO.get(), 7, "yongcheng_shuijianbao");
        checkFood(helper, ModItems.SHUIJI_MO.get(), 6, "shuiji_mo");
        requireEffect(helper, ModItems.SHUIJI_MO.get(), ModEffects.SATIETY_ID, "shuiji_mo");
        checkFood(helper, ModItems.NINGLING_SHAOZITANG.get(), 8, "ningling_shaozitang");
        requireEffect(helper, ModItems.NINGLING_SHAOZITANG.get(), ModEffects.WARMTH_ID, "ningling_shaozitang");
        checkFood(helper, ModItems.XIAYI_SHATANG.get(), 7, "xiayi_shatang");
        requireEffect(helper, ModItems.XIAYI_SHATANG.get(), ModEffects.WARMTH_ID, "xiayi_shatang");
        checkFood(helper, ModItems.YUCHENG_LVROU.get(), 9, "yucheng_lvrou");
        requireEffect(helper, ModItems.YUCHENG_LVROU.get(), ModEffects.VIGOR_ID, "yucheng_lvrou");
        // ---- 信阳 ----
        checkFood(helper, ModItems.GUSHI_EKUAI.get(), 10, "gushi_ekuai");
        requireEffect(helper, ModItems.GUSHI_EKUAI.get(), ModEffects.SATIETY_ID, "gushi_ekuai");
        checkFood(helper, ModItems.MENJUAN_ROU.get(), 10, "menjuan_rou");
        requireEffect(helper, ModItems.MENJUAN_ROU.get(), ModEffects.VIGOR_ID, "menjuan_rou");
        checkFood(helper, ModItems.XINYANG_CIBA.get(), 6, "xinyang_ciba");
        requireVanillaEffect(helper, ModItems.XINYANG_CIBA.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "xinyang_ciba");
        checkFood(helper, ModItems.NANWAN_YUKUAI.get(), 9, "nanwan_yukuai");
        requireEffect(helper, ModItems.NANWAN_YUKUAI.get(), ModEffects.SATIETY_ID, "nanwan_yukuai");
        checkFood(helper, ModItems.REGANMIAN.get(), 9, "reganmian");
        requireEffect(helper, ModItems.REGANMIAN.get(), ModEffects.VIGOR_ID, "reganmian");
        // ---- 周口 ----
        checkFood(helper, ModItems.XIAOYAOZHEN_HULATANG.get(), 8, "xiaoyaozhen_hulatang");
        requireEffect(helper, ModItems.XIAOYAOZHEN_HULATANG.get(), ModEffects.WARMTH_ID, "xiaoyaozhen_hulatang");
        checkFood(helper, ModItems.DENGCHENG_ZHUTI.get(), 11, "dengcheng_zhuti");
        requireEffect(helper, ModItems.DENGCHENG_ZHUTI.get(), ModEffects.VIGOR_ID, "dengcheng_zhuti");
        checkFood(helper, ModItems.HUAIYANG_HUNTUN.get(), 7, "huaiyang_huntun");
        requireEffect(helper, ModItems.HUAIYANG_HUNTUN.get(), ModEffects.VITALITY_ID, "huaiyang_huntun");
        checkFood(helper, ModItems.HUAIYANG_PUCAI.get(), 6, "huaiyang_pucai");
        checkFood(helper, ModItems.GUJIA_MO.get(), 6, "gujia_mo");
        // ---- 驻马店 ----
        checkFood(helper, ModItems.SHUAN_NIUDU.get(), 7, "shuan_niudu");
        requireEffect(helper, ModItems.SHUAN_NIUDU.get(), ModEffects.WARMTH_ID, "shuan_niudu");
        checkFood(helper, ModItems.ZHIMAYE_MIANTIAO.get(), 8, "zhimaye_miantiao");
        requireEffect(helper, ModItems.ZHIMAYE_MIANTIAO.get(), ModEffects.VITALITY_ID, "zhimaye_miantiao");
        checkFood(helper, ModItems.QUESHAN_LIANGFEN.get(), 6, "queshan_liangfen");
        requireVanillaEffect(helper, ModItems.QUESHAN_LIANGFEN.get(), net.minecraft.world.effect.MobEffects.MOVEMENT_SPEED, 400, "queshan_liangfen");
        checkFood(helper, ModItems.RUNAN_DOUPIFU.get(), 7, "runan_doupifu");
        checkFood(helper, ModItems.JIAOMO.get(), 6, "jiaomo");
        // ---- 济源 ----
        checkFood(helper, ModItems.JIDAN_BUFAN.get(), 6, "jidan_bufan");
        requireVanillaEffect(helper, ModItems.JIDAN_BUFAN.get(), net.minecraft.world.effect.MobEffects.JUMP, 600, "jidan_bufan");
        checkFood(helper, ModItems.WANGWUSHAN_TUMO.get(), 6, "wangwushan_tumo");
        requireVanillaEffect(helper, ModItems.WANGWUSHAN_TUMO.get(), net.minecraft.world.effect.MobEffects.ABSORPTION, 1200, "wangwushan_tumo");
        checkFood(helper, ModItems.JIYUAN_NIUROU_WAN.get(), 8, "jiyuan_niurou_wan");
        requireEffect(helper, ModItems.JIYUAN_NIUROU_WAN.get(), ModEffects.VIGOR_ID, "jiyuan_niurou_wan");
        checkFood(helper, ModItems.XIAJIE_SHUIJIANBAO.get(), 7, "xiajie_shuijianbao");
        checkFood(helper, ModItems.JIEFU_ROUJIAMO.get(), 8, "jiefu_roujiamo");
        requireEffect(helper, ModItems.JIEFU_ROUJIAMO.get(), ModEffects.SATIETY_ID, "jiefu_roujiamo");
        // ---- 招牌 / 彩蛋 ----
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

    /** 安阳三不沾的效果：8 分钟饱腹代偿 + 20 秒移动加速（糖分上头的短促加成）。 */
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
        String[] ids = {
                "daokao_chaiji", "anyang_jianxue", "bianfencai", "laomiao_niurou", "anyang_pizha",
                "anyang_sanbugan", "neihuang_guanchang", "anyang_sanxun", "shuiye_sushaobing",
                "wuxiang_doumo", "huimian", "geji_menbing", "tongzi_ji", "youmotou",
                "dengfeng_jiaogai_shaobing", "kaifeng_soupdumpling", "kaifeng_yangrou_kangmo",
                "kaifeng_chao_liangfen", "kaifeng_huasheng_gao", "kaifeng_huangmen_yu",
                "luoyang_niurou_tang", "luoyang_jiang_miantiao", "luoyang_xiaojie_guotie",
                "luoyang_tangmianjiao", "luoyang_guozi_youcha", "jiaxian_heluo_mian", "languocai",
                "yangrou_chongtang", "ruzhou_guokui", "luomo_juan_cai", "shizi_mo", "chansi_jidan",
                "hebi_hutu", "qihe_jiyu", "hongmen_yangrou", "huojia_heluotiao", "juanjian",
                "shaobing_jia_cai", "sima_shaohongji", "wuzhi_youcha", "naotang_lurou", "mengzhou_chaomian",
                "macun_shaohongji", "huaifu_zhimatang", "puyang_zhuangmo", "guo_liangpi",
                "pucheng_huaji_tang", "liubai_xiangchang", "shuangmiao_liangfen", "wangluo_zhuti",
                "xiangcheng_menmian", "shixiang_doufu", "xuchang_daguocai", "yuzhou_menzi",
                "beiwudu_hulatang", "gangzi_mo", "linying_youxuan", "luohe_shaguo_mian", "fancheng_niurou",
                "lingbao_yangrou_tang", "shanzhou_shizi_mo", "shanzhou_zaodan", "lingbao_roujiamo",
                "shuihua_tanggao", "xinye_banmian", "fangcheng_huimian", "dengzhou_wozi_mian",
                "nanyang_daguo_lurou", "zhengcai", "yongcheng_shuijianbao", "shuiji_mo",
                "ningling_shaozitang", "xiayi_shatang", "yucheng_lvrou", "gushi_ekuai", "menjuan_rou",
                "xinyang_ciba", "nanwan_yukuai", "reganmian", "xiaoyaozhen_hulatang", "dengcheng_zhuti",
                "huaiyang_huntun", "huaiyang_pucai", "gujia_mo", "shuan_niudu", "zhimaye_miantiao",
                "queshan_liangfen", "runan_doupifu", "jiaomo", "jidan_bufan", "wangwushan_tumo",
                "jiyuan_niurou_wan", "xiajie_shuijianbao", "jiefu_roujiamo", "pig_blood", "pig_intestine"
        };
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
        String[] ids = {
                "root", "friend", "anyang", "zhengzhou", "kaifeng", "luoyang", "pingdingshan", "hebi",
                "xinxiang", "jiaozuo", "puyang", "xuchang", "luohe", "sanmenxia", "nanyang", "shangqiu",
                "xinyang", "zhoukou", "zhumadian", "jiyuan", "allcities"
        };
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
}