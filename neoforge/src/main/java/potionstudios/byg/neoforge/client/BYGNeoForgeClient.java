package potionstudios.byg.neoforge.client;

import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.fml.config.ModConfig;
import potionstudios.byg.client.BYGClient;

import java.io.File;
import java.nio.file.Path;
import java.util.function.BiPredicate;

public class BYGNeoForgeClient {
    private static final BiPredicate<Path, ModConfig> FILTER = (relativized, modConfig) -> {
        String regex = "[\\\\|/]";
        return modConfig.getFileName().replaceAll(regex, File.pathSeparator).equals(relativized.toString().replaceAll(regex, File.pathSeparator));
    };

    public static void client() {
        BYGClient.registerLayerDefinitions(ClientHooks::registerLayerDefinition);
    }
}
