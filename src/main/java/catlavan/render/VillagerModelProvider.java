package catlavan.render;

import catlavan.util.Reflector;
import sg.1Х;
import sg.З3;
import sg.ЭЩ;
import sg.я_;

public abstract class VillagerModelProvider extends EntityModelFactory {
   public VillagerModelProvider(1Х var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   public VillagerModelProvider(1Х var1, String var2, float var3, String[] var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof я_)) {
         return null;
      } else {
         я_ var3 = (я_)var1;
         if (var2.equals("head")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 0);
         } else if (var2.equals("hat")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 1);
         } else if (var2.equals("body")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 2);
         } else if (var2.equals("arms")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 3);
         } else if (var2.equals("right_leg")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 4);
         } else if (var2.equals("left_leg")) {
            return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 5);
         } else {
            if (var2.equals("nose")) {
               ЭЩ var4 = (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 0);
               if (var4 != null) {
                  return var4.getChild(0);
               }
            }

            if (var2.equals("right_arm")) {
               return (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 6);
            } else {
               return var2.equals("left_arm") ? (ЭЩ)Reflector.itemRendererEnumGroup.getElement(var3, 7) : null;
            }
         }
      }
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"head", "hat", "body", "arms", "right_leg", "left_leg", "nose", "right_arm", "left_arm"};
   }
}
