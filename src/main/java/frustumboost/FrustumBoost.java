/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ModInitializer
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package frustumboost;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FrustumBoost
implements ModInitializer {
    public static final String MOD_ID = "frustum_boost";
    public static final Logger LOGGER = LoggerFactory.getLogger((String)"frustum_boost");

    public void onInitialize() {
        LOGGER.info("FrustumBoost Core Init Complete!");
    }
}

