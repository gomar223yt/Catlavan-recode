package catlavan.config;

import catlavan.util.OptiFineLanguageManager;

public class TriStateSetting extends EnumProperty {
   static String[] VALUES;
   static String[] DISPLAY_VALUES;

   public boolean isEnabled() {
      return this.getCurrentIndex() == 1;
   }

   public static void init() {
      VALUES = new String[]{"default", "true", "false"};
      DISPLAY_VALUES = new String[]{"Default", "ON", "OFF"};
   }

   @Override
   public String getDisplayValue() {
      if (this.isDefault()) {
         return OptiFineLanguageManager.getDefaultGeneratorName();
      } else if (this.isEnabled()) {
         return OptiFineLanguageManager.method4002();
      } else {
         return this.isDisabled() ? OptiFineLanguageManager.getOffName() : super.getDisplayValue();
      }
   }

   public TriStateSetting(String var1, String var2, int var3) {
      super(var1, VALUES, var2, DISPLAY_VALUES, var3);
   }

   public boolean isDefault() {
      return this.getCurrentIndex() == 0;
   }

   public boolean isDisabled() {
      return this.getCurrentIndex() == 2;
   }
}
