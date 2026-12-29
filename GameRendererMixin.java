package pl.faron.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.faron.client.FaronClient;
import pl.faron.client.module.impl.render.ZoomModule;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void faron$zoomFov(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        var client = FaronClient.getInstance();
        if (client == null || client.getModuleManager() == null) return;
        ZoomModule zoom = client.getModuleManager().get(ZoomModule.class);
        if (zoom != null && zoom.isEnabled() && client.isZoomPressed()) {
            cir.setReturnValue(cir.getReturnValueF() * 0.3f);
        }
    }
}
