package sg;

import com.google.common.collect.Maps;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class й衣 implements ArgumentType {
   Map KNOWN_SLOTS;
   DynamicCommandExceptionType SLOT_UNKNOWN;
   Collection EXAMPLES;

   public Integer parse(StringReader var1) {
      String var2 = var1.readUnquotedString();
      if (!KNOWN_SLOTS.containsKey(var2)) {
         throw SLOT_UNKNOWN.create(var2);
      } else {
         return (Integer)KNOWN_SLOTS.get(var2);
      }
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggest(KNOWN_SLOTS.keySet(), var2);
   }

   public static й衣 slot() {
      return new й衣();
   }

   public static int getSlot(CommandContext var0, String var1) {
      return (Integer)var0.getArgument(var1, Integer.class);
   }

   public static void ЖЧ() {
      EXAMPLES = Arrays.asList("container.5", "12", "weapon");
      SLOT_UNKNOWN = new DynamicCommandExceptionType(var0 -> new йа("slot.unknown", var0));
      KNOWN_SLOTS = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         for (int var1 = 0; var1 < 54; var1++) {
            var0.put("container." + var1, var1);
         }

         for (int var2 = 0; var2 < 9; var2++) {
            var0.put("hotbar." + var2, var2);
         }

         for (int var3 = 0; var3 < 27; var3++) {
            var0.put("inventory." + var3, 9 + var3);
         }

         for (int var4 = 0; var4 < 27; var4++) {
            var0.put("enderchest." + var4, 200 + var4);
         }

         for (int var5 = 0; var5 < 8; var5++) {
            var0.put("villager." + var5, 300 + var5);
         }

         for (int var6 = 0; var6 < 15; var6++) {
            var0.put("horse." + var6, 500 + var6);
         }

         var0.put("weapon", 98);
         var0.put("weapon.mainhand", 98);
         var0.put("weapon.offhand", 99);
         var0.put("armor.head", 100 + м2.HEAD.getIndex());
         var0.put("armor.chest", 100 + м2.CHEST.getIndex());
         var0.put("armor.legs", 100 + м2.LEGS.getIndex());
         var0.put("armor.feet", 100 + м2.FEET.getIndex());
         var0.put("horse.saddle", 400);
         var0.put("horse.armor", 401);
         var0.put("horse.chest", 499);
      });
   }
}
