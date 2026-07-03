package sg;

import catlavan.util.GlInfoProvider;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class 4п implements AutoCloseable {
   List field_241706_a_;
   List field_241707_b_;
   List field_241708_c_;

   private static String func_241711_a_(List var0, String var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Pattern var4 : var0) {
         Matcher var5 = var4.matcher(var1);

         while (var5.find()) {
            var2.add(var5.group());
         }
      }

      return String.join(", ", var2);
   }

   private _п/* $VF was: 4п*/(List var1, List var2, List var3) {
      this.field_241706_a_ = var1;
      this.field_241707_b_ = var2;
      this.field_241708_c_ = var3;
   }

   private ImmutableMap func_241709_a_() {
      Builder var1 = new Builder();
      String var2 = func_241711_a_(this.field_241706_a_, GlInfoProvider.getGlRenderer());
      if (!var2.isEmpty()) {
         var1.put("renderer", var2);
      }

      String var3 = func_241711_a_(this.field_241707_b_, GlInfoProvider.getGlVersion());
      if (!var3.isEmpty()) {
         var1.put("version", var3);
      }

      String var4 = func_241711_a_(this.field_241708_c_, GlInfoProvider.getGlVendor());
      if (!var4.isEmpty()) {
         var1.put("vendor", var4);
      }

      return var1.build();
   }
}
