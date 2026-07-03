package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.ЬО.西;

public class ЬО implements JsonDeserializer, JsonSerializer {
   б必 parameterSet;
   Logger LOGGER;
   ЬО EMPTY_LOOT_TABLE;
   б必 DEFAULT_PARAMETER_SET;
   вЖ[] pools;
   Р西[] functions;
   BiFunction combinedFunctions;

   public б必 getParameterSet() {
      return this.parameterSet;
   }

   private void shuffleItems(List var1, int var2, Random var3) {
      ArrayList var4 = Lists.newArrayList();
      Iterator var5 = var1.iterator();

      while (var5.hasNext()) {
         мЕ var6 = (мЕ)var5.next();
         if (var6.isEmpty()) {
            var5.remove();
         } else if (var6.getCount() > 1) {
            var4.add(var6);
            var5.remove();
         }
      }

      while (var2 - var1.size() - var4.size() > 0 && !var4.isEmpty()) {
         мЕ var9 = (мЕ)var4.remove(УХ.nextInt(var3, 0, var4.size() - 1));
         int var7 = УХ.nextInt(var3, 1, var9.getCount() / 2);
         мЕ var8 = var9.split(var7);
         if (var9.getCount() > 1 && var3.nextBoolean()) {
            var4.add(var9);
         } else {
            var1.add(var9);
         }

         if (var8.getCount() > 1 && var3.nextBoolean()) {
            var4.add(var8);
         } else {
            var1.add(var8);
         }
      }

      var1.addAll(var4);
      Collections.shuffle(var1, var3);
   }

   public static void 衣И() {
      LOGGER = LogManager.getLogger();
      EMPTY_LOOT_TABLE = new ЬО(0у.EMPTY, new вЖ[0], new Р西[0]);
      DEFAULT_PARAMETER_SET = 0у.GENERIC;
   }

   public static Consumer capStackSizes(Consumer var0) {
      return var1 -> {
         if (var1.getCount() < var1.getMaxStackSize()) {
            var0.accept(var1);
         } else {
            int var2 = var1.getCount();

            while (var2 > 0) {
               мЕ var3 = var1.copy();
               var3.setCount(Math.min(var1.getMaxStackSize(), var2));
               var2 -= var3.getCount();
               var0.accept(var3);
            }
         }
      };
   }

   public static 西 builder() {
      return new 西();
   }

   public List generate(9O var1) {
      ArrayList var2 = Lists.newArrayList();
      this.generate(var1, var2::add);
      return var2;
   }

   private List getEmptySlotsRandomized(ЬЕ var1, Random var2) {
      ArrayList var3 = Lists.newArrayList();

      for (int var4 = 0; var4 < var1.getSizeInventory(); var4++) {
         if (var1.getStackInSlot(var4).isEmpty()) {
            var3.add(var4);
         }
      }

      Collections.shuffle(var3, var2);
      return var3;
   }

   public void validate(ъЫ var1) {
      for (int var2 = 0; var2 < this.pools.length; var2++) {
         this.pools[var2].func_227505_a_(var1.func_227534_b_(".pools[" + var2 + "]"));
      }

      for (int var3 = 0; var3 < this.functions.length; var3++) {
         this.functions[var3].func_225580_a_(var1.func_227534_b_(".functions[" + var3 + "]"));
      }
   }

   public void fillInventory(ЬЕ var1, 9O var2) {
      List var3 = this.generate(var2);
      Random var4 = var2.getRandom();
      List var5 = this.getEmptySlotsRandomized(var1, var4);
      this.shuffleItems(var3, var5.size(), var4);

      for (мЕ var7 : var3) {
         if (var5.isEmpty()) {
            LOGGER.warn("Tried to over-fill a container");
            return;
         }

         if (var7.isEmpty()) {
            var1.setInventorySlotContents((Integer)var5.remove(var5.size() - 1), мЕ.EMPTY);
         } else {
            var1.setInventorySlotContents((Integer)var5.remove(var5.size() - 1), var7);
         }
      }
   }

   public void recursiveGenerate(9O var1, Consumer var2) {
      if (var1.addLootTable(this)) {
         Consumer var3 = Р西.func_215858_a(this.combinedFunctions, var2, var1);

         for (вЖ var7 : this.pools) {
            var7.generate(var3, var1);
         }

         var1.removeLootTable(this);
      } else {
         LOGGER.warn("Detected infinite loop in loot tables");
      }
   }

   public void generate(9O var1, Consumer var2) {
      this.recursiveGenerate(var1, capStackSizes(var2));
   }

   private ЬО(б必 var1, вЖ[] var2, Р西[] var3) {
      this.parameterSet = var1;
      this.pools = var2;
      this.functions = var3;
      this.combinedFunctions = Жй.combine(var3);
   }
}
