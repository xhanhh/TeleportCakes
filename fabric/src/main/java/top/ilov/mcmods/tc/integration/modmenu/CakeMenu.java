package top.ilov.mcmods.tc.integration.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import org.jspecify.annotations.NonNull;
import top.ilov.mcmods.tc.integration.clothconfig.ClothConfig;
import top.ilov.mcmods.tc.platform.Services;

public class CakeMenu implements ModMenuApi {

    @Override
    public @NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {

        if (Services.PLATFORM.isModLoaded("cloth-config2")) {
            return ClothConfig::genConfigScreen;
        } else {
            return _ -> null;
        }
    }

}
