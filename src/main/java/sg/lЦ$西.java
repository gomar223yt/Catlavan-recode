package sg;

import java.util.function.Function;

public class lЦ$西 implements Function {
   чщ key;
   Object value;
   boolean dirty;

   public чщ getKey() {
      return this.key;
   }

   public void setValue(Object var1) {
      this.value = var1;
   }

   public Object getValue() {
      return this.value;
   }

   public void setDirty(boolean var1) {
      this.dirty = var1;
   }

   public boolean isDirty() {
      return this.dirty;
   }

   public lЦ$西 copy() {
      return new lЦ$西(this.key, this.key.getSerializer().copyValue(this.value));
   }

   public lЦ$西(чщ var1, Object var2) {
      this.key = var1;
      this.value = var2;
      this.dirty = true;
   }
}
