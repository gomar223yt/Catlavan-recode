package sg;

import java.util.concurrent.Callable;

class У3 implements Callable, Тх {
   String key;
   String value;

   public String getKey() {
      return this.key;
   }

   public String getValue() {
      return this.value;
   }

   public У3(String var1, Object var2) {
      this.key = var1;
      if (var2 == null) {
         this.value = "~~NULL~~";
      } else if (var2 instanceof Throwable) {
         Throwable var3 = (Throwable)var2;
         this.value = "~~ERROR~~ " + var3.getClass().getSimpleName() + ": " + var3.getMessage();
      } else {
         this.value = var2.toString();
      }
   }
}
