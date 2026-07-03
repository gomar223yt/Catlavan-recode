package catlavan.util;

import sg.Пъ;
import sg.мЕ;
import sg.оТ;

public class NetheriteBootsFactory {
   public static мЕ createNetheriteBoots() {
      мЕ var0 = new мЕ(оТ.NETHERITE_BOOTS);
      var0.addEnchantment(Пъ.FEATHER_FALLING, 4);
      var0.addEnchantment(Пъ.DEPTH_STRIDER, 3);
      var0.addEnchantment(Пъ.PROJECTILE_PROTECTION, 5);
      var0.addEnchantment(Пъ.BLAST_PROTECTION, 5);
      var0.addEnchantment(Пъ.FIRE_PROTECTION, 5);
      var0.addEnchantment(Пъ.PROTECTION, 5);
      var0.addEnchantment(Пъ.UNBREAKING, 5);
      var0.addEnchantment(Пъ.MENDING, 1);
      return var0;
   }
}
