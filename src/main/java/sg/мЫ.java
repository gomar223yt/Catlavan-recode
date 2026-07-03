package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.Arrays;
import java.util.Collection;

public class мЫ implements ArgumentType {
   Collection EXAMPLES;

   private мЫ() {
   }

   public static ЛЛ getNbt(CommandContext var0, String var1) {
      return (ЛЛ)var0.getArgument(var1, ЛЛ.class);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public ЛЛ parse(StringReader var1) {
      return new 1г(var1).readStruct();
   }

   public static мЫ nbt() {
      return new мЫ();
   }

   public static void _I/* $VF was: 1I*/() {
      EXAMPLES = Arrays.asList("{}", "{foo=bar}");
   }
}
