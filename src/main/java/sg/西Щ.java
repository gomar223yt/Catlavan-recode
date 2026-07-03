package sg;

import java.util.function.Consumer;

public abstract class 西Щ extends ШС implements Consumer, Гг, зЙ {
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightArm;
   float swingProgress;

   public void setRotationAngles(ЗO var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles((ск)var1, var2, var3, var4, var5, var6);
      Цд.func_239105_a_(this.bipedLeftArm, this.bipedRightArm, this.isAggressive(var1), this.swingProgress, var4);
   }

   protected 西Щ(float var1, float var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public abstract boolean isAggressive(ЗO var1);
}
