package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.Arrays;
import java.util.Collection;

public class _Н implements ArgumentType, ьН {
   public static void ы弟() {
      EXAMPLES = Arrays.asList("0..5.2", "0", "-5.4", "-100.76..", "..100");
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public ЯЫ parse(StringReader var1) {
      return ЯЫ.fromReader(var1);
   }
}
