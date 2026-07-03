package sg;

import java.util.function.Consumer;

public class тБ extends l4 implements Шс {
   еъ tag;
   boolean expand;

   @Override
   public void func_216154_a(Consumer var1, 9O var2) {
      this.tag.getAllElements().forEach(var1x -> var1.accept(new мЕ(var1x)));
   }

   private тБ(еъ var1, boolean var2, int var3, int var4, _Ъ[] var5, Р西[] var6) {
      super(var3, var4, var5, var6);
      this.tag = var1;
      this.expand = var2;
   }

   public Ия func_230420_a_() {
      return йы.TAG;
   }

   @Override
   public boolean expand(9O var1, Consumer var2) {
      return this.expand ? this.generateLoot(var1, var2) : super.expand(var1, var2);
   }

   private boolean generateLoot(9O var1, Consumer var2) {
      if (!this.test(var1)) {
         return false;
      } else {
         for (ф9 var4 : this.tag.getAllElements()) {
            var2.accept(new нж(this, var4));
         }

         return true;
      }
   }

   public static Ям getBuilder(еъ var0) {
      return builder((var1, var2, var3, var4) -> new тБ(var0, true, var1, var2, var3, var4));
   }
}
