package catlavan.util;

import sg.Ак;
import sg.Жl;
import sg.ИЧ;
import sg.Пъ;
import sg.Цф;
import sg.мЕ;
import sg.оТ;

public class NetheriteSwordFactory implements Жl, ИЧ, Цф, Ак {
   public static мЕ createSword() {
      мЕ var0 = new мЕ(оТ.NETHERITE_SWORD);
      var0.addEnchantment(Пъ.LOOTING, 4);
      return var0;
   }
}
