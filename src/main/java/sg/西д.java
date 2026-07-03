package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class 西д extends сБ implements Supplier {
   float field_237063_b_;
   Codec field_237062_a_;

   private йщ func_237067_a_(Random var1, йщ var2) {
      弟l var3 = (弟l)var2.get(у1.FACING);
      弟о var4 = (弟о)var2.get(у1.HALF);
      if (var1.nextFloat() >= 0.5F) {
         return null;
      } else {
         йщ[] var5 = new йщ[]{Рщ.STONE_SLAB.getDefaultState(), Рщ.STONE_BRICK_SLAB.getDefaultState()};
         йщ[] var6 = new йщ[]{
            (йщ)((йщ)Рщ.MOSSY_STONE_BRICK_STAIRS.getDefaultState().with(у1.FACING, var3)).with(у1.HALF, var4), Рщ.MOSSY_STONE_BRICK_SLAB.getDefaultState()
         };
         return this.func_237069_a_(var1, var5, var6);
      }
   }

   private йщ func_237065_a_(Random var1) {
      if (var1.nextFloat() >= 0.5F) {
         return null;
      } else {
         йщ[] var2 = new йщ[]{Рщ.CRACKED_STONE_BRICKS.getDefaultState(), func_237066_a_(var1, Рщ.STONE_BRICK_STAIRS)};
         йщ[] var3 = new йщ[]{Рщ.MOSSY_STONE_BRICKS.getDefaultState(), func_237066_a_(var1, Рщ.MOSSY_STONE_BRICK_STAIRS)};
         return this.func_237069_a_(var1, var2, var3);
      }
   }

   @Override
   protected ИФ getType() {
      return ИФ.field_237135_g_;
   }

   private йщ func_237070_b_(Random var1) {
      return var1.nextFloat() < this.field_237063_b_ ? Рщ.MOSSY_STONE_BRICK_SLAB.getDefaultState() : null;
   }

   public static void пЯ() {
      field_237062_a_ = Codec.FLOAT.fieldOf("mossiness").xmap(西д::new, var0 -> var0.field_237063_b_).codec();
   }

   private йщ func_237069_a_(Random var1, йщ[] var2, йщ[] var3) {
      return var1.nextFloat() < this.field_237063_b_ ? func_237068_a_(var1, var3) : func_237068_a_(var1, var2);
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      Random var7 = var6.getRandom(var5.pos);
      йщ var8 = var5.state;
      цМ var9 = var5.pos;
      йщ var10 = null;
      if (var8.isIn(Рщ.STONE_BRICKS) || var8.isIn(Рщ.STONE) || var8.isIn(Рщ.CHISELED_STONE_BRICKS)) {
         var10 = this.func_237065_a_(var7);
      } else if (var8.isIn(Еи.STAIRS)) {
         var10 = this.func_237067_a_(var7, var5.state);
      } else if (var8.isIn(Еи.SLABS)) {
         var10 = this.func_237070_b_(var7);
      } else if (var8.isIn(Еи.WALLS)) {
         var10 = this.func_237071_c_(var7);
      } else if (var8.isIn(Рщ.OBSIDIAN)) {
         var10 = this.func_237072_d_(var7);
      }

      return var10 != null ? new 9П$И(var9, var10, var5.nbt) : var5;
   }

   private йщ func_237072_d_(Random var1) {
      return var1.nextFloat() < 0.15F ? Рщ.CRYING_OBSIDIAN.getDefaultState() : null;
   }

   private static йщ func_237068_a_(Random var0, йщ[] var1) {
      return var1[var0.nextInt(var1.length)];
   }

   private static йщ func_237066_a_(Random var0, Лм var1) {
      return (йщ)((йщ)var1.getDefaultState().with(у1.FACING, 弟l$Б.HORIZONTAL.random(var0))).with(у1.HALF, 弟о.values()[var0.nextInt(弟о.values().length)]);
   }

   public 西д(float var1) {
      this.field_237063_b_ = var1;
   }

   private йщ func_237071_c_(Random var1) {
      return var1.nextFloat() < this.field_237063_b_ ? Рщ.MOSSY_STONE_BRICK_WALL.getDefaultState() : null;
   }
}
