package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class г必 implements Predicate {
   String name;
   static Map FORMATTING_TO_COLOR_MAP;
   Map NAME_TO_COLOR_MAP;
   int color;

   @Override
   public String toString() {
      return this.name != null ? this.name : this.getHex();
   }

   public static void _же/* $VF was: 4же*/() {
      FORMATTING_TO_COLOR_MAP = Stream.of(ж诶.values())
         .filter(ж诶::isColor)
         .collect(ImmutableMap.toImmutableMap(Function.identity(), var0 -> new г必(var0.getColor(), var0.getFriendlyName())));
      NAME_TO_COLOR_MAP = FORMATTING_TO_COLOR_MAP.values().stream().collect(ImmutableMap.toImmutableMap(var0 -> var0.name, Function.identity()));
   }

   public г必(int var1) {
      this.color = var1;
      this.name = null;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         г必 var2 = (г必)var1;
         return this.color == var2.color;
      } else {
         return false;
      }
   }

   public int getColor() {
      return this.color;
   }

   public static г必 fromHex(String var0) {
      if (var0.startsWith("#")) {
         int var1 = Integer.parseInt(var0.substring(1), 16);
         return fromInt(var1);
      } else {
         return (г必)NAME_TO_COLOR_MAP.get(var0);
      }
   }

   private г必(int var1, String var2) {
      this.color = var1;
      this.name = var2;
   }

   public String getHex() {
      return String.format("#%06X", this.color);
   }

   public static г必 fromInt(int var0) {
      return new г必(var0);
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.color, this.name);
   }

   public String getName() {
      return this.name != null ? this.name : this.getHex();
   }

   public static г必 fromTextFormatting(ж诶 var0) {
      return (г必)FORMATTING_TO_COLOR_MAP.get(var0);
   }
}
