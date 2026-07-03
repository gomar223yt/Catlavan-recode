package sg;

import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class йб extends Оь implements Predicate {
   щЖ field_244785_aa;
   Predicate getter;
   BiConsumer setter;

   public void set(щ6 var1, String var2) {
      this.set(var1, "true".equals(var2));
   }

   public йб(String var1, Predicate var2, BiConsumer var3) {
      this(var1, (щЖ)null, var2, var3);
   }

   public щЖ func_238152_c_(щ6 var1) {
      return СТ.getComposedOptionMessage(this.getBaseMessageTranslation(), this.get(var1));
   }

   @Override
   public ГК createWidget(щ6 var1, int var2, int var3, int var4) {
      if (this.field_244785_aa != null) {
         this.setOptionValues(西ж.getInstance().fontRenderer.trimStringToWidth(this.field_244785_aa, 200));
      }

      return new дД(var2, var3, var4, 20, this, this.func_238152_c_(var1), var2x -> {
         this.nextValue(var1);
         var2x.setMessage(this.func_238152_c_(var1));
      });
   }

   public йб(String var1, щЖ var2, Predicate var3, BiConsumer var4) {
      super(var1);
      this.getter = var3;
      this.setter = var4;
      this.field_244785_aa = var2;
   }

   public void nextValue(щ6 var1) {
      this.set(var1, !this.get(var1));
      var1.saveOptions();
   }

   public boolean get(щ6 var1) {
      return this.getter.test(var1);
   }

   private void set(щ6 var1, boolean var2) {
      this.setter.accept(var1, var2);
   }
}
