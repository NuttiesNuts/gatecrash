package uk.sigma_co.neoforge.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import uk.sigma_co.neoforge.entity.CloneEntity;
import uk.sigma_co.neoforge.entity.GatecrashEntities;

public class CloneItem extends Item {
    public CloneItem(Properties properties) {
        super(properties);
    }

    public static @NotNull Vec3 clipWithDistance(@NotNull Player player, @NotNull Level level, double clipDistance) {
        double vecX = Math.sin(-player.getYRot() * (Math.PI / 180.0) - Math.PI) * -Math.cos(-player.getXRot() * (Math.PI / 180.0));
        double vecY = Math.sin(-player.getXRot() * (Math.PI / 180.0));
        double vecZ = Math.cos(-player.getYRot() * (Math.PI / 180.0) - Math.PI) * -Math.cos(-player.getXRot() * (Math.PI / 180.0));
        return level.clip(new ClipContext(player.getEyePosition(), player.getEyePosition().add(vecX * clipDistance, vecY * clipDistance, vecZ * clipDistance), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player)).getLocation();
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemstack = player.getItemInHand(usedHand);
        var skibidi = clipWithDistance(player, level, player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE));

        CloneEntity cloneEntity = new CloneEntity(GatecrashEntities.CLONE.get(), level, skibidi.x(), skibidi.y(), skibidi.z(), player);
        level.addFreshEntity(cloneEntity);

        return InteractionResultHolder.success(itemstack);
    }
}
