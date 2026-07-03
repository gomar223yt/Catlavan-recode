package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.Arrays;
import java.util.Collection;

public class ы2 implements ArgumentType, ьН {
   Collection EXAMPLES;

   public static еу getIntRange(CommandContext var0, String var1) {
      return (еу)var0.getArgument(var1, еу.class);
   }

   public еу parse(StringReader var1) {
      return еу.fromReader(var1);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void ц7ъ() {
      EXAMPLES = Arrays.asList("0..5", "0", "-5", "-100..", "..100");
   }
}
