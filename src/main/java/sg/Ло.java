package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class Ло {
   String field_244283_a;
   List field_244284_b;
   Int2IntFunction field_244285_c;

   private Ло(String var1, List var2, Int2IntFunction var3) {
      this.field_244283_a = var1;
      this.field_244284_b = ImmutableList.copyOf(var2);
      this.field_244285_c = var3;
   }

   public static Ло func_244290_a(эГ var0, Int2IntFunction var1, UnaryOperator var2) {
      StringBuilder var3 = new StringBuilder();
      ArrayList var4 = Lists.newArrayList();
      var0.getComponentWithStyle((var2x, var3x) -> {
         Я.func_238346_c_(var3x, var2x, (var2xx, var3xx, var4x) -> {
            var3.appendCodePoint(var4x);
            int var5 = Character.charCount(var4x);

            for (int var6 = 0; var6 < var5; var6++) {
               var4.add(var3xx);
            }

            return true;
         });
         return Optional.empty();
      }, 衣8.EMPTY);
      return new Ло(var2.apply(var3.toString()), var4, var1);
   }

   public String func_244286_a() {
      return this.field_244283_a;
   }

   public List func_244287_a(int var1, int var2, boolean var3) {
      if (var2 == 0) {
         return ImmutableList.of();
      } else {
         ArrayList var4 = Lists.newArrayList();
         衣8 var5 = (衣8)this.field_244284_b.get(var1);
         int var6 = var1;

         for (int var7 = 1; var7 < var2; var7++) {
            int var8 = var1 + var7;
            衣8 var9 = (衣8)this.field_244284_b.get(var8);
            if (!var9.equals(var5)) {
               String var10 = this.field_244283_a.substring(var6, var8);
               var4.add(var3 ? и诶.func_242246_b(var10, var5, this.field_244285_c) : и诶.fromString(var10, var5));
               var5 = var9;
               var6 = var8;
            }
         }

         if (var6 < var1 + var2) {
            String var11 = this.field_244283_a.substring(var6, var1 + var2);
            var4.add(var3 ? и诶.func_242246_b(var11, var5, this.field_244285_c) : и诶.fromString(var11, var5));
         }

         return (List)(var3 ? Lists.reverse(var4) : var4);
      }
   }
}
