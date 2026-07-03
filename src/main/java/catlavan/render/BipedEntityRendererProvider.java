package catlavan.render;

import java.util.function.Function;
import sg.1Х;
import sg.З3;
import sg.ШС;
import sg.ЭЩ;

public abstract class BipedEntityRendererProvider extends EntityModelFactory implements Function {
   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ШС)) {
         return null;
      } else {
         ШС var3 = (ШС)var1;
         if (var2.equals("head")) {
            return var3.bipedHead;
         } else if (var2.equals("headwear")) {
            return var3.bipedHeadwear;
         } else if (var2.equals("body")) {
            return var3.bipedBody;
         } else if (var2.equals("left_arm")) {
            return var3.bipedLeftArm;
         } else if (var2.equals("right_arm")) {
            return var3.bipedRightArm;
         } else if (var2.equals("left_leg")) {
            return var3.bipedLeftLeg;
         } else {
            return var2.equals("right_leg") ? var3.bipedRightLeg : null;
         }
      }
   }

   public BipedEntityRendererProvider(1Х var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"head", "headwear", "body", "left_arm", "right_arm", "left_leg", "right_leg"};
   }
}
