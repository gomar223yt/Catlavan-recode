package sg;

import java.io.File;
import java.util.List;
import java.util.function.Consumer;

public interface ЮЭ extends Consumer {
   long timeStart();

   default long nanoTime() {
      return this.timeStart() - this.timeStop();
   }

   int ticksStop();

   List getDataPoints(String var1);

   static String decodePath(String var0) {
      return var0.replace('\u001e', '.');
   }

   long timeStop();

   int ticksStart();

   boolean writeToFile(File var1);

   default int ticksSpend() {
      return this.ticksStart() - this.ticksStop();
   }
}
