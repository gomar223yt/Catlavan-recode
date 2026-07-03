package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class 2l implements ArgumentType {
   DynamicCommandExceptionType ENTITY_UNKNOWN_TYPE;
   Collection EXAMPLES;

   public static до getEntityId(CommandContext var0, String var1) {
      return checkIfEntityExists((до)var0.getArgument(var1, до.class));
   }

   public static 2l entitySummon() {
      return new 2l();
   }

   public до parse(StringReader var1) {
      return checkIfEntityExists(до.read(var1));
   }

   private static до checkIfEntityExists(до var0) {
      2У.ENTITY_TYPE.getOptional(var0).filter(1Х::isSummonable).orElseThrow(() -> ENTITY_UNKNOWN_TYPE.create(var0));
      return var0;
   }

   public static void бк() {
      EXAMPLES = Arrays.asList("minecraft:pig", "cow");
      ENTITY_UNKNOWN_TYPE = new DynamicCommandExceptionType(var0 -> new йа("entity.notFound", var0));
   }

   public Collection getExamples() {
      return EXAMPLES;
   }
}
