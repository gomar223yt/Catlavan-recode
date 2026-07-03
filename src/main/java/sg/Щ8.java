package sg;

import java.util.function.Consumer;
import java.util.function.Function;

public abstract class Щ8 extends З3 implements Consumer {
   boolean isChild = true;
   float swingProgress;
   boolean isSitting;

   public void setLivingAnimations(ЪЮ var1, float var2, float var3, float var4) {
   }

   public abstract void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6);

   protected Щ8(Function var1) {
      super(var1);
   }

   public void copyModelAttributesTo(Щ8 var1) {
      var1.swingProgress = this.swingProgress;
      var1.isSitting = this.isSitting;
      var1.isChild = this.isChild;
   }

   protected Щ8() {
      this(Аж::getEntityCutoutNoCull);
   }
}
