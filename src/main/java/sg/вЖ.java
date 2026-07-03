package sg;

import com.google.common.collect.Lists;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.ArrayList;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.apache.commons.lang3.mutable.MutableInt;

public class вЖ implements JsonSerializer, JsonDeserializer {
   Predicate combinedConditions;
   BiFunction combinedFunctions;
   ь5 rolls;
   _С bonusRolls;
   _Ъ[] conditions;
   Р西[] functions;
   пЯ[] lootEntries;

   public void generate(Consumer var1, 9O var2) {
      if (this.combinedConditions.test(var2)) {
         Consumer var3 = Р西.func_215858_a(this.combinedFunctions, var1, var2);
         Random var4 = var2.getRandom();
         int var5 = this.rolls.generateInt(var4) + УХ.floor(this.bonusRolls.generateFloat(var4) * var2.getLuck());

         for (int var6 = 0; var6 < var5; var6++) {
            this.generateRoll(var3, var2);
         }
      }
   }

   public void func_227505_a_(ъЫ var1) {
      for (int var2 = 0; var2 < this.conditions.length; var2++) {
         this.conditions[var2].func_225580_a_(var1.func_227534_b_(".condition[" + var2 + "]"));
      }

      for (int var3 = 0; var3 < this.functions.length; var3++) {
         this.functions[var3].func_225580_a_(var1.func_227534_b_(".functions[" + var3 + "]"));
      }

      for (int var4 = 0; var4 < this.lootEntries.length; var4++) {
         this.lootEntries[var4].func_225579_a_(var1.func_227534_b_(".entries[" + var4 + "]"));
      }
   }

   private void generateRoll(Consumer var1, 9O var2) {
      Random var3 = var2.getRandom();
      ArrayList var4 = Lists.newArrayList();
      MutableInt var5 = new MutableInt();

      for (пЯ var9 : this.lootEntries) {
         var9.expand(var2, var3x -> {
            int var4x = var3x.getEffectiveWeight(var2.getLuck());
            if (var4x > 0) {
               var4.add(var3x);
               var5.add(var4x);
            }
         });
      }

      int var10 = var4.size();
      if (var5.intValue() != 0 && var10 != 0) {
         if (var10 == 1) {
            ((мЦ)var4.get(0)).func_216188_a(var1, var2);
         } else {
            int var11 = var3.nextInt(var5.intValue());

            for (мЦ var13 : var4) {
               var11 -= var13.getEffectiveWeight(var2.getLuck());
               if (var11 < 0) {
                  var13.func_216188_a(var1, var2);
                  return;
               }
            }
         }
      }
   }

   private вЖ(пЯ[] var1, _Ъ[] var2, Р西[] var3, ь5 var4, _С var5) {
      this.lootEntries = var1;
      this.conditions = var2;
      this.combinedConditions = АТ.and(var2);
      this.functions = var3;
      this.combinedFunctions = Жй.combine(var3);
      this.rolls = var4;
      this.bonusRolls = var5;
   }

   public static sg.вЖ.ф builder() {
      return new sg.вЖ.ф();
   }
}
