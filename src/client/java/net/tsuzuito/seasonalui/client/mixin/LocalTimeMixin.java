package net.tsuzuito.seasonalui.client.mixin;

import java.util.Date;

import com.ibm.icu.text.DateFormat;
import com.ibm.icu.text.SimpleDateFormat;
import net.minecraft.client.renderer.item.properties.select.LocalTime;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LocalTime.class)
public abstract class LocalTimeMixin {

    @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lcom/ibm/icu/text/DateFormat;format(Ljava/util/Date;)Ljava/lang/String;"))
    private String seasonalui$forceChristmasDate(DateFormat instance, Date date){
        SeasonalUIConfig config = SeasonalUIConfig.getInstance();

        if(config.alwaysHolidays && instance instanceof SimpleDateFormat format && format.toPattern().equals("MM-dd")){
            return "12-24";
        }

        return instance.format(date);
    }
}