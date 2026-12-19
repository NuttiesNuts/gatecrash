package uk.sigma_co.neoforge.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class MaskItem extends Item implements ICurioItem {
    public MaskItem(Properties properties) {
        super(new Item.Properties());
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {

    }
}
