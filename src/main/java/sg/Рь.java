package sg;

import java.util.function.Consumer;

public class Рь implements Consumer {
   float active;
   int duration;

   public float getActive() {
      return this.active;
   }

   public int getDuration() {
      return this.duration;
   }

   public Рь(int var1, float var2) {
      this.duration = var1;
      this.active = var2;
   }
}
