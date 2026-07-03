package catlavan.util;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;

public class TotemAttributeNbtFactory2 {
   static String maxHealthKey;
   static String maxHealthAttrName = "minecraft:generic.max_health";
   static String maxHealthAmountKey;
   static double maxHealthValue = 2.0;
   static String maxHealthSlotKey;
   static String offhandSlot1 = "offhand";
   static String operationKey;
   static String uuidArrayKey1;
   static int uuidPart1 = 55555;
   static int uuidPart2 = 66666;
   static int uuidPart3 = 77777;
   static int uuidPart4 = 88888;
   static String armorToughnessKey;
   static String armorToughnessAttrName = "minecraft:generic.armor_toughness";
   static String armorToughnessAmountKey;
   static double armorToughnessValue = -3.0;
   static String armorToughnessSlotKey;
   static String offhandSlot2 = "offhand";
   static String uuidArrayKey2;
   static int uuidPart5 = 99999;
   static String armorKey;
   static String armorAttrName = "minecraft:generic.armor";
   static String armorAmountKey;
   static double armorValue = 3.0;
   static String armorSlotKey;
   static String offhandSlot3 = "offhand";
   static String uuidArrayKey3;
   static String attributeModifiersNbtKey;

   public static мЕ method2582() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(maxHealthKey, maxHealthAttrName);
      var1.putDouble(maxHealthAmountKey, maxHealthValue);
      var1.putString(maxHealthSlotKey, offhandSlot1);
      var1.putInt(operationKey, 0);
      var1.putIntArray(uuidArrayKey1, new int[]{uuidPart1, uuidPart2, uuidPart3, uuidPart4});
      ЛЛ var2 = new ЛЛ();
      var2.putString(armorToughnessKey, armorToughnessAttrName);
      var2.putDouble(armorToughnessAmountKey, armorToughnessValue);
      var2.putString(armorToughnessSlotKey, offhandSlot2);
      var2.putIntArray(uuidArrayKey2, new int[]{uuidPart5, 10101, 12121, 13131});
      ЛЛ var3 = new ЛЛ();
      var3.putString(armorKey, armorAttrName);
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
