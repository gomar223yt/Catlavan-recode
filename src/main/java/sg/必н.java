package sg;

import de.maxhenkel.voicechat.voice.common.Packet;
import java.util.Random;

public abstract class 必н extends Ео implements Packet {
   Фн sprite;
   int age;
   int maxAge;
   Random rand;

   protected 必н(Э诶 var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected float getMaxV() {
      return this.sprite.getMaxV();
   }

   @Override
   protected float getMaxU() {
      return this.sprite.getMaxU();
   }

   @Override
   protected float getMinV() {
      return this.sprite.getMinV();
   }

   @Override
   protected float getMinU() {
      return this.sprite.getMinU();
   }

   public void selectSpriteWithAge(яЦ var1) {
      this.setSprite(var1.get(this.age, this.maxAge));
   }

   protected void setSprite(Фн var1) {
      this.sprite = var1;
   }

   public void selectSpriteRandomly(яЦ var1) {
      this.setSprite(var1.get(this.rand));
   }

   protected 必н(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
   }
}
