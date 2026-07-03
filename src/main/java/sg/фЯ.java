package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;

public class фЯ implements Function {
   SimpleCommandExceptionType FAILED_EXCEPTION;
   DynamicCommandExceptionType ALREADY_PUBLISHED_EXCEPTION;

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("publish").requires(var0x -> var0x.hasPermissionLevel(4)))
               .executes(var0x -> publish((Эп)var0x.getSource(), х4.getSuitableLanPort())))
            .then(
               Ез.argument("port", IntegerArgumentType.integer(0, 65535))
                  .executes(var0x -> publish((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "port")))
            )
      );
   }

   public static void сБ() {
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.publish.failed"));
      ALREADY_PUBLISHED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.publish.alreadyPublished", var0));
   }

   private static int publish(Эп var0, int var1) {
      if (var0.getServer().getPublic()) {
         throw ALREADY_PUBLISHED_EXCEPTION.create(var0.getServer().getServerPort());
      } else if (!var0.getServer().shareToLAN(var0.getServer().getGameType(), false, var1)) {
         throw FAILED_EXCEPTION.create();
      } else {
         var0.sendFeedback(new йа("commands.publish.success", var1), true);
         return var1;
      }
   }
}
