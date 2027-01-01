package net.tsuzuito.seasonalui.client.mixin;

import java.time.Month;
import java.time.MonthDay;

import net.minecraft.util.SpecialDates;
import net.tsuzuito.seasonalui.client.config.SeasonalUIConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpecialDates.class)
public abstract class SpecialDatesMixin {

    private static boolean alwaysChristmas() {
        SeasonalUIConfig config = SeasonalUIConfig.getInstance();
        return config != null && config.alwaysHolidays;
    }

    @Inject(method = "dayNow", at = @At("HEAD"), cancellable = true)
    private static void seasonalui$forceChristmasDate(CallbackInfoReturnable<MonthDay> cir){
        if(alwaysChristmas()){
            cir.setReturnValue(MonthDay.of(Month.DECEMBER, 24));
        }
    }

    @Inject(method = "isExtendedChristmas", at = @At("HEAD"), cancellable = true)
    private static void seasonalui$forceChristmas(CallbackInfoReturnable<Boolean> cir){
        if (alwaysChristmas()) {
            cir.setReturnValue(true);
        }
    }
}