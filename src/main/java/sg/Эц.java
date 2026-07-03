package sg;

import java.lang.Thread.UncaughtExceptionHandler;
import org.apache.logging.log4j.Logger;

public class Эц implements UncaughtExceptionHandler {
   Logger logger;

   @Override
   public void uncaughtException(Thread var1, Throwable var2) {
      this.logger.error("Caught previously unhandled exception :", var2);
   }

   public Эц(Logger var1) {
      this.logger = var1;
   }
}
