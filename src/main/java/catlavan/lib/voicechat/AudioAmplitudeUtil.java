package catlavan.lib.voicechat;

import de.maxhenkel.voicechat.voice.common.Packet;
import sg.УХ;
import sg.Х8;
import sg.кН;

public class AudioAmplitudeUtil implements Packet {
   public static double getAmplitude(Х8 var0) {
      int var1 = getBlockRefCount(var0);
      return amplitudeFromRefCount(var1);
   }

   public static double amplitudeFromRefCount(int var0) {
      double var1 = (double)var0 / 4096.0;
      var1 *= 0.995;
      double var3 = var1 * 2.0 - 1.0;
      var3 = УХ.clamp(var3, -1.0, 1.0);
      return (double)УХ.sqrt(1.0 - var3 * var3);
   }

   public static int getBlockRefCount(Х8 var0) {
      кН[] var1 = var0.getChunk().getSections();
      if (var1 == null) {
         return 0;
      } else {
         int var2 = var0.getPosition().getY() >> 4;
         кН var3 = var1[var2];
         return var3 == null ? 0 : var3.getBlockRefCount();
      }
   }
}
