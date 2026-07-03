package catlavan.util;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import sg.Пъ;
import sg.мЕ;
import sg.оТ;
import sg.衣弟;

public class NetheriteLeggingsItemStack implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   public static мЕ createNetheriteLeggings() {
      мЕ var0 = new мЕ(оТ.NETHERITE_LEGGINGS);
      var0.addEnchantment(Пъ.PROTECTION, 5);
      var0.addEnchantment(Пъ.UNBREAKING, 5);
      var0.addEnchantment(Пъ.MENDING, 1);
      return var0;
   }
}
