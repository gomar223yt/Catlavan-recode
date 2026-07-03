package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;

public class вБ extends Юо implements Function {
   protected void startExecuting(Oм var1, Гл var2, long var3) {
      ск var5 = this.func_220500_b(var2);
      if (var5 != null) {
         this.func_220508_a(var1, var2, var5);
      } else {
         Optional var6 = this.func_220497_b(var2);
         if (var6.isPresent()) {
            func_220498_a(var2, (ск)var6.get());
         } else {
            this.func_220510_a(var2).ifPresent(var1x -> func_220498_a(var2, var1x));
         }
      }
   }

   private Map func_220505_c(Гл var1) {
      HashMap var2 = Maps.newHashMap();
      this.func_220503_d(var1).stream().filter(this::func_220502_c).forEach(var2x -> {
         Integer var3 = var2.compute(this.func_220495_a(var2x), (var0, var1xx) -> var1xx == null ? 1 : var1xx + 1);
      });
      return var2;
   }

   private boolean func_220499_a(ск var1, ск var2) {
      return var2.getBrain().getMemory(кы.INTERACTION_TARGET).filter(var1x -> var1x == var1).isPresent();
   }

   private List func_220503_d(Гл var1) {
      return (List)var1.getBrain().getMemory(кы.VISIBLE_VILLAGER_BABIES).get();
   }

   private void func_220508_a(Oм var1, Гл var2, ск var3) {
      for (int var4 = 0; var4 < 10; var4++) {
         Ды var5 = е7.getLandPos(var2, 20, 8);
         if (var5 != null && var1.isVillage(new цМ(var5))) {
            var2.getBrain().setMemory(кы.WALK_TARGET, new lИ(var5, 0.6F, 0));
            return;
         }
      }
   }

   private static void func_220498_a(Гл var0, ск var1) {
      ЭО var2 = var0.getBrain();
      var2.setMemory(кы.INTERACTION_TARGET, var1);
      var2.setMemory(кы.LOOK_TARGET, new 90(var1, true));
      var2.setMemory(кы.WALK_TARGET, new lИ(new 90(var1, false), 0.6F, 1));
   }

   protected boolean shouldExecute(Oм var1, Гл var2) {
      return var1.getRandom().nextInt(10) == 0 && this.func_220501_e(var2);
   }

   private boolean func_220502_c(ск var1) {
      return var1.getBrain().getMemory(кы.INTERACTION_TARGET).isPresent();
   }

   private ск func_220500_b(ск var1) {
      return ((List)var1.getBrain().getMemory(кы.VISIBLE_VILLAGER_BABIES).get())
         .stream()
         .filter(var2 -> this.func_220499_a(var1, var2))
         .findAny()
         .orElse((ск)null);
   }

   public вБ() {
      super(
         ImmutableMap.of(
            кы.VISIBLE_VILLAGER_BABIES, ро.VALUE_PRESENT, кы.WALK_TARGET, ро.VALUE_ABSENT, кы.LOOK_TARGET, ро.REGISTERED, кы.INTERACTION_TARGET, ро.REGISTERED
         )
      );
   }

   private ск func_220495_a(ск var1) {
      return (ск)var1.getBrain().getMemory(кы.INTERACTION_TARGET).get();
   }

   private Optional func_220497_b(Гл var1) {
      Map var2 = this.func_220505_c(var1);
      return var2.entrySet()
         .stream()
         .sorted(Comparator.comparingInt(Entry::getValue))
         .filter(var0 -> (Integer)var0.getValue() > 0 && (Integer)var0.getValue() <= 5)
         .map(Entry::getKey)
         .findFirst();
   }

   private boolean func_220501_e(Гл var1) {
      return var1.getBrain().hasMemory(кы.VISIBLE_VILLAGER_BABIES);
   }

   private Optional func_220510_a(Гл var1) {
      return this.func_220503_d(var1).stream().findAny();
   }
}
