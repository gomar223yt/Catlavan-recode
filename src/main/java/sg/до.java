package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import org.apache.commons.lang3.StringUtils;

public class до implements Comparable {
   String namespace;
   String path;
   SimpleCommandExceptionType INVALID_EXCEPTION;
   Codec CODEC;

   private static String assertValidPath(String var0, String var1) {
      if (!isValidPath(var1)) {
         throw new зк("Non [a-z0-9/._-] character in path of location: " + var0 + ":" + var1);
      } else {
         return var1;
      }
   }

   public static boolean isValidPath(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (!validPathChar(var0.charAt(var1))) {
            return false;
         }
      }

      return true;
   }

   private static до createUntrusted(String var0, String var1) {
      return new до(assertValidNamespace(var0, var1), assertValidPath(var0, var1));
   }

   protected static String[] decompose(String var0, char var1) {
      String[] var2 = new String[]{"minecraft", var0};
      int var3 = var0.indexOf(var1);
      if (var3 >= 0) {
         var2[1] = var0.substring(var3 + 1, var0.length());
         if (var3 >= 1) {
            var2[0] = var0.substring(0, var3);
         }
      }

      return var2;
   }

   private static boolean isPathValid(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (!validatePathChar(var0.charAt(var1))) {
            return false;
         }
      }

      return true;
   }

   public String getNamespace() {
      return this.namespace;
   }

   public int compareTo(до var1) {
      int var2 = this.path.compareTo(var1.path);
      if (var2 == 0) {
         var2 = this.namespace.compareTo(var1.namespace);
      }

      return var2;
   }

   public static до tryCreate(String var0) {
      return new до(var0);
   }

   public static boolean isResouceNameValid(String var0) {
      String[] var1 = decompose(var0, ':');
      return isValidNamespace(StringUtils.isEmpty(var1[0]) ? "minecraft" : var1[0]) && isPathValid(var1[1]);
   }

   @Override
   public String toString() {
      return this.namespace + ":" + this.path;
   }

   public int compareNamespaced(до var1) {
      int var2 = this.namespace.compareTo(var1.namespace);
      return var2 != 0 ? var2 : this.path.compareTo(var1.path);
   }

   public static до read(StringReader var0) {
      int var1 = var0.getCursor();

      while (var0.canRead() && isValidPathCharacter(var0.peek())) {
         var0.skip();
      }

      String var2 = var0.getString().substring(var1, var0.getCursor());
      return new до(var2);
   }

   public static void _必5/* $VF was: 0必5*/() {
      CODEC = Codec.STRING.comapFlatMap(до::decodeResourceLocation, до::toString).stable();
      INVALID_EXCEPTION = new SimpleCommandExceptionType(new йа("argument.id.invalid"));
   }

   private static String assertValidNamespace(String var0, String var1) {
      if (!isValidNamespace(var0)) {
         throw new зк("Non [a-z0-9_.-] character in namespace of location: " + var0 + ":" + var1);
      } else {
         return var0;
      }
   }

   public static boolean validPathChar(char var0) {
      return var0 == '_' || var0 == '-' || var0 >= 'a' && var0 <= 'z' || var0 >= '0' && var0 <= '9' || var0 == '/' || var0 == '.';
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof до)) {
         return false;
      } else {
         до var2 = (до)var1;
         return this.namespace.equals(var2.namespace) && this.path.equals(var2.path);
      }
   }

   public String getPath() {
      return this.path;
   }

   public static до fromNamespaceAndPath(String var0, String var1) {
      return createUntrusted(var0, var1);
   }

   public static boolean isValidPathCharacter(char var0) {
      return var0 >= '0' && var0 <= '9' || var0 >= 'a' && var0 <= 'z' || var0 == '_' || var0 == ':' || var0 == '/' || var0 == '.' || var0 == '-';
   }

   public до(String var1, String var2) {
      this(new String[]{var1, var2});
   }

   private static boolean validateNamespaceChar(char var0) {
      return var0 == '_' || var0 == '-' || var0 >= 'a' && var0 <= 'z' || var0 >= '0' && var0 <= '9' || var0 == '.';
   }

   @Override
   public int hashCode() {
      return 31 * this.namespace.hashCode() + this.path.hashCode();
   }

   public static boolean validatePathChar(char var0) {
      return var0 == '_' || var0 == '-' || var0 >= 'a' && var0 <= 'z' || var0 >= '0' && var0 <= '9' || var0 == '/' || var0 == '.';
   }

   protected до(String[] var1) {
      this.namespace = StringUtils.isEmpty(var1[0]) ? "minecraft" : var1[0];
      this.path = var1[1];
      if (this.path.equals("DUMMY")) {
         if (!isValidNamespace(this.namespace)) {
            throw new зк("Non [a-z0-9_.-] character in namespace of location: " + this.namespace + ":" + this.path);
         }

         if (!isPathValid(this.path)) {
            throw new зк("Non [a-z0-9/._-] character in path of location: " + this.namespace + ":" + this.path);
         }
      }
   }

   private static DataResult decodeResourceLocation(String var0) {
      return DataResult.success(new до(var0));
   }

   private static boolean isValidNamespace(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (!validateNamespaceChar(var0.charAt(var1))) {
            return false;
         }
      }

      return true;
   }

   public до(String var1) {
      this(decompose(var1, ':'));
   }

   public static до create(String var0, char var1) {
      return new до(decompose(var0, var1));
   }
}
