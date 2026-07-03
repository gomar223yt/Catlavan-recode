package sg;

import java.text.MessageFormat;
import java.util.function.BooleanSupplier;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class ъl extends Logger implements BooleanSupplier {
   org.apache.logging.log4j.Logger 9;

   @Override
   public void log(LogRecord var1) {
      this.log(var1.getLevel(), var1.getMessage());
   }

   @Override
   public void log(Level var1, String var2, Object[] var3) {
      this.log(var1, MessageFormat.format(var2, var3));
   }

   @Override
   public void log(Level var1, String var2, Object var3) {
      if (var1 == Level.FINE) {
         this.9.debug(var2, var3);
      } else if (var1 == Level.WARNING) {
         this.9.warn(var2, var3);
      } else if (var1 == Level.SEVERE) {
         this.9.error(var2, var3);
      } else if (var1 == Level.INFO) {
         this.9.info(var2, var3);
      } else {
         this.9.trace(var2, var3);
      }
   }

   @Override
   public void log(Level var1, String var2) {
      if (var1 == Level.FINE) {
         this.9.debug(var2);
      } else if (var1 == Level.WARNING) {
         this.9.warn(var2);
      } else if (var1 == Level.SEVERE) {
         this.9.error(var2);
      } else if (var1 == Level.INFO) {
         this.9.info(var2);
      } else {
         this.9.trace(var2);
      }
   }

   public ъl(org.apache.logging.log4j.Logger var1) {
      super("logger", null);
      this.9 = var1;
   }

   @Override
   public void log(Level var1, String var2, Throwable var3) {
      if (var1 == Level.FINE) {
         this.9.debug(var2, var3);
      } else if (var1 == Level.WARNING) {
         this.9.warn(var2, var3);
      } else if (var1 == Level.SEVERE) {
         this.9.error(var2, var3);
      } else if (var1 == Level.INFO) {
         this.9.info(var2, var3);
      } else {
         this.9.trace(var2, var3);
      }
   }
}
