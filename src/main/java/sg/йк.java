package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class йк implements ArgumentType {
   static Collection EXAMPLES;
   SimpleCommandExceptionType ROTATION_INCOMPLETE;

   public static и2 getRotation(CommandContext var0, String var1) {
      return (и2)var0.getArgument(var1, и2.class);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public и2 parse(StringReader var1) {
      int var2 = var1.getCursor();
      if (!var1.canRead()) {
         throw ROTATION_INCOMPLETE.createWithContext(var1);
      } else {
         ЕО var3 = ЕО.parseDouble(var1, false);
         if (var1.canRead() && var1.peek() == ' ') {
            var1.skip();
            ЕО var4 = ЕО.parseDouble(var1, false);
            return new 西А(var4, var3, new ЕО(true, 0.0));
         } else {
            var1.setCursor(var2);
            throw ROTATION_INCOMPLETE.createWithContext(var1);
         }
      }
   }

   public static void _西/* $VF was: 6西*/() {
      EXAMPLES = Arrays.asList("0 0", "~ ~", "~-5 ~5");
      ROTATION_INCOMPLETE = new SimpleCommandExceptionType(new йа("argument.rotation.incomplete"));
   }

   public static йк rotation() {
      return new йк();
   }
}
