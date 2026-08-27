package net.mystic;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import java.util.Random;

public class MagicStaffItem extends Item {
    private final Random random = new Random();

    public MagicStaffItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        Level level = attacker.level();

        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            int roll = random.nextInt(5); // Выбираем случайное число от 0 до 4

            switch (roll) {
                case 0 -> { // 1. Замедление (Шок)
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 2));
                    serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, target.getX(), target.getY() + 1, target.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
                }
                case 1 -> { // 2. Левитация (Взлет в воздух)
                    target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 40, 0));
                    serverLevel.sendParticles(ParticleTypes.CLOUD, target.getX(), target.getY() + 1, target.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
                }
                case 2 -> { // 3. Иссушение (Тьма)
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 100, 1));
                    serverLevel.sendParticles(ParticleTypes.SMOKE, target.getX(), target.getY() + 1, target.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
                }
                case 3 -> { // 4. Магический яд + Слабость
                    target.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 0));
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 120, 0));
                    serverLevel.sendParticles(ParticleTypes.WITCH, target.getX(), target.getY() + 1, target.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
                }
                case 4 -> { // 5. Огонь душ (Поджог + Свечение моба)
                    target.setSecondsOnFire(5);
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
                    serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, target.getX(), target.getY() + 1, target.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
                }
            }
            // Магический звон кристалла аметиста при каждом ударе
            level.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}