package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class хЫ implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType PARTICLE_NOT_FOUND;

   public static Х5 parseParticle(StringReader var0) {
      до var1 = до.read(var0);
      уI var2 = (уI)2У.PARTICLE_TYPE.getOptional(var1).orElseThrow(() -> PARTICLE_NOT_FOUND.create(var1));
      return deserializeParticle(var0, var2);
   }

   public static хЫ particle() {
      return new хЫ();
   }

   public static void Сц() {
      EXAMPLES = Arrays.asList("foo", "foo:bar", "particle with options");
      PARTICLE_NOT_FOUND = new DynamicCommandExceptionType(var0 -> new йа("particle.notFound", var0));
   }

   private static Х5 deserializeParticle(StringReader var0, уI var1) {
      return var1.getDeserializer().deserialize(var1, var0);
   }

   public Х5 parse(StringReader var1) {
      return parseParticle(var1);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggestIterable(2У.PARTICLE_TYPE.keySet(), var2);
   }

   public static Х5 getParticle(CommandContext var0, String var1) {
      return (Х5)var0.getArgument(var1, Х5.class);
   }
}
