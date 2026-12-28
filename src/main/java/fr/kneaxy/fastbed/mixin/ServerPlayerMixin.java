package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ServerPlayerEntity.class, remap = false)
public abstract class ServerPlayerMixin {
    /** The random spawn search, called when a player is created. */
    @Inject(method = "func_205734_a", at = @At("HEAD"), cancellable = true)
    private void fastbed$useValidatedPosition(ServerWorld world, CallbackInfo info) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
        Vector3d position = FastBed.take(player.field_71134_c);
        if (position == null) return;
        // The game sets the final position and angle itself, right after the player is created.
        player.func_70012_b(position.field_72450_a, position.field_72448_b, position.field_72449_c, 0F, 0F);
        info.cancel();
    }
}
