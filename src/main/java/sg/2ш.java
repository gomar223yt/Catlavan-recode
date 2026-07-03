package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.function.Consumer;

public class 2ш implements Consumer {
   цМ pos;
   Гш type;
   int freeTickets;
   Runnable onChange;

   @Override
   public int hashCode() {
      return this.pos.hashCode();
   }

   public цМ getPos() {
      return this.pos;
   }

   public boolean isOccupied() {
      return this.freeTickets != this.type.getMaxFreeTickets();
   }

   protected boolean claim() {
      if (this.freeTickets <= 0) {
         return false;
      } else {
         this.freeTickets--;
         this.onChange.run();
         return true;
      }
   }

   private _ш/* $VF was: 2ш*/(цМ var1, Гш var2, int var3, Runnable var4) {
      this.pos = var1.toImmutable();
      this.type = var2;
      this.freeTickets = var3;
      this.onChange = var4;
   }

   public static Codec func_234150_a_(Runnable var0) {
      return RecordCodecBuilder.create(
         var1 -> var1.group(
                  цМ.CODEC.fieldOf("pos").forGetter(var0xx -> var0xx.pos),
                  2У.POINT_OF_INTEREST_TYPE.fieldOf("type").forGetter(var0xx -> var0xx.type),
                  Codec.INT.fieldOf("free_tickets").orElse(0).forGetter(var0xx -> var0xx.freeTickets),
                  RecordCodecBuilder.point(var0)
               )
               .apply(var1, 2ш::new)
      );
   }

   protected boolean release() {
      if (this.freeTickets >= this.type.getMaxFreeTickets()) {
         return false;
      } else {
         this.freeTickets++;
         this.onChange.run();
         return true;
      }
   }

   public Гш getType() {
      return this.type;
   }

   public boolean hasSpace() {
      return this.freeTickets > 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? Objects.equals(this.pos, ((2ш)var1).pos) : false;
      }
   }

   public _ш/* $VF was: 2ш*/(цМ var1, Гш var2, Runnable var3) {
      this(var1, var2, var2.getMaxFreeTickets(), var3);
   }
}
