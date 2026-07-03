package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class аю extends СГ implements BiFunction {
   public void registerTypes(Schema var1, Map var2, Map var3) {
      super.registerTypes(var1, var2, var3);
      var1.registerType(
         false,
         7з.WORLD_GEN_SETTINGS,
         () -> DSL.fields(
               "dimensions",
               DSL.compoundList(
                  DSL.constType(func_233457_a_()),
                  DSL.fields(
                     "generator",
                     DSL.taggedChoiceLazy(
                        "type",
                        DSL.string(),
                        ImmutableMap.of(
                           "minecraft:debug",
                           DSL::remainder,
                           "minecraft:flat",
                           (Supplier<TypeTemplate>)() -> DSL.optionalFields(
                                 "settings",
                                 DSL.optionalFields("biome", 7з.BIOME.in(var1), "layers", DSL.list(DSL.optionalFields("block", 7з.BLOCK_NAME.in(var1))))
                              ),
                           "minecraft:noise",
                           (Supplier<TypeTemplate>)() -> DSL.optionalFields(
                                 "biome_source",
                                 DSL.taggedChoiceLazy(
                                    "type",
                                    DSL.string(),
                                    ImmutableMap.of(
                                       "minecraft:fixed",
                                       (Supplier<TypeTemplate>)() -> DSL.fields("biome", 7з.BIOME.in(var1)),
                                       "minecraft:multi_noise",
                                       (Supplier<TypeTemplate>)() -> DSL.list(DSL.fields("biome", 7з.BIOME.in(var1))),
                                       "minecraft:checkerboard",
                                       (Supplier<TypeTemplate>)() -> DSL.fields("biomes", DSL.list(7з.BIOME.in(var1))),
                                       "minecraft:vanilla_layered",
                                       DSL::remainder,
                                       "minecraft:the_end",
                                       DSL::remainder
                                    )
                                 ),
                                 "settings",
                                 DSL.or(
                                    DSL.constType(DSL.string()),
                                    DSL.optionalFields("default_block", 7з.BLOCK_NAME.in(var1), "default_fluid", 7з.BLOCK_NAME.in(var1))
                                 )
                              )
                        )
                     )
                  )
               )
            )
      );
   }

   public аю(int var1, Schema var2) {
      super(var1, var2);
   }
}
