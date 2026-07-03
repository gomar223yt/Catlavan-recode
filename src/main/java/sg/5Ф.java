package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.UUID;
import java.util.function.Function;

class 5Ф implements Function {
   UUID target;
   Щш type;
   int value;

   public _Ф/* $VF was: 5Ф*/(UUID var1, Щш var2, int var3) {
      this.target = var1;
      this.type = var2;
      this.value = var3;
   }

   public int weightedValue() {
      return this.value * this.type.weight;
   }

   public static DataResult read(Dynamic var0) {
      return DataResult.unbox(
         DataResult.instance()
            .group(var0.get("Target").read(хф.CODEC), var0.get("Type").asString().map(Щш::byId), var0.get("Value").asNumber().map(Number::intValue))
            .apply(DataResult.instance(), 5Ф::new)
      );
   }

   @Override
   public String toString() {
      return "GossipEntry{target=" + this.target + ", type=" + this.type + ", value=" + this.value + "}";
   }

   public Dynamic write(DynamicOps var1) {
      return new Dynamic(
         var1,
         var1.createMap(
            ImmutableMap.of(
               var1.createString("Target"),
               хф.CODEC.encodeStart(var1, this.target).result().orElseThrow(RuntimeException::new),
               var1.createString("Type"),
               var1.createString(this.type.id),
               var1.createString("Value"),
               var1.createInt(this.value)
            )
         )
      );
   }
}
