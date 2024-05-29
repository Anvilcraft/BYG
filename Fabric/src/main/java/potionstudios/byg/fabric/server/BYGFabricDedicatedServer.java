package potionstudios.byg.fabric.server;

import net.fabricmc.api.DedicatedServerModInitializer;
import potionstudios.byg.fabric.BYGFabric;

public class BYGFabricDedicatedServer implements DedicatedServerModInitializer {
    @Override
    public void onInitializeServer() {
        BYGFabric.afterRegistriesFreeze();
    }
}