package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public abstract class уI implements Supplier {
   Х5$西 deserializer;
   boolean alwaysShow;

   public Х5$西 getDeserializer() {
      return this.deserializer;
   }

   public abstract Codec func_230522_e_();

   public boolean getAlwaysShow() {
      return this.alwaysShow;
   }

   protected уI(boolean var1, Х5$西 var2) {
      this.alwaysShow = var1;
      this.deserializer = var2;
   }
}
