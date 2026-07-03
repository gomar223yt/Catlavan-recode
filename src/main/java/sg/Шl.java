package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.FieldFinder;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.CompoundList.CompoundListType;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import java.util.List;
import java.util.function.Function;
import java.util.function.LongFunction;

public class Шl extends DataFix implements Function, it.unimi.dsi.fastutil.Function, LongFunction, Long2ObjectFunction {
   private static Type func_241314_b_(String var0, Type var1) {
      return DSL.and(DSL.optional(DSL.field(var0, var1)), DSL.remainderType());
   }

   private Dynamic func_241311_a_(Dynamic var1) {
      long var2 = var1.get("seed").asLong(0L);
      return new Dynamic(var1.getOps(), щп.func_241323_a_(var1, var2, щп.func_241322_a_(var1, var2), false));
   }

   private static Type func_241313_a_(String var0, Type var1, String var2, Type var3) {
      return DSL.and(DSL.optional(DSL.field(var0, var1)), DSL.optional(DSL.field(var2, var3)), DSL.remainderType());
   }

   private static Type func_241312_a_(String var0, Type var1) {
      return DSL.and(DSL.field(var0, var1), DSL.remainderType());
   }

   public Шl(Schema var1, boolean var2) {
      super(var1, var2);
   }

   protected TypeRewriteRule makeRule() {
      Schema var1 = this.getInputSchema();
      TaggedChoiceType var2 = new TaggedChoiceType(
         "type",
         DSL.string(),
         ImmutableMap.of(
            "minecraft:debug",
            DSL.remainderType(),
            "minecraft:flat",
            func_241314_b_(
               "settings", func_241313_a_("biome", var1.getType(7з.BIOME), "layers", DSL.list(func_241314_b_("block", var1.getType(7з.BLOCK_NAME))))
            ),
            "minecraft:noise",
            func_241313_a_(
               "biome_source",
               DSL.taggedChoiceType(
                  "type",
                  DSL.string(),
                  ImmutableMap.of(
                     "minecraft:fixed",
                     func_241312_a_("biome", var1.getType(7з.BIOME)),
                     "minecraft:multi_noise",
                     DSL.list(func_241312_a_("biome", var1.getType(7з.BIOME))),
                     "minecraft:checkerboard",
                     func_241312_a_("biomes", DSL.list(var1.getType(7з.BIOME))),
                     "minecraft:vanilla_layered",
                     DSL.remainderType(),
                     "minecraft:the_end",
                     DSL.remainderType()
                  )
               ),
               "settings",
               DSL.or(DSL.string(), func_241313_a_("default_block", var1.getType(7з.BLOCK_NAME), "default_fluid", var1.getType(7з.BLOCK_NAME)))
            )
         )
      );
      CompoundListType var3 = DSL.compoundList(СГ.func_233457_a_(), func_241312_a_("generator", var2));
      Type var4 = DSL.and(var3, DSL.remainderType());
      Type var5 = var1.getType(7з.WORLD_GEN_SETTINGS);
      FieldFinder var6 = new FieldFinder("dimensions", var4);
      if (!var5.findFieldType("dimensions").equals(var4)) {
         throw new IllegalStateException();
      } else {
         OpticFinder var7 = var3.finder();
         return this.fixTypeEverywhereTyped("MissingDimensionFix", var5, var4x -> var4x.updateTyped(var6, var4xx -> var4xx.updateTyped(var7, var3xxx -> {
                  if (!(var3xxx.getValue() instanceof List)) {
                     throw new IllegalStateException("List exptected");
                  } else if (((List)var3xxx.getValue()).isEmpty()) {
                     Dynamic var4xxx = (Dynamic)var4x.get(DSL.remainderFinder());
                     Dynamic var5x = this.func_241311_a_(var4xxx);
                     return (Typed)DataFixUtils.orElse(var3.readTyped(var5x).result().map(Pair::getFirst), var3xxx);
                  } else {
                     return var3xxx;
                  }
               })));
      }
   }
}
