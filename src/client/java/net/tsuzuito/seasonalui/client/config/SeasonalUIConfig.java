package net.tsuzuito.seasonalui.client.config;

import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;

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

    @SerialEntry public int snowAmount = 30;

    static{
        HANDLER.load();
    }
}
