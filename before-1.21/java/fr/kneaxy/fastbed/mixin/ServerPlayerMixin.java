package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    /** The random spawn search, called when a player is created. */
    @Inject(method = "fudgeSpawnLocation", at = @At("HEAD"), cancellable = true)
    private void fastbed$useDecidedPosition(ServerLevel level, CallbackInfo info) {
        Vec3 position = FastBed.take(((ServerPlayer) (Object) this).getUUID());
        if (position == null) return;
        // The game sets the final position and angle itself, right after the player is created.
        // This moveTo does not need the network connection, which does not exist yet.
        ((ServerPlayer) (Object) this).moveTo(position.x, position.y, position.z, 0F, 0F);
        info.cancel();
    }
}
