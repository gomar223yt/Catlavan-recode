package sg;

import com.mojang.bridge.game.GameVersion;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetector.Level;
import java.time.Duration;

public class Тщ implements BuiltInExceptionProvider {
   Level NETTY_LEAK_DETECTION;
   long field_240855_b_;
   boolean useDatafixers;
   char[] ILLEGAL_FILE_CHARACTERS;
   static GameVersion version;

   public static int func_244709_b() {
      return 754;
   }

   public static void ИO() {
      NETTY_LEAK_DETECTION = Level.DISABLED;
      field_240855_b_ = Duration.ofMillis(300L).toNanos();
      useDatafixers = true;
      ILLEGAL_FILE_CHARACTERS = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};
      ResourceLeakDetector.setLevel(NETTY_LEAK_DETECTION);
      CommandSyntaxException.ENABLE_COMMAND_STACK_TRACES = false;
      CommandSyntaxException.BUILT_IN_EXCEPTIONS = new бЧ();
   }

   public static boolean isAllowedCharacter(char var0) {
      return var0 != 167 && var0 >= ' ' && var0 != 127;
   }

   public static GameVersion getVersion() {
      if (version == null) {
         version = 弟ф.load();
      }

      return version;
   }

   public static String filterAllowedCharacters(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toCharArray()) {
         if (isAllowedCharacter(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }

   static {
      developmentMode = false;
   }
}
