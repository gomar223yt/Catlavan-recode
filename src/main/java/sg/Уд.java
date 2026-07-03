package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Уд implements Constable, Comparable, мМ {
   Уд[] $VALUES;
   int combinedXY;
   АЫ transformation;
   лм orientation;
   static Map MAP_ROTATIONS;
   Уд X0_Y0;
   Уд X0_Y90;
   Уд X0_Y180;
   Уд X0_Y270;
   Уд X90_Y0;
   Уд X90_Y90;
   Уд X90_Y180;
   Уд X90_Y270;
   Уд X180_Y0;
   Уд X180_Y90;
   Уд X180_Y180;
   Уд X180_Y270;
   Уд X270_Y0;
   Уд X270_Y90;
   Уд X270_Y180;
   Уд X270_Y270;

   private static int combineXY(int var0, int var1) {
      return var0 * 360 + var1;
   }

   private Уд(int var3, int var4) {
      this.combinedXY = combineXY(var3, var4);
      ъO var5 = new ъO(new 0с(0.0F, 1.0F, 0.0F), (float)(-var4), true);
      var5.multiply(new ъO(new 0с(1.0F, 0.0F, 0.0F), (float)(-var3), true));
      лм var6 = лм.IDENTITY;

      for (byte var7 = 0; var7 < var4; var7 += 90) {
         var6 = var6.func_235527_a_(лм.ROT_90_Y_NEG);
      }

      for (byte var8 = 0; var8 < var3; var8 += 90) {
         var6 = var6.func_235527_a_(лм.ROT_90_X_NEG);
      }

      this.transformation = new АЫ((0с)null, var5, (0с)null, (ъO)null);
      this.orientation = var6;
   }

   @Override
   public АЫ getRotation() {
      return this.transformation;
   }

   public static Уд getModelRotation(int var0, int var1) {
      return (Уд)MAP_ROTATIONS.get(combineXY(УХ.normalizeAngle(var0, 360), УХ.normalizeAngle(var1, 360)));
   }

   public static void Ы6弟() {
      X0_Y0 = new Уд(0, 0);
      X0_Y90 = new Уд(0, 90);
      X0_Y180 = new Уд(0, 180);
      X0_Y270 = new Уд(0, 270);
      X90_Y0 = new Уд(90, 0);
      X90_Y90 = new Уд(90, 90);
      X90_Y180 = new Уд(90, 180);
      X90_Y270 = new Уд(90, 270);
      X180_Y0 = new Уд(180, 0);
      X180_Y90 = new Уд(180, 90);
      X180_Y180 = new Уд(180, 180);
      X180_Y270 = new Уд(180, 270);
      X270_Y0 = new Уд(270, 0);
      X270_Y90 = new Уд(270, 90);
      X270_Y180 = new Уд(270, 180);
      X270_Y270 = new Уд(270, 270);
      $VALUES = $values();
      MAP_ROTATIONS = Arrays.stream(values()).collect(Collectors.toMap(var0 -> var0.combinedXY, var0 -> (Уд)var0));
   }
}
