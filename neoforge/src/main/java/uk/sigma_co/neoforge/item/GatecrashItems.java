package uk.sigma_co.neoforge.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import uk.sigma_co.Gatecrash;

public class GatecrashItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Gatecrash.MOD_ID);

    public static final DeferredItem<Item> BLINDSIDE = ITEMS.register("blindside",
            () -> new BlindsideItem(new Item.Properties().stacksTo(16)));

    public static final DeferredItem<Item> MASK = ITEMS.register("mask",
            () -> new MaskItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> CLONE = ITEMS.register("clone",
            () -> new CloneItem(new Item.Properties().stacksTo(8)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
