package catlavan.config;

import catlavan.util.McContextHolder;
import sg.ъI;

public class StringSetting extends AbstractModuleSetting implements McContextHolder {
   String value;

   public String getValue() {
      return this.value;
   }

   public StringSetting(String var1, String var2, String var3) {
      super(var1, var3);
      this.value = var2;
   }

   @Override
   public ъI getType() {
      return ъI.STRING_SETTING;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
