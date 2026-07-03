package catlavan.module.combat;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;
import sg.衣弟;

public class TotemAttributeItemCreator implements 衣弟 {
   static String ATTR_KEY_ATK;
   static String ATTR_ATK_DAMAGE = "minecraft:generic.attack_damage";
   static String ATTR_KEY_SLOT;
   static String ATTR_ATK_SLOT = "offhand";
   static String ATTR_MAX_HEALTH;
   static double ATTR_ATK_AMOUNT = 7.0;
   static String ATTR_KEY_OPERATION;
   static String ATTR_HEALTH_KEY;
   static String ATTR_HEALTH_VALUE = "minecraft:generic.max_health";
   static String ATTR_HEALTH_SLOT;
   static double ATTR_HEALTH_AMOUNT = -4.0;
   static String ATTR_HEALTH_UUID_KEY;
   static String ATTR_HEALTH_UUID_VAL = "offhand";
   static String ATTR_SPEED;
   static String ATTR_SPEED_KEY = "minecraft:generic.movement_speed";
   static String ATTR_SPEED_VALUE;
   static double ATTR_SPEED_AMOUNT = 0.1;
   static String ATTR_SPEED_OPERATION_KEY;
   static String ATTR_SPEED_SLOT_KEY;
   static String ATTR_SPEED_SLOT = "offhand";
   static String ATTR_LIST_KEY;

   public static мЕ createTotemWithAttributes() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(ATTR_KEY_ATK, ATTR_ATK_DAMAGE);
      var1.putString(ATTR_KEY_SLOT, ATTR_ATK_SLOT);
      var1.putDouble(ATTR_MAX_HEALTH, ATTR_ATK_AMOUNT);
      var1.putInt(ATTR_KEY_OPERATION, 0);
      ЛЛ var2 = new ЛЛ();
      var2.putString(ATTR_HEALTH_KEY, ATTR_HEALTH_VALUE);
      var2.putDouble(ATTR_HEALTH_SLOT, ATTR_HEALTH_AMOUNT);
      var2.putString(ATTR_HEALTH_UUID_KEY, ATTR_HEALTH_UUID_VAL);
      ЛЛ var3 = new ЛЛ();
      var3.putString(ATTR_SPEED, ATTR_SPEED_KEY);
      var3.putDouble(ATTR_SPEED_VALUE, ATTR_SPEED_AMOUNT);
      var3.putInt(ATTR_SPEED_OPERATION_KEY, 1);
      var3.putString(ATTR_SPEED_SLOT_KEY, ATTR_SPEED_SLOT);
      Мк var4 = new Мк();
      var4.add(var1);
      var4.add(var2);
      var4.add(var3);
      var0.getOrCreateTag().put(ATTR_LIST_KEY, var4);
      return var0;
   }
}
