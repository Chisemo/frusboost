/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ClientModInitializer
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 */
package frustumboost.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(value=EnvType.CLIENT)
public class FrustumBoostClient
implements ClientModInitializer {
    public void onInitializeClient() {
        System.out.println("[FrustumBoost] Permanent Max FPS Vector Engine Active!");
    }
}

