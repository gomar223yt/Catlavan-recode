package sg;

import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.shorts.ShortCollection;
import it.unimi.dsi.fastutil.shorts.ShortIterable;
import it.unimi.dsi.fastutil.shorts.ShortList;
import it.unimi.dsi.fastutil.shorts.ShortStack;
import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;
import java.util.function.Predicate;

public class ХН implements Iterable, Collection, ShortIterable, ShortCollection, SequencedCollection, List, Comparable, Stack, ShortList, ShortStack {
   public static ЛЛ saveAllItems(ЛЛ var0, нп var1, boolean var2) {
      Мк var3 = new Мк();

      for (int var4 = 0; var4 < var1.size(); var4++) {
         мЕ var5 = (мЕ)var1.get(var4);
         if (!var5.isEmpty()) {
            ЛЛ var6 = new ЛЛ();
            var6.putByte("Slot", (byte)var4);
            var5.write(var6);
            var3.add(var6);
         }
      }

      if (!var3.isEmpty() || var2) {
         var0.put("Items", var3);
      }

      return var0;
   }

   public static void loadAllItems(ЛЛ var0, нп var1) {
      Мк var2 = var0.getList("Items", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         ЛЛ var4 = var2.getCompound(var3);
         int var5 = var4.getByte("Slot") & 255;
         if (var5 >= 0 && var5 < var1.size()) {
            var1.set(var5, мЕ.read(var4));
         }
      }
   }

   public static ЛЛ saveAllItems(ЛЛ var0, нп var1) {
      return saveAllItems(var0, var1, true);
   }

   public static int func_233534_a_(ЬЕ var0, Predicate var1, int var2, boolean var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < var0.getSizeInventory(); var5++) {
         мЕ var6 = var0.getStackInSlot(var5);
         int var7 = func_233535_a_(var6, var1, var2 - var4, var3);
         if (var7 > 0 && !var3 && var6.isEmpty()) {
            var0.setInventorySlotContents(var5, мЕ.EMPTY);
         }

         var4 += var7;
      }

      return var4;
   }

   public static мЕ getAndSplit(List var0, int var1, int var2) {
      return var1 >= 0 && var1 < var0.size() && !((мЕ)var0.get(var1)).isEmpty() && var2 > 0 ? ((мЕ)var0.get(var1)).split(var2) : мЕ.EMPTY;
   }

   public static int func_233535_a_(мЕ var0, Predicate var1, int var2, boolean var3) {
      if (var0.isEmpty() || !var1.test(var0)) {
         return 0;
      } else if (var3) {
         return var0.getCount();
      } else {
         int var4 = var2 < 0 ? var0.getCount() : Math.min(var2, var0.getCount());
         var0.shrink(var4);
         return var4;
      }
   }

   public static мЕ getAndRemove(List var0, int var1) {
      return var1 >= 0 && var1 < var0.size() ? var0.set(var1, мЕ.EMPTY) : мЕ.EMPTY;
   }
}
