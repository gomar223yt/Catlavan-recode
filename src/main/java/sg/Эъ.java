package sg;

import java.util.function.Consumer;
import java.util.function.Supplier;
import sg.Эъ.西;

public interface Эъ extends Consumer {
   void startTick();

   void startSection(Supplier var1);

   void startSection(String var1);

   void func_230035_c_(String var1);

   void func_230036_c_(Supplier var1);

   static Эъ func_233513_a_(Эъ var0, Эъ var1) {
      if (var0 == 衣ь.INSTANCE) {
         return var1;
      } else {
         return (Эъ)(var1 == 衣ь.INSTANCE ? var0 : new 西(var0, var1));
      }
   }

   void endSection();

   void endTick();

   void endStartSection(String var1);

   void endStartSection(Supplier var1);
}
