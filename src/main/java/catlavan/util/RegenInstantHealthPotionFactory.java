package catlavan.util;

import java.util.Arrays;
import sg.Ьь;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.хЛ;

public class RegenInstantHealthPotionFactory {
   public static мЕ create() {
      мЕ var0 = new мЕ(оТ.POTION);
      хЛ var1 = new хЛ(кЕ.REGENERATION, 6000, 0, false, true);
      хЛ var2 = new хЛ(кЕ.INSTANT_HEALTH, 6000, 1, false, true);
      Ьь.appendEffects(var0, Arrays.asList(var1, var2));
      return var0;
   }
}
