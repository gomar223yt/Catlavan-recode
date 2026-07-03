package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class Яъ implements ArgumentType {
   DynamicCommandExceptionType COMPONENT_INVALID;
   Collection EXAMPLES;

   public static Яъ component() {
      return new Яъ();
   }

   public щЖ parse(StringReader var1) {
      рЗ var2 = щЖ$西.getComponentFromReader(var1);
      if (var2 == null) {
         throw COMPONENT_INVALID.createWithContext(var1, "empty");
      } else {
         return var2;
      }
   }

   public static щЖ getComponent(CommandContext var0, String var1) {
      return (щЖ)var0.getArgument(var1, щЖ.class);
   }

   public static void пъ() {
      EXAMPLES = Arrays.asList("\"hello world\"", "\"\"", "\"{\"text\":\"hello world\"}", "[\"\"]");
      COMPONENT_INVALID = new DynamicCommandExceptionType(var0 -> new йа("argument.component.invalid", var0));
   }

   private Яъ() {
   }

   public Collection getExamples() {
      return EXAMPLES;
   }
}
