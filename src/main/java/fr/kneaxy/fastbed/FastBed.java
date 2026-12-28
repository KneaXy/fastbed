package fr.kneaxy.fastbed;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.server.management.PlayerInteractionManager;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.fml.ExtensionPoint;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.network.FMLNetworkConstants;
import org.apache.commons.lang3.tuple.Pair;

/**
 * When a player respawns, Minecraft first validates the bed, then creates the new player.
 * Creating the player always searches for a random spawn point, even when the bed is used right after (MC-263407).
 */
@Mod("kneaxyfastbed")
public final class FastBed {
    // The interaction manager is created for a single respawn, so it identifies the player being created.
    private static final Map<PlayerInteractionManager, Vector3d> VALIDATED =
        Collections.synchronizedMap(new WeakHashMap<>());

    public FastBed() {
        // Players and servers without this mod are accepted.
        ModLoadingContext.get().registerExtensionPoint(ExtensionPoint.DISPLAYTEST,
            () -> Pair.of(() -> FMLNetworkConstants.IGNORESERVERONLY, (version, server) -> true));
    }

    public static void remember(PlayerInteractionManager manager, Vector3d position) {
        VALIDATED.put(manager, position);
    }

    public static Vector3d take(PlayerInteractionManager manager) {
        return VALIDATED.remove(manager);
    }
}
