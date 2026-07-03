package catlavan.util;

import sg.2Ф;
import sg.Ф8;

public final class KeyValuePair implements McContextHolder {
   Ф8 key;
   2Ф value;

   @Override
   public String toString() {
      return this.key.toString() + this.value.toString();
   }

   private KeyValuePair(Ф8 var1, 2Ф var2) {
      this.key = var1;
      this.value = var2;
   }

   public 2Ф getValue() {
      return this.value;
   }

   public Ф8 getKey() {
      return this.key;
   }
}
