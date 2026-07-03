package sg;

import java.lang.constant.Constable;
import java.util.function.Consumer;

enum 西й implements Constable, Comparable {
   西й[] $VALUES;
   Consumer field_220629_c;
   西й ORDERED;
   西й SHUFFLED;

   private 西й(Consumer var3) {
      this.field_220629_c = var3;
   }

   public void func_220628_a(к8 var1) {
      this.field_220629_c.accept(var1);
   }

   public static void юУ() {
      ORDERED = new 西й(var0 -> {
      });
      SHUFFLED = new 西й(к8::func_226309_a_);
      $VALUES = $values();
   }
}
