/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.food.FoodProperties$Builder
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.Rarity
 */
package net.mcreator.comida.item;

import net.mcreator.comida.init.ComidaModTabs;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class SalsapreparadaItem
extends Item {
    public SalsapreparadaItem() {
        super(new Item.Properties().tab(ComidaModTabs.FAST_FOOD).stacksTo(64).rarity(Rarity.EPIC).food(new FoodProperties.Builder().nutrition(6).saturationMod(1.0f).build()));
    }
}

