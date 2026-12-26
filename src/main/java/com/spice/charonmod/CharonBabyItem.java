package com.spice.charonmod;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class CharonBabyItem extends Item {
    public CharonBabyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
            return InteractionResult.FAIL;
        }

        player.startUsingItem(hand);

        if (!level.isClientSide()) {
            level.playSound(
                null,
                player.getX(), player.getY(), player.getZ(),
                ModSounds.VAPE_PUFF,
                SoundSource.PLAYERS,
                0.8f,
                0.95f + level.getRandom().nextFloat() * 0.1f
            );
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 40;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.TOOT_HORN;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        int ticksUsed = this.getUseDuration(stack, entity) - timeLeft;
        if (ticksUsed < 5) return false;

        releaseVapor(level, entity, ticksUsed);
        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            EquipmentSlot slot = entity.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
            stack.hurtAndBreak(1, player, slot);
        }
        return true;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        releaseVapor(level, entity, 40);
        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            EquipmentSlot slot = entity.getUsedItemHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
            stack.hurtAndBreak(1, player, slot);
        }
        return stack;
    }

    private void releaseVapor(Level level, LivingEntity entity, int power) {
        if (level instanceof ServerLevel serverLevel) {
            Vec3 look = entity.getLookAngle();
            Vec3 mouthPos = entity.getEyePosition().add(look.scale(0.4)).add(0, -0.15, 0);

            int smokeCount = Math.min(70, 20 + power * 2);

            for (int i = 0; i < smokeCount; i++) {
                double spread = 0.08 + (power / 100.0);
                double vx = look.x * (0.15 + level.getRandom().nextDouble() * 0.25) + (level.getRandom().nextDouble() - 0.5) * spread;
                double vy = look.y * (0.15 + level.getRandom().nextDouble() * 0.2) + (level.getRandom().nextDouble() - 0.5) * spread + 0.02;
                double vz = look.z * (0.15 + level.getRandom().nextDouble() * 0.25) + (level.getRandom().nextDouble() - 0.5) * spread;

                if (i % 2 == 0) {
                    serverLevel.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        mouthPos.x, mouthPos.y, mouthPos.z, 0, vx, vy, vz, 0.05);
                } else {
                    serverLevel.sendParticles(ParticleTypes.CLOUD,
                        mouthPos.x, mouthPos.y, mouthPos.z, 0, vx, vy, vz, 0.03);
                }
            }
        }
    }
}

