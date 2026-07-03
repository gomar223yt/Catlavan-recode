package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.List;

public interface Ь0 extends Constable, Comparable {
   Ь0 field_243257_a;

   int func_241862_a();

   int func_241863_a(MatrixStack var1, int var2, int var3);

   int func_241866_c(MatrixStack var1, int var2, int var3, int var4, int var5);

   static Ь0 func_243259_a(бщ var0, эГ var1, int var2, int var3) {
      return func_243262_b(
         var0,
         var0.trimStringToWidth(var1, var2)
            .stream()
            .limit((long)var3)
            .map(var1x -> new тй(var1x, var0.func_243245_a(var1x)))
            .collect(ImmutableList.toImmutableList())
      );
   }

   static Ь0 func_243260_a(бщ var0, щЖ... var1) {
      return func_243262_b(
         var0, Arrays.stream(var1).map(щЖ::func_241878_f).map(var1x -> new тй(var1x, var0.func_243245_a(var1x))).collect(ImmutableList.toImmutableList())
      );
   }

   int func_241864_a(MatrixStack var1, int var2, int var3, int var4, int var5);

   static Ь0 func_243262_b(бщ var0, List var1) {
      return (Ь0)(var1.isEmpty() ? field_243257_a : new ол(var1, var0));
   }

   static Ь0 func_243258_a(бщ var0, эГ var1, int var2) {
      return func_243262_b(
         var0, var0.trimStringToWidth(var1, var2).stream().map(var1x -> new тй(var1x, var0.func_243245_a(var1x))).collect(ImmutableList.toImmutableList())
      );
   }

   int func_241865_b(MatrixStack var1, int var2, int var3, int var4, int var5);

   static void O2() {
      field_243257_a = new РЯ();
   }
}
