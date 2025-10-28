/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.comida.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ComidaModSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)"comida");
    public static final RegistryObject<SoundEvent> HIMNO = REGISTRY.register("himno", () -> new SoundEvent(new ResourceLocation("comida", "himno")));
    public static final RegistryObject<SoundEvent> POLLO = REGISTRY.register("pollo", () -> new SoundEvent(new ResourceLocation("comida", "pollo")));
    public static final RegistryObject<SoundEvent> COLA = REGISTRY.register("cola", () -> new SoundEvent(new ResourceLocation("comida", "cola")));
}

