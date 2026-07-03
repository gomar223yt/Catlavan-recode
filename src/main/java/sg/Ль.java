package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;

public class Ль implements ArgumentType {
   SimpleCommandExceptionType PATH_MALFORMED;
   Collection EXAMPLES;
   DynamicCommandExceptionType NOTHING_FOUND;

   private static String readTagName(StringReader var0) {
      int var1 = var0.getCursor();

      while (var0.canRead() && isSimpleNameChar(var0.peek())) {
         var0.skip();
      }

      if (var0.getCursor() == var1) {
         throw PATH_MALFORMED.createWithContext(var0);
      } else {
         return var0.getString().substring(var1, var0.getCursor());
      }
   }

   private static boolean isSimpleNameChar(char var0) {
      return var0 != ' ' && var0 != '"' && var0 != '[' && var0 != ']' && var0 != '.' && var0 != '{' && var0 != '}';
   }

   public й2 parse(StringReader var1) {
      ArrayList var2 = Lists.newArrayList();
      int var3 = var1.getCursor();
      Object2IntOpenHashMap var4 = new Object2IntOpenHashMap();
      boolean var5 = true;

      while (var1.canRead() && var1.peek() != ' ') {
         р4 var6 = func_218079_a(var1, var5);
         var2.add(var6);
         var4.put(var6, var1.getCursor() - var3);
         var5 = false;
         if (var1.canRead()) {
            char var7 = var1.peek();
            if (var7 != ' ' && var7 != '[' && var7 != '{') {
               var1.expect('.');
            }
         }
      }

      return new й2(var1.getString().substring(var3, var1.getCursor()), var2.toArray(new р4[0]), var4);
   }

   private static р4 func_218083_a(StringReader var0, String var1) {
      if (var0.canRead() && var0.peek() == '{') {
         ЛЛ var2 = new 1г(var0).readStruct();
         return new ЖС(var1, var2);
      } else {
         return new Щн(var1);
      }
   }

   public static й2 getNBTPath(CommandContext var0, String var1) {
      return (й2)var0.getArgument(var1, й2.class);
   }

   public static Ль nbtPath() {
      return new Ль();
   }

   private static р4 func_218079_a(StringReader var0, boolean var1) {
      switch (var0.peek()) {
         case '"':
            String var2 = var0.readString();
            return func_218083_a(var0, var2);
         case '[':
            var0.skip();
            char var3 = var0.peek();
            if (var3 == '{') {
               ЛЛ var7 = new 1г(var0).readStruct();
               var0.expect(']');
               return new 9щ(var7);
            } else {
               if (var3 == ']') {
                  var0.skip();
                  return ьХ.field_218067_a;
               }

               int var6 = var0.readInt();
               var0.expect(']');
               return new 必Н(var6);
            }
         case '{':
            if (!var1) {
               throw PATH_MALFORMED.createWithContext(var0);
            }

            ЛЛ var4 = new 1г(var0).readStruct();
            return new зг(var4);
         default:
            String var5 = readTagName(var0);
            return func_218083_a(var0, var5);
      }
   }

   public static void со() {
      EXAMPLES = Arrays.asList("foo", "foo.bar", "foo[0]", "[0]", "[]", "{foo=bar}");
      PATH_MALFORMED = new SimpleCommandExceptionType(new йа("arguments.nbtpath.node.invalid"));
      NOTHING_FOUND = new DynamicCommandExceptionType(var0 -> new йа("arguments.nbtpath.nothing_found", var0));
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   private static Predicate equalToCompoundPredicate(ЛЛ var0) {
      return var1 -> ЦР.areNBTEquals(var0, var1, true);
   }
}
