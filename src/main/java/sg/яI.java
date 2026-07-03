package sg;

import com.mojang.serialization.Codec;

public class яI implements МЖ {
   boolean isBeached;
   Codec field_236634_a_;

   public яI(boolean var1) {
      this.isBeached = var1;
   }

   public static void Чш() {
      field_236634_a_ = Codec.BOOL.fieldOf("is_beached").orElse(false).xmap(яI::new, var0 -> var0.isBeached).codec();
   }
}
