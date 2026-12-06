//? fabric {
package io.github.dewsmith0.e4fig.loaders;

import io.github.dewsmith0.e4fig.E4FigClient;
import net.fabricmc.api.ClientModInitializer;

public class FabricEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        E4FigClient.initialize();
    }
}
//?}