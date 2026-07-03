package sg;

import catlavan.render.RenderSystem;
import java.lang.constant.Constable;
import java.util.Locale;

public class Бе implements Constable, Comparable {
   int srcColorFactor;
   int srcAlphaFactor;
   int destColorFactor;
   int destAlphaFactor;
   int blendFunction;
   boolean separateBlend;
   boolean opaque;
   Бе lastApplied;

   public Бе() {
      this(false, true, 1, 0, 1, 0, 32774);
   }

   public static int stringToBlendFactor(String var0) {
      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      var1 = var1.replaceAll("_", "");
      var1 = var1.replaceAll("one", "1");
      var1 = var1.replaceAll("zero", "0");
      var1 = var1.replaceAll("minus", "-");
      if ("0".equals(var1)) {
         return 0;
      } else if ("1".equals(var1)) {
         return 1;
      } else if ("srccolor".equals(var1)) {
         return 768;
      } else if ("1-srccolor".equals(var1)) {
         return 769;
      } else if ("dstcolor".equals(var1)) {
         return 774;
      } else if ("1-dstcolor".equals(var1)) {
         return 775;
      } else if ("srcalpha".equals(var1)) {
         return 770;
      } else if ("1-srcalpha".equals(var1)) {
         return 771;
      } else if ("dstalpha".equals(var1)) {
         return 772;
      } else {
         return "1-dstalpha".equals(var1) ? 773 : -1;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.srcColorFactor;
      var1 = 31 * var1 + this.srcAlphaFactor;
      var1 = 31 * var1 + this.destColorFactor;
      var1 = 31 * var1 + this.destAlphaFactor;
      var1 = 31 * var1 + this.blendFunction;
      var1 = 31 * var1 + (this.separateBlend ? 1 : 0);
      return 31 * var1 + (this.opaque ? 1 : 0);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Бе)) {
         return false;
      } else {
         Бе var2 = (Бе)var1;
         if (this.blendFunction != var2.blendFunction) {
            return false;
         } else if (this.destAlphaFactor != var2.destAlphaFactor) {
            return false;
         } else if (this.destColorFactor != var2.destColorFactor) {
            return false;
         } else if (this.opaque != var2.opaque) {
            return false;
         } else if (this.separateBlend != var2.separateBlend) {
            return false;
         } else {
            return this.srcAlphaFactor != var2.srcAlphaFactor ? false : this.srcColorFactor == var2.srcColorFactor;
         }
      }
   }

   public static int stringToBlendFunction(String var0) {
      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      if ("add".equals(var1)) {
         return 32774;
      } else if ("subtract".equals(var1)) {
         return 32778;
      } else if ("reversesubtract".equals(var1)) {
         return 32779;
      } else if ("reverse_subtract".equals(var1)) {
         return 32779;
      } else if ("min".equals(var1)) {
         return 32775;
      } else {
         return "max".equals(var1) ? 32776 : 32774;
      }
   }

   public Бе(int var1, int var2, int var3) {
      this(false, false, var1, var2, var1, var2, var3);
   }

   public Бе(int var1, int var2, int var3, int var4, int var5) {
      this(true, false, var1, var2, var3, var4, var5);
   }

   public boolean isOpaque() {
      return this.opaque;
   }

   private Бе(boolean var1, boolean var2, int var3, int var4, int var5, int var6, int var7) {
      this.separateBlend = var1;
      this.srcColorFactor = var3;
      this.destColorFactor = var4;
      this.srcAlphaFactor = var5;
      this.destAlphaFactor = var6;
      this.opaque = var2;
      this.blendFunction = var7;
   }

   public void apply() {
      if (!this.equals(lastApplied)) {
         if (lastApplied == null || this.opaque != lastApplied.isOpaque()) {
            lastApplied = this;
            if (this.opaque) {
               RenderSystem.enableCull();
               return;
            }

            RenderSystem.clearDepth();
         }

         RenderSystem.deleteBuffers(this.blendFunction);
         if (this.separateBlend) {
            RenderSystem.copyTexSubImage2D(this.srcColorFactor, this.destColorFactor, this.srcAlphaFactor, this.destAlphaFactor);
         } else {
            RenderSystem.texParameter2i(this.srcColorFactor, this.destColorFactor);
         }
      }
   }
}
