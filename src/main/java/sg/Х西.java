package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Predicate;

public class Х西 extends Юо implements Predicate {
   List field_220560_b = Lists.newArrayList();
   int field_220561_c;
   int field_220562_d;
   int field_220563_e;
   мЕ field_220559_a;

   private void func_220558_a(йИ var1) {
      var1.setItemStackToSlot(м2.MAINHAND, (мЕ)this.field_220560_b.get(0));
   }

   public void startExecuting(Oм var1, йИ var2, long var3) {
      super.startExecuting(var1, var2, var3);
      this.func_220557_c(var2);
      this.field_220561_c = 0;
      this.field_220562_d = 0;
      this.field_220563_e = 40;
   }

   public void updateTask(Oм var1, йИ var2, long var3) {
      ск var5 = this.func_220557_c(var2);
      this.func_220556_a(var5, var2);
      if (!this.field_220560_b.isEmpty()) {
         this.func_220553_d(var2);
      } else {
         var2.setItemStackToSlot(м2.MAINHAND, мЕ.EMPTY);
         this.field_220563_e = Math.min(this.field_220563_e, 40);
      }

      this.field_220563_e--;
   }

   public Х西(int var1, int var2) {
      super(ImmutableMap.of(кы.INTERACTION_TARGET, ро.VALUE_PRESENT), var1, var2);
   }

   public void resetTask(Oм var1, йИ var2, long var3) {
      super.resetTask(var1, var2, var3);
      var2.getBrain().removeMemory(кы.INTERACTION_TARGET);
      var2.setItemStackToSlot(м2.MAINHAND, мЕ.EMPTY);
      this.field_220559_a = null;
   }

   public boolean shouldExecute(Oм var1, йИ var2) {
      ЭО var3 = var2.getBrain();
      if (!var3.getMemory(кы.INTERACTION_TARGET).isPresent()) {
         return false;
      } else {
         ск var4 = (ск)var3.getMemory(кы.INTERACTION_TARGET).get();
         return var4.getType() == 1Х.PLAYER && var2.isAlive() && var4.isAlive() && !var2.isChild() && var2.getDistanceSq(var4) <= 17.0;
      }
   }

   public boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return this.shouldExecute(var1, var2) && this.field_220563_e > 0 && var2.getBrain().getMemory(кы.INTERACTION_TARGET).isPresent();
   }

   private void func_220553_d(йИ var1) {
      if (this.field_220560_b.size() >= 2 && ++this.field_220561_c >= 40) {
         this.field_220562_d++;
         this.field_220561_c = 0;
         if (this.field_220562_d > this.field_220560_b.size() - 1) {
            this.field_220562_d = 0;
         }

         var1.setItemStackToSlot(м2.MAINHAND, (мЕ)this.field_220560_b.get(this.field_220562_d));
      }
   }

   private ск func_220557_c(йИ var1) {
      ЭО var2 = var1.getBrain();
      ск var3 = (ск)var2.getMemory(кы.INTERACTION_TARGET).get();
      var2.setMemory(кы.LOOK_TARGET, new 90(var3, true));
      return var3;
   }

   private void func_220556_a(ск var1, йИ var2) {
      boolean var3 = false;
      мЕ var4 = var1.getHeldItemMainhand();
      if (this.field_220559_a == null || !мЕ.areItemsEqual(this.field_220559_a, var4)) {
         this.field_220559_a = var4;
         var3 = true;
         this.field_220560_b.clear();
      }

      if (var3 && !this.field_220559_a.isEmpty()) {
         this.func_220555_b(var2);
         if (!this.field_220560_b.isEmpty()) {
            this.field_220563_e = 900;
            this.func_220558_a(var2);
         }
      }
   }

   private boolean func_220554_a(зК var1) {
      return мЕ.areItemsEqual(this.field_220559_a, var1.getDiscountedBuyingStackFirst()) || мЕ.areItemsEqual(this.field_220559_a, var1.getBuyingStackSecond());
   }

   private void func_220555_b(йИ var1) {
      for (зК var3 : var1.getOffers()) {
         if (!var3.hasNoUsesLeft() && this.func_220554_a(var3)) {
            this.field_220560_b.add(var3.getSellingStack());
         }
      }
   }
}
