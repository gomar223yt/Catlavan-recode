package catlavan.util;

import sg.Ак;
import sg.Жl;
import sg.ИЧ;
import sg.Пъ;
import sg.Цф;
import sg.мЕ;
import sg.оТ;

public class DiamondLeggingsPreset implements Жl, ИЧ, Цф, Ак {
   public static мЕ createDiamondLeggings() {
      мЕ var0 = new мЕ(оТ.DIAMOND_LEGGINGS);
      var0.addEnchantment(Пъ.PROTECTION, 5);
      var0.addEnchantment(Пъ.UNBREAKING, 5);
      var0.addEnchantment(Пъ.MENDING, 1);
      return var0;
   }
}
