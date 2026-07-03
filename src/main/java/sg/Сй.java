package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Random;

public final class Сй extends 必Э implements Comparable {
   Codec field_237213_a_;
   Object instance;

   public boolean ticksRandomly() {
      return this.getFluid().ticksRandomly();
   }

   public Сй(Хц var1, ImmutableMap var2, MapCodec var3) {
      super(var1, var2, var3);
   }

   public Х5 getDripParticleData() {
      return this.getFluid().getDripParticleData();
   }

   public static void тШ() {
      field_237213_a_ = func_235897_a_(2У.FLUID, Хц::getDefaultState).stable();
   }

   public void randomTick(Вг var1, цМ var2, Random var3) {
      this.getFluid().randomTick(var1, var2, this, var3);
   }

   public boolean shouldRenderSides(O0 var1, цМ var2) {
      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            цМ var5 = var2.add(var3, 0, var4);
            Сй var6 = var1.getFluidState(var5);
            if (!var6.getFluid().isEquivalentTo(this.getFluid()) && !var1.getBlockState(var5).isOpaqueCube(var1, var5)) {
               return true;
            }
         }
      }

      return false;
   }

   public йщ getBlockState() {
      return this.getFluid().getBlockState(this);
   }

   public Ды getFlow(O0 var1, цМ var2) {
      return this.getFluid().getFlow(var1, var2, this);
   }

   public float getHeight() {
      return this.getFluid().getHeight(this);
   }

   public boolean isSource() {
      return this.getFluid().isSource(this);
   }

   public float getActualHeight(O0 var1, цМ var2) {
      return this.getFluid().getActualHeight(this, var1, var2);
   }

   public void animateTick(Вг var1, цМ var2, Random var3) {
      this.getFluid().animateTick(var1, var2, this, var3);
   }

   public boolean isEmpty() {
      return this.getFluid().isEmpty();
   }

   public boolean isTagged(еъ var1) {
      return this.getFluid().isIn(var1);
   }

   public void tick(Вг var1, цМ var2) {
      this.getFluid().tick(var1, var2, this);
   }

   public Хц getFluid() {
      return (Хц)this.instance;
   }

   public boolean canDisplace(O0 var1, цМ var2, Хц var3, 弟l var4) {
      return this.getFluid().canDisplace(this, var1, var2, var3, var4);
   }

   public int getLevel() {
      return this.getFluid().getLevel(this);
   }

   public 9Ы getShape(O0 var1, цМ var2) {
      return this.getFluid().func_215664_b(this, var1, var2);
   }

   public float getExplosionResistance() {
      return this.getFluid().getExplosionResistance();
   }
}
