package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class ыХ implements ArgumentType {
   Collection field_242990_b;
   SimpleCommandExceptionType field_242989_a;

   public static void эЬ() {
      field_242990_b = Arrays.asList("0", "~", "~-5");
      field_242989_a = new SimpleCommandExceptionType(new йа("argument.angle.incomplete"));
   }

   public 弟ж parse(StringReader var1) {
      if (!var1.canRead()) {
         throw field_242989_a.createWithContext(var1);
      } else {
         boolean var2 = ЕО.isRelative(var1);
         float var3 = var1.canRead() && var1.peek() != ' ' ? var1.readFloat() : 0.0F;
         return new 弟ж(var3, var2);
      }
   }

   public static ыХ func_242991_a() {
      return new ыХ();
   }

   public static float func_242992_a(CommandContext var0, String var1) {
      return ((弟ж)var0.getArgument(var1, 弟ж.class)).func_242995_a((Эп)var0.getSource());
   }

   public Collection getExamples() {
      return field_242990_b;
   }
}
