package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;

public class 8э implements МЖ {
   цМ crystalBeamTarget;
   boolean crystalInvulnerable;
   List spikes;
   Codec field_236644_a_;

   public _э/* $VF was: 8э*/(boolean var1, List var2, цМ var3) {
      this(var1, var2, Optional.ofNullable(var3));
   }

   public цМ getCrystalBeamTarget() {
      return this.crystalBeamTarget;
   }

   public boolean isCrystalInvulnerable() {
      return this.crystalInvulnerable;
   }

   private _э/* $VF was: 8э*/(boolean var1, List var2, Optional var3) {
      this.crystalInvulnerable = var1;
      this.spikes = var2;
      this.crystalBeamTarget = (цМ)var3.orElse((цМ)null);
   }

   public static void ц衣() {
      field_236644_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.BOOL.fieldOf("crystal_invulnerable").orElse(false).forGetter(var0x -> var0x.crystalInvulnerable),
                  衣а.field_236357_a_.listOf().fieldOf("spikes").forGetter(var0x -> var0x.spikes),
                  цМ.CODEC.optionalFieldOf("crystal_beam_target").forGetter(var0x -> Optional.ofNullable(var0x.crystalBeamTarget))
               )
               .apply(var0, 8э::new)
      );
   }

   public List getSpikes() {
      return this.spikes;
   }
}
