package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.serialization.Codec;
import java.util.function.Function;

public class цт extends сБ implements Function {
   цт INSTANCE;
   Codec field_237085_a_;

   public static void _1/* $VF was: 91*/() {
      INSTANCE = new цт();
      field_237085_a_ = Codec.unit(() -> INSTANCE);
   }

   private цт() {
   }

   @Override
   protected ИФ getType() {
      return ИФ.JIGSAW_REPLACEMENT;
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      йщ var7 = var5.state;
      if (var7.isIn(Рщ.JIGSAW)) {
         String var8 = var5.nbt.getString("final_state");
         Фг var9 = new Фг(new StringReader(var8), false);
         var9.parse(true);
         return var9.getState().isIn(Рщ.STRUCTURE_VOID) ? null : new 9П$И(var5.pos, var9.getState(), (ЛЛ)null);
      } else {
         return var5;
      }
   }
}
