package sg;

import java.util.OptionalInt;

class Т弟 implements Чм {
   public void write(6д var1, OptionalInt var2) {
      var1.writeVarInt(var2.orElse(-1) + 1);
   }

   public OptionalInt copyValue(OptionalInt var1) {
      return var1;
   }

   public OptionalInt read(6д var1) {
      int var2 = var1.readVarInt();
      return var2 == 0 ? OptionalInt.empty() : OptionalInt.of(var2 - 1);
   }
}
