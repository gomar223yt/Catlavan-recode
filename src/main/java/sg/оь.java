package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class оь extends рИ implements Consumer {
   ЭЩ slimeBodies;
   ЭЩ slimeRightEye;
   ЭЩ slimeLeftEye;
   ЭЩ slimeMouth;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.slimeBodies, this.slimeRightEye, this.slimeLeftEye, this.slimeMouth);
   }

   public оь(int var1) {
      this.slimeBodies = new ЭЩ(this, 0, var1);
      this.slimeRightEye = new ЭЩ(this, 32, 0);
      this.slimeLeftEye = new ЭЩ(this, 32, 4);
      this.slimeMouth = new ЭЩ(this, 32, 8);
      if (var1 > 0) {
         this.slimeBodies.addBox(-3.0F, 17.0F, -3.0F, 6.0F, 6.0F, 6.0F);
         this.slimeRightEye.addBox(-3.25F, 18.0F, -3.5F, 2.0F, 2.0F, 2.0F);
         this.slimeLeftEye.addBox(1.25F, 18.0F, -3.5F, 2.0F, 2.0F, 2.0F);
         this.slimeMouth.addBox(0.0F, 21.0F, -3.5F, 1.0F, 1.0F, 1.0F);
      } else {
         this.slimeBodies.addBox(-4.0F, 16.0F, -4.0F, 8.0F, 8.0F, 8.0F);
      }
   }
}
