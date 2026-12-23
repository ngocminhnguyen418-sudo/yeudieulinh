package com.omniopt.opt;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

import java.util.WeakHashMap;

public final class CullingEngine {
    private static final WeakHashMap<Entity, Long> LAST_CHECK = new WeakHashMap<>();
    private static final WeakHashMap<Entity, Boolean> LAST_VISIBLE = new WeakHashMap<>();
    private static int particlesThisFrame = 0;

    private CullingEngine() {}

    public static void beginFrame() {
        particlesThisFrame = 0;
    }

    public static boolean allowParticle(int budget) {
        if (particlesThisFrame >= budget) {
            return false;
        }
        particlesThisFrame++;
        return true;
    }

    public static boolean isEntityOccluded(Entity entity) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null || mc.getRenderViewEntity() == null) {
            return false;
        }
        if (entity instanceof EntityPlayer && entity == mc.thePlayer) {
            return false;
        }

        long now = mc.theWorld.getTotalWorldTime();
        Long prev = LAST_CHECK.get(entity);
        if (prev != null && now - prev < 2L) {
            Boolean cached = LAST_VISIBLE.get(entity);
            return cached != null && !cached;
        }

        World world = mc.theWorld;
        BlockPos eyePos = new BlockPos(entity.posX, entity.posY + entity.getEyeHeight() * 0.5, entity.posZ);
        int solidSides = 0;
        for (EnumFacing facing : EnumFacing.VALUES) {
            if (world.getBlockState(eyePos.offset(facing)).getBlock().isOpaqueCube()) {
                solidSides++;
            }
        }

        boolean visible = solidSides < 6;
        LAST_CHECK.put(entity, now);
        LAST_VISIBLE.put(entity, visible);
        return !visible;
    }
}