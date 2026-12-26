package net.tsuzuito.seasonalui.client.config;

import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.tsuzuito.seasonalui.client.SeasonalUIClient;

public class SeasonalUIConfig {

    public static final ConfigClassHandler<SeasonalUIConfig> HANDLER = ConfigClassHandler.createBuilder(SeasonalUIConfig.class)
            .id(SeasonalUIClient.id("config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve("SeasonalUIConfig.json5"))
                    .setJson5(true)
                    .build())
            .build();

    public static SeasonalUIConfig getInstance(){
        return HANDLER.instance();
    }

    @SerialEntry public Season overrideSeason = Season.AUTO;
    @SerialEntry public boolean alwaysHolidays = false;

    @SerialEntry public int snowAmount = 40;

    @SerialEntry public boolean smoothSnowMovement = true;
    @SerialEntry public boolean rotateSnow = true;
    @SerialEntry public boolean buttonDecorations = false;

    //extra
    @SerialEntry public boolean uncappedMenuFps = false;

    public enum Season {
        AUTO("Auto"),
        SPRING("Spring"),
        SUMMER("Summer"),
        AUTUMN("Autumn"),
        WINTER("Winter");

        private final String displayName;

        Season(String displayName) {
            this.displayName = displayName;
        }

        public Component getDisplayName() {
            return Component.literal(displayName);
        }
    }

    static{
        HANDLER.load();
    }
}
