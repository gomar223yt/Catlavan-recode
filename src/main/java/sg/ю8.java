package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ю8 extends Я必 implements Function {
   Set carvableBlocks = ImmutableSet.of(
      Рщ.STONE,
      Рщ.GRANITE,
      Рщ.DIORITE,
      Рщ.ANDESITE,
      Рщ.DIRT,
      Рщ.COARSE_DIRT,
      new Лм[]{
         Рщ.PODZOL,
         Рщ.GRASS_BLOCK,
         Рщ.TERRACOTTA,
         Рщ.WHITE_TERRACOTTA,
         Рщ.ORANGE_TERRACOTTA,
         Рщ.MAGENTA_TERRACOTTA,
         Рщ.LIGHT_BLUE_TERRACOTTA,
         Рщ.YELLOW_TERRACOTTA,
         Рщ.LIME_TERRACOTTA,
         Рщ.PINK_TERRACOTTA,
         Рщ.GRAY_TERRACOTTA,
         Рщ.LIGHT_GRAY_TERRACOTTA,
         Рщ.CYAN_TERRACOTTA,
         Рщ.PURPLE_TERRACOTTA,
         Рщ.BLUE_TERRACOTTA,
         Рщ.BROWN_TERRACOTTA,
         Рщ.GREEN_TERRACOTTA,
         Рщ.RED_TERRACOTTA,
         Рщ.BLACK_TERRACOTTA,
         Рщ.SANDSTONE,
         Рщ.RED_SANDSTONE,
         Рщ.MYCELIUM,
         Рщ.SNOW,
         Рщ.SAND,
         Рщ.GRAVEL,
         Рщ.WATER,
         Рщ.LAVA,
         Рщ.OBSIDIAN,
         Рщ.AIR,
         Рщ.CAVE_AIR
      }
   );

   @Override
   protected boolean func_230358_a_(
      чы var1,
      Function var2,
      BitSet var3,
      Random var4,
      цМ$Л var5,
      цМ$Л var6,
      цМ$Л var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      MutableBoolean var16
   ) {
      return оЬ.func_222728_a(this, var1, var3, var4, var5, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   @Override
   protected boolean func_222700_a(чы var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      return false;
   }

   public ю8(Codec var1) {
      super(var1);
   }
}
