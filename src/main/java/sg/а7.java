package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class а7 implements 西Т {
   йщ topMaterial;
   йщ underWaterMaterial;
   Codec field_237203_a_;
   йщ underMaterial;

   @Override
   public йщ getTop() {
      return this.topMaterial;
   }

   public static void дце() {
      field_237203_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("top_material").forGetter(var0x -> var0x.topMaterial),
                  йщ.CODEC.fieldOf("under_material").forGetter(var0x -> var0x.underMaterial),
                  йщ.CODEC.fieldOf("underwater_material").forGetter(var0x -> var0x.underWaterMaterial)
               )
               .apply(var0, а7::new)
      );
   }

   @Override
   public йщ getUnder() {
      return this.underMaterial;
   }

   public йщ getUnderWaterMaterial() {
      return this.underWaterMaterial;
   }

   public а7(йщ var1, йщ var2, йщ var3) {
      this.topMaterial = var1;
      this.underMaterial = var2;
      this.underWaterMaterial = var3;
   }
}
