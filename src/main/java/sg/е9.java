package sg;

import catlavan.util.OptiFineForgeCompat;
import catlavan.util.Reflector;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class е9 implements AutoCloseable, Ж诶 {
   Set resourceNamespaces;
   boolean ON_WINDOWS;
   static Map FILE_SYSTEMS_BY_PACK_TYPE;
   static Path basePath;
   Class baseClass;
   Logger LOGGER;
   static boolean FORGE = false;

   @Override
   public Set getResourceNamespaces(ЩС var1) {
      return this.resourceNamespaces;
   }

   public е9(String... var1) {
      this.resourceNamespaces = ImmutableSet.copyOf(var1);
   }

   @Override
   public void close() {
   }

   private static boolean validatePath(File var0, String var1) {
      String var2 = var0.getPath();
      if (var2.startsWith("file:")) {
         if (ON_WINDOWS) {
            var2 = var2.replace("\\", "/");
         }

         return var2.endsWith(var1);
      } else {
         return 9к.validatePath(var0, var1);
      }
   }

   private InputStream getExtraInputStream(ЩС var1, String var2) {
      FileSystem var3 = (FileSystem)FILE_SYSTEMS_BY_PACK_TYPE.get(var1);
      return var3 != null ? Files.newInputStream(var3.getPath(var2)) : е9.class.getResourceAsStream(var2);
   }

   @Override
   public Collection getAllResourceLocations(ЩС var1, String var2, String var3, int var4, Predicate var5) {
      HashSet var6 = Sets.newHashSet();
      if (basePath != null) {
         collectResources(var6, var4, var2, basePath.resolve(var1.getDirectoryName()), var3, var5);
         if (var1 == ЩС.CLIENT_RESOURCES) {
            Object var7 = null;
            var7 = baseClass.getClassLoader().getResources(var1.getDirectoryName() + "/");

            while (var7 != null && var7.hasMoreElements()) {
               URI var8 = ((URL)var7.nextElement()).toURI();
               if ("file".equals(var8.getScheme())) {
                  collectResources(var6, var4, var2, Paths.get(var8), var3, var5);
               }
            }
         }
      }

      URL var12 = е9.class.getResource("/" + var1.getDirectoryName() + "/.mcassetsroot");
      if (var12 == null) {
         LOGGER.error("Couldn't find .mcassetsroot, cannot load vanilla resources");
         return var6;
      } else {
         URI var13 = var12.toURI();
         if ("file".equals(var13.getScheme())) {
            URL var9 = new URL(var12.toString().substring(0, var12.toString().length() - ".mcassetsroot".length()));
            Path var10 = Paths.get(var9.toURI());
            collectResources(var6, var4, var2, var10, var3, var5);
         } else if ("jar".equals(var13.getScheme())) {
            Path var14 = ((FileSystem)FILE_SYSTEMS_BY_PACK_TYPE.get(var1)).getPath("/" + var1.getDirectoryName());
            collectResources(var6, var4, "minecraft", var14, var3, var5);
         } else {
            LOGGER.error("Unsupported scheme {} trying to list vanilla resources (NYI?)", var13);
         }

         return var6;
      }
   }

   @Override
   public boolean resourceExists(ЩС var1, до var2) {
      String var3 = getPath(var1, var2);
      InputStream var4 = OptiFineForgeCompat.getOptiFineResourceStream(var3);
      if (var4 != null) {
         return true;
      } else {
         if (basePath != null) {
            Path var5 = basePath.resolve(var1.getDirectoryName() + "/" + var2.getNamespace() + "/" + var2.getPath());
            if (Files.exists(var5)) {
               return true;
            }
         }

         URL var6 = е9.class.getResource(var3);
         return isValid(var3, var6);
      }
   }

   protected InputStream getInputStreamVanilla(ЩС var1, до var2) {
      String var3 = getPath(var1, var2);
      InputStream var4 = OptiFineForgeCompat.getOptiFineResourceStream(var3);
      if (var4 != null) {
         return var4;
      } else {
         if (basePath != null) {
            Path var5 = basePath.resolve(var1.getDirectoryName() + "/" + var2.getNamespace() + "/" + var2.getPath());
            if (Files.exists(var5)) {
               return Files.newInputStream(var5);
            }
         }

         URL var7 = е9.class.getResource(var3);
         return isValid(var3, var7) ? (FORGE ? this.getExtraInputStream(var1, var3) : var7.openStream()) : null;
      }
   }

   @Override
   public InputStream getRootResourceStream(String var1) {
      if (!var1.contains("/") && !var1.contains("\\")) {
         if (basePath != null) {
            Path var2 = basePath.resolve(var1);
            if (Files.exists(var2)) {
               return Files.newInputStream(var2);
            }
         }

         return this.getInputStreamVanilla(var1);
      } else {
         throw new IllegalArgumentException("Root resources can only be filenames, not paths (no / allowed!)");
      }
   }

   private static void collectResources(Collection var0, int var1, String var2, Path var3, String var4, Predicate var5) {
      Path var6 = var3.resolve(var2);
      Stream var7 = Files.walk(var6.resolve(var4), var1);
      var7.filter(var1x -> !var1x.endsWith(".mcmeta") && Files.isRegularFile(var1x) && var5.test(var1x.getFileName().toString()))
         .map(var2x -> new до(var2, var6.relativize(var2x).toString().replaceAll("\\\\", "/")))
         .forEach(var0::add);
      if (var7 != null) {
         var7.close();
      }
   }

   private static boolean isValid(String var0, URL var1) {
      return var1 != null && (var1.getProtocol().equals("jar") || validatePath(new File(var1.getFile()), var0));
   }

   public static void ЩЩ1() {
      LOGGER = LogManager.getLogger();
      FILE_SYSTEMS_BY_PACK_TYPE = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         Class<е9> var1 = е9.class;
         synchronized (е9.class){} // $VF: monitorenter 

         for (ЩС var5 : ЩС.values()) {
            URL var6 = е9.class.getResource("/" + var5.getDirectoryName() + "/.mcassetsroot");
            URI var7 = var6.toURI();
            if ("jar".equals(var7.getScheme())) {
               FileSystem var8 = FileSystems.getFileSystem(var7);
               var0.put(var5, var8);
            }
         }

         // $VF: monitorexit
      });
      ON_WINDOWS = 诶У.getOSType() == эЙ.WINDOWS;
      FORGE = Reflector.forgeHooksClass.isResolved();
   }

   protected InputStream getInputStreamVanilla(String var1) {
      return FORGE ? this.getExtraInputStream(ЩС.SERVER_DATA, "/" + var1) : е9.class.getResourceAsStream("/" + var1);
   }

   @Override
   public InputStream getResourceStream(ЩС var1, до var2) {
      InputStream var3 = this.getInputStreamVanilla(var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         throw new FileNotFoundException(var2.getPath());
      }
   }

   @Override
   public Object getMetadata(Шй var1) {
      InputStream var2 = this.getRootResourceStream("pack.mcmeta");
      Object var3 = чй.getResourceMetadata(var1, var2);
      if (var2 != null) {
         var2.close();
      }

      return var3;
   }

   @Override
   public String getName() {
      return "Default";
   }

   private static String getPath(ЩС var0, до var1) {
      return "/" + var0.getDirectoryName() + "/" + var1.getNamespace() + "/" + var1.getPath();
   }
}
