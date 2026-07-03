package sg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class юД implements цЭ {
   static Logger LOGGER;
   int loadedChunks;
   int totalChunks;
   long nextLogTime = Long.MAX_VALUE;
   long startTime;

   public static void яц() {
      LOGGER = LogManager.getLogger();
   }

   public int getPercentDone() {
      return УХ.floor((float)this.loadedChunks * 100.0F / (float)this.totalChunks);
   }

   @Override
   public void start(ъС var1) {
      this.nextLogTime = 诶У.milliTime();
      this.startTime = this.nextLogTime;
   }

   public юД(int var1) {
      int var2 = var1 * 2 + 1;
      this.totalChunks = var2 * var2;
   }

   @Override
   public void stop() {
      LOGGER.info("Time elapsed: {} ms", 诶У.milliTime() - this.startTime);
      this.nextLogTime = Long.MAX_VALUE;
   }

   @Override
   public void statusChanged(ъС var1, РМ var2) {
      if (var2 == РМ.FULL) {
         this.loadedChunks++;
      }

      int var3 = this.getPercentDone();
      if (诶У.milliTime() > this.nextLogTime) {
         this.nextLogTime += 500L;
         LOGGER.info(new йа("menu.preparingSpawn", УХ.clamp(var3, 0, 100)).getString());
      }
   }
}
