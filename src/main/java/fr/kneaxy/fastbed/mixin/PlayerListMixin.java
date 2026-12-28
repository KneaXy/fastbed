package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import java.util.Optional;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.server.management.PlayerInteractionManager;
import net.minecraft.server.management.PlayerList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value = PlayerList.class, remap = false)
public abstract class PlayerListMixin {
    /**
     * Just before the new player is created. "validated" is present only if the game will use that position.
     * If another mod changes this method too much, nothing is remembered and the game keeps its usual behaviour.
     */
    @Inject(
        method = "func_232644_a_",
        at = @At(value = "NEW", target = "net/minecraft/entity/player/ServerPlayerEntity"),
        locals = LocalCapture.CAPTURE_FAILSOFT,
        require = 0)
    private void fastbed$remember(ServerPlayerEntity old, boolean keepEverything,
            CallbackInfoReturnable<ServerPlayerEntity> info, BlockPos respawnPoint, float angle, boolean forced,
            ServerWorld respawnWorld, Optional<Vector3d> validated, ServerWorld destination,
            PlayerInteractionManager manager) {
        if (validated.isPresent() && respawnWorld == destination) FastBed.remember(manager, validated.get());
    }
}
