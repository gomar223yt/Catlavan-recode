package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.comparator.LastModifiedFileComparator;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 6Ы implements Ц2 {
   Logger LOGGER;
   Pattern PATTERN_SHA1;
   ReentrantLock lockDownload = new ReentrantLock();
   File serverPackDir;
   CompletableFuture currentDownload;
   е9 vanillaPack;
   ъе resourceIndex;
   эд serverPack;

   public static void Ц8() {
      LOGGER = LogManager.getLogger();
      PATTERN_SHA1 = Pattern.compile("^[a-fA-F0-9]{40}$");
   }

   private boolean checkHash(String var1, File var2) {
      FileInputStream var3 = new FileInputStream(var2);
      String var4 = DigestUtils.sha1Hex(var3);
      if (var1.isEmpty()) {
         LOGGER.info("Found file {} without verification hash", var2);
         boolean var6 = true;
         var3.close();
         return var6;
      } else if (var4.toLowerCase(Locale.ROOT).equals(var1.toLowerCase(Locale.ROOT))) {
         LOGGER.info("Found file {} matching requested hash {}", var2, var1);
         boolean var5 = true;
         var3.close();
         return var5;
      } else {
         LOGGER.warn("File {} had wrong hash (expected {}, found {}).", var2, var1, var4);
         var3.close();
         return false;
      }
   }

   public CompletableFuture downloadResourcePack(String var1, String var2) {
      String var3 = DigestUtils.sha1Hex(var1);
      String var4 = PATTERN_SHA1.matcher(var2).matches() ? var2 : "";
      this.lockDownload.lock();
      this.clearResourcePack();
      this.clearDownloads();
      File var6 = new File(this.serverPackDir, var3);
      CompletableFuture var7;
      if (var6.exists()) {
         var7 = CompletableFuture.completedFuture("");
      } else {
         Си var8 = new Си();
         Map var9 = getPackDownloadRequestProperties();
         西ж var10 = 西ж.getInstance();
         var10.runImmediately(() -> var10.displayGuiScreen(var8));
         var7 = х4.downloadResourcePack(var6, var1, var9, 104857600, var8, var10.getProxy());
      }

      this.currentDownload = var7.<Void>thenCompose(
            var3x -> !this.checkHash(var4, var6)
                  ? 诶У.completedExceptionallyFuture(new RuntimeException("Hash check failure for file " + var6 + ", see log"))
                  : this.setServerPack(var6, л8.SERVER)
         )
         .whenComplete((var1x, var2x) -> {
            if (var2x != null) {
               LOGGER.warn("Pack application failed: {}, deleting file {}", var2x.getMessage(), var6);
               deleteQuiet(var6);
            }
         });
      CompletableFuture var5 = this.currentDownload;
      this.lockDownload.unlock();
      return var5;
   }

   public е9 getVanillaPack() {
      return this.vanillaPack;
   }

   public _Ы/* $VF was: 6Ы*/(File var1, ъе var2) {
      this.serverPackDir = var1;
      this.resourceIndex = var2;
      this.vanillaPack = new Шш(var2);
   }

   public void clearResourcePack() {
      this.lockDownload.lock();
      if (this.currentDownload != null) {
         this.currentDownload.cancel(true);
      }

      this.currentDownload = null;
      if (this.serverPack != null) {
         this.serverPack = null;
         西ж.getInstance().scheduleResourcesRefresh();
      }

      this.lockDownload.unlock();
   }

   public CompletableFuture setServerPack(File var1, л8 var2) {
      аз var4 = new аз(var1);
      ФН var3 = (ФН)var4.getMetadata(ФН.SERIALIZER);
      var4.close();
      LOGGER.info("Applying server pack {}", var1);
      this.serverPack = new эд(
         "server",
         true,
         () -> new аз(var1),
         new йа("resourcePack.server.name"),
         var3.getDescription(),
         жщ.getCompatibility(var3.getPackFormat()),
         эд$西.TOP,
         true,
         var2
      );
      return 西ж.getInstance().scheduleResourcesRefresh();
   }

   private static 9к func_239459_b_(File var0) {
      return new дЭ(var0);
   }

   private static void deleteQuiet(File var0) {
      Files.delete(var0.toPath());
   }

   private void clearDownloads() {
      ArrayList var1 = Lists.newArrayList(FileUtils.listFiles(this.serverPackDir, TrueFileFilter.TRUE, (IOFileFilter)null));
      var1.sort(LastModifiedFileComparator.LASTMODIFIED_REVERSE);
      int var2 = 0;

      for (File var4 : var1) {
         if (var2++ >= 10) {
            LOGGER.info("Deleting old server resource pack {}", var4.getName());
            FileUtils.deleteQuietly(var4);
         }
      }
   }

   @Override
   public void findPacks(Consumer var1, эд$ф var2) {
      эд var3 = эд.createResourcePack("vanilla", true, () -> this.vanillaPack, var2, эд$西.BOTTOM, л8.BUILTIN);
      if (var3 != null) {
         var1.accept(var3);
      }

      if (this.serverPack != null) {
         var1.accept(this.serverPack);
      }

      эд var4 = this.func_239453_a_(var2);
      if (var4 != null) {
         var1.accept(var4);
      }
   }

   private static Ж诶 func_239460_c_(File var0) {
      return new СЗ(var0);
   }

   private эд func_239453_a_(эд$ф var1) {
      эд var2 = null;
      File var3 = this.resourceIndex.getFile(new до("resourcepacks/programmer_art.zip"));
      if (var3 != null && var3.isFile()) {
         var2 = func_239454_a_(var1, () -> func_239460_c_(var3));
      }

      if (var2 == null && Тщ.developmentMode) {
         File var4 = this.resourceIndex.getFile("../resourcepacks/programmer_art");
         if (var4 != null && var4.isDirectory()) {
            var2 = func_239454_a_(var1, () -> func_239459_b_(var4));
         }
      }

      return var2;
   }

   private static эд func_239454_a_(эд$ф var0, Supplier var1) {
      return эд.createResourcePack("programer_art", false, var1, var0, эд$西.TOP, л8.BUILTIN);
   }

   private static Map getPackDownloadRequestProperties() {
      HashMap var0 = Maps.newHashMap();
      var0.put("X-Minecraft-Username", 西ж.getInstance().getSession().getUsername());
      var0.put("X-Minecraft-UUID", 西ж.getInstance().getSession().getPlayerID());
      var0.put("X-Minecraft-Version", Тщ.getVersion().getName());
      var0.put("X-Minecraft-Version-ID", Тщ.getVersion().getId());
      var0.put("X-Minecraft-Pack-Format", String.valueOf(Тщ.getVersion().getPackVersion()));
      var0.put("User-Agent", "Minecraft Java/" + Тщ.getVersion().getName());
      return var0;
   }
}
