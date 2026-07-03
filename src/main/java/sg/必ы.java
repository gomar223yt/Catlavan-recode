package sg;

import java.util.List;

public class 必ы extends ф9 implements Ж弟 {
   @Override
   public boolean isEnchantable(мЕ var1) {
      return false;
   }

   public static void addEnchantment(мЕ var0, юе var1) {
      Мк var2 = getEnchantments(var0);
      boolean var3 = true;
      до var4 = 2У.ENCHANTMENT.getKey(var1.enchantment);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         ЛЛ var6 = var2.getCompound(var5);
         до var7 = до.tryCreate(var6.getString("id"));
         if (var7 != null && var7.equals(var4)) {
            if (var6.getInt("lvl") < var1.enchantmentLevel) {
               var6.putShort("lvl", (short)var1.enchantmentLevel);
            }

            var3 = false;
            break;
         }
      }

      if (var3) {
         ЛЛ var8 = new ЛЛ();
         var8.putString("id", String.valueOf(var4));
         var8.putShort("lvl", (short)var1.enchantmentLevel);
         var2.add(var8);
      }

      var0.getOrCreateTag().put("StoredEnchantments", var2);
   }

   @Override
   public void fillItemGroup(ЬШ var1, нп var2) {
      if (var1 == ЬШ.SEARCH) {
         for (жЭ var4 : 2У.ENCHANTMENT) {
            if (var4.type != null) {
               for (int var5 = var4.getMinLevel(); var5 <= var4.getMaxLevel(); var5++) {
                  var2.add(getEnchantedItemStack(new юе(var4, var5)));
               }
            }
         }
      } else if (var1.getRelevantEnchantmentTypes().length != 0) {
         for (жЭ var7 : 2У.ENCHANTMENT) {
            if (var1.hasRelevantEnchantmentType(var7.type)) {
               var2.add(getEnchantedItemStack(new юе(var7, var7.getMaxLevel())));
            }
         }
      }
   }

   public 必ы(ф9$西 var1) {
      super(var1);
   }

   @Override
   public void addInformation(мЕ var1, Вг var2, List var3, Яа var4) {
      super.addInformation(var1, var2, var3, var4);
      мЕ.addEnchantmentTooltips(var3, getEnchantments(var1));
   }

   public static Мк getEnchantments(мЕ var0) {
      ЛЛ var1 = var0.getTag();
      return var1 != null ? var1.getList("StoredEnchantments", 10) : new Мк();
   }

   @Override
   public boolean hasEffect(мЕ var1) {
      return true;
   }

   public static мЕ getEnchantedItemStack(юе var0) {
      мЕ var1 = new мЕ(оТ.ENCHANTED_BOOK);
      addEnchantment(var1, var0);
      return var1;
   }
}
