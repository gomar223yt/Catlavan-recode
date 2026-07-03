package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.Function;

public class ШК extends нз implements Function {
   Map field_211869_a;

   public ШК(Schema var1, boolean var2) {
      super(var1, var2, "Recipes renamening fix", var0 -> field_211869_a.getOrDefault(var0, var0));
   }

   public static void М9И() {
      field_211869_a = ImmutableMap.builder()
         .put("minecraft:acacia_bark", "minecraft:acacia_wood")
         .put("minecraft:birch_bark", "minecraft:birch_wood")
         .put("minecraft:dark_oak_bark", "minecraft:dark_oak_wood")
         .put("minecraft:jungle_bark", "minecraft:jungle_wood")
         .put("minecraft:oak_bark", "minecraft:oak_wood")
         .put("minecraft:spruce_bark", "minecraft:spruce_wood")
         .build();
   }
}
