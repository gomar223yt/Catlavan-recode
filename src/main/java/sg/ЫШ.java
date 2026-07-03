package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.Arrays;
import java.util.Collection;

public class ЫШ implements ArgumentType {
   Collection field_218087_a;

   public 衣弟 parse(StringReader var1) {
      return new 1г(var1).readValue();
   }

   public static void д诶() {
      field_218087_a = Arrays.asList("0", "0b", "0l", "0.0", "\"foo\"", "{foo=bar}", "[0]");
   }

   private ЫШ() {
   }

   public static ЫШ func_218085_a() {
      return new ЫШ();
   }

   public Collection getExamples() {
      return field_218087_a;
   }

   public static 衣弟 func_218086_a(CommandContext var0, String var1) {
      return (衣弟)var0.getArgument(var1, 衣弟.class);
   }
}
