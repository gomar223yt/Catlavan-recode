package sg;

import java.io.Closeable;
import java.io.Flushable;
import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 必ю extends PrintStream implements AutoCloseable, Closeable, Flushable, Appendable {
   static Logger LOGGER;
   String domain;

   protected void logString(String var1) {
      LOGGER.info("[{}]: {}", this.domain, var1);
   }

   public 必ю(String var1, OutputStream var2) {
      super(var2);
      this.domain = var1;
   }

   public static void ЕМ() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public void println(Object var1) {
      this.logString(String.valueOf(var1));
   }

   @Override
   public void println(String var1) {
      this.logString(var1);
   }
}
