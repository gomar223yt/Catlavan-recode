package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class ХИ extends гы implements Consumer {
   int textureWidth = 256;
   int textureHeight = 256;
   ЭЩ head;
   ЭЩ jaw;

   public ХИ(float var1) {
      float var2 = -16.0F;
      this.head = new ЭЩ(this);
      this.head.addBox("upperlip", -6.0F, -1.0F, -24.0F, 12, 5, 16, var1, 176, 44);
      this.head.addBox("upperhead", -8.0F, -8.0F, -10.0F, 16, 16, 16, var1, 112, 30);
      this.head.mirror = true;
      this.head.addBox("scale", -5.0F, -12.0F, -4.0F, 2, 4, 6, var1, 0, 0);
      this.head.addBox("nostril", -5.0F, -3.0F, -22.0F, 2, 2, 4, var1, 112, 0);
      this.head.mirror = false;
      this.head.addBox("scale", 3.0F, -12.0F, -4.0F, 2, 4, 6, var1, 0, 0);
      this.head.addBox("nostril", 3.0F, -3.0F, -22.0F, 2, 2, 4, var1, 112, 0);
      this.jaw = new ЭЩ(this);
      this.jaw.setRotationPoint(0.0F, 4.0F, -8.0F);
      this.jaw.addBox("jaw", -6.0F, 0.0F, -16.0F, 12, 4, 16, var1, 176, 65);
      this.head.addChild(this.jaw);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      var1.push();
      var1.translate(0.0, -0.374375F, 0.0);
      var1.scale(0.75F, 0.75F, 0.75F);
      this.head.render(var1, var2, var3, var4, var5, var6, var7, var8);
      var1.pop();
   }

   @Override
   public void func_225603_a_(float var1, float var2, float var3) {
      this.jaw.rotateAngleX = (float)(Math.sin((double)(var1 * (float) Math.PI * 0.2F)) + 1.0) * 0.2F;
      this.head.rotateAngleY = var2 * (float) (Math.PI / 180.0);
      this.head.rotateAngleX = var3 * (float) (Math.PI / 180.0);
   }
}
