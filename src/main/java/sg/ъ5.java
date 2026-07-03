package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.function.Function;

public final class ъ5 implements Function {
   цМ pos;
   мд dimension;
   Codec CODEC;

   public цМ getPos() {
      return this.pos;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.dimension, this.pos);
   }

   public static ъ5 getPosition(мд var0, цМ var1) {
      return new ъ5(var0, var1);
   }

   private ъ5(мд var1, цМ var2) {
      this.dimension = var1;
      this.pos = var2;
   }

   public мд getDimension() {
      return this.dimension;
   }

   public static void 弟弟5() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(Вг.CODEC.fieldOf("dimension").forGetter(ъ5::getDimension), цМ.CODEC.fieldOf("pos").forGetter(ъ5::getPos))
               .apply(var0, ъ5::getPosition)
      );
   }

   @Override
   public String toString() {
      return this.dimension.toString() + " " + this.pos;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ъ5 var2 = (ъ5)var1;
         return Objects.equals(this.dimension, var2.dimension) && Objects.equals(this.pos, var2.pos);
      } else {
         return false;
      }
   }
}
