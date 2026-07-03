package sg;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWVidMode.Buffer;

public final class кК implements Comparator {
   int width;
   int height;
   int redBits;
   int greenBits;
   int blueBits;
   int refreshRate;
   Pattern PATTERN;

   public кК(Buffer var1) {
      this.width = var1.width();
      this.height = var1.height();
      this.redBits = var1.redBits();
      this.greenBits = var1.greenBits();
      this.blueBits = var1.blueBits();
      this.refreshRate = var1.refreshRate();
   }

   @Override
   public String toString() {
      return String.format("%sx%s@%s (%sbit)", this.width, this.height, this.refreshRate, this.redBits + this.greenBits + this.blueBits);
   }

   public String getSettingsString() {
      return String.format("%sx%s@%s:%s", this.width, this.height, this.refreshRate, this.redBits + this.greenBits + this.blueBits);
   }

   public int getRefreshRate() {
      return this.refreshRate;
   }

   public int getBlueBits() {
      return this.blueBits;
   }

   public int getHeight() {
      return this.height;
   }

   public int getWidth() {
      return this.width;
   }

   public int getGreenBits() {
      return this.greenBits;
   }

   public кК(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.width = var1;
      this.height = var2;
      this.redBits = var3;
      this.greenBits = var4;
      this.blueBits = var5;
      this.refreshRate = var6;
   }

   public int getRedBits() {
      return this.redBits;
   }

   public кК(GLFWVidMode var1) {
      this.width = var1.width();
      this.height = var1.height();
      this.redBits = var1.redBits();
      this.greenBits = var1.greenBits();
      this.blueBits = var1.blueBits();
      this.refreshRate = var1.refreshRate();
   }

   public static Optional parseFromSettings(String var0) {
      if (var0 == null) {
         return Optional.empty();
      } else {
         Matcher var1 = PATTERN.matcher(var0);
         if (var1.matches()) {
            int var2 = Integer.parseInt(var1.group(1));
            int var3 = Integer.parseInt(var1.group(2));
            String var4 = var1.group(3);
            int var5;
            if (var4 == null) {
               var5 = 60;
            } else {
               var5 = Integer.parseInt(var4);
            }

            String var6 = var1.group(4);
            int var7;
            if (var6 == null) {
               var7 = 24;
            } else {
               var7 = Integer.parseInt(var6);
            }

            int var8 = var7 / 3;
            return Optional.of(new кК(var2, var3, var8, var8, var8, var5));
         } else {
            return Optional.empty();
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         кК var2 = (кК)var1;
         return this.width == var2.width
            && this.height == var2.height
            && this.redBits == var2.redBits
            && this.greenBits == var2.greenBits
            && this.blueBits == var2.blueBits
            && this.refreshRate == var2.refreshRate;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.width, this.height, this.redBits, this.greenBits, this.blueBits, this.refreshRate);
   }

   public static void тЖ() {
      PATTERN = Pattern.compile("(\\d+)x(\\d+)(?:@(\\d+)(?::(\\d+))?)?");
   }
}
