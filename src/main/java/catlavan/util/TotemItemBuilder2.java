package catlavan.util;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;

public class TotemItemBuilder2 {
   static String ATTR_KEY_1;
   static String ATTACK_DAMAGE_ATTR = "minecraft:generic.attack_damage";
   static String ATTR_SLOT_KEY;
   static String ATTACK_SLOT = "offhand";
   static String ATTR_AMOUNT_KEY;
   static double attackDamageAmount = 5.0;
   static String ATTR_COUNT_KEY;
   static String ATTR_KEY_2;
   static String MAX_HEALTH_ATTR = "minecraft:generic.max_health";
   static String HEALTH_AMOUNT_KEY;
   static double maxHealthAmount = -4.0;
   static String HEALTH_SLOT_KEY;
   static String HEALTH_SLOT = "offhand";
   static String ATTRIBUTE_MODIFIERS_TAG;

   public static мЕ buildTotemStack() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(ATTR_KEY_1, ATTACK_DAMAGE_ATTR);
      var1.putString(ATTR_SLOT_KEY, ATTACK_SLOT);
      var1.putDouble(ATTR_AMOUNT_KEY, attackDamageAmount);
      var1.putInt(ATTR_COUNT_KEY, 0);
      ЛЛ var2 = new ЛЛ();
      var2.putString(ATTR_KEY_2, MAX_HEALTH_ATTR);
      var2.putDouble(HEALTH_AMOUNT_KEY, maxHealthAmount);
      var2.putString(HEALTH_SLOT_KEY, HEALTH_SLOT);
      Мк var3 = new Мк();
      var3.add(var1);
      var3.add(var2);
      var0.getOrCreateTag().put(ATTRIBUTE_MODIFIERS_TAG, var3);
      return var0;
   }
}
