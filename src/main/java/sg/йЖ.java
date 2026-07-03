package sg;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.util.Supplier;

public class йЖ extends Их implements сч {
   Map recipesByCategory = ImmutableMap.of();
   Logger field_241555_k_;
   List allRecipes = ImmutableList.of();

   public List getRecipes(Ы4 var1) {
      return this.recipesByCategory.getOrDefault(var1, Collections.emptyList());
   }

   public static void 必Е() {
      field_241555_k_ = LogManager.getLogger();
   }

   private static Map func_243201_b(Iterable var0) {
      HashMap var1 = Maps.newHashMap();
      HashBasedTable var2 = HashBasedTable.create();

      for (иЙ var4 : var0) {
         if (!var4.isDynamic()) {
            Ы4 var5 = getCategory(var4);
            String var6 = var4.getGroup();
            if (var6.isEmpty()) {
               var1.computeIfAbsent(var5, var0x -> Lists.newArrayList()).add(ImmutableList.of(var4));
            } else {
               Object var7 = (List)var2.get(var5, var6);
               if (var7 == null) {
                  var7 = Lists.newArrayList();
                  var2.put(var5, var6, var7);
                  var1.computeIfAbsent(var5, var0x -> Lists.newArrayList()).add(var7);
               }

               var7.add(var4);
            }
         }
      }

      return var1;
   }

   public void func_243196_a(Iterable var1) {
      Map var2 = func_243201_b(var1);
      HashMap var3 = Maps.newHashMap();
      Builder var4 = ImmutableList.builder();
      var2.forEach((var2x, var3x) -> {
         List var4x = var3.put(var2x, var3x.stream().map(ЧЯ::new).peek(var4::add).collect(ImmutableList.toImmutableList()));
      });
      Ы4.field_243235_w
         .forEach(
            (var1x, var2x) -> {
               List var3x = var3.put(
                  var1x,
                  var2x.stream().flatMap(var1xx -> ((List)var3.getOrDefault(var1xx, ImmutableList.of())).stream()).collect(ImmutableList.toImmutableList())
               );
            }
         );
      this.recipesByCategory = ImmutableMap.copyOf(var3);
      this.allRecipes = var4.build();
   }

   public List getRecipes() {
      return this.allRecipes;
   }

   private static Ы4 getCategory(иЙ var0) {
      lГ var1 = var0.getType();
      if (var1 == lГ.CRAFTING) {
         мЕ var2 = var0.getRecipeOutput();
         ЬШ var3 = var2.getItem().getGroup();
         if (var3 == ЬШ.BUILDING_BLOCKS) {
            return Ы4.CRAFTING_BUILDING_BLOCKS;
         } else if (var3 != ЬШ.TOOLS && var3 != ЬШ.COMBAT) {
            return var3 == ЬШ.REDSTONE ? Ы4.CRAFTING_REDSTONE : Ы4.CRAFTING_MISC;
         } else {
            return Ы4.CRAFTING_EQUIPMENT;
         }
      } else if (var1 == lГ.SMELTING) {
         if (var0.getRecipeOutput().getItem().isFood()) {
            return Ы4.FURNACE_FOOD;
         } else {
            return var0.getRecipeOutput().getItem() instanceof 8 ? Ы4.FURNACE_BLOCKS : Ы4.FURNACE_MISC;
         }
      } else if (var1 == lГ.BLASTING) {
         return var0.getRecipeOutput().getItem() instanceof 8 ? Ы4.BLAST_FURNACE_BLOCKS : Ы4.BLAST_FURNACE_MISC;
      } else if (var1 == lГ.SMOKING) {
         return Ы4.SMOKER_FOOD;
      } else if (var1 == lГ.STONECUTTING) {
         return Ы4.STONECUTTER;
      } else if (var1 == lГ.CAMPFIRE_COOKING) {
         return Ы4.CAMPFIRE;
      } else if (var1 == lГ.SMITHING) {
         return Ы4.SMITHING;
      } else {
         field_241555_k_.warn("Unknown recipe category: {}/{}", new Supplier[]{() -> 2У.RECIPE_TYPE.getKey(var0.getType()), var0::getId});
         return Ы4.UNKNOWN;
      }
   }
}
