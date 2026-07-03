package sg;

import java.util.Random;
import java.util.function.Consumer;

public class хъ extends жн implements Consumer {
   Random rand;
   ЪЮ attachedEntity;
   Э诶 world;
   Х5 particleTypes;
   int age;
   int lifetime;

   public хъ(Э诶 var1, ЪЮ var2, Х5 var3, int var4) {
      this(var1, var2, var3, var4, var2.getMotion());
   }

   @Override
   public void tick() {
      for (int var1 = 0; var1 < 16; var1++) {
         double var2 = (double)(this.rand.nextFloat() * 2.0F - 1.0F);
         double var4 = (double)(this.rand.nextFloat() * 2.0F - 1.0F);
         double var6 = (double)(this.rand.nextFloat() * 2.0F - 1.0F);
         if (!(var2 * var2 + var4 * var4 + var6 * var6 > 1.0)) {
            double var8 = this.attachedEntity.getPosXWidth(var2 / 4.0);
            double var10 = this.attachedEntity.getPosYHeight(0.5 + var4 / 4.0);
            double var12 = this.attachedEntity.getPosZWidth(var6 / 4.0);
            this.world.addParticle(this.particleTypes, false, var8, var10, var12, var2, var4 + 0.2, var6);
         }
      }

      this.age++;
      if (this.age >= this.lifetime) {
         this.setExpired();
      }
   }

   public хъ(Э诶 var1, ЪЮ var2, Х5 var3) {
      this(var1, var2, var3, 3);
   }

   private хъ(Э诶 var1, ЪЮ var2, Х5 var3, int var4, Ды var5) {
      super(var1, var2.getPosX(), var2.getPosYHeight(0.5), var2.getPosZ(), var5.x, var5.y, var5.z);
      this.attachedEntity = var2;
      this.lifetime = var4;
      this.particleTypes = var3;
      this.tick();
   }
}
