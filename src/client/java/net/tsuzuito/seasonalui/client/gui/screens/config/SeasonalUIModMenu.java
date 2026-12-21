package net.tsuzuito.seasonalui.client.gui.screens.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;

public class SeasonalUIModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return SeasonalUIModMenu::buildMenu;
    }

    @Environment(EnvType.CLIENT)
    public static Screen buildMenu(Screen parent){
        return YetAnotherConfigLib.create(SeasonalUIConfig.HANDLER, SeasonalUIModMenu::menuBuilder).generateScreen(parent);
    }

    private static YetAnotherConfigLib.Builder menuBuilder(SeasonalUIConfig defaults, SeasonalUIConfig config, YetAnotherConfigLib.Builder builder){
        return builder
                .title(Component.literal("Seasonal UI Settings"))


                .category(ConfigCategory.createBuilder()
                        .name(Component.literal("General"))

                        .option(Option.<Integer>createBuilder()
                                .name(Component.literal("Snow Amount"))
                                .description(OptionDescription.of(Component.literal("Amount of snow particles")))
                                .binding(defaults.snowAmount, () -> config.snowAmount, val -> config.snowAmount = val)
                                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                                        .range(0, 100)
                                        .step(1))
                                .build())
                        .build());
    }
}
