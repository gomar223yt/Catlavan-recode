package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Supplier;

public class ЪЩ implements Supplier {
   static 8Й field_244092_b;
   мд field_244091_a;

   public static 8Й func_244093_a() {
      Чи.func_236258_a_();
      09.func_244089_a();
      с_.func_244194_a();
      return field_244092_b;
   }

   public static 8Й func_244094_a(8Й var0) {
      return (8Й)кЯ.register(кЯ.JIGSAW_POOL, var0.getName(), var0);
   }

   public static void н衣6() {
      field_244091_a = мд.getOrCreateKey(2У.JIGSAW_POOL_KEY, new до("empty"));
      field_244092_b = func_244094_a(new 8Й(field_244091_a.getLocation(), field_244091_a.getLocation(), ImmutableList.of(), _诶.RIGID));
      func_244093_a();
   }
}
