package catlavan.util;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;

public class TotemAttributeNbtFactory {
   static String attackDamageAttrKey;
   static String attackDamageAttrValue = "minecraft:generic.attack_damage";
   static String maxHealthAttrKey;
   static String offhandSlot1 = "offhand";
   static String attackDamageAmount;
   static double attackDamageValue = 2.0;
   static String operationKey;
   static String uuidArrayKey1;
   static int uuidPart1 = 33333;
   static int uuidPart2 = 44444;
   static String maxHealthKey;
   static String maxHealthAttrName = "minecraft:generic.max_health";
   static String maxHealthAmountKey;
   static double maxHealthValue = 2.0;
   static String maxHealthSlotKey;
   static String offhandSlot2 = "offhand";
   static String uuidArrayKey2;
   static int uuidPart3 = 55555;
   static int uuidPart4 = 66666;
   static int uuidPart5 = 77777;
   static int uuidPart6 = 88888;
   static String armorAttrKey;
   static String armorAttrName = "minecraft:generic.armor";
   static String armorAmountKey;
   static double armorValue = 2.0;
   static String armorSlotKey;
   static String offhandSlot3 = "offhand";
   static String uuidArrayKey3;
   static String attributeModifiersNbtKey;

   public static мЕ createTotemWithAttributes() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(attackDamageAttrKey, attackDamageAttrValue);
      var1.putString(maxHealthAttrKey, offhandSlot1);
      var1.putDouble(attackDamageAmount, attackDamageValue);
      var1.putInt(operationKey, 0);
      var1.putIntArray(uuidArrayKey1, new int[]{11111, 22222, uuidPart1, uuidPart2});
      ЛЛ var2 = new ЛЛ();
      var2.putString(maxHealthKey, maxHealthAttrName);
      var2.putDouble(maxHealthAmountKey, maxHealthValue);
      var2.putString(maxHealthSlotKey, offhandSlot2);
      var2.putIntArray(uuidArrayKey2, new int[]{uuidPart3, uuidPart4, uuidPart5, uuidPart6});
      ЛЛ var3 = new ЛЛ();
      var3.putString(armorAttrKey, armorAttrName);
      var3.putDouble(armorAmountKey, armorValue);
      var3.putString(armorSlotKey, offhandSlot3);
      var3.putIntArray(uuidArrayKey3, new int[]{14141, 15151, 16161, 17171});
      Мк var4 = new Мк();
      var4.add(var1);
      var4.add(var2);
      var4.add(var3);
      var0.getOrCreateTag().put(attributeModifiersNbtKey, var4);
      return var0;
   }
}
