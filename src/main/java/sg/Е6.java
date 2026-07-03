package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Random;
import java.util.function.Consumer;

public class Е6 extends рИ implements Consumer {
   ЭЩ[] tentacles = new ЭЩ[9];
   ImmutableList field_228260_b_;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      for (int var7 = 0; var7 < this.tentacles.length; var7++) {
         this.tentacles[var7].rotateAngleX = 0.2F * УХ.sin(var4 * 0.3F + (float)var7) + 0.4F;
      }
   }

   @Override
   public Iterable getParts() {
      return this.field_228260_b_;
   }

   public Е6() {
      Builder var1 = ImmutableList.builder();
      ЭЩ var2 = new ЭЩ(this, 0, 0);
      var2.addBox(-8.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F);
      var2.rotationPointY = 17.6F;
      var1.add(var2);
      Random var3 = new Random(1660L);

      for (int var4 = 0; var4 < this.tentacles.length; var4++) {
         this.tentacles[var4] = new ЭЩ(this, 0, 0);
         float var5 = (((float)(var4 % 3) - (float)(var4 / 3 % 2) * 0.5F + 0.25F) / 2.0F * 2.0F - 1.0F) * 5.0F;
         float var6 = ((float)(var4 / 3) / 2.0F * 2.0F - 1.0F) * 5.0F;
         int var7 = var3.nextInt(7) + 8;
         this.tentacles[var4].addBox(-1.0F, 0.0F, -1.0F, 2.0F, (float)var7, 2.0F);
         this.tentacles[var4].rotationPointX = var5;
         this.tentacles[var4].rotationPointZ = var6;
         this.tentacles[var4].rotationPointY = 24.6F;
         var1.add(this.tentacles[var4]);
      }

      this.field_228260_b_ = var1.build();
   }
}
