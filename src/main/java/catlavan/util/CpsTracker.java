package catlavan.util;

import catlavan.event.Event;
import catlavan.network.PacketEntry;
import sg.УХ;
import sg.нП;

public class CpsTracker implements McContextHolder {
   float currentCps;
   float targetCps;
   CpsTracker instance;
   float defaultCps;
   long lastNanoTime;
   float maxSpeed;
   float nanoScale;
   static double roundBase = 10.0;
   static double roundDivisor = 10.0;

   public static float getCurrentCps() {
      return currentCps;
   }

   public static float getTargetCps() {
      return targetCps;
   }

   public static void reset() {
      instance = new CpsTracker();
      targetCps = defaultCps;
      currentCps = 0.0F;
   }

   public void method5955(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.isReceive() && var2.getPacket() instanceof нП) {
            long var3 = System.nanoTime() - this.lastNanoTime;
            float var5 = maxSpeed;
            float var6 = var5 * (nanoScale / (float)var3);
            float var7 = УХ.clamp(var6, 0.0F, var5);
            targetCps = (float)this.roundToDecimalPlaces((double)var7, 2);
            currentCps = var7 - var5;
            this.lastNanoTime = System.nanoTime();
         }
      }
   }

   public double roundToDecimalPlaces(double var1, int var3) {
      return (double)Math.round(var1 * Math.pow(roundBase, (double)var3)) / Math.pow(roundDivisor, (double)var3);
   }
}
