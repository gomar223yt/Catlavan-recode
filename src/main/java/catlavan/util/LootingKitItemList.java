package catlavan.util;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import sg.Пъ;
import sg.мЕ;
import sg.оТ;
import sg.衣弟;

public class LootingKitItemList implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   public static мЕ createLootingKitStack() {
      мЕ var0 = new мЕ(оТ.NETHERITE_SWORD);
      var0.addEnchantment(Пъ.LOOTING, 5);
      return var0;
   }
}
