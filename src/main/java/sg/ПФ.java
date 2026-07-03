package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.function.BiFunction;

public class ПФ implements BiFunction {
   Map field_219828_a;

   public static void ып() {
      field_219828_a = ImmutableMap.builder()
         .put("minecraft:cactus_green", "minecraft:green_dye")
         .put("minecraft:rose_red", "minecraft:red_dye")
         .put("minecraft:dandelion_yellow", "minecraft:yellow_dye")
         .build();
   }
}
