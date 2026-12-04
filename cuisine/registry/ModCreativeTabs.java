package com.henan.cuisine.registry;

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
            .displayItems((parameters, output) -> {
                // ---- 安阳 ----
                output.accept(ModItems.DAOKAO_CHAIJI.get());
                output.accept(ModItems.ANYANG_JIANXUE.get());
                output.accept(ModItems.BIANFENCAI.get());
                output.accept(ModItems.LAOMIAO_NIUROU.get());
                output.accept(ModItems.ANYANG_PIZHA.get());
                output.accept(ModItems.ANYANG_SANBUGAN.get());
                output.accept(ModItems.NEIHUANG_GUANCHANG.get());
                output.accept(ModItems.ANYANG_SANXUN.get());
                output.accept(ModItems.SHUIYE_SUSHAOBING.get());
                output.accept(ModItems.WUXIANG_DOUMO.get());
                // ---- 郑州 ----
                output.accept(ModItems.HUIMIAN.get());
                output.accept(ModItems.GEJI_MENBING.get());
                output.accept(ModItems.TONGZI_JI.get());
                output.accept(ModItems.YOUMOTOU.get());
                output.accept(ModItems.DENGFENG_JIAOGAI_SHAOBING.get());
                // ---- 开封 ----
                output.accept(ModItems.KAIFENG_SOUPDUMPLING.get());
                output.accept(ModItems.KAIFENG_YANGROU_KANGMO.get());
                output.accept(ModItems.KAIFENG_CHAO_LIANGFEN.get());
                output.accept(ModItems.KAIFENG_HUASHENG_GAO.get());
                output.accept(ModItems.KAIFENG_HUANGMEN_YU.get());
                // ---- 洛阳 ----
                output.accept(ModItems.LUOYANG_NIUROU_TANG.get());
                output.accept(ModItems.LUOYANG_JIANG_MIANTIAO.get());
                output.accept(ModItems.LUOYANG_XIAOJIE_GUOTIE.get());
                output.accept(ModItems.LUOYANG_TANGMIANJIAO.get());
                output.accept(ModItems.LUOYANG_GUOZI_YOUCHA.get());
                // ---- 平顶山 ----
                output.accept(ModItems.JIAXIAN_HELUO_MIAN.get());
                output.accept(ModItems.LANGUOCAI.get());
                output.accept(ModItems.YANGROU_CHONGTANG.get());
                output.accept(ModItems.RUZHOU_GUOKUI.get());
                output.accept(ModItems.LUOMO_JUAN_CAI.get());
                // ---- 鹤壁 ----
                output.accept(ModItems.SHIZI_MO.get());
                output.accept(ModItems.CHANSI_JIDAN.get());
                output.accept(ModItems.HEBI_HUTU.get());
                output.accept(ModItems.QIHE_JIYU.get());
                // ---- 新乡 ----
                output.accept(ModItems.HONGMEN_YANGROU.get());
                output.accept(ModItems.HUOJIA_HELUOTIAO.get());
                output.accept(ModItems.JUANJIAN.get());
                output.accept(ModItems.SHAOBING_JIA_CAI.get());
                output.accept(ModItems.SIMA_SHAOHONGJI.get());
                // ---- 焦作 ----
                output.accept(ModItems.WUZHI_YOUCHA.get());
                output.accept(ModItems.NAOTANG_LUROU.get());
                output.accept(ModItems.MENGZHOU_CHAOMIAN.get());
                output.accept(ModItems.MACUN_SHAOHONGJI.get());
                output.accept(ModItems.HUAIFU_ZHIMATANG.get());
                // ---- 濮阳 ----
                output.accept(ModItems.PUYANG_ZHUANGMO.get());
                output.accept(ModItems.GUO_LIANGPI.get());
                output.accept(ModItems.PUCHENG_HUAJI_TANG.get());
                output.accept(ModItems.LIUBAI_XIANGCHANG.get());
                output.accept(ModItems.SHUANGMIAO_LIANGFEN.get());
                // ---- 许昌 ----
                output.accept(ModItems.WANGLUO_ZHUTI.get());
                output.accept(ModItems.XIANGCHENG_MENMIAN.get());
                output.accept(ModItems.SHIXIANG_DOUFU.get());
                output.accept(ModItems.XUCHANG_DAGUOCAI.get());
                output.accept(ModItems.YUZHOU_MENZI.get());
                // ---- 漯河 ----
                output.accept(ModItems.BEIWUDU_HULATANG.get());
                output.accept(ModItems.GANGZI_MO.get());
                output.accept(ModItems.LINYING_YOUXUAN.get());
                output.accept(ModItems.LUOHE_SHAGUO_MIAN.get());
                output.accept(ModItems.FANCHENG_NIUROU.get());
                // ---- 三门峡 ----
                output.accept(ModItems.LINGBAO_YANGROU_TANG.get());
                output.accept(ModItems.SHANZHOU_SHIZI_MO.get());
                output.accept(ModItems.SHANZHOU_ZAODAN.get());
                output.accept(ModItems.LINGBAO_ROUJIAMO.get());
                output.accept(ModItems.SHUIHUA_TANGGAO.get());
                // ---- 南阳 ----
                output.accept(ModItems.XINYE_BANMIAN.get());
                output.accept(ModItems.FANGCHENG_HUIMIAN.get());
                output.accept(ModItems.DENGZHOU_WOZI_MIAN.get());
                output.accept(ModItems.NANYANG_DAGUO_LUROU.get());
                output.accept(ModItems.ZHENGCAI.get());
                // ---- 商丘 ----
                output.accept(ModItems.YONGCHENG_SHUIJIANBAO.get());
                output.accept(ModItems.SHUIJI_MO.get());
                output.accept(ModItems.NINGLING_SHAOZITANG.get());
                output.accept(ModItems.XIAYI_SHATANG.get());
                output.accept(ModItems.YUCHENG_LVROU.get());
                // ---- 信阳 ----
                output.accept(ModItems.GUSHI_EKUAI.get());
                output.accept(ModItems.MENJUAN_ROU.get());
                output.accept(ModItems.XINYANG_CIBA.get());
                output.accept(ModItems.NANWAN_YUKUAI.get());
                output.accept(ModItems.REGANMIAN.get());
                // ---- 周口 ----
                output.accept(ModItems.XIAOYAOZHEN_HULATANG.get());
                output.accept(ModItems.DENGCHENG_ZHUTI.get());
                output.accept(ModItems.HUAIYANG_HUNTUN.get());
                output.accept(ModItems.HUAIYANG_PUCAI.get());
                output.accept(ModItems.GUJIA_MO.get());
                // ---- 驻马店 ----
                output.accept(ModItems.SHUAN_NIUDU.get());
                output.accept(ModItems.ZHIMAYE_MIANTIAO.get());
                output.accept(ModItems.QUESHAN_LIANGFEN.get());
                output.accept(ModItems.RUNAN_DOUPIFU.get());
                output.accept(ModItems.JIAOMO.get());
                // ---- 济源 ----
                output.accept(ModItems.JIDAN_BUFAN.get());
                output.accept(ModItems.WANGWUSHAN_TUMO.get());
                output.accept(ModItems.JIYUAN_NIUROU_WAN.get());
                output.accept(ModItems.XIAJIE_SHUIJIANBAO.get());
                output.accept(ModItems.JIEFU_ROUJIAMO.get());
                // ---- 招牌 / 彩蛋 ----
                output.accept(ModItems.HULATANG.get());
                output.accept(ModItems.RETENAI.get());
                output.accept(ModItems.PIG_BLOOD.get());
                output.accept(ModItems.PIG_INTESTINE.get());
            })
            .build());

    private ModCreativeTabs() {}

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}