package sg;

import java.util.Optional;

class 3г implements Чм {
   public void write(6д var1, Optional var2) {
      var1.writeBoolean(var2.isPresent());
      if (var2.isPresent()) {
         var1.writeBlockPos((цМ)var2.get());
      }
   }

   public Optional read(6д var1) {
      return !var1.readBoolean() ? Optional.empty() : Optional.of(var1.readBlockPos());
   }

   public Optional copyValue(Optional var1) {
      return var1;
   }
}
