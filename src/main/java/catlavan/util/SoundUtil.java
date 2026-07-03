package catlavan.util;

import S5iauy.Xe8;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.UUID;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import sg.ЕУ;
import sg.Рж;
import sg.аЖ;
import sg.уН;
import sg.щЖ;
import sg.西ж;

public class SoundUtil implements McContextHolder {
   static float VOLUME_MAX = 100.0F;
   static 西ж mc;
   String pvpKeyword;
   static boolean pvpActive = false;
   UUID pvpScoreboardUuid;
   double minVolumeThreshold;
   static double logBase = 10.0;
   static double gainMultiplier = 20.0;

   public static boolean isOnServer(String var0) {
      return mc.getCurrentServerData() != null && mc.getCurrentServerData().serverIP != null && mc.getCurrentServerData().serverIP.contains(var0);
   }

   public static void onScoreboardUpdate(Рж var0) {
      if (var0.getOperation() == уН.ADD) {
         if (ЕУ.stripControlCodes(var0.getName().getString()).toLowerCase().contains(pvpKeyword)) {
            pvpActive = true;
            pvpScoreboardUuid = var0.getUniqueId();
         }
      } else if (var0.getOperation() == уН.REMOVE && var0.getUniqueId().equals(pvpScoreboardUuid)) {
         pvpActive = false;
      }
   }

   public static boolean isPvpActive() {
      return pvpActive;
   }

   public static void playSoundFile(String var0, float var1) {
      new Thread(() -> {
         Clip var2 = AudioSystem.getClip();
         InputStream var3 = SoundUtil.class.getResourceAsStream(Xe8.з2<"makeConcatWithConstants">(var0));
         BufferedInputStream var4 = new BufferedInputStream(var3);
         AudioInputStream var5 = AudioSystem.getAudioInputStream(var4);
         var2.open(var5);
         setClipVolume(var2, (double)(var1 / VOLUME_MAX));
         FloatControl var6 = (FloatControl)var2.getControl(Type.MASTER_GAIN);
         var2.start();
      }).start();
   }

   public static щЖ replaceTextComponent(щЖ var0, String var1, String var2) {
      if (var0 != null && var1 != null && var2 != null) {
         String var3 = var0.getString();
         String var4 = var3.replace(var1, var2);
         return new аЖ(var4);
      } else {
         return var0;
      }
   }

   public static void setClipVolume(Clip var0, double var1) {
      if (var1 < 0.0) {
         var1 = 0.0;
      }

      if (var1 > 1.0) {
         var1 = 1.0;
      }

      FloatControl var3 = (FloatControl)var0.getControl(Type.MASTER_GAIN);
      float var4 = (float)(Math.log(var1 == 0.0 ? minVolumeThreshold : var1) / Math.log(logBase) * gainMultiplier);
      var3.setValue(var4);
   }

   static {
      Ма = "/assets/minecraft/\u0001";
   }
}
