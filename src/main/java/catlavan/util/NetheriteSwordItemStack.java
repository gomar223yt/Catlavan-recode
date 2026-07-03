package catlavan.util;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import sg.Пъ;
import sg.мЕ;
import sg.оТ;
import sg.衣弟;

public class NetheriteSwordItemStack implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   public static мЕ createNetheriteSwoard() {
      мЕ var0 = new мЕ(оТ.NETHERITE_SWORD);
      var0.addEnchantment(Пъ.SHARPNESS, 7);
      var0.addEnchantment(Пъ.FIRE_ASPECT, 2);
      var0.addEnchantment(Пъ.UNBREAKING, 3);
      return var0;
   }
}
