package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import java.util.Optional;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    /**
     * The bed, anchor or forced point that the game has just checked. It is empty if there is none.
     * If another mod changes this method too much, nothing is remembered and the game keeps its usual behaviour.
     */
    @ModifyVariable(method = "respawn", at = @At("STORE"))
    private Optional<Vec3> fastbed$remember(Optional<Vec3> validated, ServerPlayer old, boolean keepEverything) {
        FastBed.remember(old.getUUID(), validated.orElse(null));
        return validated;
    }

    @Inject(method = "respawn", at = @At("RETURN"))
    private void fastbed$forget(ServerPlayer old, boolean keepEverything, CallbackInfoReturnable<ServerPlayer> info) {
        FastBed.forget();
    }
}
