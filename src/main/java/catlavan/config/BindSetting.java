package catlavan.config;

import java.util.function.Supplier;
import sg.ф9;
import sg.ъI;

public class BindSetting extends AbstractModuleSetting implements Supplier {
   Supplier valueSupplier;
   int keyCode;
   ф9 settingOptions;

   public BindSetting withSupplier(Supplier var1) {
      this.valueSupplier = var1;
      return this;
   }

   public BindSetting(String var1, int var2, String var3, ф9 var4) {
      super(var1, var3);
      this.keyCode = var2;
      this.settingOptions = var4;
   }

   public void setKeyCode(int var1) {
      this.keyCode = var1;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   @Override
   public ъI getType() {
      return ъI.BIND_SETTING;
   }
}
