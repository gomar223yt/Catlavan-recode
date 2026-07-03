package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class бХ implements и诶 {
   static и诶 field_238502_a_;

   private static String func_238504_a_(String var0) {
      return 西ж.getInstance().gameSettings.chatColor ? var0 : ж诶.getTextWithoutFormattingCodes(var0);
   }

   public static List func_238505_a_(эГ var0, int var1, бщ var2) {
      Хю var3 = new Хю();
      var0.getComponentWithStyle((var1x, var2x) -> {
         var3.func_238155_a_(эГ.func_240653_a_(func_238504_a_(var2x), var1x));
         return Optional.empty();
      }, 衣8.EMPTY);
      ArrayList var4 = Lists.newArrayList();
      var2.getCharacterManager().func_243242_a(var3.func_238156_b_(), var1, 衣8.EMPTY, (var1x, var2x) -> {
         и诶 var3x = ЖЦ.getInstance().func_241870_a(var1x);
         var4.add(var2x ? и诶.func_242234_a(field_238502_a_, var3x) : var3x);
      });
      return var4.isEmpty() ? Lists.newArrayList(new и诶[]{и诶.field_242232_a}) : var4;
   }

   public static void Э3() {
      field_238502_a_ = и诶.fromCodePoint(32, 衣8.EMPTY);
   }
}
