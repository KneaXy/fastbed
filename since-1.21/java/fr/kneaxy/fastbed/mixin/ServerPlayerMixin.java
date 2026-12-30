package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    /** The random spawn search, called when a player is created. */
    @Inject(method = "adjustSpawnLocation", at = @At("HEAD"), cancellable = true)
    private void fastbed$useDecidedPosition(ServerLevel level, BlockPos start, CallbackInfoReturnable<BlockPos> info) {
        Vec3 position = FastBed.take(((ServerPlayer) (Object) this).getUUID());
        // The game sets the final position and angle itself, right after the player is created.
        if (position != null) info.setReturnValue(BlockPos.containing(position));
    }
}
