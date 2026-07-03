package sg;

import java.util.Optional;

class рМ implements Чм {
   public Optional read(6д var1) {
      int var2 = var1.readVarInt();
      return var2 == 0 ? Optional.empty() : Optional.of(Лм.getStateById(var2));
   }

   public Optional copyValue(Optional var1) {
      return var1;
   }

   public void write(6д var1, Optional var2) {
      if (var2.isPresent()) {
         var1.writeVarInt(Лм.getStateId((йщ)var2.get()));
      } else {
         var1.writeVarInt(0);
      }
   }
}
