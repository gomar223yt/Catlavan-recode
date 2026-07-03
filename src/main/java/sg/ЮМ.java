package sg;

class ЮМ extends В诶 implements Runnable {
   boolean enabled;
   String name;

   public ЮМ(String var1, Runnable var2, Runnable var3, boolean var4) {
      super(var1, var2, var3);
      this.enabled = var4;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ЮМ var2 = (ЮМ)var1;
         return this.enabled == var2.enabled;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Boolean.hashCode(this.enabled);
   }

   @Override
   public String toString() {
      return this.name + "[" + this.enabled + "]";
   }
}
