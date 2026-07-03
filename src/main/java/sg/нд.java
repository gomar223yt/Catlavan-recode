package sg;

import java.util.function.Consumer;

public class нд extends l4 implements Шс {
   ф9 item;

   public static Ям builder(Ж弟 var0) {
      return builder((var1, var2, var3, var4) -> new нд(var0.asItem(), var1, var2, var3, var4));
   }

   public Ия func_230420_a_() {
      return йы.ITEM;
   }

   @Override
   public void func_216154_a(Consumer var1, 9O var2) {
      var1.accept(new мЕ(this.item));
   }

   private нд(ф9 var1, int var2, int var3, _Ъ[] var4, Р西[] var5) {
      super(var2, var3, var4, var5);
      this.item = var1;
   }
}
