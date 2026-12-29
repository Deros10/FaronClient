package pl.faron.client.module.impl.render;

import pl.faron.client.module.Category;
import pl.faron.client.module.Module;

public class ZoomModule extends Module {
    public ZoomModule() {
        super("Zoom", "Przybliżenie kamery pod klawiszem C", Category.RENDER, true);
    }
}
