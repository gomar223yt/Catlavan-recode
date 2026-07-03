package sg;

import catlavan.util.OptiFineCrashReporter;
import catlavan.util.Reflector;
import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class НЙ implements Callable, Тх {
   File crashReportFile;
   Logger LOGGER;
   西Ъ systemDetailsCategory = new 西Ъ(this, "System Details");
   List crashReportSections = Lists.newArrayList();
   boolean firstCategoryInCrashReport = true;
   StackTraceElement[] stacktrace = new StackTraceElement[0];
   boolean reported = false;
   String description;
   Throwable cause;

   public static void crash() {
      new НЙ("Don't panic!", new Throwable()).getCompleteReport();
   }

   public boolean saveToFile(File var1) {
      if (this.crashReportFile != null) {
         return false;
      } else {
         if (var1.getParentFile() != null) {
            var1.getParentFile().mkdirs();
         }

         Writer var2 = null;
         var2 = new OutputStreamWriter(new FileOutputStream(var1), StandardCharsets.UTF_8);
         var2.write(this.getCompleteReport());
         this.crashReportFile = var1;
         boolean var4 = true;
         IOUtils.closeQuietly(var2);
         return var4;
      }
   }

   public НЙ(String var1, Throwable var2) {
      this.description = var1;
      this.cause = var2;
      this.populateEnvironment();
   }

   public void getSectionsInStringBuilder(StringBuilder var1) {
      if ((this.stacktrace == null || this.stacktrace.length <= 0) && !this.crashReportSections.isEmpty()) {
         this.stacktrace = (StackTraceElement[])ArrayUtils.subarray(((西Ъ)this.crashReportSections.get(0)).getStackTrace(), 0, 1);
      }

      if (this.stacktrace != null && this.stacktrace.length > 0) {
         var1.append("-- Head --\n");
         var1.append("Thread: ").append(Thread.currentThread().getName()).append("\n");
         if (Reflector.crashReportGenerateStackTraceElements.3ч()) {
            var1.append("Stacktrace:");
            var1.append(Reflector.crashReportGenerateStackTraceElements.3(this.stacktrace));
         } else {
            var1.append("Stacktrace:\n");

            for (StackTraceElement var5 : this.stacktrace) {
               var1.append("\t").append("at ").append(var5);
               var1.append("\n");
            }

            var1.append("\n");
         }
      }

      for (西Ъ var7 : this.crashReportSections) {
         var7.appendToStringBuilder(var1);
         var1.append("\n\n");
      }

      this.systemDetailsCategory.appendToStringBuilder(var1);
   }

   public 西Ъ getCategory() {
      return this.systemDetailsCategory;
   }

   private static String getWittyComment() {
      String[] var0 = new String[]{
         "Who set us up the TNT?",
         "Everything's going to plan. No, really, that was supposed to happen.",
         "Uh... Did I do that?",
         "Oops.",
         "Why did you do that?",
         "I feel sad now :(",
         "My bad.",
         "I'm sorry, Dave.",
         "I let you down. Sorry :(",
         "On the bright side, I bought you a teddy bear!",
         "Daisy, daisy...",
         "Oh - I know what I did wrong!",
         "Hey, that tickles! Hehehe!",
         "I blame Dinnerbone.",
         "You should try our sister game, Minceraft!",
         "Don't be sad. I'll do better next time, I promise!",
         "Don't be sad, have a hug! <3",
         "I just don't know what went wrong :(",
         "Shall we play a game?",
         "Quite honestly, I wouldn't worry myself about that.",
         "I bet Cylons wouldn't have this problem.",
         "Sorry :(",
         "Surprise! Haha. Well, this is awkward.",
         "Would you like a cupcake?",
         "Hi. I'm Minecraft, and I'm a crashaholic.",
         "Ooh. Shiny.",
         "This doesn't make any sense!",
         "Why is it breaking :(",
         "Don't do that.",
         "Ouch. That hurt :(",
         "You're mean.",
         "This is a token for 1 free hug. Redeem at your nearest Mojangsta: [~~HUG~~]",
         "There are four lights!",
         "But it works on my machine."
      };
      return var0[(int)(诶У.nanoTime() % (long)var0.length)];
   }

   public static НЙ makeCrashReport(Throwable var0, String var1) {
      while (var0 instanceof CompletionException && var0.getCause() != null) {
         var0 = var0.getCause();
      }

      НЙ var2;
      if (var0 instanceof 衣诶) {
         var2 = ((衣诶)var0).getCrashReport();
      } else {
         var2 = new НЙ(var1, var0);
      }

      return var2;
   }

   public 西Ъ makeCategoryDepth(String var1, int var2) {
      西Ъ var3 = new 西Ъ(this, var1);
      if (this.firstCategoryInCrashReport) {
         int var4 = var3.getPrunedStackTrace(var2);
         StackTraceElement[] var5 = this.cause.getStackTrace();
         StackTraceElement var6 = null;
         StackTraceElement var7 = null;
         int var8 = var5.length - var4;
         if (var8 < 0) {
            System.out.println("Negative index in crash report handler (" + var5.length + "/" + var4 + ")");
         }

         if (var5 != null && 0 <= var8 && var8 < var5.length) {
            var6 = var5[var8];
            if (var5.length + 1 - var4 < var5.length) {
               var7 = var5[var5.length + 1 - var4];
            }
         }

         this.firstCategoryInCrashReport = var3.firstTwoElementsOfStackTraceMatch(var6, var7);
         if (var4 > 0 && !this.crashReportSections.isEmpty()) {
            西Ъ var9 = (西Ъ)this.crashReportSections.get(this.crashReportSections.size() - 1);
            var9.trimStackTraceEntriesFromBottom(var4);
         } else if (var5 != null && var5.length >= var4 && 0 <= var8 && var8 < var5.length) {
            this.stacktrace = new StackTraceElement[var8];
            System.arraycopy(var5, 0, this.stacktrace, 0, this.stacktrace.length);
         } else {
            this.firstCategoryInCrashReport = false;
         }
      }

      this.crashReportSections.add(var3);
      return var3;
   }

   public String getDescription() {
      return this.description;
   }

   public String getCauseStackTraceOrString() {
      StringWriter var1 = null;
      Object var2 = null;
      Object var3 = this.cause;
      if (var3.getMessage() == null) {
         if (var3 instanceof NullPointerException) {
            var3 = new NullPointerException(this.description);
         } else if (var3 instanceof StackOverflowError) {
            var3 = new StackOverflowError(this.description);
         } else if (var3 instanceof OutOfMemoryError) {
            var3 = new OutOfMemoryError(this.description);
         }

         var3.setStackTrace(this.cause.getStackTrace());
      }

      if (Reflector.crashReportGenerateStackTraceThrowable.3ч()) {
         return Reflector.crashReportGenerateStackTraceThrowable.Е(var3);
      } else {
         var1 = new StringWriter();
         var2 = new PrintWriter(var1);
         var3.printStackTrace((PrintWriter)var2);
         String var4 = var1.toString();
         IOUtils.closeQuietly(var1);
         IOUtils.closeQuietly((Writer)var2);
         return var4;
      }
   }

   public File getFile() {
      return this.crashReportFile;
   }

   private void populateEnvironment() {
      this.systemDetailsCategory.addDetail("Minecraft Version", () -> Тщ.getVersion().getName());
      this.systemDetailsCategory.addDetail("Minecraft Version ID", () -> Тщ.getVersion().getId());
      this.systemDetailsCategory
         .addDetail(
            "Operating System", () -> System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version")
         );
      this.systemDetailsCategory.addDetail("Java Version", () -> System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
      this.systemDetailsCategory
         .addDetail(
            "Java VM Version",
            () -> System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor")
         );
      this.systemDetailsCategory.addDetail("Memory", () -> {
         Runtime var0 = Runtime.getRuntime();
         long var1 = var0.maxMemory();
         long var3 = var0.totalMemory();
         long var5 = var0.freeMemory();
         long var7 = var1 / 1024L / 1024L;
         long var9 = var3 / 1024L / 1024L;
         long var11 = var5 / 1024L / 1024L;
         return var5 + " bytes (" + var11 + " MB) / " + var3 + " bytes (" + var9 + " MB) up to " + var1 + " bytes (" + var7 + " MB)";
      });
      this.systemDetailsCategory.addDetail("CPUs", Runtime.getRuntime().availableProcessors());
      this.systemDetailsCategory.addDetail("JVM Flags", () -> {
         List var0 = 诶У.getJvmFlags().collect(Collectors.toList());
         return String.format("%d total; %s", var0.size(), var0.stream().collect(Collectors.joining(" ")));
      });
      if (Reflector.crashReportEnhance != null) {
         Reflector.crashReportEnhance.3(this, this.systemDetailsCategory);
      }
   }

   public 西Ъ makeCategory(String var1) {
      return this.makeCategoryDepth(var1, 1);
   }

   public static void _衣/* $VF was: 7衣*/() {
      LOGGER = LogManager.getLogger();
   }

   public String getCompleteReport() {
      if (!this.reported) {
         this.reported = true;
         OptiFineCrashReporter.handleCrashReport(this, this.systemDetailsCategory);
      }

      StringBuilder var1 = new StringBuilder();
      var1.append("---- Minecraft Crash Report ----\n");
      if (Reflector.crashReportAddHeader != null && Reflector.crashReportAddHeader.3ч()) {
         Reflector.crashReportAddHeader.3(var1, this);
      }

      var1.append("// ");
      var1.append(getWittyComment());
      var1.append("\n\n");
      var1.append("Time: ");
      var1.append(new SimpleDateFormat().format(new Date()));
      var1.append("\n");
      var1.append("Description: ");
      var1.append(this.description);
      var1.append("\n\n");
      var1.append(this.getCauseStackTraceOrString());
      var1.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");

      for (int var2 = 0; var2 < 87; var2++) {
         var1.append("-");
      }

      var1.append("\n\n");
      this.getSectionsInStringBuilder(var1);
      return var1.toString();
   }

   public Throwable getCrashCause() {
      return this.cause;
   }
}
