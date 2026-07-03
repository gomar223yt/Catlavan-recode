package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import java.util.Map;
import java.util.function.Consumer;

public class Со extends сБ implements Consumer {
   Со field_237058_b_;
   Codec field_237057_a_;
   Map field_237059_c_ = (Map)诶У.make(Maps.newHashMap(), var0 -> {
      var0.put(Рщ.COBBLESTONE, Рщ.BLACKSTONE);
      var0.put(Рщ.MOSSY_COBBLESTONE, Рщ.BLACKSTONE);
      var0.put(Рщ.STONE, Рщ.POLISHED_BLACKSTONE);
      var0.put(Рщ.STONE_BRICKS, Рщ.POLISHED_BLACKSTONE_BRICKS);
      var0.put(Рщ.MOSSY_STONE_BRICKS, Рщ.POLISHED_BLACKSTONE_BRICKS);
      var0.put(Рщ.COBBLESTONE_STAIRS, Рщ.BLACKSTONE_STAIRS);
      var0.put(Рщ.MOSSY_COBBLESTONE_STAIRS, Рщ.BLACKSTONE_STAIRS);
      var0.put(Рщ.STONE_STAIRS, Рщ.POLISHED_BLACKSTONE_STAIRS);
      var0.put(Рщ.STONE_BRICK_STAIRS, Рщ.POLISHED_BLACKSTONE_BRICK_STAIRS);
      var0.put(Рщ.MOSSY_STONE_BRICK_STAIRS, Рщ.POLISHED_BLACKSTONE_BRICK_STAIRS);
      var0.put(Рщ.COBBLESTONE_SLAB, Рщ.BLACKSTONE_SLAB);
      var0.put(Рщ.MOSSY_COBBLESTONE_SLAB, Рщ.BLACKSTONE_SLAB);
      var0.put(Рщ.SMOOTH_STONE_SLAB, Рщ.POLISHED_BLACKSTONE_SLAB);
      var0.put(Рщ.STONE_SLAB, Рщ.POLISHED_BLACKSTONE_SLAB);
      var0.put(Рщ.STONE_BRICK_SLAB, Рщ.POLISHED_BLACKSTONE_BRICK_SLAB);
      var0.put(Рщ.MOSSY_STONE_BRICK_SLAB, Рщ.POLISHED_BLACKSTONE_BRICK_SLAB);
      var0.put(Рщ.STONE_BRICK_WALL, Рщ.POLISHED_BLACKSTONE_BRICK_WALL);
      var0.put(Рщ.MOSSY_STONE_BRICK_WALL, Рщ.POLISHED_BLACKSTONE_BRICK_WALL);
      var0.put(Рщ.COBBLESTONE_WALL, Рщ.BLACKSTONE_WALL);
      var0.put(Рщ.MOSSY_COBBLESTONE_WALL, Рщ.BLACKSTONE_WALL);
      var0.put(Рщ.CHISELED_STONE_BRICKS, Рщ.CHISELED_POLISHED_BLACKSTONE);
      var0.put(Рщ.CRACKED_STONE_BRICKS, Рщ.CRACKED_POLISHED_BLACKSTONE_BRICKS);
      var0.put(Рщ.IRON_BARS, Рщ.CHAIN);
   });

   public static void Ш2() {
      field_237058_b_ = new Со();
      field_237057_a_ = Codec.unit(() -> field_237058_b_);
   }

   @Override
   protected ИФ getType() {
      return ИФ.field_237136_h_;
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      Лм var7 = (Лм)this.field_237059_c_.get(var5.state.getBlock());
      if (var7 == null) {
         return var5;
      } else {
         йщ var8 = var5.state;
         йщ var9 = var7.getDefaultState();
         if (var8.hasProperty(у1.FACING)) {
            var9 = (йщ)var9.with(у1.FACING, (弟l)var8.get(у1.FACING));
         }

         if (var8.hasProperty(у1.HALF)) {
            var9 = (йщ)var9.with(у1.HALF, (弟о)var8.get(у1.HALF));
         }

         if (var8.hasProperty(ЮЧ.TYPE)) {
            var9 = (йщ)var9.with(ЮЧ.TYPE, (Юш)var8.get(ЮЧ.TYPE));
         }

         return new 9П$И(var5.pos, var9, var5.nbt);
      }
   }

   private Со() {
   }
}
