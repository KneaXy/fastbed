package fr.kneaxy.fastbed;

import net.minecraft.world.phys.Vec3;

/**
 * When a player respawns, Minecraft first decides where, then creates the new player.
 * Creating the player always searches for a random spawn point, which is not used (MC-263407).
 */
public final class FastBed {
    // Known only between the decision and the creation of the player, both on the server thread.
    private static final ThreadLocal<Vec3> DECIDED = new ThreadLocal<>();

    private FastBed() {}

    /** Null forgets the position: the game then searches as usual. */
    public static void remember(Vec3 position) {
        if (position == null) DECIDED.remove();
        else DECIDED.set(position);
    }

    public static Vec3 take() {
        Vec3 position = DECIDED.get();
        DECIDED.remove();
        return position;
    }
}
