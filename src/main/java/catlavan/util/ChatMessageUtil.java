package catlavan.util;

import java.awt.Color;
import sg.аЖ;
import sg.г必;
import sg.ж诶;
import sg.щЖ;
import sg.衣8;
import sg.西ж;
import sg.诶У;

public class ChatMessageUtil implements McContextHolder {
   static 西ж minecraft;
   String clientName;
   float gradientStartHue;
   float gradientEndHue;
   static String CLIENT_PREFIX = "Catlavan Client";

   public static void sendGradientMessage(String var0) {
      if (minecraft.player != null) {
         minecraft.player
            .sendMessage(
               buildGradientText(
                     clientName, new Color(ColorUtil.getDefaultColor(gradientStartHue)).getRGB(), new Color(ColorUtil.getDefaultColor(gradientEndHue)).getRGB()
                  )
                  .append(new аЖ("" + ж诶.GRAY + ж诶.RESET + var0)),
               诶У.DUMMY_UUID
            );
      }
   }

   public static void sendPrefixedMessage(String var0) {
      if (minecraft.player != null) {
         minecraft.player.sendMessage(new аЖ(CLIENT_PREFIX).append(new аЖ("" + ж诶.GRAY + ж诶.RESET + var0)), 诶У.DUMMY_UUID);
      }
   }

   public static void sendRawComponent(щЖ var0) {
      if (minecraft.player != null) {
         minecraft.player.sendMessage(var0, 诶У.DUMMY_UUID);
      }
   }

   public static аЖ buildGradientText(String var0, int var1, int var2) {
      аЖ var3 = new аЖ("");

      for (int var4 = 0; var4 < var0.length(); var4++) {
         var3.append(
            new аЖ(String.valueOf(var0.charAt(var4)))
               .setStyle(衣8.EMPTY.setColor(new г必(ColorUtil.lerpColorsF(var1, var2, (float)var4 / (float)var0.length()))))
         );
      }

      return var3;
   }

   static {
      юхЭ = "\u0001 » \u0001\u0001";
      юхЩ = "\u0001 » \u0001\u0001";
   }
}
