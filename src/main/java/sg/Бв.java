package sg;

import java.util.OptionalInt;

public class Бв implements Runnable {
   int width;
   int height;
   OptionalInt fullscreenWidth;
   OptionalInt fullscreenHeight;
   boolean fullscreen;

   public Бв(int var1, int var2, OptionalInt var3, OptionalInt var4, boolean var5) {
      this.width = var1;
      this.height = var2;
      this.fullscreenWidth = var3;
      this.fullscreenHeight = var4;
      this.fullscreen = var5;
   }
}
