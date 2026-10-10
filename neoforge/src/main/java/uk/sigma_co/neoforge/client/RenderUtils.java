package uk.sigma_co.neoforge.client;

import com.mojang.blaze3d.vertex.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import team.lodestar.lodestone.helpers.*;
import team.lodestar.lodestone.modules.core.easing.Easing;
import team.lodestar.lodestone.systems.rendering.*;
import team.lodestar.lodestone.systems.rendering.builder.WorldVFXBuilder;
import team.lodestar.lodestone.systems.rendering.trail.*;

import java.awt.*;
import java.util.function.*;

/**
 * <p> Source - <a href="https://github.com/SammySemicolon/Malum-Mod/blob/1.21.1/src/main/java/com/sammy/malum/client/RenderUtils.java">Github</a>
 * <p> Made by SammySemicolon
 * <p> Retrieved 2026-09-12, License - LGPL-3.0-or-later
 * */
public class RenderUtils {

    public static void renderEntityTrail(PoseStack poseStack, WorldVFXBuilder builder, TrailPointBuilder trailPointBuilder, Entity entity, Function<Float, Color> primaryColor, Function<Float, Color> secondaryColor, float scaleScalar, float alphaScalar, float partialTicks) {
        poseStack.pushPose();
        float trailOffsetX = (float) Mth.lerp(partialTicks, entity.xOld, entity.getX());
        float trailOffsetY = (float) Mth.lerp(partialTicks, entity.yOld, entity.getY());
        float trailOffsetZ = (float) Mth.lerp(partialTicks, entity.zOld, entity.getZ());
        poseStack.translate(-trailOffsetX, -trailOffsetY, -trailOffsetZ);
        float size = 0.25f * scaleScalar;
        float alpha = 1f * alphaScalar;
        builder.setAlpha(alpha)
                .renderTrail(trailPointBuilder, f -> size, f -> builder.setAlpha(alpha * f).setColor(ColorHelper.colorLerp(Easing.SINE_IN, f * 2f, secondaryColor.apply(f), primaryColor.apply(f))));
        poseStack.translate(trailOffsetX, trailOffsetY, trailOffsetZ);
        poseStack.popPose();
    }
}
