package catlavan.util;

import java.util.Arrays;
import sg.Ьь;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.хЛ;

public class BuffPotionFactory {
   public static мЕ createBuffPotion() {
      мЕ var0 = new мЕ(оТ.SPLASH_POTION);
      хЛ var1 = new хЛ(кЕ.INVISIBILITY, 6000, 0, false, true);
      хЛ var2 = new хЛ(кЕ.REGENERATION, 6000, 1, false, true);
      хЛ var3 = new хЛ(кЕ.HEALTH_BOOST, 6000, 1, false, true);
      хЛ var4 = new хЛ(кЕ.RESISTANCE, 6000, 0, false, true);
      Ьь.appendEffects(var0, Arrays.asList(var1, var2, var3, var4));
      return var0;
   }
}
