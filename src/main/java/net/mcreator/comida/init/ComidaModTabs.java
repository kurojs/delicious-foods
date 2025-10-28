package net.mcreator.comida.init;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ComidaModTabs {
    
    // Tab de Comida Japonesa
    public static final CreativeModeTab JAPANESE_FOOD = new CreativeModeTab("comida_japanese") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ComidaModItems.SUSHI.get());
        }
    };

    // Tab de Comida Rápida
    public static final CreativeModeTab FAST_FOOD = new CreativeModeTab("comida_fast_food") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ComidaModItems.PIZZA.get());
        }
    };

    // Tab de Dulces y Postres
    public static final CreativeModeTab SWEETS = new CreativeModeTab("comida_sweets") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ComidaModItems.PALETA.get());
        }
    };

    // Tab de Bebidas
    public static final CreativeModeTab DRINKS = new CreativeModeTab("comida_drinks") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ComidaModItems.COLA.get());
        }
    };

    // Tab de Otros
    public static final CreativeModeTab MISC = new CreativeModeTab("comida_misc") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ComidaModItems.COIN.get());
        }
    };
}
