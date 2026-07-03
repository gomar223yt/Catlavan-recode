package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import java.lang.constant.Constable;
import java.util.EnumMap;
import java.util.Map;

public final class г西 implements Constable, Comparable {
   Map field_242148_b;
   static Map field_242147_a;

   public void func_242161_b(6д var1) {
      for (АЭ var5 : АЭ.values()) {
         г西$西 var6 = (г西$西)this.field_242148_b.get(var5);
         if (var6 == null) {
            var1.writeBoolean(false);
            var1.writeBoolean(false);
         } else {
            var1.writeBoolean(var6.field_242162_a);
            var1.writeBoolean(var6.field_242163_b);
         }
      }
   }

   public static г西 func_242154_a(ЛЛ var0) {
      EnumMap var1 = Maps.newEnumMap(АЭ.class);
      field_242147_a.forEach((var2, var3) -> {
         boolean var4 = var0.getBoolean((String)var3.getFirst());
         boolean var5 = var0.getBoolean((String)var3.getSecond());
         var1.put(var2, new г西$西(var4, var5));
      });
      return new г西(var1);
   }

   public boolean func_242158_b(АЭ var1) {
      return ((г西$西)this.field_242148_b.get(var1)).field_242163_b;
   }

   public void func_242150_a(г西 var1) {
      this.field_242148_b.clear();

      for (АЭ var5 : АЭ.values()) {
         г西$西 var6 = (г西$西)var1.field_242148_b.get(var5);
         this.field_242148_b.put(var5, var6.func_242164_a());
      }
   }

   public г西 func_242149_a() {
      EnumMap var1 = Maps.newEnumMap(АЭ.class);

      for (АЭ var5 : АЭ.values()) {
         г西$西 var6 = (г西$西)this.field_242148_b.get(var5);
         var1.put(var5, var6.func_242164_a());
      }

      return new г西(var1);
   }

   @Override
   public int hashCode() {
      return this.field_242148_b.hashCode();
   }

   public static void эl() {
      field_242147_a = ImmutableMap.of(
         АЭ.CRAFTING,
         Pair.of("isGuiOpen", "isFilteringCraftable"),
         АЭ.FURNACE,
         Pair.of("isFurnaceGuiOpen", "isFurnaceFilteringCraftable"),
         АЭ.BLAST_FURNACE,
         Pair.of("isBlastingFurnaceGuiOpen", "isBlastingFurnaceFilteringCraftable"),
         АЭ.SMOKER,
         Pair.of("isSmokerGuiOpen", "isSmokerFilteringCraftable")
      );
   }

   public static г西 func_242157_a(6д var0) {
      EnumMap var1 = Maps.newEnumMap(АЭ.class);

      for (АЭ var5 : АЭ.values()) {
         boolean var6 = var0.readBoolean();
         boolean var7 = var0.readBoolean();
         var1.put(var5, new г西$西(var6, var7));
      }

      return new г西(var1);
   }

   public void func_242160_b(ЛЛ var1) {
      field_242147_a.forEach((var2, var3) -> {
         г西$西 var4 = (г西$西)this.field_242148_b.get(var2);
         var1.putBoolean((String)var3.getFirst(), var4.field_242162_a);
         var1.putBoolean((String)var3.getSecond(), var4.field_242163_b);
      });
   }

   public boolean func_242151_a(АЭ var1) {
      return ((г西$西)this.field_242148_b.get(var1)).field_242162_a;
   }

   public void func_242159_b(АЭ var1, boolean var2) {
      ((г西$西)this.field_242148_b.get(var1)).field_242163_b = var2;
   }

   public void func_242152_a(АЭ var1, boolean var2) {
      ((г西$西)this.field_242148_b.get(var1)).field_242162_a = var2;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof г西 && this.field_242148_b.equals(((г西)var1).field_242148_b);
   }

   public г西() {
      this((Map)诶У.make(Maps.newEnumMap(АЭ.class), var0 -> {
         for (АЭ var4 : АЭ.values()) {
            var0.put(var4, new г西$西(false, false));
         }
      }));
   }

   private г西(Map var1) {
      this.field_242148_b = var1;
   }
}
