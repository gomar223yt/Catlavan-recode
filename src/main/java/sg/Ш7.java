package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Ш7 extends рИ implements Consumer {
   static float[] field_217136_a;
   static float[] field_217137_b;
   static float[] field_217138_f;
   static float[] field_217139_g;
   static float[] field_217140_h;
   static float[] field_217141_i;
   ЭЩ guardianBody;
   ЭЩ[] guardianSpines;
   int textureWidth = 64;
   int textureHeight = 64;
   ЭЩ guardianEye;
   ЭЩ[] guardianTail;

   public static void _Я/* $VF was: 8Я*/() {
      field_217136_a = new float[]{1.75F, 0.25F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.25F, 0.75F, 0.0F, 0.0F};
      field_217137_b = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.25F, 1.75F, 1.25F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F};
      field_217138_f = new float[]{0.0F, 0.0F, 0.25F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F, 1.25F};
      field_217139_g = new float[]{0.0F, 0.0F, 8.0F, -8.0F, -8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F, 8.0F, -8.0F};
      field_217140_h = new float[]{-8.0F, -8.0F, -8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 8.0F, 8.0F, 8.0F, 8.0F};
      field_217141_i = new float[]{8.0F, -8.0F, 0.0F, 0.0F, -8.0F, -8.0F, 8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F};
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.guardianBody);
   }

   private void func_228261_a_(float var1, float var2) {
      for (int var3 = 0; var3 < 12; var3++) {
         this.guardianSpines[var3].rotateAngleX = (float) Math.PI * field_217136_a[var3];
         this.guardianSpines[var3].rotateAngleY = (float) Math.PI * field_217137_b[var3];
         this.guardianSpines[var3].rotateAngleZ = (float) Math.PI * field_217138_f[var3];
         this.guardianSpines[var3].rotationPointX = field_217139_g[var3] * (1.0F + УХ.cos(var1 * 1.5F + (float)var3) * 0.01F - var2);
         this.guardianSpines[var3].rotationPointY = 16.0F + field_217140_h[var3] * (1.0F + УХ.cos(var1 * 1.5F + (float)var3) * 0.01F - var2);
         this.guardianSpines[var3].rotationPointZ = field_217141_i[var3] * (1.0F + УХ.cos(var1 * 1.5F + (float)var3) * 0.01F - var2);
      }
   }

   public Ш7() {
      this.guardianSpines = new ЭЩ[12];
      this.guardianBody = new ЭЩ(this);
      this.guardianBody.setTextureOffset(0, 0).addBox(-6.0F, 10.0F, -8.0F, 12.0F, 12.0F, 16.0F);
      this.guardianBody.setTextureOffset(0, 28).addBox(-8.0F, 10.0F, -6.0F, 2.0F, 12.0F, 12.0F);
      this.guardianBody.setTextureOffset(0, 28).addBox(6.0F, 10.0F, -6.0F, 2.0F, 12.0F, 12.0F, true);
      this.guardianBody.setTextureOffset(16, 40).addBox(-6.0F, 8.0F, -6.0F, 12.0F, 2.0F, 12.0F);
      this.guardianBody.setTextureOffset(16, 40).addBox(-6.0F, 22.0F, -6.0F, 12.0F, 2.0F, 12.0F);

      for (int var1 = 0; var1 < this.guardianSpines.length; var1++) {
         this.guardianSpines[var1] = new ЭЩ(this, 0, 0);
         this.guardianSpines[var1].addBox(-1.0F, -4.5F, -1.0F, 2.0F, 9.0F, 2.0F);
         this.guardianBody.addChild(this.guardianSpines[var1]);
      }

      this.guardianEye = new ЭЩ(this, 8, 0);
      this.guardianEye.addBox(-1.0F, 15.0F, 0.0F, 2.0F, 2.0F, 1.0F);
      this.guardianBody.addChild(this.guardianEye);
      this.guardianTail = new ЭЩ[3];
      this.guardianTail[0] = new ЭЩ(this, 40, 0);
      this.guardianTail[0].addBox(-2.0F, 14.0F, 7.0F, 4.0F, 4.0F, 8.0F);
      this.guardianTail[1] = new ЭЩ(this, 0, 54);
      this.guardianTail[1].addBox(0.0F, 14.0F, 0.0F, 3.0F, 3.0F, 7.0F);
      this.guardianTail[2] = new ЭЩ(this);
      this.guardianTail[2].setTextureOffset(41, 32).addBox(0.0F, 14.0F, 0.0F, 2.0F, 2.0F, 6.0F);
      this.guardianTail[2].setTextureOffset(25, 19).addBox(1.0F, 10.5F, 3.0F, 1.0F, 9.0F, 9.0F);
      this.guardianBody.addChild(this.guardianTail[0]);
      this.guardianTail[0].addChild(this.guardianTail[1]);
      this.guardianTail[1].addChild(this.guardianTail[2]);
      this.func_228261_a_(0.0F, 0.0F);
   }

   public void setRotationAngles(пм var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 - (float)var1.ticksExisted;
      this.guardianBody.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.guardianBody.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      float var8 = (1.0F - var1.getSpikesAnimation(var7)) * 0.55F;
      this.func_228261_a_(var4, var8);
      this.guardianEye.rotationPointZ = -8.25F;
      Object var9 = 西ж.getInstance().getRenderViewEntity();
      if (var1.hasTargetedEntity()) {
         var9 = var1.getTargetedEntity();
      }

      if (var9 != null) {
         Ды var10 = ((ЪЮ)var9).getEyePosition(0.0F);
         Ды var11 = var1.getEyePosition(0.0F);
         double var12 = var10.y - var11.y;
         if (var12 > 0.0) {
            this.guardianEye.rotationPointY = 0.0F;
         } else {
            this.guardianEye.rotationPointY = 1.0F;
         }

         Ды var14 = var1.getLook(0.0F);
         var14 = new Ды(var14.x, 0.0, var14.z);
         Ды var15 = new Ды(var11.x - var10.x, 0.0, var11.z - var10.z).normalize().rotateYaw((float) (Math.PI / 2));
         double var16 = var14.dotProduct(var15);
         this.guardianEye.rotationPointX = УХ.sqrt((float)Math.abs(var16)) * 2.0F * (float)Math.signum(var16);
      }

      this.guardianEye.showModel = true;
      float var18 = var1.getTailAnimation(var7);
      this.guardianTail[0].rotateAngleY = УХ.sin(var18) * (float) Math.PI * 0.05F;
      this.guardianTail[1].rotateAngleY = УХ.sin(var18) * (float) Math.PI * 0.1F;
      this.guardianTail[1].rotationPointX = -1.5F;
      this.guardianTail[1].rotationPointY = 0.5F;
      this.guardianTail[1].rotationPointZ = 14.0F;
      this.guardianTail[2].rotateAngleY = УХ.sin(var18) * (float) Math.PI * 0.15F;
      this.guardianTail[2].rotationPointX = 0.5F;
      this.guardianTail[2].rotationPointY = 0.5F;
      this.guardianTail[2].rotationPointZ = 6.0F;
   }
}
