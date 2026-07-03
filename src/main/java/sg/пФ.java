package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.io.File;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.spi.FileSystemProvider;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class пФ implements Predicate {
   SimpleCommandExceptionType NOT_RUNNING_EXCEPTION;
   SimpleCommandExceptionType ALREADY_RUNNING_EXCEPTION;
   FileSystemProvider JAR_FILESYSTEM_PROVIDER;
   Logger LOGGER;

   private static int stopDebug(Эп var0) {
      ОЮ var1 = var0.getServer();
      if (!var1.func_240789_aP_()) {
         throw NOT_RUNNING_EXCEPTION.create();
      } else {
         ЮЭ var2 = var1.func_240791_aR_();
         File var3 = new File(var1.getFile("debug"), "profile-results-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".txt");
         var2.writeToFile(var3);
         float var4 = (float)var2.nanoTime() / 1.0E9F;
         float var5 = (float)var2.ticksSpend() / var4;
         var0.sendFeedback(new йа("commands.debug.stopped", String.format(Locale.ROOT, "%.2f", var4), var2.ticksSpend(), String.format("%.2f", var5)), true);
         return УХ.floor(var5);
      }
   }

   private static int startDebug(Эп var0) {
      ОЮ var1 = var0.getServer();
      if (var1.func_240789_aP_()) {
         throw ALREADY_RUNNING_EXCEPTION.create();
      } else {
         var1.func_240790_aQ_();
         var0.sendFeedback(new йа("commands.debug.started", "Started the debug profiler. Type '/debug stop' to stop it."), true);
         return 0;
      }
   }

   private static int writeDebugReport(Эп var0) {
      ОЮ var1 = var0.getServer();
      String var2 = "debug-report-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date());
      Path var3 = var1.getFile("debug").toPath();
      Files.createDirectories(var3);
      if (!Тщ.developmentMode && JAR_FILESYSTEM_PROVIDER != null) {
         Path var8 = var3.resolve(var2 + ".zip");
         FileSystem var5 = JAR_FILESYSTEM_PROVIDER.newFileSystem(var8, ImmutableMap.of("create", "true"));
         var1.dumpDebugInfo(var5.getPath("/"));
         if (var5 != null) {
            var5.close();
         }
      } else {
         Path var4 = var3.resolve(var2);
         var1.dumpDebugInfo(var4);
      }

      var0.sendFeedback(new йа("commands.debug.reportSaved", var2), false);
      return 1;
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("debug")
                     .requires(var0x -> var0x.hasPermissionLevel(3)))
                  .then(Ез.literal("start").executes(var0x -> startDebug((Эп)var0x.getSource()))))
               .then(Ез.literal("stop").executes(var0x -> stopDebug((Эп)var0x.getSource()))))
            .then(Ез.literal("report").executes(var0x -> writeDebugReport((Эп)var0x.getSource())))
      );
   }

   public static void мю() {
      LOGGER = LogManager.getLogger();
      NOT_RUNNING_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.debug.notRunning"));
      ALREADY_RUNNING_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.debug.alreadyRunning"));
      JAR_FILESYSTEM_PROVIDER = FileSystemProvider.installedProviders()
         .stream()
         .filter(var0 -> var0.getScheme().equalsIgnoreCase("jar"))
         .findFirst()
         .orElse((FileSystemProvider)null);
   }
}
