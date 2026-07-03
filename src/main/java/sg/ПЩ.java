package sg;

import java.util.function.Supplier;

public class ПЩ extends ЮГ implements Supplier {
   Аж RENDER_TYPE;

   @Override
   public Аж getRenderType() {
      return RENDER_TYPE;
   }

   public static void ЩЬ() {
      RENDER_TYPE = Аж.getEyes(new до("textures/entity/spider_eyes.png"));
   }

   public ПЩ(8у var1) {
      super(var1);
   }
}
