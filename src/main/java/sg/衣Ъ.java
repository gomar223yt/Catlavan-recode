package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.Arrays;
import java.util.Collection;

public class 衣Ъ implements ArgumentType {
   Collection EXAMPLES;

   public static 衣Ъ message() {
      return new 衣Ъ();
   }

   public Ею parse(StringReader var1) {
      return Ею.parse(var1, true);
   }

   public static void чЙ() {
      EXAMPLES = Arrays.asList("Hello world!", "foo", "@e", "Hello @p :)");
   }

   public static щЖ getMessage(CommandContext var0, String var1) {
      return ((Ею)var0.getArgument(var1, Ею.class)).toComponent((Эп)var0.getSource(), ((Эп)var0.getSource()).hasPermissionLevel(2));
   }

   public Collection getExamples() {
      return EXAMPLES;
   }
}
