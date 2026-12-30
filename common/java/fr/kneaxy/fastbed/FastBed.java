package fr.kneaxy.fastbed;

import java.util.UUID;
import net.minecraft.world.phys.Vec3;

/**
 * When a player respawns, Minecraft first decides where, then creates the new player.
 * Creating the player always searches for a random spawn point, which is not used (MC-263407).
 */
public final class FastBed {
    /** The player is part of it, so nobody else can receive the position if another mod stops a respawn halfway. */
    private record Decision(UUID player, Vec3 position) {}

    // Known only between the decision and the creation of the player, both on the server thread.
    private static final ThreadLocal<Decision> DECIDED = new ThreadLocal<>();

    private FastBed() {}

    /** A null position means none: the game then searches as usual. */
    public static void remember(UUID player, Vec3 position) {
        if (position == null) forget();
        else DECIDED.set(new Decision(player, position));
    }

    public static void forget() {
        DECIDED.remove();
    }

    public static Vec3 take(UUID player) {
        Decision decided = DECIDED.get();
        if (decided == null || !decided.player().equals(player)) return null;
        forget();
        return decided.position();
    }
}
