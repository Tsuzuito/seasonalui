package net.tsuzuito.seasonalui.client.gui.screens.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import dev.isxander.yacl3.gui.controllers.cycling.EnumController;
import dev.isxander.yacl3.api.controller.CyclingListControllerBuilder;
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

                        .option(Option.<SeasonalUIConfig.Season>createBuilder()
                                .name(Component.literal("Override Season (doesn't work)"))
                                .description(OptionDescription.of(
                                        Component.literal("Manually select the season, ignoring the real-world season")))
                                .binding(defaults.overrideSeason, () -> config.overrideSeason, val -> config.overrideSeason = val)
                                .controller(opt -> CyclingListControllerBuilder.create(opt)
                                        .values(SeasonalUIConfig.Season.values())
                                        .formatValue(SeasonalUIConfig.Season::getDisplayName))
                                .build())

                        .option(Option.<Integer>createBuilder()
                                .name(Component.literal("Snow Amount"))
                                .description(OptionDescription.of(Component.literal("Amount of snow particles")))
                                .binding(defaults.snowAmount, () -> config.snowAmount, val -> config.snowAmount = val)
                                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                                        .range(0, 100)
                                        .step(1))
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.literal("Smooth Snow"))
                                .description(OptionDescription.of(Component.literal(" ")))
                                .binding(defaults.smoothSnowMovement, () -> config.smoothSnowMovement, val -> config.smoothSnowMovement = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.literal("Allow snow rotation"))
                                .description(OptionDescription.of(Component.literal(" ")))
                                .binding(defaults.rotateSnow, () -> config.rotateSnow, val -> config.rotateSnow = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.literal("Textured Buttons"))
                                .description(OptionDescription.of(Component.literal(" ")))
                                .binding(defaults.texturedButtons, () -> config.texturedButtons, val -> config.texturedButtons = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .group(OptionGroup.createBuilder().name(Component.literal("Extra"))
                        .option(Option.<Boolean>createBuilder().name(Component.literal("Uncapped Menu FPS"))
                                .description(OptionDescription.of(Component.literal("Allows the main menu to render at your configured FPS limit instead of being capped at 60 FPS")))
                                .binding(defaults.uncappedMenuFps, () -> config.uncappedMenuFps, val -> config.uncappedMenuFps = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())
                                .build())
                        .build());
    }
}
