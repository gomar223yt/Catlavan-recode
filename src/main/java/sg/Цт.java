package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;

public class Цт {
   цч colors = new цч(32);
   Map colorStates = Maps.newHashMap();

   public int getColor(йщ var1, В8 var2, цМ var3, int var4) {
      сф var5 = (сф)this.colors.getByValue(2У.BLOCK.getId(var1.getBlock()));
      return var5 == null ? -1 : var5.getColor(var1, var2, var3, var4);
   }

   private void addColorStates(Set var1, Лм... var2) {
      for (Лм var6 : var2) {
         this.colorStates.put(var6, var1);
      }
   }

   public Set getColorProperties(Лм var1) {
      return (Set)this.colorStates.getOrDefault(var1, ImmutableSet.of());
   }

   public void register(сф var1, Лм... var2) {
      for (Лм var6 : var2) {
         this.colors.put(var1, 2У.BLOCK.getId(var6));
      }
   }

   private void addColorState(ЩФ var1, Лм... var2) {
      this.addColorStates(ImmutableSet.of(var1), var2);
   }

   public int getColorOrMaterialColor(йщ var1, Вг var2, цМ var3) {
      сф var4 = (сф)this.colors.getByValue(2У.BLOCK.getId(var1.getBlock()));
      if (var4 != null) {
         return var4.getColor(var1, (В8)null, (цМ)null, 0);
      } else {
         Чг var5 = var1.getMaterialColor(var2, var3);
         return var5 != null ? var5.colorValue : -1;
      }
   }

   public static Цт init() {
      Цт var0 = new Цт();
      var0.register(
         (var0x, var1, var2, var3) -> var1 != null && var2 != null ? Ыц.getGrassColor(var1, var0x.get(Юх.HALF) == Ч_.UPPER ? var2.down() : var2) : -1,
         Рщ.LARGE_FERN,
         Рщ.TALL_GRASS
      );
      var0.addColorState(Юх.HALF, Рщ.LARGE_FERN, Рщ.TALL_GRASS);
      var0.register(
         (var0x, var1, var2, var3) -> var1 != null && var2 != null ? Ыц.getGrassColor(var1, var2) : _р.get(0.5, 1.0),
         Рщ.GRASS_BLOCK,
         Рщ.FERN,
         Рщ.GRASS,
         Рщ.POTTED_FERN
      );
      var0.register((var0x, var1, var2, var3) -> Нх.getSpruce(), Рщ.SPRUCE_LEAVES);
      var0.register((var0x, var1, var2, var3) -> Нх.getBirch(), Рщ.BIRCH_LEAVES);
      var0.register(
         (var0x, var1, var2, var3) -> var1 != null && var2 != null ? Ыц.getFoliageColor(var1, var2) : Нх.getDefault(),
         Рщ.OAK_LEAVES,
         Рщ.JUNGLE_LEAVES,
         Рщ.ACACIA_LEAVES,
         Рщ.DARK_OAK_LEAVES,
         Рщ.VINE
      );
      var0.register((var0x, var1, var2, var3) -> var1 != null && var2 != null ? Ыц.getWaterColor(var1, var2) : -1, Рщ.WATER, Рщ.BUBBLE_COLUMN, Рщ.CAULDRON);
      var0.register((var0x, var1, var2, var3) -> уФ.getRGBByPower((Integer)var0x.get(уФ.POWER)), Рщ.REDSTONE_WIRE);
      var0.addColorState(уФ.POWER, Рщ.REDSTONE_WIRE);
      var0.register((var0x, var1, var2, var3) -> var1 != null && var2 != null ? Ыц.getGrassColor(var1, var2) : -1, Рщ.SUGAR_CANE);
      var0.register((var0x, var1, var2, var3) -> 14731036, Рщ.ATTACHED_MELON_STEM, Рщ.ATTACHED_PUMPKIN_STEM);
      var0.register((var0x, var1, var2, var3) -> {
         int var4 = (Integer)var0x.get(У5.AGE);
         int var5 = var4 * 32;
         int var6 = 255 - var4 * 8;
         int var7 = var4 * 4;
         return var5 << 16 | var6 << 8 | var7;
      }, Рщ.MELON_STEM, Рщ.PUMPKIN_STEM);
      var0.addColorState(У5.AGE, Рщ.MELON_STEM, Рщ.PUMPKIN_STEM);
      var0.register((var0x, var1, var2, var3) -> var1 != null && var2 != null ? 2129968 : 7455580, Рщ.LILY_PAD);
      return var0;
   }
}
