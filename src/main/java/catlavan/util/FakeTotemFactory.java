package catlavan.util;

import sg.ЛЛ;
import sg.Мк;
import sg.мЕ;
import sg.оТ;

public class FakeTotemFactory {
   static String attackDamageAttrId;
   static String attackDamageSlot = "minecraft:generic.attack_damage";
   static String maxHealthAttrId;
   static String maxHealthSlot = "offhand";
   static String attackDamageKey;
   static double attackDamageValue = 3.0;
   static String attributeAmountKey;
   static String attributeUuidArrayKey;
   static int uuid3 = 33333;
   static int uuid4 = 44444;
   static String maxHealthAmountKey;
   static String maxHealthAttrName = "minecraft:generic.max_health";
   static String maxHealthUuidArrayKey;
   static double maxHealthValue = 4.0;
   static String maxHealthSlotValue;
   static String maxHealthUuidKey2 = "offhand";
   static String maxHealthUuidArrayKey2;
   static int maxHealthUuid1 = 55555;
   static int maxHealthUuid2 = 66666;
   static int maxHealthUuid3 = 77777;
   static int maxHealthUuid4 = 88888;
   static String armorToughnessAttrId;
   static String armorToughnessAmountKey = "minecraft:generic.armor_toughness";
   static String armorToughnessUuidKey;
   static double armorToughnessValue = 2.0;
   static String armorToughnessSlot;
   static String armorToughnessUuidKey2 = "offhand";
   static String armorToughnessUuidArrayKey;
   static int armorToughnessUuid1 = 99999;
   static String genericArmorAttrId;
   static String genericArmorAmountKey = "minecraft:generic.armor";
   static String genericArmorUuidKey;
   static double genericArmorValue = 2.0;
   static String genericArmorSlot;
   static String genericArmorUuidKey2 = "offhand";
   static String attributesNbtKey;
   static String attributeModifiersTag;

   public static мЕ createFakeTotem() {
      мЕ var0 = new мЕ(оТ.TOTEM_OF_UNDYING);
      ЛЛ var1 = new ЛЛ();
      var1.putString(attackDamageAttrId, attackDamageSlot);
      var1.putString(maxHealthAttrId, maxHealthSlot);
      var1.putDouble(attackDamageKey, attackDamageValue);
      var1.putInt(attributeAmountKey, 0);
      var1.putIntArray(attributeUuidArrayKey, new int[]{11111, 22222, uuid3, uuid4});
      ЛЛ var2 = new ЛЛ();
      var2.putString(maxHealthAmountKey, maxHealthAttrName);
      var2.putDouble(maxHealthUuidArrayKey, maxHealthValue);
      var2.putString(maxHealthSlotValue, maxHealthUuidKey2);
      var2.putIntArray(maxHealthUuidArrayKey2, new int[]{maxHealthUuid1, maxHealthUuid2, maxHealthUuid3, maxHealthUuid4});
      ЛЛ var3 = new ЛЛ();
      var3.putString(armorToughnessAttrId, armorToughnessAmountKey);
      var3.putDouble(armorToughnessUuidKey, armorToughnessValue);
      var3.putString(armorToughnessSlot, armorToughnessUuidKey2);
      var3.putIntArray(armorToughnessUuidArrayKey, new int[]{armorToughnessUuid1, 10101, 12121, 13131});
      ЛЛ var4 = new ЛЛ();
      var4.putString(genericArmorAttrId, genericArmorAmountKey);
      var4.putDouble(genericArmorUuidKey, genericArmorValue);
      var4.putString(genericArmorSlot, genericArmorUuidKey2);
      var4.putIntArray(attributesNbtKey, new int[]{14141, 15151, 16161, 17171});
      Мк var5 = new Мк();
      var5.add(var1);
      var5.add(var2);
      var5.add(var3);
      var5.add(var4);
      var0.getOrCreateTag().put(attributeModifiersTag, var5);
      return var0;
   }
}
