package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.serialization.Dynamic;
import java.util.Optional;
import java.util.function.BiFunction;

public class А西 extends DataFix implements BiFunction {
   int[] field_223004_a;

   public static int func_223001_a(int var0) {
      return field_223004_a[УХ.clamp(var0 - 1, 0, field_223004_a.length - 1)];
   }

   public А西(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private static Typed func_223003_a(Typed var0, int var1) {
      return var0.update(DSL.remainderFinder(), var1x -> var1x.update("VillagerData", var1xx -> var1xx.set("level", var1xx.createInt(var1))));
   }

   public TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getChoiceType(7з.ENTITY, "minecraft:villager");
      OpticFinder var2 = DSL.namedChoice("minecraft:villager", var1);
      OpticFinder var3 = var1.findField("Offers");
      Type var4 = var3.type();
      OpticFinder var5 = var4.findField("Recipes");
      ListType var6 = (ListType)var5.type();
      OpticFinder var7 = var6.getElement().finder();
      return this.fixTypeEverywhereTyped(
         "Villager level and xp rebuild",
         this.getInputSchema().getType(7з.ENTITY),
         var5x -> var5x.updateTyped(
               var2,
               var1,
               var3xx -> {
                  Dynamic var4xx = (Dynamic)var3xx.get(DSL.remainderFinder());
                  int var5xx = var4xx.get("VillagerData").get("level").asInt(0);
                  Typed var6x = var3xx;
                  if (var5xx == 0 || var5xx == 1) {
                     int var7x = var3xx.getOptionalTyped(var3)
                        .flatMap(var1xxx -> var1xxx.getOptionalTyped(var5))
                        .map(var1xxx -> var1xxx.getAllTyped(var7).size())
                        .orElse(0);
                     var5xx = УХ.clamp(var7x / 2, 1, 5);
                     if (var5xx > 1) {
                        var6x = func_223003_a(var3xx, var5xx);
                     }
                  }

                  Optional var8 = var4xx.get("Xp").asNumber().result();
                  if (!var8.isPresent()) {
                     var6x = func_222994_b(var6x, var5xx);
                  }

                  return var6x;
               }
            )
      );
   }

   public static void н必() {
      field_223004_a = new int[]{0, 10, 50, 100, 150};
   }

   private static Typed func_222994_b(Typed var0, int var1) {
      int var2 = func_223001_a(var1);
      return var0.update(DSL.remainderFinder(), var1x -> var1x.set("Xp", var1x.createInt(var2)));
   }
}
