package catlavan.util;

import com.google.gson.Gson;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.IntConsumer;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import sg.до;

public final class ResourceLoader implements IntConsumer {
   static String PATH_SRC = "src";
   static String PATH_MAIN = "main";
   static String PATH_RESOURCES = "resources";
   static String PATH_ASSETS = "assets";
   static String PATH_BIN = "bin";
   static String PATH_BIN_MAIN = "main";
   static String PATH_BIN_ASSETS = "assets";
   static String NEWLINE = "\n";
   static Gson gson;

   public static BufferedImage loadImage(до var0) {
      InputStream var1 = openStream(var0);
      if (var1 == null) {
         Object var4 = null;
         if (var1 != null) {
            var1.close();
         }

         return (BufferedImage)var4;
      } else {
         BufferedImage var2 = ImageIO.read(var1);
         if (var1 != null) {
            var1.close();
         }

         return var2;
      }
   }

   private static InputStream openStream(до var0) {
      String var1 = var0.getNamespace() + var0.getPath();
      InputStream var2 = ResourceLoader.class.getResourceAsStream(var1);
      if (var2 != null) {
         return var2;
      } else {
         Path var3 = Path.of(PATH_SRC, PATH_MAIN, PATH_RESOURCES, PATH_ASSETS, var0.getNamespace(), var0.getPath());
         if (Files.exists(var3)) {
            return Files.newInputStream(var3);
         } else {
            Path var4 = Path.of(PATH_BIN, PATH_BIN_MAIN, PATH_BIN_ASSETS, var0.getNamespace(), var0.getPath());
            return Files.exists(var4) ? Files.newInputStream(var4) : null;
         }
      }
   }

   private static String loadText(до var0) {
      InputStream var1 = openStream(var0);
      if (var1 == null) {
         Object var4 = null;
         if (var1 != null) {
            var1.close();
         }

         return (String)var4;
      } else {
         BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8));
         String var3 = var2.lines().collect(Collectors.joining(NEWLINE));
         if (var1 != null) {
            var1.close();
         }

         return var3;
      }
   }

   private ResourceLoader() {
   }

   public static Object loadJson(до var0, Class var1) {
      String var2 = loadText(var0);
      return var2 != null && !var2.isEmpty() ? gson.fromJson(var2, var1) : null;
   }

   public static void init() {
      gson = new Gson();
   }

   static {
      ПЭ = "/assets/\u0001/\u0001";
   }
}
