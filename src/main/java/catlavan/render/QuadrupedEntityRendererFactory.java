package catlavan.render;

import catlavan.util.Reflector;
import sg.1Х;
import sg.З3;
import sg.ЭЛ;
import sg.ЭЩ;

public abstract class QuadrupedEntityRendererFactory extends EntityModelFactory {
   @Override
   public String[] getPartNames() {
      return new String[]{"head", "body", "leg1", "leg2", "leg3", "leg4"};
   }

   public QuadrupedEntityRendererFactory(1Х var1, String var2, float var3) {
      super(var1, var2, var3);
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ЭЛ)) {
         return null;
      } else {
         ЭЛ var3 = (ЭЛ)var1;
         if (var2.equals("head")) {
            return (ЭЩ)Reflector.field_Lsg33.getElement(var3, 0);
         } else if (var2.equals("body")) {
            return (ЭЩ)Reflector.field_Lsg33.getElement(var3, 1);
         } else if (var2.equals("leg1")) {
            return (ЭЩ)Reflector.field_Lsg33.getElement(var3, 2);
         } else if (var2.equals("leg2")) {
            return (ЭЩ)Reflector.field_Lsg33.getElement(var3, 3);
         } else if (var2.equals("leg3")) {
            return (ЭЩ)Reflector.field_Lsg33.getElement(var3, 4);
         } else {
            return var2.equals("leg4") ? (ЭЩ)Reflector.field_Lsg33.getElement(var3, 5) : null;
         }
      }
   }
}
