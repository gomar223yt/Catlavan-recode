package catlavan.module.render;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.УХ;
import sg.ЮЦ;
import sg.жм;
import sg.цМ;
import sg.西ж;

public class AutoGammaModule extends Module implements McContextHolder {
   static 西ж mc;
   double savedGamma;
   static double BASE_GAMMA = 1.2;
   static double MAX_LIGHT_LEVEL = 15.0;
   static double GAMMA_EXPONENT = 2.0;
   static double GAMMA_SCALE = 10.8;
   static double GAMMA_MIN = 1.2;
   static double GAMMA_MAX = 12.0;
   static double LERP_FACTOR = 0.3;
   double savedGammaDefault;
   double gammaResetValue;
   static double GAMMA_UNSET = -1.0;

   @Override
   public void onEnable() {
      super.onEnable();
      if (mc.gameSettings != null) {
         this.savedGamma = mc.gameSettings.gamma;
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         цМ var2 = mc.player.getPosition();
         int var3 = Math.max(mc.world.getLightFor(ЮЦ.BLOCK, var2), mc.world.getLightFor(ЮЦ.SKY, var2));
         double var4 = BASE_GAMMA + Math.pow(1.0 - (double)var3 / MAX_LIGHT_LEVEL, GAMMA_EXPONENT) * GAMMA_SCALE;
         mc.gameSettings.gamma = mc.gameSettings.gamma + (УХ.clamp(var4, GAMMA_MIN, GAMMA_MAX) - mc.gameSettings.gamma) * LERP_FACTOR;
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (mc.gameSettings != null && this.savedGamma != savedGammaDefault) {
         mc.gameSettings.gamma = this.savedGamma;
         this.savedGamma = gammaResetValue;
      }
   }

   public AutoGammaModule() {
      this.savedGamma = GAMMA_UNSET;
   }
}
