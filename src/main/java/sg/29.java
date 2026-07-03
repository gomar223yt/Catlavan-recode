package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Consumer;

public class 29 extends Юо implements Consumer {
   int field_220550_c;
   кы field_220548_a;
   int field_223018_e;
   float field_220549_b;
   int field_220551_d;

   private boolean func_220547_b(Oм var1, йИ var2, ъ5 var3) {
      return var3.getDimension() == var1.getDimensionKey() && var3.getPos().manhattanDistance(var2.getPosition()) <= this.field_220550_c;
   }

   private void func_225457_a(йИ var1, long var2) {
      ЭО var4 = var1.getBrain();
      var1.resetMemoryPoint(this.field_220548_a);
      var4.removeMemory(this.field_220548_a);
      var4.setMemory(кы.CANT_REACH_WALK_TARGET_SINCE, var2);
   }

   private boolean func_242303_a(Oм var1, ъ5 var2) {
      return var2.getDimension() != var1.getDimensionKey();
   }

   private boolean func_223017_a(Oм var1, йИ var2) {
      Optional var3 = var2.getBrain().getMemory(кы.CANT_REACH_WALK_TARGET_SINCE);
      return var3.isPresent() ? var1.getGameTime() - (Long)var3.get() > (long)this.field_223018_e : false;
   }

   public _9/* $VF was: 29*/(кы var1, float var2, int var3, int var4, int var5) {
      super(ImmutableMap.of(кы.CANT_REACH_WALK_TARGET_SINCE, ро.REGISTERED, кы.WALK_TARGET, ро.VALUE_ABSENT, var1, ро.VALUE_PRESENT));
      this.field_220548_a = var1;
      this.field_220549_b = var2;
      this.field_220550_c = var3;
      this.field_220551_d = var4;
      this.field_223018_e = var5;
   }

   private boolean func_242304_a(йИ var1, ъ5 var2) {
      return var2.getPos().manhattanDistance(var1.getPosition()) > this.field_220551_d;
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      ЭО var5 = var2.getBrain();
      var5.getMemory(this.field_220548_a).ifPresent(var6 -> {
         if (this.func_242303_a(var1, var6) || this.func_223017_a(var1, var2)) {
            this.func_225457_a(var2, var3);
         } else if (this.func_242304_a(var2, var6)) {
            Ды var7 = null;
            int var8 = 0;

            for (short var9 = 1000; var8 < 1000 && (var7 == null || this.func_242304_a(var2, ъ5.getPosition(var1.getDimensionKey(), new цМ(var7)))); var8++) {
               var7 = е7.findRandomTargetBlockTowards(var2, 15, 7, Ды.copyCenteredHorizontally(var6.getPos()));
            }

            if (var8 == 1000) {
               this.func_225457_a(var2, var3);
               return;
            }

            var5.setMemory(кы.WALK_TARGET, new lИ(var7, this.field_220549_b, this.field_220550_c));
         } else if (!this.func_220547_b(var1, var2, var6)) {
            var5.setMemory(кы.WALK_TARGET, new lИ(var6.getPos(), this.field_220549_b, this.field_220550_c));
         }
      });
   }
}
