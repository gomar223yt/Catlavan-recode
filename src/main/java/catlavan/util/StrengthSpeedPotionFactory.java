package catlavan.util;

import java.util.Arrays;
import sg.Ьь;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.хЛ;

public class StrengthSpeedPotionFactory {
   public static мЕ create() {
      мЕ var0 = new мЕ(оТ.POTION);
      хЛ var1 = new хЛ(кЕ.STRENGTH, 6000, 2, false, true);
      хЛ var2 = new хЛ(кЕ.SPEED, 6000, 2, false, true);
      Ьь.appendEffects(var0, Arrays.asList(var1, var2));
      return var0;
   }
}
