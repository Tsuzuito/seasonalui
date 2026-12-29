package net.tsuzuito.seasonalui.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SeasonManager {

    public static void onPlayerJoin() {

//        Minecraft mc = Minecraft.getInstance();
//
//        if (mc.player == null) return;
//
//        LocalDateTime now = LocalDateTime.now();
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
//
//        String dateTime = now.format(formatter);
//
//        mc.gui.hud.getChat().addClientSystemMessage(Component.literal("Joined at " + dateTime));
//
//
//        if(now.getMonthValue() == 12 && now.getDayOfMonth() == 28){
//            mc.gui.hud.getChat().addClientSystemMessage(Component.literal("Special day! " + now.getDayOfMonth()));
//        }
    }
}