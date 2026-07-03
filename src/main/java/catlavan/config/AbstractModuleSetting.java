package catlavan.config;

import catlavan.util.BiConsumerImpl;
import java.awt.Color;
import java.util.function.Supplier;
import sg.ъI;

public abstract class AbstractModuleSetting implements Supplier {
   String internalName;
   String displayName;
   Supplier visibilitySupplier = () -> true;
   Color color = Color.WHITE;

   public abstract ъI getType();

   public String getInternalName() {
      return this.internalName;
   }

   public String getName() {
      return BiConsumerImpl.юь ? this.getInternalName() : this.displayName;
   }

   public Boolean getVisibility() {
      return (Boolean)this.visibilitySupplier.get();
   }

   public AbstractModuleSetting(String var1, String var2) {
      this.displayName = var1;
      this.internalName = var2;
   }

   public String getDisplayName() {
      return this.displayName;
   }
}
