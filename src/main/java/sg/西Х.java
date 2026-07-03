package sg;

import java.util.Optional;

class 西Х implements Чм {
   public Optional copyValue(Optional var1) {
      return var1;
   }

   public void write(6д var1, Optional var2) {
      if (var2.isPresent()) {
         var1.writeBoolean(true);
         var1.writeTextComponent((щЖ)var2.get());
      } else {
         var1.writeBoolean(false);
      }
   }

   public Optional read(6д var1) {
      return var1.readBoolean() ? Optional.of(var1.readTextComponent()) : Optional.empty();
   }
}
