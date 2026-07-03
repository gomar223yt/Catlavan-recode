package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;

public class тя implements ArgumentType {
   Collection EXAMPLES;
   SimpleCommandExceptionType SWIZZLE_INVALID;

   public static EnumSet getSwizzle(CommandContext var0, String var1) {
      return (EnumSet)var0.getArgument(var1, EnumSet.class);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void ТД() {
      EXAMPLES = Arrays.asList("xyz", "x");
      SWIZZLE_INVALID = new SimpleCommandExceptionType(new йа("arguments.swizzle.invalid"));
   }

   public static тя swizzle() {
      return new тя();
   }

   public EnumSet parse(StringReader var1) {
      EnumSet var2 = EnumSet.noneOf(弟l$ы.class);

      while (var1.canRead() && var1.peek() != ' ') {
         char var3 = var1.read();
         弟l$ы var4;
         switch (var3) {
            case 'x':
               var4 = 弟l$ы.X;
               break;
            case 'y':
               var4 = 弟l$ы.Y;
               break;
            case 'z':
               var4 = 弟l$ы.Z;
               break;
            default:
               throw SWIZZLE_INVALID.create();
         }

         if (var2.contains(var4)) {
            throw SWIZZLE_INVALID.create();
         }

         var2.add(var4);
      }

      return var2;
   }
}
