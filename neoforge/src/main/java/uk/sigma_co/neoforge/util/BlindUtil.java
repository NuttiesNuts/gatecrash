package uk.sigma_co.neoforge.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import uk.sigma_co.neoforge.entity.BlindsideProjectileEntity;
import uk.sigma_co.neoforge.entity.CloneEntity;
import uk.sigma_co.neoforge.networking.BlindData;

public class BlindUtil {

    public static void blindAll(Entity blindSource, Level level, float time){
        if (level.hasNearbyAlivePlayer(blindSource.getX(), blindSource.getY(), blindSource.getZ(), 50)){
            var players = level.getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(blindSource.getX()-25, blindSource.getY()-25, blindSource.getZ()-25, blindSource.getX()+25, blindSource.getY()+25, blindSource.getZ()+25));
            players.forEach(player -> {
                var lookVector = player.getLookAngle();
                var blindOriginVector = new Vec3(blindSource.getX(), blindSource.getEyeY(), blindSource.getZ());
                var playerLookPosition = player.getEyePosition();
                var vector = blindOriginVector.subtract(playerLookPosition).normalize();

                var dot = vector.dot(lookVector.normalize());

                var clipContext = new ClipBlockStateContext(playerLookPosition, blindOriginVector, BlockBehaviour.BlockStateBase::isSolid);

                if (level.isBlockInLine(clipContext).getType() == HitResult.Type.MISS){
                    if (dot > 0 && player instanceof ServerPlayer serverPlayer) {
                        // Send Blind payload to every mf looking
                        PacketDistributor.sendToPlayer(serverPlayer, new BlindData(time));
                    }
                }
            });
        }
    }

    public static void blindEnemy(Entity blindSource, Level level, float time){
        if (level.hasNearbyAlivePlayer(blindSource.getX(), blindSource.getY(), blindSource.getZ(), 50)){
            var players = level.getNearbyPlayers(TargetingConditions.forNonCombat(), null, new AABB(blindSource.getX()-25, blindSource.getY()-25, blindSource.getZ()-25, blindSource.getX()+25, blindSource.getY()+25, blindSource.getZ()+25));

            if (blindSource instanceof BlindsideProjectileEntity) { // remove owner from the blind list
                var owner = ((BlindsideProjectileEntity) blindSource).getOwner();
                if (owner instanceof Player player) {
                    players.remove(player);
                }
            }

            if (blindSource instanceof CloneEntity) { // remove owner from the blind list
                var owner = ((CloneEntity) blindSource).getOwner();
                if (owner instanceof Player player) {
                    players.remove(player);
                }
            }

            players.forEach(player -> {
                var lookVector = player.getLookAngle();
                var blindOriginVector = new Vec3(blindSource.getX(), blindSource.getY(), blindSource.getZ());
                var playerLookPosition = player.getEyePosition();
                var vector = blindOriginVector.subtract(playerLookPosition).normalize();

                var dot = vector.dot(lookVector.normalize());

                var clipContext = new ClipBlockStateContext(playerLookPosition, blindOriginVector, BlockBehaviour.BlockStateBase::isSolid);

                if (level.isBlockInLine(clipContext).getType() == HitResult.Type.MISS){
                    if (dot > 0 && player instanceof ServerPlayer serverPlayer) {
                        // Send Blind payload to every mf looking excluding you
                        PacketDistributor.sendToPlayer(serverPlayer, new BlindData(time));
                    }
                }
            });
        }
    }
}
