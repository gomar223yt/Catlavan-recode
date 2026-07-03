package catlavan.config;

import java.util.Arrays;
import java.util.function.Supplier;
import sg.ъI;

public class ModeSetting extends AbstractModuleSetting implements Supplier {
   int selectedIndex;
   String[] modes;
   Supplier visibilitySupplier;
   String ERROR_VALUE;

   public int getIndex() {
      return this.selectedIndex;
   }

   public void setByName(String var1) {
      this.selectedIndex = Arrays.asList(this.modes).indexOf(var1);
   }

   public ModeSetting(String var1, String var2, String var3, String... var4) {
      super(var1, var2);
      this.modes = var4;
      this.selectedIndex = Arrays.asList(var4).indexOf(var3);
   }

   public boolean is(String var1) {
      return this.getValue().equals(var1);
   }

   public ModeSetting setVisibility(Supplier var1) {
      this.visibilitySupplier = var1;
      return this;
   }

   @Override
   public ъI getType() {
      return ъI.MODE_SETTING;
   }

   public void setIndex(int var1) {
      this.selectedIndex = var1;
   }

   public void setIndexRaw(int var1) {
      this.selectedIndex = var1;
   }

   public String getValue() {
      return this.selectedIndex >= 0 && this.selectedIndex < this.modes.length ? this.modes[this.selectedIndex] : this.modes[0];
   }
}
