package catlavan.util;

import sg.Пъ;
import sg.мЕ;
import sg.оТ;

public class NetheriteHelmetFactory {
   public static мЕ createHelmet() {
      мЕ var0 = new мЕ(оТ.NETHERITE_HELMET);
      var0.addEnchantment(Пъ.PROTECTION, 5);
      var0.addEnchantment(Пъ.UNBREAKING, 5);
      var0.addEnchantment(Пъ.MENDING, 1);
      return var0;
   }
}
