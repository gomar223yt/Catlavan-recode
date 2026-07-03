package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class ко implements Function {
   Codec field_236929_a_;
   int layerMinimumY;
   int layerCount;
   йщ layerMaterial;

   public static void оI() {
      field_236929_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 256).fieldOf("height").forGetter(ко::getLayerCount),
                  2У.BLOCK.fieldOf("block").orElse(Рщ.AIR).forGetter(var0x -> var0x.getLayerMaterial().getBlock())
               )
               .apply(var0, ко::new)
      );
   }

   public int getMinY() {
      return this.layerMinimumY;
   }

   public void setMinY(int var1) {
      this.layerMinimumY = var1;
   }

   public ко(int var1, Лм var2) {
      this.layerCount = var1;
      this.layerMaterial = var2.getDefaultState();
   }

   @Override
   public String toString() {
      return (this.layerCount != 1 ? this.layerCount + "*" : "") + 2У.BLOCK.getKey(this.layerMaterial.getBlock());
   }

   public int getLayerCount() {
      return this.layerCount;
   }

   public йщ getLayerMaterial() {
      return this.layerMaterial;
   }
}
