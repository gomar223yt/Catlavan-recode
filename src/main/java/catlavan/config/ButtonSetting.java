package catlavan.config;

import java.util.function.Supplier;
import sg.ъI;

public class ButtonSetting extends AbstractModuleSetting implements Runnable {
   Supplier visibilitySupplier;
   Runnable clickAction;

   public ButtonSetting setVisibilitySupplier(Supplier var1) {
      this.visibilitySupplier = var1;
      return this;
   }

   public ButtonSetting(String var1, String var2, Runnable var3) {
      super(var1, var2);
      this.clickAction = var3;
   }

   @Override
   public ъI getType() {
      return ъI.BUTTON_SETTING;
   }
}
