package catlavan.render;

import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ShaderLogger implements Map {
   static Logger LOGGER;

   public static void warn(String var0) {
      LOGGER.warn("[Shaders] " + var0);
   }

   public static void debugf(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      LOGGER.debug("[Shaders] " + var2);
   }

   public static void errorf(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      LOGGER.error("[Shaders] " + var2);
   }

   public static void warnf(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      LOGGER.warn("[Shaders] " + var2);
   }

   public static void initLogger() {
      LOGGER = LogManager.getLogger();
   }

   public static void error(String var0) {
      LOGGER.error("[Shaders] " + var0);
   }

   public static void debug(String var0) {
      LOGGER.debug("[Shaders] " + var0);
   }

   public static void infof(String var0, Object... var1) {
      String var2 = String.format(var0, var1);
      LOGGER.info("[Shaders] " + var2);
   }

   public static void info(String var0) {
      LOGGER.info("[Shaders] " + var0);
   }
}
