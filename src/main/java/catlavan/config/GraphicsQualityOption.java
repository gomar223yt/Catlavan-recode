package catlavan.config;

import catlavan.lib.optifine.Config;
import java.util.Map;

public class GraphicsQualityOption extends EnumProperty implements Map {
   static String[] INTERNAL_VALUES;
   static String[] DISPLAY_VALUES;

   public boolean isOff() {
      return this.getCurrentIndex() == 3;
   }

   public static void init() {
      INTERNAL_VALUES = new String[]{"default", "fast", "fancy", "off"};
      DISPLAY_VALUES = new String[]{"Default", "Fast", "Fancy", "OFF"};
   }

   public boolean isDefault() {
      return this.getCurrentIndex() == 0;
   }

   public boolean isFancy() {
      return this.getCurrentIndex() == 2;
   }

   public boolean isFast() {
      return this.getCurrentIndex() == 1;
   }

   @Override
   public boolean setByName(String var1) {
      if (Config.equals(var1, "none")) {
         var1 = "off";
      }

      return super.setByName(var1);
   }

   public GraphicsQualityOption(String var1, String var2, int var3) {
      super(var1, INTERNAL_VALUES, var2, DISPLAY_VALUES, var3);
   }
}
