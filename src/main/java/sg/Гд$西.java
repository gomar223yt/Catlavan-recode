package sg;

import java.util.Spliterator;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;

class Гд$西 extends AbstractSpliterator implements Spliterator {
   и衣 field_218394_a;
   int val$p_218168_0_;
   int val$p_218168_1_;
   int val$p_218168_2_;
   int val$p_218168_3_;
   int val$p_218168_4_;
   int val$p_218168_5_;

   @Override
   public boolean tryAdvance(Consumer var1) {
      if (this.field_218394_a.hasNext()) {
         var1.accept(new Гд(this.field_218394_a.getX(), this.field_218394_a.getY(), this.field_218394_a.getZ()));
         return true;
      } else {
         return false;
      }
   }

   Гд$西(long var1, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.val$p_218168_0_ = var4;
      this.val$p_218168_1_ = var5;
      this.val$p_218168_2_ = var6;
      this.val$p_218168_3_ = var7;
      this.val$p_218168_4_ = var8;
      this.val$p_218168_5_ = var9;
      super(var1, var3);
      this.field_218394_a = new и衣(
         this.val$p_218168_0_, this.val$p_218168_1_, this.val$p_218168_2_, this.val$p_218168_3_, this.val$p_218168_4_, this.val$p_218168_5_
      );
   }
}
