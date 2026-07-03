package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Locale;

public class ПЭ implements Х5 {
   float green;
   float red;
   float blue;
   float alpha;
   ПЭ REDSTONE_DUST;
   Codec field_239802_b_;
   Х5$西 DESERIALIZER;

   public ПЭ(float var1, float var2, float var3, float var4) {
      this.red = var1;
      this.green = var2;
      this.blue = var3;
      this.alpha = УХ.clamp(var4, 0.01F, 4.0F);
   }

   @Override
   public String getParameters() {
      return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f", 2У.PARTICLE_TYPE.getKey(this.getType()), this.red, this.green, this.blue, this.alpha);
   }

   public float getBlue() {
      return this.blue;
   }

   public float getAlpha() {
      return this.alpha;
   }

   public float getGreen() {
      return this.green;
   }

   @Override
   public void write(6д var1) {
      var1.writeFloat(this.red);
      var1.writeFloat(this.green);
      var1.writeFloat(this.blue);
      var1.writeFloat(this.alpha);
   }

   public float getRed() {
      return this.red;
   }

   @Override
   public уI getType() {
      return ъН.DUST;
   }

   public static void СЫ() {
      REDSTONE_DUST = new ПЭ(1.0F, 0.0F, 0.0F, 1.0F);
      field_239802_b_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.FLOAT.fieldOf("r").forGetter(var0x -> var0x.red),
                  Codec.FLOAT.fieldOf("g").forGetter(var0x -> var0x.green),
                  Codec.FLOAT.fieldOf("b").forGetter(var0x -> var0x.blue),
                  Codec.FLOAT.fieldOf("scale").forGetter(var0x -> var0x.alpha)
               )
               .apply(var0, ПЭ::new)
      );
      DESERIALIZER = new вб();
   }
}
