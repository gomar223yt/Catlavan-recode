package catlavan.util;

import java.util.Arrays;
import sg.Ьь;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.хЛ;

public class DebuffPotionFactory {
   public static мЕ createDebuffPotion() {
      мЕ var0 = new мЕ(оТ.SPLASH_POTION);
      хЛ var1 = new хЛ(кЕ.POISON, 6000, 1, false, true);
      хЛ var2 = new хЛ(кЕ.SLOWNESS, 6000, 3, false, true);
      хЛ var3 = new хЛ(кЕ.WEAKNESS, 6000, 2, false, true);
      хЛ var4 = new хЛ(кЕ.WITHER, 6000, 4, false, true);
      Ьь.appendEffects(var0, Arrays.asList(var1, var2, var3, var4));
      return var0;
   }
}
