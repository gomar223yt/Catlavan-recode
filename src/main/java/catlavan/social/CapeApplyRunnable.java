package catlavan.social;

import catlavan.util.OptiFineCapesManager;
import sg.Иц;
import sg.Н3;
import sg.до;

public class CapeApplyRunnable implements Runnable {
   Иц skinHandler;
   до capeLocation;
   boolean hasElytra;

   @Override
   public void run() {
   }

   public CapeApplyRunnable(Иц var1, до var2) {
      this.skinHandler = var1;
      this.capeLocation = var2;
   }

   public Н3 parseElytraFlag(Н3 var1) {
      Н3 var2 = OptiFineCapesManager.scaleToPowerOfTwo(var1);
      this.hasElytra = OptiFineCapesManager.isWiderThanTaller(var1, var2);
      return var2;
   }

   public boolean isElytra() {
      return this.hasElytra;
   }

   public void apply() {
      if (this.skinHandler != null) {
         this.skinHandler.setLocationOfCape(this.capeLocation);
         this.skinHandler.setElytraOfCape(this.hasElytra);
      }

      this.clear();
   }

   public void clear() {
      this.skinHandler = null;
   }
}
