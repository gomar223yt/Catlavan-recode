package sg;

import java.util.List;
import java.util.function.Function;

class 8Т implements еъ, еъ$ы {
   до id;
   еъ tag;

   @Override
   public до getName() {
      return this.id;
   }

   private еъ getTag() {
      if (this.tag == null) {
         throw new IllegalStateException("Tag " + this.id + " used before it was bound");
      } else {
         return this.tag;
      }
   }

   private _Т/* $VF was: 8Т*/(до var1) {
      this.id = var1;
   }

   void fetchTag(Function var1) {
      this.tag = (еъ)var1.apply(this.id);
   }

   @Override
   public List getAllElements() {
      return this.getTag().getAllElements();
   }

   @Override
   public boolean contains(Object var1) {
      return this.getTag().contains(var1);
   }
}
