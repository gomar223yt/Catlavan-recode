package catlavan.util;

import java.util.Arrays;
import sg.Ьь;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.хЛ;

public class SplashHealthRegenPotionFactory {
   public static мЕ create() {
      мЕ var0 = new мЕ(оТ.SPLASH_POTION);
      хЛ var1 = new хЛ(кЕ.HEALTH_BOOST, 6000, 2, false, true);
      хЛ var2 = new хЛ(кЕ.REGENERATION, 6000, 2, false, true);
      Ьь.appendEffects(var0, Arrays.asList(var1, var2));
      return var0;
   }
}
