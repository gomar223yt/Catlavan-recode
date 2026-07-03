package catlavan.config;

import java.util.function.Supplier;
import sg.ъI;

public class BooleanSetting extends AbstractModuleSetting implements Supplier {
   boolean value;
   String description;
   Supplier valueSupplier;

   public BooleanSetting(String var1, String var2, boolean var3, String var4) {
      super(var1, var4);
      this.value = var3;
      this.description = var2;
   }

   public String getDescription() {
      return this.description;
   }

   public boolean getValue() {
      return this.value;
   }

   public BooleanSetting setSupplier(Supplier var1) {
      this.valueSupplier = var1;
      return this;
   }

   public void toggle() {
      this.value = !this.value;
   }

   @Override
   public ъI getType() {
      return ъI.BOOLEAN_OPTION;
   }

   public void setValue(boolean var1) {
      this.value = var1;
   }

   public BooleanSetting(String var1, boolean var2, String var3) {
      super(var1, var3);
      this.value = var2;
   }
}
