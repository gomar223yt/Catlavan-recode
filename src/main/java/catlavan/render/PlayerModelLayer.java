package catlavan.render;

import catlavan.network.PacketErrorHandler;
import java.awt.Dimension;
import sg.5г;
import sg.Аж;
import sg.ГЪ;
import sg.Иц;
import sg.Н3;
import sg.ШС;
import sg.ЫК;
import sg.ЭЩ;
import sg.до;
import sg.х_;
import sg.西ж;

public class PlayerModelLayer implements PacketErrorHandler {
   public х_ getTexture() {
      return this.й;
   }

   public void render(ШС var1, Иц var2, MatrixStack var3, ЫК var4, int var5, int var6) {
      до var7 = this.л;
      if (this.ын) {
         var7 = var2.getLocationSkin();
      } else if (this.м != null) {
         if (this.й == null && this.й != null) {
            this.й = new х_(this.й);
            西ж.getInstance().getTextureManager().loadTexture(this.м, this.й);
         }

         var7 = this.м;
      } else {
         var7 = this.л;
      }

      for (int var8 = 0; var8 < this.й.length; var8++) {
         ГЪ var9 = this.й[var8];
         var3.push();
         Аж var10 = Аж.getEntityCutoutNoCull(var7);
         5г var11 = var4.getBuffer(var10);
         var9.Ь(var1, var3, var11, var5, var6);
         var3.pop();
      }
   }

   public void setModel(Н3 var1) {
      this.й = var1;
   }

   public PlayerModelLayer(Dimension var1, boolean var2, ГЪ[] var3) {
      this.й = null;
      this.ын = false;
      this.й = new ГЪ[0];
      this.м = null;
      this.й = null;
      this.й = null;
      this.л = new до("textures/block/red_wool.png");
      this.й = var1;
      this.ын = var2;
      this.й = var3;
   }

   public до getCustomTextureLocation() {
      return this.м;
   }

   public void setCustomTextureLocation(до var1) {
      this.м = var1;
   }

   public static ЭЩ getBipedPart(ШС var0, int var1) {
      switch (var1) {
         case 0:
            return var0.bipedBody;
         case 1:
            return var0.bipedHead;
         case 2:
            return var0.bipedLeftArm;
         case 3:
            return var0.bipedRightArm;
         case 4:
            return var0.bipedLeftLeg;
         case 5:
            return var0.bipedRightLeg;
         default:
            return null;
      }
   }

   public Н3 getModel() {
      return this.й;
   }

   public boolean usePlayerSkin() {
      return this.ын;
   }

   static {
      Кз = 0;
      КО = 0;
      КЮ = 0;
      КМ = 0;
      Кс = 0;
      КР = 0;
      Км = 0;
   }
}
