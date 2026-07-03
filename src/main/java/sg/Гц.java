package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Гц implements ArgumentType {
   static Pattern field_239193_c_;
   static SimpleCommandExceptionType field_239191_a_;
   static Collection field_239192_b_;

   public UUID parse(StringReader var1) {
      String var2 = var1.getRemaining();
      Matcher var3 = field_239193_c_.matcher(var2);
      if (var3.find()) {
         String var4 = var3.group(1);
         UUID var5 = UUID.fromString(var4);
         var1.setCursor(var1.getCursor() + var4.length());
         return var5;
      } else {
         throw field_239191_a_.create();
      }
   }

   public Collection getExamples() {
      return field_239192_b_;
   }

   public static Гц func_239194_a_() {
      return new Гц();
   }

   public static void бЫ() {
      field_239191_a_ = new SimpleCommandExceptionType(new йа("argument.uuid.invalid"));
      field_239192_b_ = Arrays.asList("dd12be42-52a9-4a91-a8a1-11c01849e498");
      field_239193_c_ = Pattern.compile("^([-A-Fa-f0-9]+)");
   }

   public static UUID func_239195_a_(CommandContext var0, String var1) {
      return (UUID)var0.getArgument(var1, UUID.class);
   }
}
