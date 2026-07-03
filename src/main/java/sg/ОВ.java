package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ОВ extends рИ implements Consumer {
   ЭЩ base;
   ЭЩ lid = new ЭЩ(64, 64, 0, 0);
   ЭЩ head;

   public ЭЩ getBase() {
      return this.base;
   }

   public ОВ() {
      super(Аж::getEntityCutoutNoCullZOffset);
      this.base = new ЭЩ(64, 64, 0, 28);
      this.head = new ЭЩ(64, 64, 0, 52);
      this.lid.addBox(-8.0F, -16.0F, -8.0F, 16.0F, 12.0F, 16.0F);
      this.lid.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.base.addBox(-8.0F, -8.0F, -8.0F, 16.0F, 8.0F, 16.0F);
      this.base.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.head.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 6.0F, 6.0F);
      this.head.setRotationPoint(0.0F, 12.0F, 0.0F);
   }

   public void setRotationAngles(弟к var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 - (float)var1.ticksExisted;
      float var8 = (0.5F + var1.getClientPeekAmount(var7)) * (float) Math.PI;
      float var9 = -1.0F + УХ.sin(var8);
      float var10 = 0.0F;
      if (var8 > (float) Math.PI) {
         var10 = УХ.sin(var4 * 0.1F) * 0.7F;
      }

      this.lid.setRotationPoint(0.0F, 16.0F + УХ.sin(var8) * 8.0F + var10, 0.0F);
      if (var1.getClientPeekAmount(var7) > 0.3F) {
         this.lid.rotateAngleY = var9 * var9 * var9 * var9 * (float) Math.PI * 0.125F;
      } else {
         this.lid.rotateAngleY = 0.0F;
      }

      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = (var1.rotationYawHead - 180.0F - var1.renderYawOffset) * (float) (Math.PI / 180.0);
   }

   public ЭЩ getLid() {
      return this.lid;
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.base, this.lid);
   }

   public ЭЩ getHead() {
      return this.head;
   }
}
