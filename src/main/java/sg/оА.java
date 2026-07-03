package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class оА implements ArgumentType {
   static Collection field_218093_a;
   SimpleCommandExceptionType field_218094_b;
   DynamicCommandExceptionType field_218095_c;
   Object2IntMap field_218096_d;

   public Collection getExamples() {
      return field_218093_a;
   }

   public static void УБ() {
      field_218093_a = Arrays.asList("0d", "0s", "0t", "0");
      field_218094_b = new SimpleCommandExceptionType(new йа("argument.time.invalid_unit"));
      field_218095_c = new DynamicCommandExceptionType(var0 -> new йа("argument.time.invalid_tick_count", var0));
      field_218096_d = new Object2IntOpenHashMap();
      field_218096_d.put("d", 24000);
      field_218096_d.put("s", 20);
      field_218096_d.put("t", 1);
      field_218096_d.put("", 1);
   }

   public Integer parse(StringReader var1) {
      float var2 = var1.readFloat();
      String var3 = var1.readUnquotedString();
      int var4 = field_218096_d.getOrDefault(var3, 0);
      if (var4 == 0) {
         throw field_218094_b.create();
      } else {
         int var5 = Math.round(var2 * (float)var4);
         if (var5 < 0) {
            throw field_218095_c.create(var5);
         } else {
            return var5;
         }
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getRemaining());
      var3.readFloat();
      return Фя.suggest(field_218096_d.keySet(), var2.createOffset(var2.getStart() + var3.getCursor()));
   }

   public static оА func_218091_a() {
      return new оА();
   }
}
