package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import catlavan.render.ModelElement;
import catlavan.render.ShadersRender;
import java.util.function.ToDoubleFunction;

public class ОЙ extends щк implements ToDoubleFunction {
   int age;
   ЪЮ item;
   ЪЮ target;
   ЧН renderTypeBuffers;
   西_ renderManager;

   @Override
   public void tick() {
      this.age++;
      if (this.age == 3) {
         this.setExpired();
      }
   }

   public ОЙ(西_ var1, ЧН var2, Э诶 var3, ЪЮ var4, ЪЮ var5) {
      this(var1, var2, var3, var4, var5, var4.getMotion());
   }

   @Override
   public void renderParticle(5г var1, П诶 var2, float var3) {
      ModelElement var4 = null;
      if (Config.isShaders()) {
         var4 = ShadersRender.programGbuffersHandWater;
         ShadersRender.onEntityRemoved(this.item);
      }

      float var5 = ((float)this.age + var3) / 3.0F;
      var5 *= var5;
      double var6 = УХ.lerp((double)var3, this.target.lastTickPosX, this.target.getPosX());
      double var8 = УХ.lerp((double)var3, this.target.lastTickPosY, this.target.getPosY()) + 0.5;
      double var10 = УХ.lerp((double)var3, this.target.lastTickPosZ, this.target.getPosZ());
      double var12 = УХ.lerp((double)var5, this.item.getPosX(), var6);
      double var14 = УХ.lerp((double)var5, this.item.getPosY(), var8);
      double var16 = УХ.lerp((double)var5, this.item.getPosZ(), var10);
      _щ var18 = this.renderTypeBuffers.getBufferSource();
      Ды var19 = var2.getProjectedView();
      this.renderManager
         .renderEntityStatic(
            this.item,
            var12 - var19.getX(),
            var14 - var19.getY(),
            var16 - var19.getZ(),
            this.item.rotationYaw,
            var3,
            new MatrixStack(),
            var18,
            this.renderManager.getPackedLight(this.item, var3)
         );
      var18.finish();
      if (Config.isShaders()) {
         ShadersRender.setRenderViewEntity((ЪЮ)null);
         ShadersRender.updateProgramUniforms(var4);
      }
   }

   private ОЙ(西_ var1, ЧН var2, Э诶 var3, ЪЮ var4, ЪЮ var5, Ды var6) {
      super(var3, var4.getPosX(), var4.getPosY(), var4.getPosZ(), var6.x, var6.y, var6.z);
      this.renderTypeBuffers = var2;
      this.item = this.func_239181_a_(var4);
      this.target = var5;
      this.renderManager = var1;
   }

   private ЪЮ func_239181_a_(ЪЮ var1) {
      return (ЪЮ)(!(var1 instanceof нр) ? var1 : ((нр)var1).func_234273_t_());
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.CUSTOM;
   }
}
