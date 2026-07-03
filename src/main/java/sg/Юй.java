package sg;

import java.util.function.Consumer;

public class Юй implements Consumer {
   до id;

   public Юй(до var1) {
      this.id = var1;
   }

   @Override
   public String toString() {
      return "<parameter " + this.id + ">";
   }

   public до getId() {
      return this.id;
   }
}
