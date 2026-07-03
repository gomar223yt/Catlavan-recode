package sg;

import org.lwjgl.openal.AL10;

public class Е诶 implements зВ {
   Ды clientLocation;
   float gain = 1.0F;

   public Ды getClientLocation() {
      return this.clientLocation;
   }

   public void init() {
      this.setPosition(Ды.ZERO);
      this.setOrientation(0с.ZN, 0с.YP);
   }

   public void setOrientation(0с var1, 0с var2) {
      AL10.alListenerfv(4111, new float[]{var1.getX(), var1.getY(), var1.getZ(), var2.getX(), var2.getY(), var2.getZ()});
   }

   public Е诶() {
      this.clientLocation = Ды.ZERO;
   }

   public void setPosition(Ды var1) {
      this.clientLocation = var1;
      AL10.alListener3f(4100, (float)var1.x, (float)var1.y, (float)var1.z);
   }

   public float getGain() {
      return this.gain;
   }

   public void setGain(float var1) {
      AL10.alListenerf(4106, var1);
      this.gain = var1;
   }
}
