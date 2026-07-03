package catlavan.util;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;

public class TotemItemBuilder {
   static String attrNameKey;
   static String ATTR_ATTACK_DAMAGE = "minecraft:generic.attack_damage";
   static String slotKey;
   static String SLOT_OFFHAND = "offhand";
   static String amountKey;
   static double attackDamageValue = 3.0;
   static String operationKey;
   static String uuidKey;
   static int uuidDamage3 = 33333;
   static int uuidDamage4 = 44444;
   static String attrName2Key;
   static String ATTR_MAX_HEALTH = "minecraft:generic.max_health";
   static String slot2Key;
   static double maxHealthValue = -4.0;
   static String operation2Key;
   static String uuid2Key = "offhand";
   static String SLOT2_OFFHAND;
   static int uuidHealth1 = 55555;
   static int uuidHealth2 = 66666;
   static int uuidHealth3 = 77777;
   static int uuidHealth4 = 88888;
   static String attrName3Key;
   static String ATTR_MOVEMENT_SPEED = "minecraft:generic.movement_speed";
   static String amount3Key;
   static double movementSpeedValue = 0.15;
   static String operation3Key;
   static String slot3Key;
   static String SLOT3_OFFHAND = "offhand";
   static String attributeModifiersTag;

   public static мЕ buildTotemWithAttributes() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(attrNameKey, ATTR_ATTACK_DAMAGE);
      var1.putString(slotKey, SLOT_OFFHAND);
      var1.putDouble(amountKey, attackDamageValue);
      var1.putInt(operationKey, 0);
      var1.putIntArray(uuidKey, new int[]{11111, 22222, uuidDamage3, uuidDamage4});
      ЛЛ var2 = new ЛЛ();
      var2.putString(attrName2Key, ATTR_MAX_HEALTH);
      var2.putDouble(slot2Key, maxHealthValue);
      var2.putString(operation2Key, uuid2Key);
      var2.putIntArray(SLOT2_OFFHAND, new int[]{uuidHealth1, uuidHealth2, uuidHealth3, uuidHealth4});
      ЛЛ var3 = new ЛЛ();
      var3.putString(attrName3Key, ATTR_MOVEMENT_SPEED);
      var3.putDouble(amount3Key, movementSpeedValue);
      var3.putInt(operation3Key, 1);
      var3.putString(slot3Key, SLOT3_OFFHAND);
      Мк var4 = new Мк();
      var4.add(var1);
      var4.add(var2);
      var4.add(var3);
      var0.getOrCreateTag().put(attributeModifiersTag, var4);
      return var0;
   }
}
