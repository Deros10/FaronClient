package pl.faron.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.faron.client.module.ModuleManager;
import pl.faron.client.ui.ClickGuiScreen;

public class FaronClient implements ClientModInitializer {
    public static final String NAME = "FaronClient";
    public static final String VERSION = "1.0.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    private static FaronClient instance;
    private ModuleManager moduleManager;
    private KeyBinding clickGuiKey;
    private KeyBinding zoomKey;
    private KeyBinding freelookKey;

    private boolean freelookActive = false;
    private float freelookYaw;
    private float freelookPitch;

    @Override
    public void onInitializeClient() {
        instance = this;
        this.moduleManager = new ModuleManager();
        this.moduleManager.init();

        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.faronclient.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.faronclient"
        ));

        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.faronclient.zoom",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_C,
                "category.faronclient"
        ));

        freelookKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.faronclient.freelook",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_V,
                "category.faronclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
        LOGGER.info("{} {} zainicjalizowany!", NAME, VERSION);
    }

    private void onTick(MinecraftClient client) {
        if (client.player == null) return;

        while (clickGuiKey.wasPressed()) {
            client.setScreen(new ClickGuiScreen());
        }

        boolean wantFreelook = freelookKey.isPressed();
        if (wantFreelook && !freelookActive) {
            freelookActive = true;
            freelookYaw = client.player.getYaw();
            freelookPitch = client.player.getPitch();
        } else if (!wantFreelook && freelookActive) {
            freelookActive = false;
        }

        moduleManager.onTick(client);
    }

    public static FaronClient getInstance() { return instance; }
    public ModuleManager getModuleManager() { return moduleManager; }
    public boolean isZoomPressed() { return zoomKey != null && zoomKey.isPressed(); }
    public boolean isFreelookActive() { return freelookActive; }
    public float getFreelookYaw() { return freelookYaw; }
    public float getFreelookPitch() { return freelookPitch; }

    public void addFreelookDelta(double deltaYaw, double deltaPitch) {
        freelookYaw += (float) deltaYaw;
        freelookPitch = Math.max(-90.0f, Math.min(90.0f, freelookPitch + (float) deltaPitch));
    }
}
