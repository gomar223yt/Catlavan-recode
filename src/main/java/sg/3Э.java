package sg;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class 3Э extends Оь implements BiConsumer {
   BiConsumer setter;
   BiFunction getter;

   @Override
   public ГК createWidget(щ6 var1, int var2, int var3, int var4) {
      return new дД(var2, var3, var4, 20, this, this.getName(var1), var2x -> {
         this.setValueIndex(var1, 1);
         var2x.setMessage(this.getName(var1));
      });
   }

   public _Э/* $VF was: 3Э*/(String var1, BiConsumer var2, BiFunction var3) {
      super(var1);
      this.setter = var2;
      this.getter = var3;
   }

   public void setValueIndex(щ6 var1, int var2) {
      this.setter.accept(var1, var2);
      var1.saveOptions();
   }

   public щЖ getName(щ6 var1) {
      return (щЖ)this.getter.apply(var1, this);
   }
}
