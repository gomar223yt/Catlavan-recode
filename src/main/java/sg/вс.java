package sg;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.MapLike;
import java.util.stream.Stream;

class вс implements MapLike {
   ЛЛ val$compoundnbt;
   аб this$0;

   public Stream entries() {
      return this.val$compoundnbt.keySet().stream().map(var2 -> Pair.of(this.this$0.createString(var2), var1.get(var2)));
   }

   public 衣弟 get(衣弟 var1) {
      return this.val$compoundnbt.get(var1.getString());
   }

   @Override
   public String toString() {
      return "MapLike[" + this.val$compoundnbt + "]";
   }

   вс(аб var1, ЛЛ var2) {
      this.this$0 = var1;
      this.val$compoundnbt = var2;
      super();
   }

   public 衣弟 get(String var1) {
      return this.val$compoundnbt.get(var1);
   }
}
