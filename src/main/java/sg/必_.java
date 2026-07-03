package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.datafixers.util.Pair;
import java.util.Arrays;
import java.util.Collection;

public class 必_ implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType FUNCTION_UNKNOWN_TAG;
   DynamicCommandExceptionType FUNCTION_UNKNOWN;

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static Pair func_218110_b(CommandContext var0, String var1) {
      return ((цЬ)var0.getArgument(var1, цЬ.class)).func_218102_b(var0);
   }

   private static тЖ func_218108_c(CommandContext var0, до var1) {
      return (тЖ)((Эп)var0.getSource()).getServer().getFunctionManager().get(var1).orElseThrow(() -> FUNCTION_UNKNOWN.create(var1.toString()));
   }

   public static 必_ function() {
      return new 必_();
   }

   public цЬ parse(StringReader var1) {
      if (var1.canRead() && var1.peek() == '#') {
         var1.skip();
         до var3 = до.read(var1);
         return new ы3(this, var3);
      } else {
         до var2 = до.read(var1);
         return new Йю(this, var2);
      }
   }

   public static void Гш() {
      EXAMPLES = Arrays.asList("foo", "foo:bar", "#foo");
      FUNCTION_UNKNOWN_TAG = new DynamicCommandExceptionType(var0 -> new йа("arguments.function.tag.unknown", var0));
      FUNCTION_UNKNOWN = new DynamicCommandExceptionType(var0 -> new йа("arguments.function.unknown", var0));
   }

   public static Collection getFunctions(CommandContext var0, String var1) {
      return ((цЬ)var0.getArgument(var1, цЬ.class)).create(var0);
   }

   private static еъ func_218111_d(CommandContext var0, до var1) {
      еъ var2 = ((Эп)var0.getSource()).getServer().getFunctionManager().getFunctionTag(var1);
      if (var2 == null) {
         throw FUNCTION_UNKNOWN_TAG.create(var1.toString());
      } else {
         return var2;
      }
   }
}
