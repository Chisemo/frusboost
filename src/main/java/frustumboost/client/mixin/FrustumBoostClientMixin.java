/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  net.minecraft.class_761
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package frustumboost.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(value=EnvType.CLIENT)
@Mixin(value={class_761.class})
public abstract class FrustumBoostClientMixin {
    @Shadow
    private class_638 field_4085;

    @Inject(method={"method_3295(IIIZ)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onSetSectionDirty(int x, int y, int z, boolean important, CallbackInfo ci) {
        class_310 minecraft = class_310.method_1551();
        class_746 localPlayer = minecraft.field_1724;
        if (localPlayer != null && this.field_4085 != null) {
            long gameTime;
            double distanceSq = localPlayer.method_5649((double)(x << 4), (double)(y << 4), (double)(z << 4));
            if (!important && distanceSq > 4096.0 && (gameTime = this.field_4085.method_75260()) % 4L != 0L) {
                ci.cancel();
            }
        }
    }

    @Inject(method={"setupRender"}, at={@At(value="HEAD")})
    private void onSetupRenderHead(CallbackInfo ci) {
        class_310 minecraft = class_310.method_1551();
        if (minecraft.field_1724 != null) {
            System.setProperty("sun.java2d.opengl", "true");
        }
    }
}

