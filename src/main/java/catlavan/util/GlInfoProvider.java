package catlavan.util;

import catlavan.render.GlStateManager;
import java.util.function.Supplier;

public class GlInfoProvider implements Supplier {
   public static String getOsVersion() {
      return GlfwUtil.getProcessorInfo();
   }

   public static String getGlVendor() {
      return GlStateManager.getString(7936);
   }

   public static String getGlRenderer() {
      return GlStateManager.getString(7937);
   }

   public static String getGlVersion() {
      return GlStateManager.getString(7938);
   }
}
