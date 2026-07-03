package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class юl implements МЖ {
   List placeUnder;
   List placeIn;
   Codec field_236636_a_;
   List placeOn;
   йщ toPlace;

   public static void ФШ() {
      field_236636_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("to_place").forGetter(var0x -> var0x.toPlace),
                  йщ.CODEC.listOf().fieldOf("place_on").forGetter(var0x -> var0x.placeOn),
                  йщ.CODEC.listOf().fieldOf("place_in").forGetter(var0x -> var0x.placeIn),
                  йщ.CODEC.listOf().fieldOf("place_under").forGetter(var0x -> var0x.placeUnder)
               )
               .apply(var0, юl::new)
      );
   }

   public юl(йщ var1, List var2, List var3, List var4) {
      this.toPlace = var1;
      this.placeOn = var2;
      this.placeIn = var3;
      this.placeUnder = var4;
   }
}
