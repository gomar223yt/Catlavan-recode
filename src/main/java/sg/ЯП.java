package sg;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ЯП implements Ес {
   static Pattern RESERVED_FILENAMES_PATTERN;
   static Pattern DUPLICATE_NAME_COUNT_PATTERN;

   public static String findAvailableName(Path var0, String var1, String var2) {
      for (char var6 : Тщ.ILLEGAL_FILE_CHARACTERS) {
         var1 = var1.replace(var6, '_');
      }

      var1 = var1.replaceAll("[./\"]", "_");
      if (RESERVED_FILENAMES_PATTERN.matcher(var1).matches()) {
         var1 = "_" + var1 + "_";
      }

      Matcher var9 = DUPLICATE_NAME_COUNT_PATTERN.matcher(var1);
      int var10 = 0;
      if (var9.matches()) {
         var1 = var9.group("name");
         var10 = Integer.parseInt(var9.group("count"));
      }

      if (var1.length() > 255 - var2.length()) {
         var1 = var1.substring(0, 255 - var2.length());
      }

      String var11 = var1;
      if (var10 != 0) {
         String var13 = " (" + var10 + ")";
         int var7 = 255 - var13.length();
         if (var1.length() > var7) {
            var11 = var1.substring(0, var7);
         }

         var11 = var11 + var13;
      }

      var11 = var11 + var2;
      Path var14 = var0.resolve(var11);
      Path var15 = Files.createDirectory(var14);
      Files.deleteIfExists(var15);
      return var0.relativize(var15).toString();
   }

   public static boolean isNormalized(Path var0) {
      Path var1 = var0.normalize();
      return var1.equals(var0);
   }

   public static Path resolveResourcePath(Path var0, String var1, String var2) {
      String var3 = var1 + var2;
      Path var4 = Paths.get(var3);
      if (var4.endsWith(var2)) {
         throw new InvalidPathException(var3, "empty resource name");
      } else {
         return var0.resolve(var4);
      }
   }

   public static void НЧ() {
      DUPLICATE_NAME_COUNT_PATTERN = Pattern.compile("(<name>.*) \\((<count>\\d*)\\)", 66);
      RESERVED_FILENAMES_PATTERN = Pattern.compile(".*\\.|(?:COM|CLOCK\\$|CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?", 2);
   }

   public static boolean containsReservedName(Path var0) {
      for (Path var2 : var0) {
         if (RESERVED_FILENAMES_PATTERN.matcher(var2.toString()).matches()) {
            return false;
         }
      }

      return true;
   }
}
