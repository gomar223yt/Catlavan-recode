package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class ЦБ extends З3 implements Consumer {
   ЭЩ modelRenderer = new ЭЩ(32, 32, 0, 6);
   до TEXTURE_LOCATION;

   public ЦБ() {
      super(Аж::getEntitySolid);
      this.modelRenderer.addBox(-0.5F, 2.0F, -0.5F, 1.0F, 25.0F, 1.0F, 0.0F);
      ЭЩ var1 = new ЭЩ(32, 32, 4, 0);
      var1.addBox(-1.5F, 0.0F, -0.5F, 3.0F, 2.0F, 1.0F);
      this.modelRenderer.addChild(var1);
      ЭЩ var2 = new ЭЩ(32, 32, 4, 3);
      var2.addBox(-2.5F, -3.0F, -0.5F, 1.0F, 4.0F, 1.0F);
      this.modelRenderer.addChild(var2);
      ЭЩ var3 = new ЭЩ(32, 32, 0, 0);
      var3.addBox(-0.5F, -4.0F, -0.5F, 1.0F, 4.0F, 1.0F, 0.0F);
      this.modelRenderer.addChild(var3);
      ЭЩ var4 = new ЭЩ(32, 32, 4, 3);
      var4.mirror = true;
      var4.addBox(1.5F, -3.0F, -0.5F, 1.0F, 4.0F, 1.0F);
      this.modelRenderer.addChild(var4);
   }

   public static void Ще() {
      TEXTURE_LOCATION = new до("textures/entity/trident.png");
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.modelRenderer.render(var1, var2, var3, var4, var5, var6, var7, var8);
   }
}
