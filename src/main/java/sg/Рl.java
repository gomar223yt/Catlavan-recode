package sg;

import java.util.function.Consumer;

public class Рl extends ЭЛ implements Consumer {
   ЭЩ headModel;

   public Рl() {
      this(0.0F);
   }

   public Рl(float var1) {
      super(6, var1, false, 4.0F, 4.0F, 2.0F, 2.0F, 24);
      this.headModel.setTextureOffset(16, 16).addBox(-2.0F, 0.0F, -9.0F, 4.0F, 3.0F, 1.0F, var1);
   }
}
