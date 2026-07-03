package sg;

import java.lang.constant.Constable;

public enum 4Л implements Constable, Comparable {
   4Л[] $VALUES;
   int glConstant;
   4Л RGBA;
   4Л RGB;
   4Л LUMINANCE_ALPHA;
   4Л LUMINANCE;
   4Л INTENSITY;

   private _Л/* $VF was: 4Л*/(int var3) {
      this.glConstant = var3;
   }

   int getGlFormat() {
      return this.glConstant;
   }

   public static void Н5() {
      RGBA = new 4Л(6408);
      RGB = new 4Л(6407);
      LUMINANCE_ALPHA = new 4Л(6410);
      LUMINANCE = new 4Л(6409);
      INTENSITY = new 4Л(32841);
      $VALUES = $values();
   }
}
