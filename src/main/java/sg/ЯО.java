package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableInt;

public class ЯО implements Consumer {
   public static int getLootingModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.LOOTING, var0);
   }

   public static boolean hasFrostWalker(ск var0) {
      return getMaxEnchantmentLevel(Пъ.FROST_WALKER, var0) > 0;
   }

   public static boolean hasAquaAffinity(ск var0) {
      return getMaxEnchantmentLevel(Пъ.AQUA_AFFINITY, var0) > 0;
   }

   public static void removeIncompatible(List var0, юе var1) {
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         if (!var1.enchantment.isCompatibleWith(((юе)var2.next()).enchantment)) {
            var2.remove();
         }
      }
   }

   public static int getRespirationModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.RESPIRATION, var0);
   }

   public static int calcItemStackEnchantability(Random var0, int var1, int var2, мЕ var3) {
      ф9 var4 = var3.getItem();
      int var5 = var4.getItemEnchantability();
      if (var5 <= 0) {
         return 0;
      } else {
         if (var2 > 15) {
            var2 = 15;
         }

         int var6 = var0.nextInt(8) + 1 + (var2 >> 1) + var0.nextInt(var2 + 1);
         if (var1 == 0) {
            return Math.max(var6 / 3, 1);
         } else {
            return var1 == 1 ? var6 * 2 / 3 + 1 : Math.max(var6, var2 * 2);
         }
      }
   }

   public static boolean hasSoulSpeed(ск var0) {
      return getMaxEnchantmentLevel(Пъ.SOUL_SPEED, var0) > 0;
   }

   public static int getFishingLuckBonus(мЕ var0) {
      return getEnchantmentLevel(Пъ.LUCK_OF_THE_SEA, var0);
   }

   public static Entry getRandomItemWithEnchantment(жЭ var0, ск var1) {
      return getRandomEquippedWithEnchantment(var0, var1, var0x -> true);
   }

   public static float getSweepingDamageRatio(ск var0) {
      int var1 = getMaxEnchantmentLevel(Пъ.SWEEPING, var0);
      return var1 > 0 ? тМ.getSweepingDamageRatio(var1) : 0.0F;
   }

   private static void applyEnchantmentModifierArray(3ч var0, Iterable var1) {
      for (мЕ var3 : var1) {
         applyEnchantmentModifier(var0, var3);
      }
   }

   public static int getFishingSpeedBonus(мЕ var0) {
      return getEnchantmentLevel(Пъ.LURE, var0);
   }

   public static int getFireAspectModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.FIRE_ASPECT, var0);
   }

   public static boolean hasVanishingCurse(мЕ var0) {
      return getEnchantmentLevel(Пъ.VANISHING_CURSE, var0) > 0;
   }

   public static int getLoyaltyModifier(мЕ var0) {
      return getEnchantmentLevel(Пъ.LOYALTY, var0);
   }

   public static float getModifierForCreature(мЕ var0, lе var1) {
      MutableFloat var2 = new MutableFloat();
      applyEnchantmentModifier((var2x, var3) -> var2.add(var2x.calcDamageByCreature(var3, var1)), var0);
      return var2.floatValue();
   }

   public static List getEnchantmentDatas(int var0, мЕ var1, boolean var2) {
      ArrayList var3 = Lists.newArrayList();
      ф9 var4 = var1.getItem();
      boolean var5 = var1.getItem() == оТ.BOOK;

      for (жЭ var7 : 2У.ENCHANTMENT) {
         if ((!var7.isTreasureEnchantment() || var2) && var7.canGenerateInLoot() && (var7.type.canEnchantItem(var4) || var5)) {
            for (int var8 = var7.getMaxLevel(); var8 > var7.getMinLevel() - 1; var8--) {
               if (var0 >= var7.getMinEnchantability(var8) && var0 <= var7.getMaxEnchantability(var8)) {
                  var3.add(new юе(var7, var8));
                  break;
               }
            }
         }
      }

      return var3;
   }

   public static void applyArthropodEnchantments(ск var0, ЪЮ var1) {
      3ч var2 = (var2x, var3) -> var2x.onEntityDamaged(var0, var1, var3);
      if (var0 != null) {
         applyEnchantmentModifierArray(var2, var0.getEquipmentAndArmor());
      }

      if (var0 instanceof М3) {
         applyEnchantmentModifier(var2, var0.getHeldItemMainhand());
      }
   }

   public static int getDepthStriderModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.DEPTH_STRIDER, var0);
   }

   public static Map getEnchantments(мЕ var0) {
      Мк var1 = var0.getItem() == оТ.ENCHANTED_BOOK ? 必ы.getEnchantments(var0) : var0.getEnchantmentTagList();
      return deserializeEnchantments(var1);
   }

   public static void applyThornEnchantments(ск var0, ЪЮ var1) {
      3ч var2 = (var2x, var3) -> var2x.onUserHurt(var0, var1, var3);
      if (var0 != null) {
         applyEnchantmentModifierArray(var2, var0.getEquipmentAndArmor());
      }

      if (var1 instanceof М3) {
         applyEnchantmentModifier(var2, var0.getHeldItemMainhand());
      }
   }

   public static int getMaxEnchantmentLevel(жЭ var0, ск var1) {
      Collection var2 = var0.getEntityEquipment(var1).values();
      if (var2 == null) {
         return 0;
      } else {
         int var3 = 0;

         for (мЕ var5 : var2) {
            int var6 = getEnchantmentLevel(var0, var5);
            if (var6 > var3) {
               var3 = var6;
            }
         }

         return var3;
      }
   }

   public static boolean areAllCompatibleWith(Collection var0, жЭ var1) {
      for (жЭ var3 : var0) {
         if (!var3.isCompatibleWith(var1)) {
            return false;
         }
      }

      return true;
   }

   public static int getEnchantmentModifierDamage(Iterable var0, ЪЭ var1) {
      MutableInt var2 = new MutableInt();
      applyEnchantmentModifierArray((var2x, var3) -> var2.add(var2x.calcModifierDamage(var3, var1)), var0);
      return var2.intValue();
   }

   public static boolean hasChanneling(мЕ var0) {
      return getEnchantmentLevel(Пъ.CHANNELING, var0) > 0;
   }

   public static boolean hasBindingCurse(мЕ var0) {
      return getEnchantmentLevel(Пъ.BINDING_CURSE, var0) > 0;
   }

   private static void applyEnchantmentModifier(3ч var0, мЕ var1) {
      if (!var1.isEmpty()) {
         Мк var2 = var1.getEnchantmentTagList();

         for (int var3 = 0; var3 < var2.size(); var3++) {
            String var4 = var2.getCompound(var3).getString("id");
            int var5 = var2.getCompound(var3).getInt("lvl");
            2У.ENCHANTMENT.getOptional(до.tryCreate(var4)).ifPresent(var2x -> var0.accept(var2x, var5));
         }
      }
   }

   public static void setEnchantments(Map var0, мЕ var1) {
      Мк var2 = new Мк();

      for (Entry var4 : var0.entrySet()) {
         жЭ var5 = (жЭ)var4.getKey();
         if (var5 != null) {
            int var6 = (Integer)var4.getValue();
            ЛЛ var7 = new ЛЛ();
            var7.putString("id", String.valueOf(2У.ENCHANTMENT.getKey(var5)));
            var7.putShort("lvl", (short)var6);
            var2.add(var7);
            if (var1.getItem() == оТ.ENCHANTED_BOOK) {
               必ы.addEnchantment(var1, new юе(var5, var6));
            }
         }
      }

      if (var2.isEmpty()) {
         var1.removeChildTag("Enchantments");
      } else if (var1.getItem() != оТ.ENCHANTED_BOOK) {
         var1.setTagInfo("Enchantments", var2);
      }
   }

   public static Entry getRandomEquippedWithEnchantment(жЭ var0, ск var1, Predicate var2) {
      Map var3 = var0.getEntityEquipment(var1);
      if (var3.isEmpty()) {
         return null;
      } else {
         ArrayList var4 = Lists.newArrayList();

         for (Entry var6 : var3.entrySet()) {
            мЕ var7 = (мЕ)var6.getValue();
            if (!var7.isEmpty() && getEnchantmentLevel(var0, var7) > 0 && var2.test(var7)) {
               var4.add(var6);
            }
         }

         return var4.isEmpty() ? null : (Entry)var4.get(var1.getRNG().nextInt(var4.size()));
      }
   }

   public static Map deserializeEnchantments(Мк var0) {
      LinkedHashMap var1 = Maps.newLinkedHashMap();

      for (int var2 = 0; var2 < var0.size(); var2++) {
         ЛЛ var3 = var0.getCompound(var2);
         2У.ENCHANTMENT.getOptional(до.tryCreate(var3.getString("id"))).ifPresent(var2x -> {
            Integer var3x = var1.put(var2x, var3.getInt("lvl"));
         });
      }

      return var1;
   }

   public static int getKnockbackModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.KNOCKBACK, var0);
   }

   public static int getRiptideModifier(мЕ var0) {
      return getEnchantmentLevel(Пъ.RIPTIDE, var0);
   }

   public static List buildEnchantmentList(Random var0, мЕ var1, int var2, boolean var3) {
      ArrayList var4 = Lists.newArrayList();
      ф9 var5 = var1.getItem();
      int var6 = var5.getItemEnchantability();
      if (var6 <= 0) {
         return var4;
      } else {
         var2 = var2 + 1 + var0.nextInt(var6 / 4 + 1) + var0.nextInt(var6 / 4 + 1);
         float var7 = (var0.nextFloat() + var0.nextFloat() - 1.0F) * 0.15F;
         var2 = УХ.clamp(Math.round((float)var2 + (float)var2 * var7), 1, Integer.MAX_VALUE);
         List var8 = getEnchantmentDatas(var2, var1, var3);
         if (!var8.isEmpty()) {
            var4.add((юе)цВ.getRandomItem(var0, var8));

            while (var0.nextInt(50) <= var2) {
               removeIncompatible(var8, (юе)诶У.getLast(var4));
               if (var8.isEmpty()) {
                  break;
               }

               var4.add((юе)цВ.getRandomItem(var0, var8));
               var2 /= 2;
            }
         }

         return var4;
      }
   }

   public static int getEnchantmentLevel(жЭ var0, мЕ var1) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         до var2 = 2У.ENCHANTMENT.getKey(var0);
         Мк var3 = var1.getEnchantmentTagList();

         for (int var4 = 0; var4 < var3.size(); var4++) {
            ЛЛ var5 = var3.getCompound(var4);
            до var6 = до.tryCreate(var5.getString("id"));
            if (var6 != null && var6.equals(var2)) {
               return УХ.clamp(var5.getInt("lvl"), 0, 255);
            }
         }

         return 0;
      }
   }

   public static int getEfficiencyModifier(ск var0) {
      return getMaxEnchantmentLevel(Пъ.EFFICIENCY, var0);
   }

   public static мЕ addRandomEnchantment(Random var0, мЕ var1, int var2, boolean var3) {
      List var4 = buildEnchantmentList(var0, var1, var2, var3);
      boolean var5 = var1.getItem() == оТ.BOOK;
      if (var5) {
         var1 = new мЕ(оТ.ENCHANTED_BOOK);
      }

      for (юе var7 : var4) {
         if (var5) {
            必ы.addEnchantment(var1, var7);
         } else {
            var1.addEnchantment(var7.enchantment, var7.enchantmentLevel);
         }
      }

      return var1;
   }
}
