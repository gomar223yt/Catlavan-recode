package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class ОЫ implements Function {
   int[] LEVEL_EXPERIENCE_AMOUNTS;
   Codec CODEC;
   кЧ type;
   СХ profession;
   int level;

   public static void _Ц/* $VF was: 5Ц*/() {
      LEVEL_EXPERIENCE_AMOUNTS = new int[]{0, 10, 70, 150, 250};
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  2У.VILLAGER_TYPE.fieldOf("type").orElseGet(() -> кЧ.PLAINS).forGetter(var0x -> var0x.type),
                  2У.VILLAGER_PROFESSION.fieldOf("profession").orElseGet(() -> СХ.NONE).forGetter(var0x -> var0x.profession),
                  Codec.INT.fieldOf("level").orElse(1).forGetter(var0x -> var0x.level)
               )
               .apply(var0, ОЫ::new)
      );
   }

   public ОЫ withLevel(int var1) {
      return new ОЫ(this.type, this.profession, var1);
   }

   public static boolean canLevelUp(int var0) {
      return var0 >= 1 && var0 < 5;
   }

   public static int getExperienceNext(int var0) {
      return canLevelUp(var0) ? LEVEL_EXPERIENCE_AMOUNTS[var0] : 0;
   }

   public ОЫ withProfession(СХ var1) {
      return new ОЫ(this.type, var1, this.level);
   }

   public кЧ getType() {
      return this.type;
   }

   public ОЫ(кЧ var1, СХ var2, int var3) {
      this.type = var1;
      this.profession = var2;
      this.level = Math.max(1, var3);
   }

   public static int getExperiencePrevious(int var0) {
      return canLevelUp(var0) ? LEVEL_EXPERIENCE_AMOUNTS[var0 - 1] : 0;
   }

   public ОЫ withType(кЧ var1) {
      return new ОЫ(var1, this.profession, this.level);
   }

   public СХ getProfession() {
      return this.profession;
   }

   public int getLevel() {
      return this.level;
   }
}
