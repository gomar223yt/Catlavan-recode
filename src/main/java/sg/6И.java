package sg;

import java.util.function.Supplier;

public class 6И implements Supplier {
   String lock;
   static 6И EMPTY_CODE;

   public boolean func_219964_a(мЕ var1) {
      return this.lock.isEmpty() || !var1.isEmpty() && var1.hasDisplayName() && this.lock.equals(var1.getDisplayName().getString());
   }

   public static void ф5() {
      EMPTY_CODE = new 6И("");
   }

   public void write(ЛЛ var1) {
      if (!this.lock.isEmpty()) {
         var1.putString("Lock", this.lock);
      }
   }

   public _И/* $VF was: 6И*/(String var1) {
      this.lock = var1;
   }

   public static 6И read(ЛЛ var0) {
      return var0.contains("Lock", 8) ? new 6И(var0.getString("Lock")) : EMPTY_CODE;
   }
}
