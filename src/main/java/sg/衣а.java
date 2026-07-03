package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class 衣а implements 1Х$西 {
   int height;
   int centerZ;
   boolean guarded;
   эл topBoundingBox;
   int radius;
   int centerX;
   Codec field_236357_a_;

   public int getHeight() {
      return this.height;
   }

   public эл getTopBoundingBox() {
      return this.topBoundingBox;
   }

   public int getRadius() {
      return this.radius;
   }

   public boolean doesStartInChunk(цМ var1) {
      return var1.getX() >> 4 == this.centerX >> 4 && var1.getZ() >> 4 == this.centerZ >> 4;
   }

   public 衣а(int var1, int var2, int var3, int var4, boolean var5) {
      this.centerX = var1;
      this.centerZ = var2;
      this.radius = var3;
      this.height = var4;
      this.guarded = var5;
      this.topBoundingBox = new эл((double)(var1 - var3), 0.0, (double)(var2 - var3), (double)(var1 + var3), 256.0, (double)(var2 + var3));
   }

   public int getCenterX() {
      return this.centerX;
   }

   public static void Юц() {
      field_236357_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("centerX").orElse(0).forGetter(var0x -> var0x.centerX),
                  Codec.INT.fieldOf("centerZ").orElse(0).forGetter(var0x -> var0x.centerZ),
                  Codec.INT.fieldOf("radius").orElse(0).forGetter(var0x -> var0x.radius),
                  Codec.INT.fieldOf("height").orElse(0).forGetter(var0x -> var0x.height),
                  Codec.BOOL.fieldOf("guarded").orElse(false).forGetter(var0x -> var0x.guarded)
               )
               .apply(var0, 衣а::new)
      );
   }

   public int getCenterZ() {
      return this.centerZ;
   }

   public boolean isGuarded() {
      return this.guarded;
   }
}
