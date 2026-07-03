package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public class Е7 implements МЖ {
   Optional exit;
   boolean exact;
   Codec field_236522_a_;

   private Е7(Optional var1, boolean var2) {
      this.exit = var1;
      this.exact = var2;
   }

   public boolean func_214701_c() {
      return this.exact;
   }

   public Optional func_214700_b() {
      return this.exit;
   }

   public static void 弟Э() {
      field_236522_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(цМ.CODEC.optionalFieldOf("exit").forGetter(var0x -> var0x.exit), Codec.BOOL.fieldOf("exact").forGetter(var0x -> var0x.exact))
               .apply(var0, Е7::new)
      );
   }

   public static Е7 func_214698_a() {
      return new Е7(Optional.empty(), false);
   }

   public static Е7 func_214702_a(цМ var0, boolean var1) {
      return new Е7(Optional.of(var0), var1);
   }
}
