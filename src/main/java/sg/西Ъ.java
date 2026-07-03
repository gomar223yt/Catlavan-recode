package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;

public class 西Ъ implements Callable, Тх {
   StackTraceElement[] stackTrace;
   List children = Lists.newArrayList();
   НЙ crashReport;
   String name;

   public static String getCoordinateInfo(int var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(String.format("World: (%d,%d,%d)", var0, var1, var2));
      var3.append(", ");
      int var4 = var0 >> 4;
      int var5 = var2 >> 4;
      int var6 = var0 & 15;
      int var7 = var1 >> 4;
      int var8 = var2 & 15;
      int var9 = var4 << 4;
      int var10 = var5 << 4;
      int var11 = (var4 + 1 << 4) - 1;
      int var12 = (var5 + 1 << 4) - 1;
      var3.append(String.format("Chunk: (at %d,%d,%d in %d,%d; contains blocks %d,0,%d to %d,255,%d)", var6, var7, var8, var4, var5, var9, var10, var11, var12));
      var3.append(", ");
      var4 = var0 >> 9;
      var5 = var2 >> 9;
      var6 = var4 << 5;
      var7 = var5 << 5;
      var8 = (var4 + 1 << 5) - 1;
      var9 = (var5 + 1 << 5) - 1;
      var10 = var4 << 9;
      var11 = var5 << 9;
      var12 = (var4 + 1 << 9) - 1;
      int var13 = (var5 + 1 << 9) - 1;
      var3.append(
         String.format(
            "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,0,%d to %d,255,%d)", var4, var5, var6, var7, var8, var9, var10, var11, var12, var13
         )
      );
      return var3.toString();
   }

   public boolean firstTwoElementsOfStackTraceMatch(StackTraceElement var1, StackTraceElement var2) {
      if (this.stackTrace.length != 0 && var1 != null) {
         StackTraceElement var3 = this.stackTrace[0];
         if (var3.isNativeMethod() == var1.isNativeMethod()
            && var3.getClassName().equals(var1.getClassName())
            && var3.getFileName().equals(var1.getFileName())
            && var3.getMethodName().equals(var1.getMethodName())) {
            if (var2 != null != this.stackTrace.length > 1) {
               return false;
            } else if (var2 != null && !this.stackTrace[1].equals(var2)) {
               return false;
            } else {
               this.stackTrace[0] = var1;
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static String getCoordinateInfo(цМ var0) {
      return getCoordinateInfo(var0.getX(), var0.getY(), var0.getZ());
   }

   public 西Ъ addDetail(String var1, Тх var2) {
      this.addDetail(var1, var2.call());
      return this;
   }

   public 西Ъ(НЙ var1, String var2) {
      this.stackTrace = new StackTraceElement[0];
      this.crashReport = var1;
      this.name = var2;
   }

   public static String getCoordinateInfo(double var0, double var2, double var4) {
      return String.format(Locale.ROOT, "%.2f,%.2f,%.2f - %s", var0, var2, var4, getCoordinateInfo(new цМ(var0, var2, var4)));
   }

   public void addCrashSectionThrowable(String var1, Throwable var2) {
      this.addDetail(var1, var2);
   }

   public void trimStackTraceEntriesFromBottom(int var1) {
      StackTraceElement[] var2 = new StackTraceElement[this.stackTrace.length - var1];
      System.arraycopy(this.stackTrace, 0, var2, 0, var2.length);
      this.stackTrace = var2;
   }

   public void appendToStringBuilder(StringBuilder var1) {
      var1.append("-- ").append(this.name).append(" --\n");
      var1.append("Details:");

      for (У3 var3 : this.children) {
         var1.append("\n\t");
         var1.append(var3.getKey());
         var1.append(": ");
         var1.append(var3.getValue());
      }

      if (this.stackTrace != null && this.stackTrace.length > 0) {
         var1.append("\nStacktrace:");

         for (StackTraceElement var5 : this.stackTrace) {
            var1.append("\n\tat ");
            var1.append(var5);
         }
      }
   }

   public static void addBlockInfo(西Ъ var0, цМ var1, йщ var2) {
      if (var2 != null) {
         var0.addDetail("Block", var2::toString);
      }

      var0.addDetail("Block location", () -> getCoordinateInfo(var1));
   }

   public 西Ъ addDetail(String var1, Object var2) {
      this.children.add(new У3(var1, var2));
      return this;
   }

   public int getPrunedStackTrace(int var1) {
      StackTraceElement[] var2 = Thread.currentThread().getStackTrace();
      if (var2.length <= 0) {
         return 0;
      } else {
         this.stackTrace = new StackTraceElement[var2.length - 3 - var1];
         System.arraycopy(var2, 3 + var1, this.stackTrace, 0, this.stackTrace.length);
         return this.stackTrace.length;
      }
   }

   public StackTraceElement[] getStackTrace() {
      return this.stackTrace;
   }
}
