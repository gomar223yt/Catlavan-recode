package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class цФ extends Юо {
   ЖР field_242292_b;
   int field_242293_c;

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      жИ var3 = (жИ)var2.getBrain().getMemory(кы.PATH).get();
      if (!var3.func_242945_b() && !var3.isFinished()) {
         if (!Objects.equals(this.field_242292_b, var3.func_237225_h_())) {
            this.field_242293_c = 20;
            return true;
         } else {
            if (this.field_242293_c > 0) {
               this.field_242293_c--;
            }

            return this.field_242293_c == 0;
         }
      } else {
         return false;
      }
   }

   private static boolean func_242295_a(Oм var0, ск var1, цМ var2) {
      ЭО var3 = var1.getBrain();
      return !var3.hasMemory(кы.MOBS)
         ? false
         : ((List)var3.getMemory(кы.MOBS).get())
            .stream()
            .filter(var1x -> var1x.getType() == var1.getType())
            .filter(var1x -> var2.withinDistance(var1x.getPositionVec(), 2.0))
            .anyMatch(var2x -> func_242300_b(var0, var2x, var2));
   }

   private void func_242301_c(Oм var1, ск var2, цМ var3) {
      ЭО var4 = var2.getBrain();
      ъ5 var5 = ъ5.getPosition(var1.getDimensionKey(), var3);
      if (var4.getMemory(кы.OPENED_DOORS).isPresent()) {
         ((Set)var4.getMemory(кы.OPENED_DOORS).get()).add(var5);
      } else {
         var4.setMemory(кы.OPENED_DOORS, Sets.newHashSet(new ъ5[]{var5}));
      }
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      жИ var5 = (жИ)var2.getBrain().getMemory(кы.PATH).get();
      this.field_242292_b = var5.func_237225_h_();
      ЖР var6 = var5.func_242950_i();
      ЖР var7 = var5.func_237225_h_();
      цМ var8 = var6.func_224759_a();
      йщ var9 = var1.getBlockState(var8);
      if (var9.isIn(Еи.WOODEN_DOORS)) {
         Г必 var10 = (Г必)var9.getBlock();
         if (!var10.isOpen(var9)) {
            var10.openDoor(var1, var9, var8, true);
         }

         this.func_242301_c(var1, var2, var8);
      }

      цМ var13 = var7.func_224759_a();
      йщ var11 = var1.getBlockState(var13);
      if (var11.isIn(Еи.WOODEN_DOORS)) {
         Г必 var12 = (Г必)var11.getBlock();
         if (!var12.isOpen(var11)) {
            var12.openDoor(var1, var11, var13, true);
            this.func_242301_c(var1, var2, var13);
         }
      }

      func_242294_a(var1, var2, var6, var7);
   }

   private static boolean func_242300_b(Oм var0, ск var1, цМ var2) {
      if (!var1.getBrain().hasMemory(кы.PATH)) {
         return false;
      } else {
         жИ var3 = (жИ)var1.getBrain().getMemory(кы.PATH).get();
         if (var3.isFinished()) {
            return false;
         } else {
            ЖР var4 = var3.func_242950_i();
            if (var4 == null) {
               return false;
            } else {
               ЖР var5 = var3.func_237225_h_();
               return var2.equals(var4.func_224759_a()) || var2.equals(var5.func_224759_a());
            }
         }
      }
   }

   public static void func_242294_a(Oм var0, ск var1, ЖР var2, ЖР var3) {
      ЭО var4 = var1.getBrain();
      if (var4.hasMemory(кы.OPENED_DOORS)) {
         Iterator var5 = ((Set)var4.getMemory(кы.OPENED_DOORS).get()).iterator();

         while (var5.hasNext()) {
            ъ5 var6 = (ъ5)var5.next();
            цМ var7 = var6.getPos();
            if ((var2 == null || !var2.func_224759_a().equals(var7)) && (var3 == null || !var3.func_224759_a().equals(var7))) {
               if (func_242296_a(var0, var1, var6)) {
                  var5.remove();
               } else {
                  йщ var8 = var0.getBlockState(var7);
                  if (!var8.isIn(Еи.WOODEN_DOORS)) {
                     var5.remove();
                  } else {
                     Г必 var9 = (Г必)var8.getBlock();
                     if (!var9.isOpen(var8)) {
                        var5.remove();
                     } else if (func_242295_a(var0, var1, var7)) {
                        var5.remove();
                     } else {
                        var9.openDoor(var0, var8, var7, false);
                        var5.remove();
                     }
                  }
               }
            }
         }
      }
   }

   public цФ() {
      super(ImmutableMap.of(кы.PATH, ро.VALUE_PRESENT, кы.OPENED_DOORS, ро.REGISTERED));
   }

   private static boolean func_242296_a(Oм var0, ск var1, ъ5 var2) {
      return var2.getDimension() != var0.getDimensionKey() || !var2.getPos().withinDistance(var1.getPositionVec(), 2.0);
   }
}
