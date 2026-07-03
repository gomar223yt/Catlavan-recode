package sg;

import catlavan.render.MatrixStack;
import catlavan.util.BiConsumerImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class 3弟 extends ШС implements Consumer, Гг, зЙ {
   ЭЩ bipedDeadmau5Head;
   ЭЩ bipedHead;
   ЭЩ bipedCape;
   ск entity;
   ЭЩ rabbitHead;
   ЭЩ rabbitLarm;
   ЭЩ bipedLeftArm;
   ЭЩ rabbitRarm;
   ЭЩ bipedRightArm;
   ЭЩ rabbitRleg;
   ЭЩ bipedRightLeg;
   ЭЩ rabbitLleg;
   ЭЩ bipedLeftLeg;
   ЭЩ rabbitBone;
   ЭЩ head7;
   ЭЩ right_leg7;
   ЭЩ left_leg7;
   ЭЩ left_arm7;
   ЭЩ right_arm7;
   ЭЩ left_horn;
   ЭЩ right_horn;
   ЭЩ body7;
   ЭЩ left_wing;
   ЭЩ right_wing;
   ЭЩ fredhead;
   ЭЩ armLeft;
   ЭЩ legRight;
   ЭЩ legLeft;
   ЭЩ armRight;
   ЭЩ fredbody;
   ЭЩ bone;
   ЭЩ Head;
   ЭЩ LeftArm;
   ЭЩ RightLeg;
   ЭЩ LeftLeg;
   ЭЩ Body;
   ЭЩ RightArm;
   ЭЩ finnHead;
   ЭЩ finnRightEar;
   ЭЩ finnLeftEar;
   ЭЩ finnRightLeg;
   ЭЩ finnLeftLeg;
   ЭЩ finnLeftArm;
   ЭЩ finnRightArm;
   ЭЩ finnBody;
   ЭЩ finnBackpack;
   ЭЩ finnBackpackStrapLeft;
   ЭЩ finnBackpackBuckleLeft;
   ЭЩ finnBackpackBuckleRight;
   ЭЩ finnBackpackStrapRight;
   ЭЩ head;
   ЭЩ nose;
   ЭЩ ear1;
   ЭЩ ear2;
   ЭЩ bodyfront;
   ЭЩ bodyback;
   ЭЩ tail;
   ЭЩ leg1;
   ЭЩ foot1;
   ЭЩ leg2;
   ЭЩ foot2;
   ЭЩ leg3;
   ЭЩ foot3;
   ЭЩ leg4;
   ЭЩ foot4;
   ЭЩ[] sahurParts;
   ЭЩ Agarrador_2;
   ЭЩ Agarrador_3;
   ЭЩ Cuerpo;
   ЭЩ Pie_2;
   ЭЩ Pie_3;
   ЭЩ Pie_1;
   ЭЩ Pie_4;
   ЭЩ Agarrador_1;
   ЭЩ Pantalon_1;
   ЭЩ Cabeza;
   ЭЩ Pierna_2;
   ЭЩ Pitillo_1;
   ЭЩ Pierna_1;
   ЭЩ Pitillo_2;
   ЭЩ Brazo_1;
   ЭЩ Pantalon_2;
   ЭЩ Pantalon_3;
   ЭЩ Brazo_2;
   ЭЩ Brazo_3;
   ЭЩ Brazo_4;
   ЭЩ Guante_1;
   ЭЩ Guante_2;
   ЭЩ Mano_1;
   ЭЩ Mano_2;
   ЭЩ bipedLeftLegwear;
   ЭЩ bipedRightLegwear;
   ЭЩ bipedLeftArmwear;
   ЭЩ bipedRightArmwear;
   ЭЩ bipedBodyWear;
   List modelRenderers = Lists.newArrayList();
   boolean smallArms;
   ЭЩ left_leg1;
   ЭЩ bone2;
   ЭЩ bone3;
   ЭЩ bone7;
   ЭЩ right_leg3;
   ЭЩ bone4;
   ЭЩ bone5;
   ЭЩ bone6;
   int textureWidth;
   int textureHeight;
   ЭЩ torso;
   ЭЩ crotch;
   ЭЩ jeffHead;
   ЭЩ cube_r1;
   ЭЩ cube_r2;
   ЭЩ cube_r3;
   ЭЩ cube_r4;
   ЭЩ finnFaceAccessory;
   ЭЩ finnLeftArmDetail1;
   ЭЩ finnLeftArmDetail2;
   ЭЩ finnRightArmDetail1;
   ЭЩ finnRightLegDetail1;
   ЭЩ finnRightArmDetail2;
   ЭЩ finnRightLegDetail2;
   ЭЩ armRightpad;
   ЭЩ armRight2;
   ЭЩ armRightpad2;
   ЭЩ handRight;
   ЭЩ legRightpad;
   ЭЩ legRight2;
   ЭЩ legRightpad2;
   ЭЩ footRight;
   ЭЩ legLeftpad;
   ЭЩ legLeft2;
   ЭЩ legLeftpad2;
   ЭЩ footLeft;
   ЭЩ armLeftpad;
   ЭЩ armLeft2;
   ЭЩ armLeftpad2;
   ЭЩ handLeft;
   ЭЩ jaw;
   ЭЩ frednose;
   ЭЩ earRight;
   ЭЩ earLeft;
   ЭЩ hat;
   ЭЩ earRightpad;
   ЭЩ earRightpad_1;
   ЭЩ hat2;
   ЭЩ body;
   ЭЩ eye;
   ЭЩ left_leg;
   ЭЩ right_leg;
   ЭЩ bipedBody;

   public void renderEars(MatrixStack var1, 5г var2, int var3, int var4) {
      this.bipedDeadmau5Head.copyModelAngles(this.bipedHead);
      this.bipedDeadmau5Head.rotationPointX = 0.0F;
      this.bipedDeadmau5Head.rotationPointY = 0.0F;
      this.bipedDeadmau5Head.render(var1, var2, var3, var4);
   }

   public void renderCape(MatrixStack var1, 5г var2, int var3, int var4) {
      this.bipedCape.render(var1, var2, var3, var4);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      西ж var9 = 西ж.getInstance();
      boolean var10 = var9.player != null && this.entity == var9.player;
      boolean var11 = this.entity != null && BiConsumerImpl.й != null && BiConsumerImpl.й.contains(this.entity.getName().getString());
      boolean var12 = this.hasCustomModels() && (var10 || this.applyCustomModelsToFriends() && var11);
      if (var12) {
         if (this.isCustomModel("Crazy Rabbit")) {
            var1.push();
            var1.scale(1.25F, 1.25F, 1.25F);
            var1.translate(0.0, -0.3F, 0.0);
            this.rabbitHead.rotateAngleX = this.bipedHead.rotateAngleX;
            this.rabbitHead.rotateAngleY = this.bipedHead.rotateAngleY;
            this.rabbitHead.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.rabbitLarm.rotateAngleX = this.bipedLeftArm.rotateAngleX;
            this.rabbitLarm.rotateAngleY = this.bipedLeftArm.rotateAngleY;
            this.rabbitLarm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ - 0.0873F;
            this.rabbitRarm.rotateAngleX = this.bipedRightArm.rotateAngleX;
            this.rabbitRarm.rotateAngleY = this.bipedRightArm.rotateAngleY;
            this.rabbitRarm.rotateAngleZ = this.bipedRightArm.rotateAngleZ + 0.0873F;
            this.rabbitRleg.rotateAngleX = this.bipedRightLeg.rotateAngleX;
            this.rabbitRleg.rotateAngleY = this.bipedRightLeg.rotateAngleY;
            this.rabbitRleg.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
            this.rabbitLleg.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
            this.rabbitLleg.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.rabbitLleg.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.rabbitBone.render(var1, var2, var3, var4);
            var1.pop();
         } else if (this.isCustomModel("Red Demon")) {
            var1.push();
            this.head7.rotateAngleX = this.bipedHead.rotateAngleX;
            this.head7.rotateAngleY = this.bipedHead.rotateAngleY;
            this.head7.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.right_leg7.rotateAngleX = this.bipedRightLeg.rotateAngleX;
            this.right_leg7.rotateAngleY = this.bipedRightLeg.rotateAngleY;
            this.right_leg7.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
            this.left_leg7.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
            this.left_leg7.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.left_leg7.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.left_arm7.rotateAngleX = this.bipedLeftArm.rotateAngleX;
            this.left_arm7.rotateAngleY = this.bipedLeftArm.rotateAngleY;
            this.left_arm7.rotateAngleZ = this.bipedLeftArm.rotateAngleZ;
            this.right_arm7.rotateAngleX = this.bipedRightArm.rotateAngleX;
            this.right_arm7.rotateAngleY = this.bipedRightArm.rotateAngleY;
            this.right_arm7.rotateAngleZ = this.bipedRightArm.rotateAngleZ;
            this.head7.render(var1, var2, var3, var4);
            this.left_horn.render(var1, var2, var3, var4);
            this.right_horn.render(var1, var2, var3, var4);
            this.body7.render(var1, var2, var3, var4);
            this.left_wing.render(var1, var2, var3, var4);
            this.right_wing.render(var1, var2, var3, var4);
            this.left_arm7.render(var1, var2, var3, var4);
            this.right_arm7.render(var1, var2, var3, var4);
            this.left_leg7.render(var1, var2, var3, var4);
            this.right_leg7.render(var1, var2, var3, var4);
            var1.pop();
         } else if (this.isCustomModel("Freddy Bear")) {
            var1.push();
            this.fredhead.rotateAngleX = this.bipedHead.rotateAngleX;
            this.fredhead.rotateAngleY = this.bipedHead.rotateAngleY;
            this.fredhead.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.armLeft.rotateAngleX = this.bipedLeftArm.rotateAngleX;
            this.armLeft.rotateAngleY = this.bipedLeftArm.rotateAngleY;
            this.armLeft.rotateAngleZ = this.bipedLeftArm.rotateAngleZ;
            this.legRight.rotateAngleX = this.bipedRightLeg.rotateAngleX;
            this.legRight.rotateAngleY = this.bipedRightLeg.rotateAngleY;
            this.legRight.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
            this.legLeft.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
            this.legLeft.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.legLeft.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.armRight.rotateAngleX = this.bipedRightArm.rotateAngleX;
            this.armRight.rotateAngleY = this.bipedRightArm.rotateAngleY;
            this.armRight.rotateAngleZ = this.bipedRightArm.rotateAngleZ;
            var1.scale(0.75F, 0.65F, 0.75F);
            var1.translate(0.0, 0.85F, 0.0);
            this.fredbody.render(var1, var2, var3, var4);
            var1.pop();
         } else if (this.isCustomModel("Crab")) {
            this.bone.render(var1, var2, var3, var4, var5, var6, var7, var8);
         } else if (this.isCustomModel("Jeff Killer")) {
            this.Head.rotateAngleX = this.bipedHead.rotateAngleX;
            this.Head.rotateAngleY = this.bipedHead.rotateAngleY;
            this.Head.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.LeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX;
            this.LeftArm.rotateAngleY = this.bipedLeftArm.rotateAngleY;
            this.LeftArm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ;
            this.RightLeg.rotateAngleX = this.bipedRightLeg.rotateAngleX;
            this.RightLeg.rotateAngleY = this.bipedRightLeg.rotateAngleY;
            this.RightLeg.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
            this.LeftLeg.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
            this.LeftLeg.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.LeftLeg.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.RightLeg.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.LeftLeg.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.Body.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.RightArm.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.Head.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.LeftArm.render(var1, var2, var3, var4, var5, var6, var7, var8);
         } else if (this.isCustomModel("Finn")) {
            var1.push();
            this.finnHead.rotateAngleX = this.bipedHead.rotateAngleX;
            this.finnHead.rotateAngleY = this.bipedHead.rotateAngleY;
            this.finnHead.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.finnRightEar.rotateAngleX = this.bipedHead.rotateAngleX;
            this.finnRightEar.rotateAngleY = this.bipedHead.rotateAngleY;
            this.finnRightEar.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.finnLeftEar.rotateAngleX = this.bipedHead.rotateAngleX;
            this.finnLeftEar.rotateAngleY = this.bipedHead.rotateAngleY;
            this.finnLeftEar.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.finnRightLeg.rotateAngleX = this.bipedRightLeg.rotateAngleX;
            this.finnRightLeg.rotateAngleY = this.bipedRightLeg.rotateAngleY;
            this.finnRightLeg.rotateAngleZ = this.bipedRightLeg.rotateAngleZ;
            this.finnLeftLeg.rotateAngleX = this.bipedLeftLeg.rotateAngleX;
            this.finnLeftLeg.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.finnLeftLeg.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.finnLeftLeg.rotateAngleY = this.bipedLeftLeg.rotateAngleY;
            this.finnLeftLeg.rotateAngleZ = this.bipedLeftLeg.rotateAngleZ;
            this.finnLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX;
            this.finnLeftArm.rotateAngleY = this.bipedLeftArm.rotateAngleY;
            this.finnLeftArm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ;
            this.finnRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX;
            this.finnRightArm.rotateAngleY = this.bipedRightArm.rotateAngleY;
            this.finnRightArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ;
            this.finnHead.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBody.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnLeftArm.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnRightArm.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnLeftLeg.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnRightLeg.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBackpack.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBackpackStrapLeft.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBackpackBuckleLeft.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBackpackBuckleRight.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnBackpackStrapRight.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnRightEar.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.finnLeftEar.render(var1, var2, var3, var4, var5, var6, var7, var8);
            var1.pop();
         } else if (this.isCustomModel("Red Panda")) {
            this.head.rotateAngleX = this.bipedHead.rotateAngleX;
            this.head.rotateAngleY = this.bipedHead.rotateAngleY;
            this.head.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.nose.rotateAngleX = this.bipedHead.rotateAngleX;
            this.nose.rotateAngleY = this.bipedHead.rotateAngleY;
            this.nose.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.ear1.rotateAngleX = this.bipedHead.rotateAngleX;
            this.ear1.rotateAngleY = this.bipedHead.rotateAngleY;
            this.ear1.rotateAngleZ = this.bipedHead.rotateAngleZ;
            this.ear2.rotateAngleX = this.bipedHead.rotateAngleX;
            this.ear2.rotateAngleY = this.bipedHead.rotateAngleY;
            this.ear2.rotateAngleZ = this.bipedHead.rotateAngleZ;
            if (this.entity.isSneaking()) {
               this.bodyfront.rotateAngleX = -0.0872665F;
               this.bodyback.setRotationPoint(-5.0F, 11.5F, 3.0F);
               this.bodyback.rotateAngleX = -0.6108652F;
               this.tail.setRotationPoint(0.0F, 19.0F, 8.0F);
               this.tail.rotateAngleX = -0.0872665F;
               this.leg1.rotateAngleX = 0.0F;
               this.foot1.rotateAngleX = 0.0F;
               this.leg2.rotateAngleX = 0.0F;
               this.foot2.rotateAngleX = 0.0F;
               this.leg3.setRotationPoint(1.5F, 22.0F, 9.0F);
               this.foot3.setRotationPoint(1.5F, 16.0F, 3.0F);
               this.leg4.setRotationPoint(-1.5F, 22.0F, 9.0F);
               this.foot4.setRotationPoint(-1.5F, 16.0F, 3.0F);
               this.leg3.rotateAngleX = -1.570796F;
               this.foot3.rotateAngleX = 0.0F;
               this.leg4.rotateAngleX = -1.570796F;
               this.foot4.rotateAngleX = 0.0F;
            } else {
               this.bodyfront.rotateAngleX = 0.0872665F;
               this.bodyback.setRotationPoint(-5.0F, 10.0F, 3.0F);
               this.bodyback.rotateAngleX = -0.0872665F;
               this.tail.setRotationPoint(0.0F, 14.0F, 11.0F);
               this.leg3.setRotationPoint(1.5F, 16.0F, 9.0F);
               this.foot3.setRotationPoint(1.5F, 16.0F, 9.0F);
               this.leg4.setRotationPoint(-1.5F, 16.0F, 9.0F);
               this.foot4.setRotationPoint(-1.5F, 16.0F, 9.0F);
               this.leg1.rotateAngleX = УХ.cos((float)var3 * 0.6662F) * 1.4F * (float)var4;
               this.foot1.rotateAngleX = УХ.cos((float)var3 * 0.6662F) * 1.4F * (float)var4;
               this.leg2.rotateAngleX = УХ.cos((float)var3 * 0.6662F + (float) Math.PI) * 1.4F * (float)var4;
               this.foot2.rotateAngleX = УХ.cos((float)var3 * 0.6662F + (float) Math.PI) * 1.4F * (float)var4;
               this.leg3.rotateAngleX = УХ.cos((float)var3 * 0.6662F) * 1.4F * (float)var4;
               this.foot3.rotateAngleX = УХ.cos((float)var3 * 0.6662F) * 1.4F * (float)var4;
               this.leg4.rotateAngleX = УХ.cos((float)var3 * 0.6662F + (float) Math.PI) * 1.4F * (float)var4;
               this.foot4.rotateAngleX = УХ.cos((float)var3 * 0.6662F + (float) Math.PI) * 1.4F * (float)var4;
            }

            this.head.render(var1, var2, var3, var4);
            this.nose.render(var1, var2, var3, var4);
            this.ear1.render(var1, var2, var3, var4);
            this.ear2.render(var1, var2, var3, var4);
            this.bodyfront.render(var1, var2, var3, var4);
            this.bodyback.render(var1, var2, var3, var4);
            this.leg1.render(var1, var2, var3, var4);
            this.foot1.render(var1, var2, var3, var4);
            this.leg2.render(var1, var2, var3, var4);
            this.foot2.render(var1, var2, var3, var4);
            this.leg3.render(var1, var2, var3, var4);
            this.foot3.render(var1, var2, var3, var4);
            this.leg4.render(var1, var2, var3, var4);
            this.foot4.render(var1, var2, var3, var4);
            this.tail.render(var1, var2, var3, var4);
         } else if (this.isCustomModel("Sahur")) {
            var1.push();
            var1.multiply(0с.YN.rotationDegrees(180.0F));
            var1.multiply(0с.XP.rotationDegrees(180.0F));
            var1.scale(1.25F, 1.25F, 1.25F);
            var1.translate(0.0, var9.player.isSneaking() ? -0.12 : -0.2, 0.0);

            for (ЭЩ var16 : this.sahurParts) {
               var16.render(var1, var2, var3, var4, var5, var6, var7, var8);
            }

            var1.pop();
         } else if (this.isCustomModel("CupHead")) {
            var1.push();
            var1.multiply(0с.YN.rotationDegrees(180.0F));
            var1.scale(1.4F, 1.4F, 1.4F);
            var1.translate(0.0, -0.45, 0.0);
            this.Agarrador_2.render(var1, var2, var3, var4);
            this.Agarrador_3.render(var1, var2, var3, var4);
            this.Cuerpo.render(var1, var2, var3, var4);
            this.Pie_2.render(var1, var2, var3, var4);
            this.Pie_3.render(var1, var2, var3, var4);
            this.Pie_1.render(var1, var2, var3, var4);
            this.Pie_4.render(var1, var2, var3, var4);
            this.Agarrador_1.render(var1, var2, var3, var4);
            this.Pantalon_1.render(var1, var2, var3, var4);
            this.Cabeza.render(var1, var2, var3, var4);
            this.Pierna_2.render(var1, var2, var3, var4);
            this.Pitillo_1.render(var1, var2, var3, var4);
            this.Pierna_1.render(var1, var2, var3, var4);
            this.Pitillo_2.render(var1, var2, var3, var4);
            this.Brazo_1.render(var1, var2, var3, var4);
            this.Pantalon_2.render(var1, var2, var3, var4);
            this.Pantalon_3.render(var1, var2, var3, var4);
            this.Brazo_2.render(var1, var2, var3, var4);
            this.Brazo_3.render(var1, var2, var3, var4);
            this.Brazo_4.render(var1, var2, var3, var4);
            this.Guante_1.render(var1, var2, var3, var4);
            this.Guante_2.render(var1, var2, var3, var4);
            this.Mano_1.render(var1, var2, var3, var4);
            this.Mano_2.render(var1, var2, var3, var4);
            var1.pop();
         } else {
            var1.push();
            super.render(var1, var2, var3, var4, var5, var6, var7, var8);
            this.bipedLeftLegwear.render(var1, var2, var3, var4);
            this.bipedRightLegwear.render(var1, var2, var3, var4);
            this.bipedLeftArmwear.render(var1, var2, var3, var4);
            this.bipedRightArmwear.render(var1, var2, var3, var4);
            this.bipedBodyWear.render(var1, var2, var3, var4);
            var1.pop();
         }
      } else {
         var1.push();
         super.render(var1, var2, var3, var4, var5, var6, var7, var8);
         this.bipedLeftLegwear.render(var1, var2, var3, var4);
         this.bipedRightLegwear.render(var1, var2, var3, var4);
         this.bipedLeftArmwear.render(var1, var2, var3, var4);
         this.bipedRightArmwear.render(var1, var2, var3, var4);
         this.bipedBodyWear.render(var1, var2, var3, var4);
         var1.pop();
      }
   }

   private void setRotationAngle(ЭЩ var1, float var2, float var3, float var4) {
      var1.rotateAngleX = var2;
      var1.rotateAngleY = var3;
      var1.rotateAngleZ = var4;
   }

   public ЭЩ getRandomModelRenderer(Random var1) {
      return (ЭЩ)this.modelRenderers.get(var1.nextInt(this.modelRenderers.size()));
   }

   public void renderDream1xd(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      var1.push();
      super.render(var1, var2, var3, var4, var5, var6, var7, var8);
      this.bipedLeftLegwear.render(var1, var2, var3, var4);
      this.bipedRightLegwear.render(var1, var2, var3, var4);
      this.bipedLeftArmwear.render(var1, var2, var3, var4);
      this.bipedRightArmwear.render(var1, var2, var3, var4);
      this.bipedBodyWear.render(var1, var2, var3, var4);
      var1.pop();
   }

   @Override
   public void translateHand(аь var1, MatrixStack var2) {
      ЭЩ var3 = this.getArmForSide(var1);
      if (this.hasCustomModels()) {
         if (this.isCustomModel("Jeff Killer")) {
            float var4 = 0.5F * (float)(var1 == аь.RIGHT ? 1 : 16);
            var2.translate(-0.18F, 0.6F, -0.15F);
            var2.scale(0.0F, 0.0F, 0.0F);
            var3.rotationPointX += var4;
            var3.translateRotate(var2);
            var3.rotationPointX -= var4;
         } else if (this.smallArms) {
            float var5 = 0.1F * (float)(var1 == аь.RIGHT ? 1 : -1);
            var3.rotationPointX += var5;
            var3.translateRotate(var2);
            var3.rotationPointX -= var5;
         } else {
            var3.translateRotate(var2);
         }
      } else if (this.smallArms) {
         float var6 = 0.5F * (float)(var1 == аь.RIGHT ? 1 : -1);
         var3.rotationPointX += var6;
         var3.translateRotate(var2);
         var3.rotationPointX -= var6;
      } else {
         var3.translateRotate(var2);
      }
   }

   private boolean isCustomModel(String var1) {
      return BiConsumerImpl.й != null && BiConsumerImpl.й.module76 != null && BiConsumerImpl.й.module76.modelSetting.is(var1);
   }

   @Override
   protected Iterable getBodyParts() {
      return Iterables.concat(
         super.getBodyParts(),
         ImmutableList.of(this.bipedLeftLegwear, this.bipedRightLegwear, this.bipedLeftArmwear, this.bipedRightArmwear, this.bipedBodyWear)
      );
   }

   public _弟/* $VF was: 3弟*/(float var1, boolean var2) {
      super(Аж::getEntityTranslucent, var1, 0.0F, 64, 64);
      this.smallArms = var2;
      this.bipedDeadmau5Head = new ЭЩ(this, 24, 0);
      this.bipedDeadmau5Head.addBox(-3.0F, -6.0F, -1.0F, 6.0F, 6.0F, 1.0F, var1);
      this.bipedCape = new ЭЩ(this, 0, 0);
      this.bipedCape.setTextureSize(64, 32);
      this.bipedCape.addBox(-5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, var1);
      if (var2) {
         this.bipedLeftArm = new ЭЩ(this, 32, 48);
         this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, var1);
         this.bipedLeftArm.setRotationPoint(5.0F, 2.5F, 0.0F);
         this.bipedRightArm = new ЭЩ(this, 40, 16);
         this.bipedRightArm.addBox(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, var1);
         this.bipedRightArm.setRotationPoint(-5.0F, 2.5F, 0.0F);
         this.bipedLeftArmwear = new ЭЩ(this, 48, 48);
         this.bipedLeftArmwear.addBox(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, var1 + 0.25F);
         this.bipedLeftArmwear.setRotationPoint(5.0F, 2.5F, 0.0F);
         this.bipedRightArmwear = new ЭЩ(this, 40, 32);
         this.bipedRightArmwear.addBox(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, var1 + 0.25F);
         this.bipedRightArmwear.setRotationPoint(-5.0F, 2.5F, 10.0F);
      } else {
         this.bipedLeftArm = new ЭЩ(this, 32, 48);
         this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
         this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
         this.bipedLeftArmwear = new ЭЩ(this, 48, 48);
         this.bipedLeftArmwear.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.25F);
         this.bipedLeftArmwear.setRotationPoint(5.0F, 2.0F, 0.0F);
         this.bipedRightArmwear = new ЭЩ(this, 40, 32);
         this.bipedRightArmwear.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.25F);
         this.bipedRightArmwear.setRotationPoint(-5.0F, 2.0F, 10.0F);
      }

      this.bipedLeftLeg = new ЭЩ(this, 16, 48);
      this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
      this.bipedLeftLegwear = new ЭЩ(this, 0, 48);
      this.bipedLeftLegwear.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.25F);
      this.bipedLeftLegwear.setRotationPoint(1.9F, 12.0F, 0.0F);
      this.bipedRightLegwear = new ЭЩ(this, 0, 32);
      this.bipedRightLegwear.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.25F);
      this.bipedRightLegwear.setRotationPoint(-1.9F, 12.0F, 0.0F);
      this.bipedBodyWear = new ЭЩ(this, 16, 32);
      this.bipedBodyWear.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, var1 + 0.25F);
      this.bipedBodyWear.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.rabbitBone = new ЭЩ(this);
      this.rabbitBone.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.rabbitBone.setTextureOffset(28, 45).addBox(-5.0F, -13.0F, -5.0F, 10.0F, 11.0F, 8.0F, 0.0F, false);
      this.rabbitRleg = new ЭЩ(this);
      this.rabbitRleg.setRotationPoint(-3.0F, -2.0F, -1.0F);
      this.rabbitBone.addChild(this.rabbitRleg);
      this.rabbitRleg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, 0.0F);
      this.rabbitLarm = new ЭЩ(this);
      this.rabbitLarm.setRotationPoint(5.0F, -13.0F, -1.0F);
      this.setRotationAngle(this.rabbitLarm, 0.0F, 0.0F, -0.0873F);
      this.rabbitBone.addChild(this.rabbitLarm);
      this.rabbitLarm.addBox(0.0F, 0.0F, -2.0F, 2.0F, 8.0F, 4.0F, 0.0F);
      this.rabbitRarm = new ЭЩ(this);
      this.rabbitRarm.setRotationPoint(-5.0F, -13.0F, -1.0F);
      this.setRotationAngle(this.rabbitRarm, 0.0F, 0.0F, 0.0873F);
      this.rabbitBone.addChild(this.rabbitRarm);
      this.rabbitRarm.addBox(-2.0F, 0.0F, -2.0F, 2.0F, 8.0F, 4.0F, 0.0F);
      this.rabbitLleg = new ЭЩ(this);
      this.rabbitLleg.setRotationPoint(3.0F, -2.0F, -1.0F);
      this.rabbitBone.addChild(this.rabbitLleg);
      this.rabbitLleg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 2.0F, 4.0F, 0.0F);
      this.rabbitHead = new ЭЩ(this);
      this.rabbitHead.setRotationPoint(0.0F, -14.0F, -1.0F);
      this.rabbitBone.addChild(this.rabbitHead);
      this.rabbitHead.setTextureOffset(0, 0).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 6.0F, 0.0F, false);
      this.rabbitHead.setTextureOffset(56, 0).addBox(-5.0F, -9.0F, -5.0F, 2.0F, 3.0F, 2.0F, 0.0F, false);
      this.rabbitHead.setTextureOffset(56, 0).addBox(3.0F, -9.0F, -5.0F, 2.0F, 3.0F, 2.0F, 0.0F, true);
      this.rabbitHead.setTextureOffset(0, 45).addBox(-4.0F, -11.0F, -4.0F, 8.0F, 11.0F, 8.0F, 0.0F, false);
      this.rabbitHead.setTextureOffset(46, 0).addBox(1.0F, -20.0F, 0.0F, 3.0F, 9.0F, 1.0F, 0.0F, false);
      this.rabbitHead.setTextureOffset(46, 0).addBox(-4.0F, -20.0F, 0.0F, 3.0F, 9.0F, 1.0F, 0.0F, false);
      this.rabbitHead.showModel = true;
      this.head7 = new ЭЩ(this);
      this.head7.setRotationPoint(0.0F, -6.0F, -1.0F);
      this.head7.setTextureOffset(0, 0).addBox(-4.0F, -4.0F, -3.0F, 8.0F, 8.0F, 8.0F, 0.3F, false);
      this.left_horn = new ЭЩ(this);
      this.left_horn.setRotationPoint(-8.0F, 8.0F, 0.0F);
      this.head7.addChild(this.left_horn);
      this.setRotationAngle(this.left_horn, -0.3927F, 0.3927F, -0.5236F);
      this.left_horn.setTextureOffset(32, 8).addBox(13.4346F, -5.2071F, 2.7071F, 6.0F, 2.0F, 2.0F, 0.1F, false);
      this.left_horn.setTextureOffset(0, 0).addBox(17.4346F, -10.4071F, 2.7071F, 2.0F, 5.0F, 2.0F, 0.1F, false);
      this.right_horn = new ЭЩ(this);
      this.right_horn.setRotationPoint(8.0F, 8.0F, 0.0F);
      this.head7.addChild(this.right_horn);
      this.setRotationAngle(this.right_horn, -0.3927F, -0.3927F, 0.5236F);
      this.right_horn.setTextureOffset(32, 8).addBox(-19.4346F, -5.2071F, 2.7071F, 6.0F, 2.0F, 2.0F, 0.1F, true);
      this.right_horn.setTextureOffset(0, 0).addBox(-19.4346F, -10.4071F, 2.7071F, 2.0F, 5.0F, 2.0F, 0.1F, true);
      this.body7 = new ЭЩ(this);
      this.body7.setRotationPoint(0.5F, -0.1F, -3.5F);
      this.setRotationAngle(this.body7, 0.1745F, 0.0F, 0.0F);
      this.body7.setTextureOffset(0, 16).addBox(-4.5F, -1.7028F, 1.4696F, 8.0F, 12.0F, 4.0F, 0.0F, false);
      this.left_wing = new ЭЩ(this);
      this.left_wing.setRotationPoint(8.25F, -2.0F, 10.0F);
      this.body7.addChild(this.left_wing);
      this.setRotationAngle(this.left_wing, 0.0873F, -0.829F, 0.1745F);
      this.left_wing.setTextureOffset(40, 12).addBox(-7.0072F, -0.5972F, 0.7515F, 12.0F, 13.0F, 0.0F, 0.0F, false);
      this.right_wing = new ЭЩ(this);
      this.right_wing.setRotationPoint(-9.25F, -2.0F, 10.0F);
      this.body7.addChild(this.right_wing);
      this.setRotationAngle(this.right_wing, 0.0873F, 0.829F, -0.1745F);
      this.right_wing.setTextureOffset(40, 12).addBox(-4.9928F, -0.5972F, 0.7515F, 12.0F, 13.0F, 0.0F, 0.0F, true);
      this.left_arm7 = new ЭЩ(this);
      this.left_arm7.setRotationPoint(5.4F, -1.25F, -2.0F);
      this.setRotationAngle(this.left_arm7, 0.0F, 0.0F, -0.2182F);
      this.left_arm7.setTextureOffset(24, 16).addBox(-1.1F, -1.05F, 0.0F, 4.0F, 14.0F, 4.0F, 0.0F, false);
      this.right_arm7 = new ЭЩ(this);
      this.right_arm7.setRotationPoint(-5.4F, -1.25F, -2.0F);
      this.setRotationAngle(this.right_arm7, 0.0F, 0.0F, 0.2182F);
      this.right_arm7.setTextureOffset(24, 16).addBox(-2.9F, -1.05F, 0.0F, 4.0F, 14.0F, 4.0F, 0.0F, true);
      this.left_leg7 = new ЭЩ(this);
      this.left_leg7.setRotationPoint(3.0F, 10.0F, 0.0F);
      this.left_leg7.setTextureOffset(48, 22).addBox(-3.25F, -2.25F, -1.0F, 4.0F, 9.0F, 4.0F, 0.0F, false);
      this.left_leg1 = new ЭЩ(this);
      this.left_leg1.setRotationPoint(-1.7F, -0.1F, -3.55F);
      this.left_leg7.addChild(this.left_leg1);
      this.setRotationAngle(this.left_leg1, -0.5236F, 0.0F, 0.0F);
      this.left_leg1.setTextureOffset(34, 34).addBox(0.95F, 4.6F, 8.0511F, 3.0F, 5.0F, 3.0F, 0.0F, false);
      this.bone2 = new ЭЩ(this);
      this.bone2.setRotationPoint(1.4F, 15.0F, 0.25F);
      this.left_leg1.addChild(this.bone2);
      this.setRotationAngle(this.bone2, 0.5236F, 0.0F, 0.0F);
      this.bone2.setTextureOffset(26, 0).addBox(-0.7F, -1.15F, 9.3F, 4.0F, 2.0F, 4.0F, 0.0F, false);
      this.bone2.setTextureOffset(40, 0).addBox(-0.7F, -1.15F, 7.3F, 4.0F, 2.0F, 2.0F, 0.0F, false);
      this.bone3 = new ЭЩ(this);
      this.bone3.setRotationPoint(-1.0F, 0.0F, -2.0F);
      this.left_leg1.addChild(this.bone3);
      this.setRotationAngle(this.bone3, 0.0F, -0.0873F, -0.2618F);
      this.bone7 = new ЭЩ(this);
      this.bone7.setRotationPoint(1.9F, 12.0F, 0.25F);
      this.bone3.addChild(this.bone7);
      this.bone7.setTextureOffset(16, 34).addBox(-0.7911F, -10.1159F, 8.0029F, 4.0F, 4.0F, 5.0F, 0.0F, false);
      this.bone7.setTextureOffset(0, 32).addBox(-0.7911F, -15.1159F, 4.0029F, 4.0F, 9.0F, 4.0F, 0.0F, false);
      this.right_leg7 = new ЭЩ(this);
      this.right_leg7.setRotationPoint(-3.0F, 10.0F, 0.0F);
      this.right_leg7.setTextureOffset(48, 22).addBox(-0.75F, -2.25F, -1.0F, 4.0F, 9.0F, 4.0F, 0.0F, true);
      this.right_leg3 = new ЭЩ(this);
      this.right_leg3.setRotationPoint(1.7F, -0.1F, -3.55F);
      this.right_leg7.addChild(this.right_leg3);
      this.setRotationAngle(this.right_leg3, -0.5236F, 0.0F, 0.0F);
      this.right_leg3.setTextureOffset(34, 34).addBox(-3.95F, 4.6F, 8.0511F, 3.0F, 5.0F, 3.0F, 0.0F, true);
      this.bone4 = new ЭЩ(this);
      this.bone4.setRotationPoint(-1.4F, 15.0F, 0.25F);
      this.right_leg3.addChild(this.bone4);
      this.setRotationAngle(this.bone4, 0.5236F, 0.0F, 0.0F);
      this.bone4.setTextureOffset(26, 0).addBox(-3.3F, -1.15F, 9.3F, 4.0F, 2.0F, 4.0F, 0.0F, true);
      this.bone4.setTextureOffset(40, 0).addBox(-3.3F, -1.15F, 7.3F, 4.0F, 2.0F, 2.0F, 0.0F, true);
      this.bone5 = new ЭЩ(this);
      this.bone5.setRotationPoint(1.0F, 0.0F, -2.0F);
      this.right_leg3.addChild(this.bone5);
      this.setRotationAngle(this.bone5, 0.0F, 0.0873F, 0.2618F);
      this.bone6 = new ЭЩ(this);
      this.bone6.setRotationPoint(-1.9F, 12.0F, 0.25F);
      this.bone5.addChild(this.bone6);
      this.bone6.setTextureOffset(16, 34).addBox(-3.2089F, -10.1159F, 8.0029F, 4.0F, 4.0F, 5.0F, 0.0F, true);
      this.bone6.setTextureOffset(0, 32).addBox(-3.2089F, -15.1159F, 4.0029F, 4.0F, 9.0F, 4.0F, 0.0F, true);
      this.textureWidth = 100;
      this.textureHeight = 80;
      this.fredbody = new ЭЩ(this, 0, 0);
      this.fredbody.setRotationPoint(0.0F, -9.0F, 0.0F);
      this.fredbody.addBox(-1.0F, -14.0F, -1.0F, 2.0F, 24.0F, 2.0F, 0.0F);
      this.torso = new ЭЩ(this, 8, 0);
      this.torso.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.torso.addBox(-6.0F, -9.0F, -4.0F, 12.0F, 18.0F, 8.0F, 0.0F);
      this.setRotationAngle(this.torso, (float) (Math.PI / 180.0), 0.0F, 0.0F);
      this.armRight = new ЭЩ(this, 48, 0);
      this.armRight.setRotationPoint(-6.5F, -8.0F, 0.0F);
      this.armRight.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.armRight, 0.0F, 0.0F, (float) (Math.PI / 12));
      this.crotch = new ЭЩ(this, 56, 0);
      this.crotch.setRotationPoint(0.0F, 9.5F, 0.0F);
      this.crotch.addBox(-5.5F, 0.0F, -3.5F, 11.0F, 3.0F, 7.0F, 0.0F);
      this.legRight = new ЭЩ(this, 90, 8);
      this.legRight.setRotationPoint(-3.3F, 12.5F, 0.0F);
      this.legRight.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F);
      this.legLeft = new ЭЩ(this, 54, 10);
      this.legLeft.setRotationPoint(3.3F, 12.5F, 0.0F);
      this.legLeft.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F);
      this.armLeft = new ЭЩ(this, 62, 10);
      this.armLeft.setRotationPoint(6.5F, -8.0F, 0.0F);
      this.armLeft.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.armLeft, 0.0F, 0.0F, (float) (-Math.PI / 12));
      this.fredhead = new ЭЩ(this, 39, 22);
      this.fredhead.setRotationPoint(0.0F, -13.0F, -0.5F);
      this.fredhead.addBox(-5.5F, -8.0F, -4.5F, 11.0F, 8.0F, 9.0F, 0.0F);
      this.jeffHead = new ЭЩ(this);
      this.jeffHead.setRotationPoint(0.0F, 1.0F, -3.0F);
      this.jeffHead.setTextureOffset(0, 0).addBox(-5.0F, -9.75F, -5.0F, 10.0F, 10.0F, 8.0F, 0.0F, false);
      this.textureWidth = 64;
      this.textureHeight = 64;
      this.RightLeg = new ЭЩ(this);
      this.RightLeg.setRotationPoint(-2.0F, 14.0F, 0.0F);
      this.RightLeg.setTextureOffset(0, 36).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, 0.0F, false);
      this.LeftLeg = new ЭЩ(this);
      this.LeftLeg.setRotationPoint(2.0F, 14.0F, 0.0F);
      this.LeftLeg.setTextureOffset(24, 24).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, 0.0F, false);
      this.Body = new ЭЩ(this);
      this.Body.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.setRotationAngle(this.Body, 0.2618F, 0.0F, 0.0F);
      this.Body.setTextureOffset(0, 18).addBox(-4.0F, -23.1486F, 0.5266F, 8.0F, 14.0F, 4.0F, 0.0F, false);
      this.RightArm = new ЭЩ(this);
      this.RightArm.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.setRotationAngle(this.RightArm, -1.309F, 0.0F, 0.0F);
      this.RightArm.setTextureOffset(36, 0).addBox(-7.0F, -4.5F, -23.25F, 3.0F, 12.0F, 3.0F, 0.0F, false);
      this.RightArm.setTextureOffset(16, 36).addBox(-6.0F, 5.75F, -25.25F, 1.0F, 2.0F, 5.0F, 0.0F, false);
      this.RightArm.setTextureOffset(31, 15).addBox(-6.0F, 5.75F, -30.25F, 1.0F, 2.0F, 5.0F, 0.0F, false);
      this.RightArm.setTextureOffset(0, 0).addBox(-6.0F, 8.75F, -28.25F, 1.0F, 1.0F, 3.0F, 0.0F, false);
      this.RightArm.setTextureOffset(24, 18).addBox(-6.0F, 7.75F, -29.25F, 1.0F, 1.0F, 5.0F, 0.0F, false);
      this.Head = new ЭЩ(this);
      this.Head.setRotationPoint(0.0F, 1.0F, -3.0F);
      this.Head.setTextureOffset(0, 0).addBox(-5.0F, -9.75F, -5.0F, 10.0F, 10.0F, 8.0F, 0.0F, false);
      this.LeftArm = new ЭЩ(this);
      this.LeftArm.setRotationPoint(4.0F, 3.0F, -3.0F);
      this.LeftArm.setTextureOffset(37, 37).addBox(0.0F, -1.75F, -1.5F, 3.0F, 12.0F, 3.0F, 0.0F, false);
      this.textureWidth = 64;
      this.textureHeight = 64;
      this.head = new ЭЩ(this);
      this.head.setRotationPoint(0.0F, 14.0F, -5.0F);
      this.head.setTextureOffset(29, 5).addBox(-4.0F, -4.0F, -6.0F, 8.0F, 7.0F, 6.0F, 0.0F, true);
      this.nose = new ЭЩ(this);
      this.nose.setRotationPoint(0.0F, 14.0F, -5.0F);
      this.nose.setTextureOffset(45, 20).addBox(-2.0F, -0.5F, -7.5F, 4.0F, 3.0F, 2.0F, 0.0F, true);
      this.ear1 = new ЭЩ(this);
      this.ear1.setRotationPoint(0.0F, 14.0F, -5.0F);
      this.setRotationAngle(this.ear1, 0.0F, -0.1745329F, 0.0F);
      this.ear1.setTextureOffset(45, 27).addBox(1.5F, -6.0F, -4.0F, 4.0F, 4.0F, 2.0F, 0.0F, true);
      this.ear2 = new ЭЩ(this);
      this.ear2.setRotationPoint(0.0F, 14.0F, -5.0F);
      this.setRotationAngle(this.ear2, 0.0F, 0.1745329F, 0.0F);
      this.ear2.setTextureOffset(45, 34).addBox(-5.5F, -6.0F, -4.0F, 4.0F, 4.0F, 2.0F, 0.0F, true);
      this.bodyfront = new ЭЩ(this);
      this.bodyfront.setRotationPoint(-4.5F, 11.0F, -6.0F);
      this.setRotationAngle(this.bodyfront, 0.0872665F, 0.0F, 0.0F);
      this.bodyfront.setTextureOffset(2, 45).addBox(0.0F, 0.0F, 0.0F, 9.0F, 8.0F, 9.0F, 0.0F, true);
      this.bodyback = new ЭЩ(this);
      this.bodyback.setRotationPoint(-5.0F, 10.0F, 3.0F);
      this.setRotationAngle(this.bodyback, -0.0872665F, 0.0F, 0.0F);
      this.bodyback.setTextureOffset(2, 26).addBox(0.0F, 0.0F, 0.0F, 10.0F, 8.0F, 10.0F, 0.0F, true);
      this.leg1 = new ЭЩ(this);
      this.leg1.setRotationPoint(1.0F, 16.0F, -5.0F);
      this.leg1.setTextureOffset(44, 50).addBox(0.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, true);
      this.foot1 = new ЭЩ(this);
      this.foot1.setRotationPoint(1.0F, 16.0F, -5.0F);
      this.foot1.setTextureOffset(47, 43).addBox(0.0F, 6.0F, -3.0F, 4.0F, 2.0F, 1.0F, 0.0F, true);
      this.leg2 = new ЭЩ(this);
      this.leg2.setRotationPoint(-1.0F, 16.0F, -5.0F);
      this.leg2.setTextureOffset(44, 50).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, true);
      this.foot2 = new ЭЩ(this);
      this.foot2.setRotationPoint(-1.0F, 16.0F, -5.0F);
      this.foot2.setTextureOffset(47, 43).addBox(-4.0F, 6.0F, -3.0F, 4.0F, 2.0F, 1.0F, 0.0F, true);
      this.leg3 = new ЭЩ(this);
      this.leg3.setRotationPoint(1.5F, 16.0F, 9.0F);
      this.leg3.setTextureOffset(44, 50).addBox(0.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, true);
      this.foot3 = new ЭЩ(this);
      this.foot3.setRotationPoint(1.5F, 16.0F, 9.0F);
      this.foot3.setTextureOffset(47, 43).addBox(0.0F, 6.0F, -3.0F, 4.0F, 2.0F, 1.0F, 0.0F, true);
      this.leg4 = new ЭЩ(this);
      this.leg4.setRotationPoint(-1.5F, 16.0F, 9.0F);
      this.leg4.setTextureOffset(44, 50).addBox(-4.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, 0.0F, true);
      this.foot4 = new ЭЩ(this);
      this.foot4.setRotationPoint(-1.5F, 16.0F, 9.0F);
      this.foot4.setTextureOffset(47, 43).addBox(-4.0F, 6.0F, -3.0F, 4.0F, 2.0F, 1.0F, 0.0F, true);
      this.tail = new ЭЩ(this);
      this.tail.setRotationPoint(0.0F, 14.0F, 11.0F);
      this.setRotationAngle(this.tail, -0.1745329F, 0.0F, 0.0F);
      this.tail.setTextureOffset(2, 3).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 5.0F, 17.0F, 0.0F, true);
      this.textureWidth = 128;
      this.textureHeight = 64;
      this.Agarrador_1 = new ЭЩ(this);
      this.Agarrador_1.setRotationPoint(-1.0F, 2.0F, -10.0F);
      this.Agarrador_1.setTextureOffset(29, 10).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 3.0F, 0.0F, true);
      this.Agarrador_2 = new ЭЩ(this);
      this.Agarrador_2.setRotationPoint(-1.0F, 4.0F, -10.0F);
      this.Agarrador_2.setTextureOffset(29, 10).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, 0.0F, true);
      this.Agarrador_3 = new ЭЩ(this);
      this.Agarrador_3.setRotationPoint(-1.0F, 6.0F, -10.0F);
      this.Agarrador_3.setTextureOffset(29, 10).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 3.0F, 0.0F, true);
      this.Cuerpo = new ЭЩ(this);
      this.Cuerpo.setRotationPoint(-2.0F, 8.0F, -5.0F);
      this.Cuerpo.setTextureOffset(43, 40).addBox(0.0F, 0.0F, 0.0F, 4.0F, 4.0F, 3.0F, 0.0F, true);
      this.Pie_1 = new ЭЩ(this);
      this.Pie_1.setRotationPoint(0.0F, 22.0F, -4.0F);
      this.setRotationAngle(this.Pie_1, 0.0F, 0.1047198F, 0.0F);
      this.Pie_1.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F, 0.0F, true);
      this.Pie_2 = new ЭЩ(this);
      this.Pie_2.setRotationPoint(-3.0F, 22.0F, -4.0F);
      this.setRotationAngle(this.Pie_2, 0.0F, -0.1047198F, 0.0F);
      this.Pie_2.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F, 0.0F, true);
      this.Pie_3 = new ЭЩ(this);
      this.Pie_3.setRotationPoint(0.0F, 21.0F, -4.0F);
      this.setRotationAngle(this.Pie_3, 0.0F, 0.1047198F, 0.0F);
      this.Pie_3.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, 0.0F, true);
      this.Pie_4 = new ЭЩ(this);
      this.Pie_4.setRotationPoint(-3.0F, 21.0F, -4.0F);
      this.setRotationAngle(this.Pie_4, 0.0F, -0.1047198F, 0.0F);
      this.Pie_4.setTextureOffset(0, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, 0.0F, true);
      this.Pantalon_1 = new ЭЩ(this);
      this.Pantalon_1.setRotationPoint(0.8F, 15.0F, -4.0F);
      this.setRotationAngle(this.Pantalon_1, 0.0F, 0.0698132F, 0.0F);
      this.Pantalon_1.setTextureOffset(1, 27).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, 0.0F, true);
      this.Pantalon_2 = new ЭЩ(this);
      this.Pantalon_2.setRotationPoint(-2.8F, 15.0F, -4.0F);
      this.Pantalon_2.setTextureOffset(0, 13).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, 0.0F, true);
      this.Pantalon_3 = new ЭЩ(this);
      this.Pantalon_3.setRotationPoint(-3.0F, 12.0F, -5.0F);
      this.Pantalon_3.setTextureOffset(0, 10).addBox(0.0F, 0.0F, 0.0F, 6.0F, 3.0F, 4.0F, 0.0F, true);
      this.Cabeza = new ЭЩ(this);
      this.Cabeza.setRotationPoint(-4.0F, 1.0F, -7.0F);
      this.Cabeza.setTextureOffset(11, 20).addBox(0.0F, 0.0F, 0.0F, 8.0F, 7.0F, 8.0F, 0.0F, true);
      this.Pierna_1 = new ЭЩ(this);
      this.Pierna_1.setRotationPoint(1.3F, 17.0F, -3.3F);
      this.Pierna_1.setTextureOffset(30, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Pierna_2 = new ЭЩ(this);
      this.Pierna_2.setRotationPoint(-2.3F, 17.0F, -3.3F);
      this.Pierna_2.setTextureOffset(30, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Pitillo_1 = new ЭЩ(this);
      this.Pitillo_1.setRotationPoint(0.0F, -1.0F, -6.0F);
      this.Pitillo_1.setTextureOffset(46, 0).addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, 0.0F, true);
      this.Pitillo_2 = new ЭЩ(this);
      this.Pitillo_2.setRotationPoint(0.0F, -1.0F, -8.0F);
      this.setRotationAngle(this.Pitillo_2, 1.53589F, 0.0F, 0.0F);
      this.Pitillo_2.setTextureOffset(54, 0).addBox(0.0F, 0.0F, 0.0F, 2.0F, 4.0F, 2.0F, 0.0F, true);
      this.Brazo_1 = new ЭЩ(this);
      this.Brazo_1.setRotationPoint(1.8F, 8.0F, -4.0F);
      this.setRotationAngle(this.Brazo_1, 0.0F, 0.0F, (float) (-Math.PI / 4));
      this.Brazo_1.setTextureOffset(23, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Brazo_2 = new ЭЩ(this);
      this.Brazo_2.setRotationPoint(4.0F, 10.0F, -4.0F);
      this.setRotationAngle(this.Brazo_2, 0.0F, 0.0F, -0.0174533F);
      this.Brazo_2.setTextureOffset(23, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Brazo_3 = new ЭЩ(this);
      this.Brazo_3.setRotationPoint(-2.0F, 8.0F, -4.0F);
      this.setRotationAngle(this.Brazo_3, 0.0F, 0.0F, 0.9773844F);
      this.Brazo_3.setTextureOffset(23, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Brazo_4 = new ЭЩ(this);
      this.Brazo_4.setRotationPoint(-5.0F, 10.0F, -4.0F);
      this.setRotationAngle(this.Brazo_4, 0.0F, 0.0F, 0.0698132F);
      this.Brazo_4.setTextureOffset(23, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, 0.0F, true);
      this.Guante_1 = new ЭЩ(this);
      this.Guante_1.setRotationPoint(3.2F, 14.0F, -5.0F);
      this.Guante_1.setTextureOffset(71, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, 0.0F, true);
      this.Guante_2 = new ЭЩ(this);
      this.Guante_2.setRotationPoint(-6.4F, 14.0F, -5.0F);
      this.Guante_2.setTextureOffset(71, 0).addBox(0.0F, 0.0F, 0.0F, 3.0F, 1.0F, 3.0F, 0.0F, true);
      this.Mano_1 = new ЭЩ(this);
      this.Mano_1.setRotationPoint(2.866667F, 15.0F, -4.0F);
      this.setRotationAngle(this.Mano_1, 0.0F, 0.3839724F, 0.0F);
      this.Mano_1.setTextureOffset(61, 27).addBox(0.0F, 0.0F, 0.0F, 3.0F, 3.0F, 2.0F, 0.0F, true);
      this.Mano_2 = new ЭЩ(this);
      this.Mano_2.setRotationPoint(-6.0F, 15.0F, -5.0F);
      this.setRotationAngle(this.Mano_2, 0.0F, -0.3839724F, 0.0F);
      this.Mano_2.setTextureOffset(61, 33).addBox(0.0F, 0.0F, 0.0F, 3.0F, 3.0F, 2.0F, 0.0F, true);
      this.textureWidth = 64;
      this.textureHeight = 64;
      this.bone = new ЭЩ(this);
      this.bone.setRotationPoint(0.0F, 24.0F, 0.0F);
      this.bone.setTextureOffset(0, 0).addBox(-8.0F, -12.0F, -6.0F, 16.0F, 7.0F, 12.0F, 0.0F, false);
      this.bone.setTextureOffset(44, 0).addBox(7.0F, -8.0F, -13.0F, 2.0F, 3.0F, 7.0F, 0.0F, false);
      this.bone.setTextureOffset(40, 40).addBox(-9.0F, -8.0F, -13.0F, 2.0F, 3.0F, 7.0F, 0.0F, false);
      this.bone.setTextureOffset(44, 27).addBox(-10.0F, -9.0F, -16.0F, 6.0F, 5.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(44, 19).addBox(4.0F, -9.0F, -16.0F, 6.0F, 5.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(32, 55).addBox(2.0F, -5.0F, -16.0F, 2.0F, 1.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(31, 19).addBox(-4.0F, -5.0F, -16.0F, 2.0F, 1.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(0, 41).addBox(-4.0F, -9.0F, -16.0F, 3.0F, 2.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(20, 39).addBox(1.0F, -9.0F, -16.0F, 3.0F, 2.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(0, 35).addBox(-6.0F, -8.0F, -9.0F, 3.0F, 3.0F, 3.0F, 0.0F, false);
      this.bone.setTextureOffset(22, 22).addBox(3.0F, -8.0F, -9.0F, 3.0F, 3.0F, 3.0F, 0.0F, false);
      this.cube_r1 = new ЭЩ(this);
      this.cube_r1.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bone.addChild(this.cube_r1);
      this.setRotationAngle(this.cube_r1, 0.0F, 0.0F, 0.3491F);
      this.cube_r1.setTextureOffset(51, 39).addBox(-11.5F, -1.8F, 4.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r1.setTextureOffset(8, 51).addBox(-11.5F, -1.8F, 0.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r1.setTextureOffset(24, 55).addBox(-11.5F, -1.8F, -6.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r1.setTextureOffset(0, 35).addBox(-12.5F, -5.8F, -6.0F, 4.0F, 4.0F, 12.0F, 0.0F, false);
      this.cube_r1.setTextureOffset(22, 23).addBox(3.3F, -13.6F, -6.0F, 5.0F, 4.0F, 12.0F, 0.0F, false);
      this.cube_r2 = new ЭЩ(this);
      this.cube_r2.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bone.addChild(this.cube_r2);
      this.setRotationAngle(this.cube_r2, 0.0F, 0.0F, -0.3491F);
      this.cube_r2.setTextureOffset(52, 52).addBox(9.5F, -1.8F, 4.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r2.setTextureOffset(16, 55).addBox(9.5F, -1.8F, 0.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r2.setTextureOffset(0, 51).addBox(9.5F, -1.8F, -6.0F, 2.0F, 6.0F, 2.0F, 0.0F, false);
      this.cube_r2.setTextureOffset(20, 39).addBox(8.5F, -5.8F, -6.0F, 4.0F, 4.0F, 12.0F, 0.0F, false);
      this.cube_r2.setTextureOffset(0, 19).addBox(-8.3F, -13.6F, -6.0F, 5.0F, 4.0F, 12.0F, 0.0F, false);
      this.cube_r3 = new ЭЩ(this);
      this.cube_r3.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bone.addChild(this.cube_r3);
      this.setRotationAngle(this.cube_r3, 0.0F, 0.0F, 0.1309F);
      this.cube_r3.setTextureOffset(0, 0).addBox(1.3F, -18.0F, -6.7F, 3.0F, 6.0F, 3.0F, 0.0F, false);
      this.cube_r4 = new ЭЩ(this);
      this.cube_r4.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bone.addChild(this.cube_r4);
      this.setRotationAngle(this.cube_r4, 0.0F, 0.0F, -0.1309F);
      this.cube_r4.setTextureOffset(0, 19).addBox(-4.3F, -18.0F, -6.7F, 3.0F, 6.0F, 3.0F, 0.0F, false);
      this.textureWidth = 128;
      this.textureHeight = 128;
      this.finnHead = new ЭЩ(this, 0, 0);
      this.finnHead.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F);
      this.finnHead.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnBody = new ЭЩ(this, 16, 16);
      this.finnBody.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 0.0F);
      this.finnBody.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnLeftArm = new ЭЩ(this, 40, 16);
      this.finnLeftArm.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, 0.0F);
      this.finnLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
      this.finnRightArm = new ЭЩ(this, 40, 16);
      this.finnRightArm.mirror = true;
      this.finnRightArm.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, 0.0F);
      this.finnRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
      this.finnLeftLeg = new ЭЩ(this, 0, 16);
      this.finnLeftLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, 0.0F);
      this.finnLeftLeg.setRotationPoint(2.0F, 12.0F, 0.0F);
      this.finnRightLeg = new ЭЩ(this, 0, 16);
      this.finnRightLeg.mirror = true;
      this.finnRightLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, 0.0F);
      this.finnRightLeg.setRotationPoint(-2.0F, 12.0F, 0.0F);
      this.finnBackpack = new ЭЩ(this, 48, 0);
      this.finnBackpack.addBox(-4.0F, 0.0F, 2.0F, 8.0F, 8.0F, 3.0F, 0.0F);
      this.finnBackpack.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnFaceAccessory = new ЭЩ(this, 33, 0);
      this.finnFaceAccessory.addBox(-3.0F, 1.0F, -5.0F, 6.0F, 6.0F, 1.0F, 0.0F);
      this.finnFaceAccessory.setRotationPoint(0.0F, -7.0F, 0.0F);
      this.finnLeftArmDetail1 = new ЭЩ(this, 49, 17);
      this.finnLeftArmDetail1.addBox(-1.0F, 6.0F, -2.0F, 1.0F, 1.0F, 2.0F, 0.0F);
      this.finnLeftArmDetail1.setRotationPoint(5.0F, 2.0F, 0.0F);
      this.finnLeftArmDetail2 = new ЭЩ(this, 49, 21);
      this.finnLeftArmDetail2.addBox(-1.0F, 7.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F);
      this.finnLeftArmDetail2.setRotationPoint(5.0F, 2.0F, 0.0F);
      this.finnRightArmDetail1 = new ЭЩ(this, 49, 24);
      this.finnRightArmDetail1.addBox(0.0F, 6.0F, -2.0F, 1.0F, 1.0F, 2.0F, 0.0F);
      this.finnRightArmDetail1.setRotationPoint(-5.0F, 2.0F, 0.0F);
      this.finnRightLegDetail1 = new ЭЩ(this, 49, 28);
      this.finnRightLegDetail1.addBox(-1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F);
      this.finnRightLegDetail1.setRotationPoint(-2.0F, 12.0F, 0.0F);
      this.finnRightArmDetail2 = new ЭЩ(this, 57, 17);
      this.finnRightArmDetail2.addBox(0.0F, 7.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F);
      this.finnRightArmDetail2.setRotationPoint(-5.0F, 2.0F, 0.0F);
      this.finnRightLegDetail2 = new ЭЩ(this, 57, 21);
      this.finnRightLegDetail2.addBox(-1.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F);
      this.finnRightLegDetail2.setRotationPoint(-2.0F, 12.0F, 0.0F);
      this.finnBackpackStrapLeft = new ЭЩ(this, 57, 24);
      this.finnBackpackStrapLeft.addBox(4.0F, 0.0F, -2.0F, 1.0F, 6.0F, 1.0F, 0.0F);
      this.finnBackpackStrapLeft.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnBackpackBuckleLeft = new ЭЩ(this, 63, 17);
      this.finnBackpackBuckleLeft.addBox(4.0F, 6.0F, -2.0F, 1.0F, 1.0F, 2.0F, 0.0F);
      this.finnBackpackBuckleLeft.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnBackpackBuckleRight = new ЭЩ(this, 63, 21);
      this.finnBackpackBuckleRight.addBox(-5.0F, 6.0F, -2.0F, 1.0F, 1.0F, 2.0F, 0.0F);
      this.finnBackpackBuckleRight.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnBackpackStrapRight = new ЭЩ(this, 63, 25);
      this.finnBackpackStrapRight.addBox(-5.0F, 0.0F, -2.0F, 1.0F, 6.0F, 1.0F, 0.0F);
      this.finnBackpackStrapRight.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnRightEar = new ЭЩ(this, 57, 12);
      this.finnRightEar.addBox(-4.0F, -10.0F, -1.0F, 2.0F, 2.0F, 2.0F, 0.0F);
      this.finnRightEar.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.finnLeftEar = new ЭЩ(this, 48, 12);
      this.finnLeftEar.addBox(2.0F, -10.0F, -1.0F, 2.0F, 2.0F, 2.0F, 0.0F);
      this.finnLeftEar.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.armRightpad = new ЭЩ(this, 70, 10);
      this.armRightpad.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.armRightpad.addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F, 0.0F);
      this.armRight2 = new ЭЩ(this, 90, 20);
      this.armRight2.setRotationPoint(0.0F, 9.6F, 0.0F);
      this.armRight2.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.armRight2, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.armRightpad2 = new ЭЩ(this, 0, 26);
      this.armRightpad2.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.armRightpad2.addBox(-2.5F, 0.0F, -2.5F, 5.0F, 7.0F, 5.0F, 0.0F);
      this.handRight = new ЭЩ(this, 20, 26);
      this.handRight.setRotationPoint(0.0F, 8.0F, 0.0F);
      this.handRight.addBox(-2.0F, 0.0F, -2.5F, 4.0F, 4.0F, 5.0F, 0.0F);
      this.setRotationAngle(this.handRight, 0.0F, 0.0F, -0.05235988F);
      this.legRightpad = new ЭЩ(this, 73, 33);
      this.legRightpad.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.legRightpad.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F, 0.0F);
      this.legRight2 = new ЭЩ(this, 20, 35);
      this.legRight2.setRotationPoint(0.0F, 9.6F, 0.0F);
      this.legRight2.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.legRight2, 0.034906585F, 0.0F, 0.0F);
      this.legRightpad2 = new ЭЩ(this, 0, 39);
      this.legRightpad2.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.legRightpad2.addBox(-2.5F, 0.0F, -3.0F, 5.0F, 7.0F, 6.0F, 0.0F);
      this.footRight = new ЭЩ(this, 22, 39);
      this.footRight.setRotationPoint(0.0F, 8.0F, 0.0F);
      this.footRight.addBox(-2.5F, 0.0F, -6.0F, 5.0F, 3.0F, 8.0F, 0.0F);
      this.setRotationAngle(this.footRight, -0.034906585F, 0.0F, 0.0F);
      this.legLeftpad = new ЭЩ(this, 48, 39);
      this.legLeftpad.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.legLeftpad.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F, 0.0F);
      this.legLeft2 = new ЭЩ(this, 72, 48);
      this.legLeft2.setRotationPoint(0.0F, 9.6F, 0.0F);
      this.legLeft2.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.legLeft2, 0.034906585F, 0.0F, 0.0F);
      this.legLeftpad2 = new ЭЩ(this, 16, 50);
      this.legLeftpad2.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.legLeftpad2.addBox(-2.5F, 0.0F, -3.0F, 5.0F, 7.0F, 6.0F, 0.0F);
      this.footLeft = new ЭЩ(this, 72, 50);
      this.footLeft.setRotationPoint(0.0F, 8.0F, 0.0F);
      this.footLeft.addBox(-2.5F, 0.0F, -6.0F, 5.0F, 3.0F, 8.0F, 0.0F);
      this.setRotationAngle(this.footLeft, -0.034906585F, 0.0F, 0.0F);
      this.armLeftpad = new ЭЩ(this, 38, 54);
      this.armLeftpad.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.armLeftpad.addBox(-2.5F, 0.0F, -2.5F, 5.0F, 9.0F, 5.0F, 0.0F);
      this.armLeft2 = new ЭЩ(this, 90, 48);
      this.armLeft2.setRotationPoint(0.0F, 9.6F, 0.0F);
      this.armLeft2.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.setRotationAngle(this.armLeft2, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.armLeftpad2 = new ЭЩ(this, 0, 58);
      this.armLeftpad2.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.armLeftpad2.addBox(-2.5F, 0.0F, -2.5F, 5.0F, 7.0F, 5.0F, 0.0F);
      this.handLeft = new ЭЩ(this, 58, 56);
      this.handLeft.setRotationPoint(0.0F, 8.0F, 0.0F);
      this.handLeft.addBox(-1.0F, 0.0F, -2.5F, 4.0F, 4.0F, 5.0F, 0.0F);
      this.setRotationAngle(this.handLeft, 0.0F, 0.0F, 0.05235988F);
      this.jaw = new ЭЩ(this, 49, 65);
      this.jaw.setRotationPoint(0.0F, 0.5F, 0.0F);
      this.jaw.addBox(-5.0F, 0.0F, -4.5F, 10.0F, 3.0F, 9.0F, 0.0F);
      this.setRotationAngle(this.jaw, 0.08726646F, 0.0F, 0.0F);
      this.frednose = new ЭЩ(this, 17, 67);
      this.frednose.setRotationPoint(0.0F, -2.0F, -4.5F);
      this.frednose.addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 3.0F, 0.0F);
      this.earRight = new ЭЩ(this, 8, 0);
      this.earRight.setRotationPoint(-4.5F, -5.5F, 0.0F);
      this.earRight.addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, 0.0F);
      this.setRotationAngle(this.earRight, 0.05235988F, 0.0F, (float) (-Math.PI / 3));
      this.earLeft = new ЭЩ(this, 40, 0);
      this.earLeft.setRotationPoint(4.5F, -5.5F, 0.0F);
      this.earLeft.addBox(-1.0F, -3.0F, -0.5F, 2.0F, 3.0F, 1.0F, 0.0F);
      this.setRotationAngle(this.earLeft, 0.05235988F, 0.0F, (float) (Math.PI / 3));
      this.hat = new ЭЩ(this, 70, 24);
      this.hat.setRotationPoint(0.0F, -8.4F, 0.0F);
      this.hat.addBox(-3.0F, -0.5F, -3.0F, 6.0F, 1.0F, 6.0F, 0.0F);
      this.setRotationAngle(this.hat, (float) (-Math.PI / 180.0), 0.0F, 0.0F);
      this.earRightpad = new ЭЩ(this, 85, 0);
      this.earRightpad.setRotationPoint(0.0F, -1.0F, 0.0F);
      this.earRightpad.addBox(-2.0F, -5.0F, -1.0F, 4.0F, 4.0F, 2.0F, 0.0F);
      this.earRightpad_1 = new ЭЩ(this, 40, 39);
      this.earRightpad_1.setRotationPoint(0.0F, -1.0F, 0.0F);
      this.earRightpad_1.addBox(-2.0F, -5.0F, -1.0F, 4.0F, 4.0F, 2.0F, 0.0F);
      this.hat2 = new ЭЩ(this, 78, 61);
      this.hat2.setRotationPoint(0.0F, 0.1F, 0.0F);
      this.hat2.addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, 0.0F);
      this.setRotationAngle(this.hat2, (float) (-Math.PI / 180.0), 0.0F, 0.0F);
      this.legRight2.addChild(this.footRight);
      this.fredhead.addChild(this.earRight);
      this.legLeft.addChild(this.legLeftpad);
      this.earLeft.addChild(this.earRightpad_1);
      this.fredbody.addChild(this.legLeft);
      this.armRight2.addChild(this.armRightpad2);
      this.armLeft2.addChild(this.handLeft);
      this.fredbody.addChild(this.armLeft);
      this.fredbody.addChild(this.legRight);
      this.armLeft.addChild(this.armLeft2);
      this.legRight.addChild(this.legRight2);
      this.armLeft2.addChild(this.armLeftpad2);
      this.legLeft.addChild(this.legLeft2);
      this.fredhead.addChild(this.hat);
      this.earRight.addChild(this.earRightpad);
      this.fredbody.addChild(this.crotch);
      this.fredbody.addChild(this.torso);
      this.armRight.addChild(this.armRight2);
      this.armRight2.addChild(this.handRight);
      this.fredbody.addChild(this.fredhead);
      this.legRight.addChild(this.legRightpad);
      this.fredhead.addChild(this.frednose);
      this.legLeft2.addChild(this.legLeftpad2);
      this.armRight.addChild(this.armRightpad);
      this.armLeft.addChild(this.armLeftpad);
      this.hat.addChild(this.hat2);
      this.legRight2.addChild(this.legRightpad2);
      this.fredhead.addChild(this.jaw);
      this.fredbody.addChild(this.armRight);
      this.legLeft2.addChild(this.footLeft);
      this.fredhead.addChild(this.earLeft);
      this.body = new ЭЩ(this);
      this.body.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.body.setTextureOffset(34, 8).addBox(-4.0F, 6.0F, -3.0F, 8.0F, 12.0F, 6.0F);
      this.body.setTextureOffset(15, 10).addBox(-3.0F, 9.0F, 3.0F, 6.0F, 8.0F, 3.0F);
      this.body.setTextureOffset(26, 0).addBox(-3.0F, 5.0F, -3.0F, 6.0F, 1.0F, 6.0F);
      this.eye = new ЭЩ(this);
      this.eye.setTextureOffset(0, 10).addBox(-3.0F, 7.0F, -4.0F, 6.0F, 4.0F, 1.0F);
      this.left_leg = new ЭЩ(this);
      this.left_leg.setRotationPoint(-2.0F, 18.0F, 0.0F);
      this.left_leg.setTextureOffset(0, 0).addBox(2.9F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F, 0.0F);
      this.right_leg = new ЭЩ(this);
      this.right_leg.setRotationPoint(2.0F, 18.0F, 0.0F);
      this.right_leg.setTextureOffset(13, 0).addBox(-5.9F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F);
      this.sahurParts = new ЭЩ[28];
      this.sahurParts[0] = this.createSahurPart(
         10.42857F,
         7.94286F,
         8.42857F,
         11.0F,
         9.08571F,
         11.28571F,
         new int[]{70, 29, 69, 24},
         new int[]{71, 24, 70, 29},
         new int[]{69, 29, 70, 31},
         new int[]{75, 29, 76, 31},
         new int[]{64, 29, 69, 31},
         new int[]{70, 29, 75, 31}
      );
      this.sahurParts[1] = this.createSahurPart(
         10.0F,
         8.0F,
         9.42857F,
         12.28572F,
         9.71429F,
         13.42857F,
         new int[]{47, 7, 43, 0},
         new int[]{51, 0, 47, 7},
         new int[]{43, 7, 47, 10},
         new int[]{54, 7, 58, 10},
         new int[]{36, 7, 43, 10},
         new int[]{47, 7, 54, 10}
      );
      this.sahurParts[2] = this.createSahurPart(
         11.14286F,
         7.94286F,
         8.28571F,
         11.71429F,
         9.08571F,
         10.0F,
         new int[]{40, 31, 39, 28},
         new int[]{41, 28, 40, 31},
         new int[]{39, 31, 40, 33},
         new int[]{43, 31, 44, 33},
         new int[]{36, 31, 39, 33},
         new int[]{40, 31, 43, 33}
      );
      this.sahurParts[3] = this.createSahurPart(
         11.85714F,
         7.94286F,
         8.28571F,
         12.42857F,
         9.08571F,
         10.57143F,
         new int[]{17, 60, 16, 56},
         new int[]{18, 56, 17, 60},
         new int[]{16, 60, 17, 62},
         new int[]{21, 60, 22, 62},
         new int[]{12, 60, 16, 62},
         new int[]{17, 60, 21, 62}
      );
      this.sahurParts[4] = this.createSahurPart(
         9.71429F,
         7.94286F,
         8.71429F,
         10.28571F,
         9.08571F,
         11.57143F,
         new int[]{6, 61, 5, 56},
         new int[]{7, 56, 6, 61},
         new int[]{5, 61, 6, 63},
         new int[]{11, 61, 12, 63},
         new int[]{0, 61, 5, 63},
         new int[]{6, 61, 11, 63}
      );
      this.sahurParts[5] = this.createSahurPart(
         8.42857F,
         16.0F,
         11.42857F,
         10.14286F,
         23.42857F,
         13.14286F,
         new int[]{50, 23, 47, 20},
         new int[]{53, 20, 50, 23},
         new int[]{47, 23, 50, 36},
         new int[]{53, 23, 56, 36},
         new int[]{44, 23, 47, 36},
         new int[]{50, 23, 53, 36}
      );
      this.sahurParts[6] = this.createSahurPart(
         15.0F,
         16.0F,
         11.42857F,
         16.71429F,
         23.42857F,
         13.14286F,
         new int[]{47, 23, 50, 20},
         new int[]{50, 20, 53, 23},
         new int[]{50, 23, 47, 36},
         new int[]{56, 23, 53, 36},
         new int[]{53, 23, 50, 36},
         new int[]{47, 23, 44, 36}
      );
      this.sahurParts[7] = this.createSahurPart(
         15.42857F,
         16.57143F,
         9.71429F,
         16.57143F,
         17.71429F,
         14.28572F,
         new int[]{46, 18, 44, 10},
         new int[]{48, 10, 46, 18},
         new int[]{44, 18, 46, 20},
         new int[]{54, 18, 56, 20},
         new int[]{36, 18, 44, 20},
         new int[]{46, 18, 54, 20}
      );
      this.sahurParts[8] = this.createSahurPart(
         14.85714F,
         16.0F,
         0.0F,
         17.14286F,
         18.28572F,
         10.28571F,
         new int[]{22, 52, 18, 34},
         new int[]{26, 34, 22, 52},
         new int[]{18, 52, 22, 56},
         new int[]{40, 52, 44, 56},
         new int[]{0, 52, 18, 56},
         new int[]{22, 52, 40, 56}
      );
      this.sahurParts[9] = this.createSahurPart(
         10.28571F,
         9.14286F,
         11.42857F,
         12.0F,
         16.57143F,
         13.14286F,
         new int[]{50, 39, 47, 36},
         new int[]{53, 36, 50, 39},
         new int[]{47, 39, 50, 52},
         new int[]{53, 39, 56, 52},
         new int[]{44, 39, 47, 52},
         new int[]{50, 39, 53, 52}
      );
      this.sahurParts[10] = this.createSahurPart(
         12.85714F,
         8.0F,
         9.42857F,
         15.14286F,
         9.71429F,
         13.42857F,
         new int[]{43, 7, 47, 0},
         new int[]{47, 0, 51, 7},
         new int[]{47, 7, 43, 10},
         new int[]{58, 7, 54, 10},
         new int[]{54, 7, 47, 10},
         new int[]{43, 7, 36, 10}
      );
      this.sahurParts[11] = this.createSahurPart(
         13.14286F,
         9.14286F,
         11.42857F,
         14.85714F,
         16.57143F,
         13.14286F,
         new int[]{47, 39, 50, 36},
         new int[]{50, 36, 53, 39},
         new int[]{50, 39, 47, 52},
         new int[]{56, 39, 53, 52},
         new int[]{53, 39, 50, 52},
         new int[]{47, 39, 44, 52}
      );
      this.sahurParts[12] = this.createSahurPart(
         13.42857F,
         7.94286F,
         8.28571F,
         14.0F,
         9.08571F,
         10.0F,
         new int[]{39, 31, 40, 28},
         new int[]{40, 28, 41, 31},
         new int[]{40, 31, 39, 33},
         new int[]{44, 31, 43, 33},
         new int[]{43, 31, 40, 33},
         new int[]{39, 31, 36, 33}
      );
      this.sahurParts[13] = this.createSahurPart(
         14.14286F,
         7.94286F,
         8.42857F,
         14.71429F,
         9.08571F,
         11.28571F,
         new int[]{69, 29, 70, 24},
         new int[]{70, 24, 71, 29},
         new int[]{70, 29, 69, 31},
         new int[]{76, 29, 75, 31},
         new int[]{75, 29, 70, 31},
         new int[]{69, 29, 64, 31}
      );
      this.sahurParts[14] = this.createSahurPart(
         14.85714F,
         7.94286F,
         8.71429F,
         15.42857F,
         9.08571F,
         11.57143F,
         new int[]{5, 61, 6, 56},
         new int[]{6, 56, 7, 61},
         new int[]{6, 61, 5, 63},
         new int[]{12, 61, 11, 63},
         new int[]{11, 61, 6, 63},
         new int[]{5, 61, 0, 63}
      );
      this.sahurParts[15] = this.createSahurPart(
         12.71429F,
         7.94286F,
         8.28571F,
         13.28572F,
         9.08571F,
         10.57143F,
         new int[]{16, 60, 17, 56},
         new int[]{17, 56, 18, 60},
         new int[]{17, 60, 16, 62},
         new int[]{22, 60, 21, 62},
         new int[]{21, 60, 17, 62},
         new int[]{16, 60, 12, 62}
      );
      this.sahurParts[16] = this.createSahurPart(
         10.0F,
         15.42857F,
         9.71429F,
         15.14286F,
         29.71429F,
         14.85714F,
         new int[]{18, 9, 9, 0},
         new int[]{27, 0, 18, 9},
         new int[]{9, 9, 18, 34},
         new int[]{27, 9, 36, 34},
         new int[]{0, 9, 9, 34},
         new int[]{18, 9, 27, 34}
      );
      this.sahurParts[17] = this.createSahurPart(
         9.71429F,
         21.14286F,
         9.54286F,
         15.42857F,
         24.0F,
         9.54286F,
         new int[]{54, 52, 44, 52},
         new int[]{64, 52, 54, 52},
         new int[]{44, 52, 54, 57},
         new int[]{54, 52, 64, 57},
         new int[]{44, 52, 44, 57},
         new int[]{54, 52, 54, 57}
      );
      this.sahurParts[18] = this.createSahurPart(
         9.71429F,
         25.14286F,
         9.14286F,
         12.0F,
         27.42857F,
         10.28571F,
         new int[]{62, 12, 58, 10},
         new int[]{66, 10, 62, 12},
         new int[]{58, 12, 62, 16},
         new int[]{64, 12, 68, 16},
         new int[]{56, 12, 58, 16},
         new int[]{62, 12, 64, 16}
      );
      this.sahurParts[19] = this.createSahurPart(
         10.0F,
         25.28572F,
         9.02857F,
         11.71429F,
         27.0F,
         9.02857F,
         new int[]{59, 28, 56, 28},
         new int[]{62, 28, 59, 28},
         new int[]{56, 28, 59, 31},
         new int[]{59, 28, 62, 31},
         new int[]{56, 28, 56, 31},
         new int[]{59, 28, 59, 31}
      );
      this.sahurParts[20] = this.createSahurPart(
         9.42857F,
         27.37143F,
         9.08571F,
         12.28572F,
         27.94286F,
         9.65714F,
         new int[]{62, 22, 57, 21},
         new int[]{67, 21, 62, 22},
         new int[]{57, 22, 62, 23},
         new int[]{63, 22, 68, 23},
         new int[]{56, 22, 57, 23},
         new int[]{62, 22, 63, 23}
      );
      this.sahurParts[21] = this.createSahurPart(
         12.0F,
         24.14286F,
         8.85714F,
         13.14286F,
         27.57143F,
         10.0F,
         new int[]{40, 22, 38, 20},
         new int[]{42, 20, 40, 22},
         new int[]{38, 22, 40, 28},
         new int[]{42, 22, 44, 28},
         new int[]{36, 22, 38, 28},
         new int[]{40, 22, 42, 28}
      );
      this.sahurParts[22] = this.createSahurPart(
         9.57143F,
         24.0F,
         9.0F,
         11.28571F,
         25.14286F,
         10.14286F,
         new int[]{27, 58, 24, 56},
         new int[]{30, 56, 27, 58},
         new int[]{24, 58, 27, 60},
         new int[]{29, 58, 32, 60},
         new int[]{22, 58, 24, 60},
         new int[]{27, 58, 29, 60}
      );
      this.sahurParts[23] = this.createSahurPart(
         13.85714F,
         24.0F,
         9.0F,
         15.57143F,
         25.14286F,
         10.14286F,
         new int[]{24, 58, 27, 56},
         new int[]{27, 56, 30, 58},
         new int[]{27, 58, 24, 60},
         new int[]{32, 58, 29, 60},
         new int[]{29, 58, 27, 60},
         new int[]{24, 58, 22, 60}
      );
      this.sahurParts[24] = this.createSahurPart(
         12.85714F,
         27.37143F,
         9.08571F,
         15.71429F,
         27.94286F,
         9.65714F,
         new int[]{57, 22, 62, 21},
         new int[]{62, 21, 67, 22},
         new int[]{62, 22, 57, 23},
         new int[]{68, 22, 63, 23},
         new int[]{63, 22, 62, 23},
         new int[]{57, 22, 56, 23}
      );
      this.sahurParts[25] = this.createSahurPart(
         13.14286F,
         25.14286F,
         9.14286F,
         15.42857F,
         27.42857F,
         10.28571F,
         new int[]{58, 12, 62, 10},
         new int[]{62, 10, 66, 12},
         new int[]{62, 12, 58, 16},
         new int[]{68, 12, 64, 16},
         new int[]{64, 12, 62, 16},
         new int[]{58, 12, 56, 16}
      );
      this.sahurParts[26] = this.createSahurPart(
         13.42857F,
         25.28572F,
         9.02857F,
         15.14286F,
         27.0F,
         9.02857F,
         new int[]{59, 28, 56, 28},
         new int[]{62, 28, 59, 28},
         new int[]{56, 28, 59, 31},
         new int[]{59, 28, 62, 31},
         new int[]{56, 28, 56, 31},
         new int[]{59, 28, 59, 31}
      );
      this.sahurParts[27] = this.createSahurPart(
         11.71429F,
         20.85714F,
         9.14286F,
         13.42857F,
         22.57143F,
         10.28571F,
         new int[]{61, 18, 58, 16},
         new int[]{64, 16, 61, 18},
         new int[]{58, 18, 61, 21},
         new int[]{63, 18, 66, 21},
         new int[]{56, 18, 58, 21},
         new int[]{61, 18, 63, 21}
      );
   }

   private boolean applyCustomModelsToFriends() {
      return BiConsumerImpl.й != null && BiConsumerImpl.й.module76 != null && BiConsumerImpl.й.module76.applyOnFriendsSetting.getValue();
   }

   @Override
   public void setRotationAngles(ск var1, float var2, float var3, float var4, float var5, float var6) {
      this.entity = var1;
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      this.bipedLeftLegwear.copyModelAngles(this.bipedLeftLeg);
      this.bipedRightLegwear.copyModelAngles(this.bipedRightLeg);
      this.bipedLeftArmwear.copyModelAngles(this.bipedLeftArm);
      this.bipedRightArmwear.copyModelAngles(this.bipedRightArm);
      this.bipedBodyWear.copyModelAngles(this.bipedBody);
      if (var1.getItemStackFromSlot(м2.CHEST).isEmpty()) {
         if (var1.isCrouching()) {
            this.bipedCape.rotationPointZ = 1.4F;
            this.bipedCape.rotationPointY = 1.85F;
         } else {
            this.bipedCape.rotationPointZ = 0.0F;
            this.bipedCape.rotationPointY = 0.0F;
         }
      } else if (var1.isCrouching()) {
         this.bipedCape.rotationPointZ = 0.3F;
         this.bipedCape.rotationPointY = 0.8F;
      } else {
         this.bipedCape.rotationPointZ = -1.1F;
         this.bipedCape.rotationPointY = -0.85F;
      }
   }

   private ЭЩ createSahurPart(
      float var1, float var2, float var3, float var4, float var5, float var6, int[] var7, int[] var8, int[] var9, int[] var10, int[] var11, int[] var12
   ) {
      ЭЩ var13 = new ЭЩ(this);
      var13.setTextureSize(128, 128);
      float var14 = var4 - var1;
      float var15 = var5 - var2;
      float var16 = var6 - var3;
      int[][] var17 = new int[][]{var7, var8, var9, var10, var11, var12};
      var13.cubeList.add(new э7(var17, var1 - 12.0F, var2 - 24.0F, var3 - 12.0F, var14, var15, var16, 0.0F, 0.0F, 0.0F, false, 128.0F, 128.0F));
      return var13;
   }

   @Override
   public void accept(ЭЩ var1) {
      if (this.modelRenderers == null) {
         this.modelRenderers = Lists.newArrayList();
      }

      this.modelRenderers.add(var1);
   }

   @Override
   public void setVisible(boolean var1) {
      super.setVisible(var1);
      this.bipedLeftArmwear.showModel = var1;
      this.bipedRightArmwear.showModel = var1;
      this.bipedLeftLegwear.showModel = var1;
      this.bipedRightLegwear.showModel = var1;
      this.bipedBodyWear.showModel = var1;
      this.bipedCape.showModel = var1;
      this.bipedDeadmau5Head.showModel = var1;
   }

   private boolean hasCustomModels() {
      return BiConsumerImpl.й != null && BiConsumerImpl.й.module76 != null && BiConsumerImpl.й.module76.isEnabled();
   }
}
