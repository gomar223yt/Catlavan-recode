package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class ХO extends рИ implements Consumer {
   ЭЩ[] legs = new ЭЩ[8];
   ImmutableList field_228296_f_;
   ЭЩ body;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      for (ЭЩ var10 : this.legs) {
         var10.rotateAngleX = var4;
      }
   }

   @Override
   public Iterable getParts() {
      return this.field_228296_f_;
   }

   public ХO() {
      byte var1 = -16;
      this.body = new ЭЩ(this, 0, 0);
      this.body.addBox(-6.0F, -8.0F, -6.0F, 12.0F, 16.0F, 12.0F);
      this.body.rotationPointY += 8.0F;

      for (int var2 = 0; var2 < this.legs.length; var2++) {
         this.legs[var2] = new ЭЩ(this, 48, 0);
         double var3 = (double)var2 * Math.PI * 2.0 / (double)this.legs.length;
         float var5 = (float)Math.cos(var3) * 5.0F;
         float var6 = (float)Math.sin(var3) * 5.0F;
         this.legs[var2].addBox(-1.0F, 0.0F, -1.0F, 2.0F, 18.0F, 2.0F);
         this.legs[var2].rotationPointX = var5;
         this.legs[var2].rotationPointZ = var6;
         this.legs[var2].rotationPointY = 15.0F;
         var3 = (double)var2 * Math.PI * -2.0 / (double)this.legs.length + (Math.PI / 2);
         this.legs[var2].rotateAngleY = (float)var3;
      }

      Builder var7 = ImmutableList.builder();
      var7.add(this.body);
      var7.addAll(Arrays.asList(this.legs));
      this.field_228296_f_ = var7.build();
   }
}
