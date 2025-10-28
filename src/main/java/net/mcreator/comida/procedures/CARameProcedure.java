/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package net.mcreator.comida.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class CARameProcedure {
    public static void execute(Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 600, 10, false, false));
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 1, false, false));
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance(MobEffects.LUCK, 200, 1, false, false));
        }
    }
}

