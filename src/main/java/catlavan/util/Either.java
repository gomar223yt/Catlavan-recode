package catlavan.util;

import java.util.Optional;
import java.util.function.Function;

public class Either implements Function {
   Optional left;
   Optional right;

   public static Either ofRight(Object var0) {
      return new Either(Optional.empty(), Optional.of(var0));
   }

   public Optional getLeft() {
      return this.left;
   }

   public Optional getRight() {
      return this.right;
   }

   public static Either ofLeft(Object var0) {
      return new Either(Optional.of(var0), Optional.empty());
   }

   private Either(Optional var1, Optional var2) {
      this.left = var1;
      this.right = var2;
      if (!this.left.isPresent() && !this.right.isPresent()) {
         throw new IllegalArgumentException("Both left and right are not present");
      } else if (this.left.isPresent() && this.right.isPresent()) {
         throw new IllegalArgumentException("Both left and right are present");
      }
   }
}
