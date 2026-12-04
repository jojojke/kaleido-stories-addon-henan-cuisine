package com.henan.cuisine.item;

import java.util.List;

import javax.annotation.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * 河南美食的统一食物类：鼠标悬停时给出「菜品说明 + 营养 + 食用后效果」三段信息。
 *
 * <p>说明文案走 lang 键 {@code tooltip.henan_cuisine.<id>.desc}；
 * 效果列表不写死在 Java 里，而是直接读 {@link ItemStack#getFoodProperties} 的
 * {@link FoodProperties#getEffects()}——改配方数值、加减效果时 tooltip 自动跟着变，
 * 不会出现「注释写了温暖、实际没效果」这种对不上的情况。
 *
 * <p>每种效果的释义走 {@code tooltip.henan_cuisine.effect.<效果注册名>}，
 * 时长由效果实例自身的 duration 换算，主模组 8 分钟效果与原版短效果共用同一套渲染。
 */
public class HenanFoodItem extends Item {
    /** 本物品的注册名（不含命名空间），用来拼 tooltip 的 lang 键。 */
    private final String itemId;

    public HenanFoodItem(Item.Properties properties, String itemId) {
        super(properties);
        this.itemId = itemId;
    }

    /** 供测试与数据生成校验：这个物品的 tooltip lang 前缀（不含命名空间）。 */
    public String getTooltipId() {
        return this.itemId;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        // ---- 菜品说明：深灰斜体，和森罗厨房自己的 tooltip 视觉一致
        tooltip.add(Component.translatable("tooltip.henan_cuisine." + itemId + ".desc")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));

        FoodProperties food = stack.getFoodProperties(null);
        if (food == null) {
            return;
        }

        // ---- 营养 / 饱和度：食物最基础的「吃下去会怎样」
        tooltip.add(CommonComponents.EMPTY);
        tooltip.add(Component.translatable("tooltip.henan_cuisine.nutrition",
                        food.getNutrition(), String.format("%.1f", food.getSaturationModifier()))
                .withStyle(ChatFormatting.GRAY));

        // ---- 效果列表：直接来源于这个物品真实的 FoodProperties
        if (food.getEffects().isEmpty()) {
            return;
        }
        tooltip.add(Component.translatable("tooltip.henan_cuisine.effects.header")
                .withStyle(ChatFormatting.GOLD));
        for (var pair : food.getEffects()) {
            MobEffectInstance instance = pair.getFirst();
            if (instance == null) {
                continue;
            }
            ResourceLocation key = ForgeRegistries.MOB_EFFECTS.getKey(instance.getEffect());
            String path = key == null ? "unknown" : key.getPath();
            Component effectName = Component.translatable(instance.getEffect().getDescriptionId());

            // 主效果行：· 温暖，8 分钟 / · 迅捷 II，20 秒
            Component line;
            if (instance.getAmplifier() > 0) {
                line = Component.translatable("tooltip.henan_cuisine.effect.line_leveled",
                        effectName,
                        Component.translatable("tooltip.henan_cuisine.level."
                                + Math.min(instance.getAmplifier() + 1, 5)),
                        duration(instance.getDuration()));
            } else {
                line = Component.translatable("tooltip.henan_cuisine.effect.line",
                        effectName, duration(instance.getDuration()));
            }
            tooltip.add(line.copy().withStyle(ChatFormatting.BLUE));

            // 释义行：缩进一格，说明这个效果到底干什么
            // 用 translatableWithFallback：将来主模组加了新效果、我们还没写释义时，
            // 至少回落到效果自己的名字，而不是把原始 lang 键直接甩到玩家脸上
            tooltip.add(Component.literal("  ")
                    .append(Component.translatableWithFallback(
                            "tooltip.henan_cuisine.effect." + path, effectName.getString()))
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    /** 把 tick 数说成人话：整分钟就说分钟，否则说秒。 */
    private static Component duration(int ticks) {
        int seconds = Math.max(1, ticks / 20);
        if (seconds % 60 == 0) {
            return Component.translatable("tooltip.henan_cuisine.duration.minutes", seconds / 60);
        }
        return Component.translatable("tooltip.henan_cuisine.duration.seconds", seconds);
    }
}
