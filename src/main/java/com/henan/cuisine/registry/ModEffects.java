package com.henan.cuisine.registry;

/**
 * 状态效果全部复用主模组 kaleidoscope_cookery 的实现：
 * - 温暖：kaleidoscope_cookery:warmth（靠近热源缓慢回血）
 * - 饱腹代偿：kaleidoscope_cookery:satiated_shield（饥饿值作为额外生命值）
 * - 生机：kaleidoscope_cookery:vitality（主模组定义的生机效果）
 * - 活力：kaleidoscope_cookery:vigor（奔跑不消耗饥饿值）
 * 本模组不再注册自定义效果，硬依赖主模组 1.7.0+（森罗厨房缺席时游戏会直接提示缺失依赖）。
 */
public final class ModEffects {
    public static final String WARMTH_ID = "kaleidoscope_cookery:warmth";
    public static final String SATIETY_ID = "kaleidoscope_cookery:satiated_shield";
    public static final String VITALITY_ID = "kaleidoscope_cookery:vitality";
    public static final String VIGOR_ID = "kaleidoscope_cookery:vigor";

    private ModEffects() {}
}
