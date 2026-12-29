package pl.faron.client.mixin;

import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import pl.faron.client.FaronClient;
import pl.faron.client.module.impl.render.FullbrightModule;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @ModifyVariable(method = "update", at = @At("STORE"), ordinal = 2)
    private float faron$fullbright(float value) {
        var client = FaronClient.getInstance();
        if (client == null || client.getModuleManager() == null) return value;
        FullbrightModule fb = client.getModuleManager().get(FullbrightModule.class);
        return (fb != null && fb.isEnabled()) ? 15.0f : value;
    }
}
