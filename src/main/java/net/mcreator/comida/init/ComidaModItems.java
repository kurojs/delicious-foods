/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.Item
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package net.mcreator.comida.init;

import net.mcreator.comida.item.AlgodondenubeItem;
import net.mcreator.comida.item.CalamarItem;
import net.mcreator.comida.item.CaramelosItem;
import net.mcreator.comida.item.ChamoyItem;
import net.mcreator.comida.item.CoinItem;
import net.mcreator.comida.item.ColaItem;
import net.mcreator.comida.item.ColaspeedItem;
import net.mcreator.comida.item.CuencodearrozItem;
import net.mcreator.comida.item.DangoItem;
import net.mcreator.comida.item.GalletaItem;
import net.mcreator.comida.item.GalletacreeperItem;
import net.mcreator.comida.item.GelatinadeslimeItem;
import net.mcreator.comida.item.HambaggaItem;
import net.mcreator.comida.item.HuevocontocinoItem;
import net.mcreator.comida.item.HuevosorprendenteItem;
import net.mcreator.comida.item.MuffindearandanoItem;
import net.mcreator.comida.item.MuslodepolloItem;
import net.mcreator.comida.item.NetherwingsItem;
import net.mcreator.comida.item.ObentoItem;
import net.mcreator.comida.item.OnigiriItem;
import net.mcreator.comida.item.PaletaItem;
import net.mcreator.comida.item.PizzaItem;
import net.mcreator.comida.item.PollinItem;
import net.mcreator.comida.item.RamenItem;
import net.mcreator.comida.item.SalsapreparadaItem;
import net.mcreator.comida.item.SushiItem;
import net.mcreator.comida.item.TacomejicanoItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ComidaModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)"comida");
    public static final RegistryObject<Item> HUEVOCONTOCINO = REGISTRY.register("huevocontocino", () -> new HuevocontocinoItem());
    public static final RegistryObject<Item> HAMBAGGA = REGISTRY.register("hambagga", () -> new HambaggaItem());
    public static final RegistryObject<Item> MUFFINDEARANDANO = REGISTRY.register("muffindearandano", () -> new MuffindearandanoItem());
    public static final RegistryObject<Item> ONIGIRI = REGISTRY.register("onigiri", () -> new OnigiriItem());
    public static final RegistryObject<Item> COLA = REGISTRY.register("cola", () -> new ColaItem());
    public static final RegistryObject<Item> ALGODONDENUBE = REGISTRY.register("algodondenube", () -> new AlgodondenubeItem());
    public static final RegistryObject<Item> GALLETACREEPER = REGISTRY.register("galletacreeper", () -> new GalletacreeperItem());
    public static final RegistryObject<Item> DANGO = REGISTRY.register("dango", () -> new DangoItem());
    public static final RegistryObject<Item> GELATINADESLIME = REGISTRY.register("gelatinadeslime", () -> new GelatinadeslimeItem());
    public static final RegistryObject<Item> PALETA = REGISTRY.register("paleta", () -> new PaletaItem());
    public static final RegistryObject<Item> HUEVOSORPRENDENTE = REGISTRY.register("huevosorprendente", () -> new HuevosorprendenteItem());
    public static final RegistryObject<Item> CARAMELOS = REGISTRY.register("caramelos", () -> new CaramelosItem());
    public static final RegistryObject<Item> CHAMOY = REGISTRY.register("chamoy", () -> new ChamoyItem());
    public static final RegistryObject<Item> MUSLODEPOLLO = REGISTRY.register("muslodepollo", () -> new MuslodepolloItem());
    public static final RegistryObject<Item> NETHERWINGS = REGISTRY.register("netherwings", () -> new NetherwingsItem());
    public static final RegistryObject<Item> GALLETA = REGISTRY.register("galleta", () -> new GalletaItem());
    public static final RegistryObject<Item> COLASPEED = REGISTRY.register("colaspeed", () -> new ColaspeedItem());
    public static final RegistryObject<Item> PIZZA = REGISTRY.register("pizza", () -> new PizzaItem());
    public static final RegistryObject<Item> POLLIN = REGISTRY.register("pollin", () -> new PollinItem());
    public static final RegistryObject<Item> SALSAPREPARADA = REGISTRY.register("salsapreparada", () -> new SalsapreparadaItem());
    public static final RegistryObject<Item> RAMEN = REGISTRY.register("ramen", () -> new RamenItem());
    public static final RegistryObject<Item> CUENCODEARROZ = REGISTRY.register("cuencodearroz", () -> new CuencodearrozItem());
    public static final RegistryObject<Item> SUSHI = REGISTRY.register("sushi", () -> new SushiItem());
    public static final RegistryObject<Item> CALAMAR = REGISTRY.register("calamar", () -> new CalamarItem());
    public static final RegistryObject<Item> OBENTO = REGISTRY.register("obento", () -> new ObentoItem());
    public static final RegistryObject<Item> COIN = REGISTRY.register("coin", () -> new CoinItem());
    public static final RegistryObject<Item> TACOMEJICANO = REGISTRY.register("tacomejicano", () -> new TacomejicanoItem());
}

