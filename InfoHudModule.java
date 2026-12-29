package pl.faron.client.module.impl.hud;

import pl.faron.client.module.Category;
import pl.faron.client.module.Module;

public class InfoHudModule extends Module {
    public InfoHudModule() {
        super("InfoHUD", "FPS, ping oraz koordynaty XYZ", Category.HUD, true);
    }
}
