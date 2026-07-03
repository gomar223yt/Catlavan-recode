package sg;

import com.mojang.brigadier.StringReader;

class Бц implements Х5$西 {
   public Еэ deserialize(уI var1, StringReader var2) {
      var2.expect(' ');
      МO var3 = new МO(var2, false).parse();
      мЕ var4 = new йП(var3.getItem(), var3.getNbt()).createStack(1, false);
      return new Еэ(var1, var4);
   }

   public Еэ read(уI var1, 6д var2) {
      return new Еэ(var1, var2.readItemStack());
   }
}
