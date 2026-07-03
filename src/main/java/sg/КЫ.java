package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class КЫ extends рИ implements Consumer {
   static int[][] SILVERFISH_BOX_LENGTH;
   static int[][] SILVERFISH_TEXTURE_POSITIONS;
   ImmutableList field_228295_f_;
   ЭЩ[] silverfishBodyParts;
   ЭЩ[] silverfishWings;
   float[] zPlacement = new float[7];

   public static void _Е() {
      SILVERFISH_BOX_LENGTH = new int[][]{{3, 2, 2}, {4, 3, 2}, {6, 4, 3}, {3, 3, 3}, {2, 2, 3}, {2, 1, 2}, {1, 1, 2}};
      SILVERFISH_TEXTURE_POSITIONS = new int[][]{{0, 0}, {0, 4}, {0, 9}, {0, 16}, {0, 22}, {11, 0}, {13, 4}};
   }

   public ImmutableList getParts() {
      return this.field_228295_f_;
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      for (int var7 = 0; var7 < this.silverfishBodyParts.length; var7++) {
         this.silverfishBodyParts[var7].rotateAngleY = УХ.cos(var4 * 0.9F + (float)var7 * 0.15F * (float) Math.PI)
            * (float) Math.PI
            * 0.05F
            * (float)(1 + Math.abs(var7 - 2));
         this.silverfishBodyParts[var7].rotationPointX = УХ.sin(var4 * 0.9F + (float)var7 * 0.15F * (float) Math.PI)
            * (float) Math.PI
            * 0.2F
            * (float)Math.abs(var7 - 2);
      }

      this.silverfishWings[0].rotateAngleY = this.silverfishBodyParts[2].rotateAngleY;
      this.silverfishWings[1].rotateAngleY = this.silverfishBodyParts[4].rotateAngleY;
      this.silverfishWings[1].rotationPointX = this.silverfishBodyParts[4].rotationPointX;
      this.silverfishWings[2].rotateAngleY = this.silverfishBodyParts[1].rotateAngleY;
      this.silverfishWings[2].rotationPointX = this.silverfishBodyParts[1].rotationPointX;
   }

   public КЫ() {
      this.silverfishBodyParts = new ЭЩ[7];
      float var1 = -3.5F;

      for (int var2 = 0; var2 < this.silverfishBodyParts.length; var2++) {
         this.silverfishBodyParts[var2] = new ЭЩ(this, SILVERFISH_TEXTURE_POSITIONS[var2][0], SILVERFISH_TEXTURE_POSITIONS[var2][1]);
         this.silverfishBodyParts[var2]
            .addBox(
               (float)SILVERFISH_BOX_LENGTH[var2][0] * -0.5F,
               0.0F,
               (float)SILVERFISH_BOX_LENGTH[var2][2] * -0.5F,
               (float)SILVERFISH_BOX_LENGTH[var2][0],
               (float)SILVERFISH_BOX_LENGTH[var2][1],
               (float)SILVERFISH_BOX_LENGTH[var2][2]
            );
         this.silverfishBodyParts[var2].setRotationPoint(0.0F, (float)(24 - SILVERFISH_BOX_LENGTH[var2][1]), var1);
         this.zPlacement[var2] = var1;
         if (var2 < this.silverfishBodyParts.length - 1) {
            var1 += (float)(SILVERFISH_BOX_LENGTH[var2][2] + SILVERFISH_BOX_LENGTH[var2 + 1][2]) * 0.5F;
         }
      }

      this.silverfishWings = new ЭЩ[3];
      this.silverfishWings[0] = new ЭЩ(this, 20, 0);
      this.silverfishWings[0].addBox(-5.0F, 0.0F, (float)SILVERFISH_BOX_LENGTH[2][2] * -0.5F, 10.0F, 8.0F, (float)SILVERFISH_BOX_LENGTH[2][2]);
      this.silverfishWings[0].setRotationPoint(0.0F, 16.0F, this.zPlacement[2]);
      this.silverfishWings[1] = new ЭЩ(this, 20, 11);
      this.silverfishWings[1].addBox(-3.0F, 0.0F, (float)SILVERFISH_BOX_LENGTH[4][2] * -0.5F, 6.0F, 4.0F, (float)SILVERFISH_BOX_LENGTH[4][2]);
      this.silverfishWings[1].setRotationPoint(0.0F, 20.0F, this.zPlacement[4]);
      this.silverfishWings[2] = new ЭЩ(this, 20, 18);
      this.silverfishWings[2].addBox(-3.0F, 0.0F, (float)SILVERFISH_BOX_LENGTH[4][2] * -0.5F, 6.0F, 5.0F, (float)SILVERFISH_BOX_LENGTH[1][2]);
      this.silverfishWings[2].setRotationPoint(0.0F, 19.0F, this.zPlacement[1]);
      Builder var3 = ImmutableList.builder();
      var3.addAll(Arrays.asList(this.silverfishBodyParts));
      var3.addAll(Arrays.asList(this.silverfishWings));
      this.field_228295_f_ = var3.build();
   }
}
