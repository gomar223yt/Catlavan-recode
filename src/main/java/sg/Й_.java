package sg;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.function.Supplier;

public class Й_ implements дб {
   Supplier factory;

   @Override
   public void write(ArgumentType var1, JsonObject var2) {
   }

   @Override
   public void write(ArgumentType var1, 6д var2) {
   }

   public Й_(Supplier var1) {
      this.factory = var1;
   }

   @Override
   public ArgumentType read(6д var1) {
      return (ArgumentType)this.factory.get();
   }
}
