package catlavan.config;

import catlavan.util.BiConsumerImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import sg.ъI;

public class MultiBoxSetting extends AbstractModuleSetting implements Supplier {
   List checkboxList;
   String SEPARATOR;
   Supplier visibilitySupplier;
   String DISPLAY_SEPARATOR;

   public String getSelectedString() {
      ArrayList var1 = new ArrayList();

      for (BooleanSetting var3 : this.checkboxList) {
         if (var3.getValue()) {
            var1.add(var3.displayName);
         }
      }

      return String.join(SEPARATOR, var1);
   }

   public List getSelectedList() {
      return this.checkboxList.stream().filter(BooleanSetting::getValue).collect(Collectors.toList());
   }

   public boolean isCheckedByIndex(int var1) {
      return ((BooleanSetting)this.checkboxList.get(var1)).getValue();
   }

   public boolean isCheckedByNameOnly(String var1) {
      return Objects.requireNonNull(this.checkboxList.stream().filter(var1x -> var1x.displayName.equalsIgnoreCase(var1)).findFirst().orElse(null)).getValue();
   }

   public void setCheckedByName(String var1, boolean var2) {
      Objects.requireNonNull(this.checkboxList.stream().filter(var1x -> var1x.displayName.equalsIgnoreCase(var1)).findFirst().orElse(null)).setValue(var2);
   }

   public MultiBoxSetting setVisibilitySupplier(Supplier var1) {
      this.visibilitySupplier = var1;
      return this;
   }

   public MultiBoxSetting(String var1, String var2, BooleanSetting... var3) {
      super(var1, var2);
      this.checkboxList = List.of(var3);
   }

   public void setCheckedByIndex(int var1, boolean var2) {
      ((BooleanSetting)this.checkboxList.get(var1)).setValue(var2);
   }

   @Override
   public ъI getType() {
      return ъI.MULTI_BOX_SETTING;
   }

   public String getDisplayString() {
      ArrayList var1 = new ArrayList();

      for (BooleanSetting var3 : this.checkboxList) {
         if (var3.getValue()) {
            if (BiConsumerImpl.юь) {
               var1.add(var3.internalName);
            } else {
               var1.add(var3.displayName);
            }
         }
      }

      return String.join(DISPLAY_SEPARATOR, var1);
   }
}
