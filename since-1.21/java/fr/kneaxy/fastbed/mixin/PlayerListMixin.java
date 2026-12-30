package fr.kneaxy.fastbed.mixin;

import fr.kneaxy.fastbed.FastBed;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.DimensionTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    /**
     * The game has just decided where the player will appear, with or without a bed.
     * If another mod changes this method too much, nothing is remembered and the game keeps its usual behaviour.
     */
    @ModifyVariable(method = "respawn", at = @At("STORE"))
    private DimensionTransition fastbed$remember(
            DimensionTransition decided, ServerPlayer old, boolean keepEverything, Entity.RemovalReason reason) {
        FastBed.remember(old.getUUID(), decided.pos());
        return decided;
    }

    /** Also at the start: another mod may have stopped the previous respawn halfway. */
    @Inject(method = "respawn", at = {@At("HEAD"), @At("RETURN")})
    private void fastbed$forget(ServerPlayer old, boolean keepEverything, Entity.RemovalReason reason,
            CallbackInfoReturnable<ServerPlayer> info) {
        FastBed.forget();
    }
}
