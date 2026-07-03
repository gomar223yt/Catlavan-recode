package sg;

import java.lang.constant.Constable;
import java.util.Random;

public class ЬБ extends 必н implements Constable, Comparable {
   Э诶 world;
   цМ sourcePos;
   Фн sprite;
   float u;
   йщ sourceState;
   float v;
   float particleGravity;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleScale;
   Random rand;
   double posX;
   double posY;
   double posZ;

   @Override
   public жЬ getRenderType() {
      return жЬ.TERRAIN_SHEET;
   }

   @Override
   protected float getMaxU() {
      return this.sprite.getInterpolatedU((double)(this.u / 4.0F * 16.0F));
   }

   @Override
   protected float getMinV() {
      return this.sprite.getInterpolatedV((double)(this.v / 4.0F * 16.0F));
   }

   @Override
   public int getBrightnessForRender(float var1) {
      int var2 = super.getBrightnessForRender(var1);
      int var3 = 0;
      if (this.world.isBlockLoaded(this.sourcePos)) {
         var3 = Б弟.getCombinedLight(this.world, this.sourcePos);
      }

      return var2 == 0 ? var3 : var2;
   }

   @Override
   protected float getMinU() {
      return this.sprite.getInterpolatedU((double)((this.u + 1.0F) / 4.0F * 16.0F));
   }

   public ЬБ setBlockPos(цМ var1) {
      this.sourcePos = var1;
      if (this.sourceState.isIn(Рщ.GRASS_BLOCK)) {
         return this;
      } else {
         this.multiplyColor(var1);
         return this;
      }
   }

   @Override
   protected float getMaxV() {
      return this.sprite.getInterpolatedV((double)((this.v + 1.0F) / 4.0F * 16.0F));
   }

   public ЬБ(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12, йщ var14) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.sourceState = var14;
      this.setSprite(西ж.getInstance().getBlockRendererDispatcher().getBlockModelShapes().getTexture(var14));
      this.particleGravity = 1.0F;
      this.particleRed = 0.6F;
      this.particleGreen = 0.6F;
      this.particleBlue = 0.6F;
      this.particleScale /= 2.0F;
      this.u = this.rand.nextFloat() * 3.0F;
      this.v = this.rand.nextFloat() * 3.0F;
   }

   public ЬБ init() {
      this.sourcePos = new цМ(this.posX, this.posY, this.posZ);
      if (this.sourceState.isIn(Рщ.GRASS_BLOCK)) {
         return this;
      } else {
         this.multiplyColor(this.sourcePos);
         return this;
      }
   }

   protected void multiplyColor(цМ var1) {
      int var2 = 西ж.getInstance().getBlockColors().getColor(this.sourceState, this.world, var1, 0);
      this.particleRed *= (float)(var2 >> 16 & 0xFF) / 255.0F;
      this.particleGreen *= (float)(var2 >> 8 & 0xFF) / 255.0F;
      this.particleBlue *= (float)(var2 & 0xFF) / 255.0F;
   }
}
