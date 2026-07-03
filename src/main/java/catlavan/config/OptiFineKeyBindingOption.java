package catlavan.config;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import sg.3Э;
import sg.щ6;
import sg.щЖ;

public class OptiFineKeyBindingOption extends 3Э implements BiConsumer {
   public void setKeyValue(щ6 var1, int var2) {
      var1.setOptionValueOF(this, var2);
   }

   public щЖ getKeyComponent(щ6 var1, 3Э var2) {
      return var1.getKeyComponentOF(var2);
   }

   public OptiFineKeyBindingOption(String var1) {
      super(var1, (BiConsumer)null, (BiFunction)null);
      super.setter = this::setKeyValue;
      super.getter = this::getKeyComponent;
   }
}
