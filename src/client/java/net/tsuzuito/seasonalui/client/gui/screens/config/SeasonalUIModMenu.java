package net.tsuzuito.seasonalui.client.gui.screens.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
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
                .title(Component.translatable("seasonalui.config.title"))


                .category(ConfigCategory.createBuilder()
                        .name(Component.literal("General"))

                        .option(Option.<SeasonalUIConfig.Season>createBuilder()
                                .name(Component.translatable("seasonalui.config.override_season"))
                                .description(OptionDescription.of(
                                        Component.translatable("seasonalui.config.override_season.description")))
                                .binding(defaults.overrideSeason, () -> config.overrideSeason, val -> config.overrideSeason = val)
                                .controller(opt -> CyclingListControllerBuilder.create(opt)
                                        .values(SeasonalUIConfig.Season.values())
                                        .formatValue(SeasonalUIConfig.Season::getDisplayName))
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.translatable("seasonalui.config.always_holidays"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.always_holidays.description")))
                                .binding(defaults.alwaysHolidays, () -> config.alwaysHolidays, val -> config.alwaysHolidays = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .option(Option.<Integer>createBuilder()
                                .name(Component.translatable("seasonalui.config.snow_amount"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.snow_amount.description")))
                                .binding(defaults.snowAmount, () -> config.snowAmount, val -> config.snowAmount = val)
                                .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                                        .range(0, 100)
                                        .step(1))
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.translatable("seasonalui.config.smooth_snow"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.smooth_snow.description")))
                                .binding(defaults.smoothSnowMovement, () -> config.smoothSnowMovement, val -> config.smoothSnowMovement = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.translatable("seasonalui.config.rotate_snow"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.rotate_snow.description")))
                                .binding(defaults.rotateSnow, () -> config.rotateSnow, val -> config.rotateSnow = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .option(Option.<Boolean>createBuilder().name(Component.translatable("seasonalui.config.button_decorations"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.button_decorations.description")))
                                .binding(defaults.buttonDecorations, () -> config.buttonDecorations, val -> config.buttonDecorations = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())

                        .group(OptionGroup.createBuilder().name(Component.translatable("seasonalui.config.category.extra"))
                        .option(Option.<Boolean>createBuilder().name(Component.translatable("seasonalui.config.uncapped_menu_fps"))
                                .description(OptionDescription.of(Component.translatable("seasonalui.config.uncapped_menu_fps.description")))
                                .binding(defaults.uncappedMenuFps, () -> config.uncappedMenuFps, val -> config.uncappedMenuFps = val)
                                .controller(TickBoxControllerBuilder::create)
                                .build())
                                .build())
                        .build());
    }
}
