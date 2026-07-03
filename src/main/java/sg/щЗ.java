package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import java.util.function.Function;

public class щЗ extends Бн implements Function {
   public void render(MatrixStack var1, ЫК var2, int var3, Иц var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (var4.hasPlayerInfo() && !var4.isInvisible() && var4.isWearing(54.CAPE) && var4.getLocationCape() != null) {
         мЕ var11 = var4.getItemStackFromSlot(м2.CHEST);
         if (var11.getItem() != оТ.ELYTRA) {
            var1.push();
            var1.translate(0.0, 0.0, 0.125);
            double var12 = УХ.lerp((double)var7, var4.prevChasingPosX, var4.chasingPosX) - УХ.lerp((double)var7, var4.prevPosX, var4.getPosX());
            double var14 = УХ.lerp((double)var7, var4.prevChasingPosY, var4.chasingPosY) - УХ.lerp((double)var7, var4.prevPosY, var4.getPosY());
            double var16 = УХ.lerp((double)var7, var4.prevChasingPosZ, var4.chasingPosZ) - УХ.lerp((double)var7, var4.prevPosZ, var4.getPosZ());
            float var18 = var4.prevRenderYawOffset + (var4.renderYawOffset - var4.prevRenderYawOffset);
            double var19 = (double)УХ.sin(var18 * (float) (Math.PI / 180.0));
            double var21 = (double)(-УХ.cos(var18 * (float) (Math.PI / 180.0)));
            float var23 = (float)var14 * 10.0F;
            var23 = УХ.clamp(var23, -6.0F, 32.0F);
            float var24 = (float)(var12 * var19 + var16 * var21) * 100.0F;
            var24 = УХ.clamp(var24, 0.0F, 150.0F);
            float var25 = (float)(var12 * var21 - var16 * var19) * 100.0F;
            var25 = УХ.clamp(var25, -20.0F, 20.0F);
            if (var24 < 0.0F) {
               var24 = 0.0F;
            }

            if (var24 > 165.0F) {
               var24 = 165.0F;
            }

            if (var23 < -5.0F) {
               var23 = -5.0F;
            }

            float var26 = УХ.lerp(var7, var4.prevCameraYaw, var4.cameraYaw);
            var23 += УХ.sin(УХ.lerp(var7, var4.prevDistanceWalkedModified, var4.distanceWalkedModified) * 6.0F) * 32.0F * var26;
            if (var4.isCrouching()) {
               var23 += 25.0F;
            }

            float var27 = Config.getFrameTimeSec() * 20.0F;
            var27 = Config.clampFloat(var27, 0.02F, 1.0F);
            var4.capeRotateX = УХ.lerp(var27, var4.capeRotateX, 6.0F + var24 / 2.0F + var23);
            var4.capeRotateZ = УХ.lerp(var27, var4.capeRotateZ, var25 / 2.0F);
            var4.capeRotateY = УХ.lerp(var27, var4.capeRotateY, 180.0F - var25 / 2.0F);
            var1.multiply(0с.XP.rotationDegrees(var4.capeRotateX));
            var1.multiply(0с.ZP.rotationDegrees(var4.capeRotateZ));
            var1.multiply(0с.YP.rotationDegrees(var4.capeRotateY));
            5г var28 = var2.getBuffer(Аж.getEntitySolid(var4.getLocationCape()));
            ((3弟)this.getEntityModel()).renderCape(var1, var28, var3, Ощ.NO_OVERLAY);
            var1.pop();
         }
      }
   }

   public щЗ(8у var1) {
      super(var1);
   }
}
