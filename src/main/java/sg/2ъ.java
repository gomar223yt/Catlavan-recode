package sg;

import de.maxhenkel.voicechat.voice.common.Packet;

public class 2ъ extends 必н implements Packet {
   private _ъ/* $VF was: 2ъ*/(Э诶 var1, double var2, double var4, double var6, Ж弟 var8) {
      super(var1, var2, var4, var6);
      this.setSprite(西ж.getInstance().getItemRenderer().getItemModelMesher().getParticleIcon(var8));
      this.particleGravity = 0.0F;
      this.maxAge = 80;
      this.canCollide = false;
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.TERRAIN_SHEET;
   }

   @Override
   public float getScale(float var1) {
      return 0.5F;
   }
}
