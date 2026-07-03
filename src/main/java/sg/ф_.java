package sg;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

public class ф_ extends эз implements lЫ {
   еу full;
   еу empty;
   еу occupied;
   Ют[] items;

   public boolean test(ЭЯ var1, мЕ var2, int var3, int var4, int var5) {
      if (!this.full.test(var3)) {
         return false;
      } else if (!this.empty.test(var4)) {
         return false;
      } else if (!this.occupied.test(var5)) {
         return false;
      } else {
         int var6 = this.items.length;
         if (var6 == 0) {
            return true;
         } else if (var6 != 1) {
            ObjectArrayList var7 = new ObjectArrayList(this.items);
            int var8 = var1.getSizeInventory();

            for (int var9 = 0; var9 < var8; var9++) {
               if (var7.isEmpty()) {
                  return true;
               }

               мЕ var10 = var1.getStackInSlot(var9);
               if (!var10.isEmpty()) {
                  var7.removeIf(var1x -> var1x.test(var10));
               }
            }

            return var7.isEmpty();
         } else {
            return !var2.isEmpty() && this.items[0].test(var2);
         }
      }
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = super.serialize(var1);
      if (!this.occupied.isUnbounded() || !this.full.isUnbounded() || !this.empty.isUnbounded()) {
         JsonObject var3 = new JsonObject();
         var3.add("occupied", this.occupied.serialize());
         var3.add("full", this.full.serialize());
         var3.add("empty", this.empty.serialize());
         var2.add("slots", var3);
      }

      if (this.items.length > 0) {
         JsonArray var8 = new JsonArray();

         for (Ют var7 : this.items) {
            var8.add(var7.serialize());
         }

         var2.add("items", var8);
      }

      return var2;
   }

   public ф_(дН var1, еу var2, еу var3, еу var4, Ют[] var5) {
      super(мЯ.ID, var1);
      this.occupied = var2;
      this.full = var3;
      this.empty = var4;
      this.items = var5;
   }

   public static ф_ forItems(Ют... var0) {
      return new ф_(дН.ANY_AND, еу.UNBOUNDED, еу.UNBOUNDED, еу.UNBOUNDED, var0);
   }

   public static ф_ forItems(Ж弟... var0) {
      Ют[] var1 = new Ют[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = new Ют((еъ)null, var0[var2].asItem(), еу.UNBOUNDED, еу.UNBOUNDED, ЪК.enchantments, ЪК.enchantments, (хи)null, дО.ANY);
      }

      return forItems(var1);
   }
}
