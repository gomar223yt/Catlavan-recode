package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class Фз extends рИ implements Consumer {
   ЭЩ[] paddles = new ЭЩ[2];
   ЭЩ noWater;
   ImmutableList field_228243_f_;

   public Фз() {
      ЭЩ[] var1 = new ЭЩ[]{
         new ЭЩ(this, 0, 0).setTextureSize(128, 64),
         new ЭЩ(this, 0, 19).setTextureSize(128, 64),
         new ЭЩ(this, 0, 27).setTextureSize(128, 64),
         new ЭЩ(this, 0, 35).setTextureSize(128, 64),
         new ЭЩ(this, 0, 43).setTextureSize(128, 64)
      };
      byte var2 = 32;
      byte var3 = 6;
      byte var4 = 20;
      byte var5 = 4;
      byte var6 = 28;
      var1[0].addBox(-14.0F, -9.0F, -3.0F, 28.0F, 16.0F, 3.0F, 0.0F);
      var1[0].setRotationPoint(0.0F, 3.0F, 1.0F);
      var1[1].addBox(-13.0F, -7.0F, -1.0F, 18.0F, 6.0F, 2.0F, 0.0F);
      var1[1].setRotationPoint(-15.0F, 4.0F, 4.0F);
      var1[2].addBox(-8.0F, -7.0F, -1.0F, 16.0F, 6.0F, 2.0F, 0.0F);
      var1[2].setRotationPoint(15.0F, 4.0F, 0.0F);
      var1[3].addBox(-14.0F, -7.0F, -1.0F, 28.0F, 6.0F, 2.0F, 0.0F);
      var1[3].setRotationPoint(0.0F, 4.0F, -9.0F);
      var1[4].addBox(-14.0F, -7.0F, -1.0F, 28.0F, 6.0F, 2.0F, 0.0F);
      var1[4].setRotationPoint(0.0F, 4.0F, 9.0F);
      var1[0].rotateAngleX = (float) (Math.PI / 2);
      var1[1].rotateAngleY = (float) (Math.PI * 3.0 / 2.0);
      var1[2].rotateAngleY = (float) (Math.PI / 2);
      var1[3].rotateAngleY = (float) Math.PI;
      this.paddles[0] = this.makePaddle(true);
      this.paddles[0].setRotationPoint(3.0F, -5.0F, 9.0F);
      this.paddles[1] = this.makePaddle(false);
      this.paddles[1].setRotationPoint(3.0F, -5.0F, -9.0F);
      this.paddles[1].rotateAngleY = (float) Math.PI;
      this.paddles[0].rotateAngleZ = (float) (Math.PI / 16);
      this.paddles[1].rotateAngleZ = (float) (Math.PI / 16);
      this.noWater = new ЭЩ(this, 0, 0).setTextureSize(128, 64);
      this.noWater.addBox(-14.0F, -9.0F, -3.0F, 28.0F, 16.0F, 3.0F, 0.0F);
      this.noWater.setRotationPoint(0.0F, -3.0F, 1.0F);
      this.noWater.rotateAngleX = (float) (Math.PI / 2);
      Builder var7 = ImmutableList.builder();
      var7.addAll(Arrays.asList(var1));
      var7.addAll(Arrays.asList(this.paddles));
      this.field_228243_f_ = var7.build();
   }

   public ЭЩ func_228245_c_() {
      return this.noWater;
   }

   protected void func_228244_a_(ьТ var1, int var2, float var3) {
      float var4 = var1.getRowingTime(var2, var3);
      ЭЩ var5 = this.paddles[var2];
      var5.rotateAngleX = (float)УХ.clampedLerp((float) (-Math.PI / 3), (float) (-Math.PI / 12), (double)((УХ.sin(-var4) + 1.0F) / 2.0F));
      var5.rotateAngleY = (float)УХ.clampedLerp((float) (-Math.PI / 4), (float) (Math.PI / 4), (double)((УХ.sin(-var4 + 1.0F) + 1.0F) / 2.0F));
      if (var2 == 1) {
         var5.rotateAngleY = (float) Math.PI - var5.rotateAngleY;
      }
   }

   protected ЭЩ makePaddle(boolean var1) {
      ЭЩ var2 = new ЭЩ(this, 62, var1 ? 0 : 20).setTextureSize(128, 64);
      byte var3 = 20;
      byte var4 = 7;
      byte var5 = 6;
      float var6 = -5.0F;
      var2.addBox(-1.0F, 0.0F, -5.0F, 2.0F, 2.0F, 18.0F);
      var2.addBox(var1 ? -1.001F : 0.001F, -3.0F, 8.0F, 1.0F, 6.0F, 7.0F);
      return var2;
   }

   public ImmutableList getParts() {
      return this.field_228243_f_;
   }

   public void setRotationAngles(ьТ var1, float var2, float var3, float var4, float var5, float var6) {
      this.func_228244_a_(var1, 0, var2);
      this.func_228244_a_(var1, 1, var2);
   }
}
