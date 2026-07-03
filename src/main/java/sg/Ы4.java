package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Map;

public enum Ы4 implements Constable, Comparable {
   Ы4[] $VALUES;
   List icons;
   List field_243234_v;
   List field_243233_u;
   List field_243232_t;
   List field_243231_s;
   Ы4 CRAFTING_SEARCH;
   Ы4 CRAFTING_BUILDING_BLOCKS;
   Ы4 CRAFTING_REDSTONE;
   Ы4 CRAFTING_EQUIPMENT;
   Ы4 CRAFTING_MISC;
   Ы4 FURNACE_SEARCH;
   Ы4 FURNACE_FOOD;
   Ы4 FURNACE_BLOCKS;
   Ы4 FURNACE_MISC;
   Ы4 BLAST_FURNACE_SEARCH;
   Ы4 BLAST_FURNACE_BLOCKS;
   Ы4 BLAST_FURNACE_MISC;
   Ы4 SMOKER_SEARCH;
   Ы4 SMOKER_FOOD;
   Ы4 STONECUTTER;
   Ы4 SMITHING;
   Ы4 CAMPFIRE;
   Ы4 UNKNOWN;
   Map field_243235_w;

   private Ы4(мЕ... var3) {
      this.icons = ImmutableList.copyOf(var3);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List func_243236_a(АЭ var0) {
      switch (вл.$SwitchMap$net$minecraft$item$crafting$RecipeBookCategory[var0.ordinal()]) {
         case 1:
            return field_243234_v;
         case 2:
            return field_243233_u;
         case 3:
            return field_243232_t;
         case 4:
            return field_243231_s;
         default:
            return ImmutableList.of();
      }
   }

   public List getIcons() {
      return this.icons;
   }

   public static void РРУ() {
      CRAFTING_SEARCH = new Ы4(new мЕ(оТ.COMPASS));
      CRAFTING_BUILDING_BLOCKS = new Ы4(new мЕ(Рщ.BRICKS));
      CRAFTING_REDSTONE = new Ы4(new мЕ(оТ.REDSTONE));
      CRAFTING_EQUIPMENT = new Ы4(new мЕ(оТ.IRON_AXE), new мЕ(оТ.GOLDEN_SWORD));
      CRAFTING_MISC = new Ы4(new мЕ(оТ.LAVA_BUCKET), new мЕ(оТ.APPLE));
      FURNACE_SEARCH = new Ы4(new мЕ(оТ.COMPASS));
      FURNACE_FOOD = new Ы4(new мЕ(оТ.PORKCHOP));
      FURNACE_BLOCKS = new Ы4(new мЕ(Рщ.STONE));
      FURNACE_MISC = new Ы4(new мЕ(оТ.LAVA_BUCKET), new мЕ(оТ.EMERALD));
      BLAST_FURNACE_SEARCH = new Ы4(new мЕ(оТ.COMPASS));
      BLAST_FURNACE_BLOCKS = new Ы4(new мЕ(Рщ.REDSTONE_ORE));
      BLAST_FURNACE_MISC = new Ы4(new мЕ(оТ.IRON_SHOVEL), new мЕ(оТ.GOLDEN_LEGGINGS));
      SMOKER_SEARCH = new Ы4(new мЕ(оТ.COMPASS));
      SMOKER_FOOD = new Ы4(new мЕ(оТ.PORKCHOP));
      STONECUTTER = new Ы4(new мЕ(оТ.CHISELED_STONE_BRICKS));
      SMITHING = new Ы4(new мЕ(оТ.NETHERITE_CHESTPLATE));
      CAMPFIRE = new Ы4(new мЕ(оТ.PORKCHOP));
      UNKNOWN = new Ы4(new мЕ(оТ.BARRIER));
      $VALUES = $values();
      field_243231_s = ImmutableList.of(SMOKER_SEARCH, SMOKER_FOOD);
      field_243232_t = ImmutableList.of(BLAST_FURNACE_SEARCH, BLAST_FURNACE_BLOCKS, BLAST_FURNACE_MISC);
      field_243233_u = ImmutableList.of(FURNACE_SEARCH, FURNACE_FOOD, FURNACE_BLOCKS, FURNACE_MISC);
      field_243234_v = ImmutableList.of(CRAFTING_SEARCH, CRAFTING_EQUIPMENT, CRAFTING_BUILDING_BLOCKS, CRAFTING_MISC, CRAFTING_REDSTONE);
      field_243235_w = ImmutableMap.of(
         CRAFTING_SEARCH,
         ImmutableList.of(CRAFTING_EQUIPMENT, CRAFTING_BUILDING_BLOCKS, CRAFTING_MISC, CRAFTING_REDSTONE),
         FURNACE_SEARCH,
         ImmutableList.of(FURNACE_FOOD, FURNACE_BLOCKS, FURNACE_MISC),
         BLAST_FURNACE_SEARCH,
         ImmutableList.of(BLAST_FURNACE_BLOCKS, BLAST_FURNACE_MISC),
         SMOKER_SEARCH,
         ImmutableList.of(SMOKER_FOOD)
      );
   }
}
