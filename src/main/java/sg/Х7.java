package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class Х7 extends рИ implements Consumer {
   ЭЩ[] blazeSticks;
   ЭЩ blazeHead = new ЭЩ(this, 0, 0);
   ImmutableList field_228242_f_;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 * (float) Math.PI * -0.1F;

      for (int var8 = 0; var8 < 4; var8++) {
         this.blazeSticks[var8].rotationPointY = -2.0F + УХ.cos(((float)(var8 * 2) + var4) * 0.25F);
         this.blazeSticks[var8].rotationPointX = УХ.cos(var7) * 9.0F;
         this.blazeSticks[var8].rotationPointZ = УХ.sin(var7) * 9.0F;
         var7++;
      }

      var7 = (float) (Math.PI / 4) + var4 * (float) Math.PI * 0.03F;

      for (int var11 = 4; var11 < 8; var11++) {
         this.blazeSticks[var11].rotationPointY = 2.0F + УХ.cos(((float)(var11 * 2) + var4) * 0.25F);
         this.blazeSticks[var11].rotationPointX = УХ.cos(var7) * 7.0F;
         this.blazeSticks[var11].rotationPointZ = УХ.sin(var7) * 7.0F;
         var7++;
      }

      var7 = 0.47123894F + var4 * (float) Math.PI * -0.05F;

      for (int var12 = 8; var12 < 12; var12++) {
         this.blazeSticks[var12].rotationPointY = 11.0F + УХ.cos(((float)var12 * 1.5F + var4) * 0.5F);
         this.blazeSticks[var12].rotationPointX = УХ.cos(var7) * 5.0F;
         this.blazeSticks[var12].rotationPointZ = УХ.sin(var7) * 5.0F;
         var7++;
      }

      this.blazeHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.blazeHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
   }

   public Х7() {
      this.blazeHead.addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F);
      this.blazeSticks = new ЭЩ[12];

      for (int var1 = 0; var1 < this.blazeSticks.length; var1++) {
         this.blazeSticks[var1] = new ЭЩ(this, 0, 16);
         this.blazeSticks[var1].addBox(0.0F, 0.0F, 0.0F, 2.0F, 8.0F, 2.0F);
      }

      Builder var2 = ImmutableList.builder();
      var2.add(this.blazeHead);
      var2.addAll(Arrays.asList(this.blazeSticks));
      this.field_228242_f_ = var2.build();
   }

   @Override
   public Iterable getParts() {
      return this.field_228242_f_;
   }
}
