package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.function.Predicate;

public class фр implements Predicate {
   private static int setThunder(Эп var0, int var1) {
      var0.getWorld().func_241113_a_(0, var1, true, true);
      var0.sendFeedback(new йа("commands.weather.set.thunder"), true);
      return var1;
   }

   private static int setRain(Эп var0, int var1) {
      var0.getWorld().func_241113_a_(0, var1, true, false);
      var0.sendFeedback(new йа("commands.weather.set.rain"), true);
      return var1;
   }

   private static int setClear(Эп var0, int var1) {
      var0.getWorld().func_241113_a_(var1, 0, false, false);
      var0.sendFeedback(new йа("commands.weather.set.clear"), true);
      return var1;
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("weather")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     ((LiteralArgumentBuilder)Ез.literal("clear").executes(var0x -> setClear((Эп)var0x.getSource(), 6000)))
                        .then(
                           Ез.argument("duration", IntegerArgumentType.integer(0, 1000000))
                              .executes(var0x -> setClear((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "duration") * 20))
                        )
                  ))
               .then(
                  ((LiteralArgumentBuilder)Ез.literal("rain").executes(var0x -> setRain((Эп)var0x.getSource(), 6000)))
                     .then(
                        Ез.argument("duration", IntegerArgumentType.integer(0, 1000000))
                           .executes(var0x -> setRain((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "duration") * 20))
                     )
               ))
            .then(
               ((LiteralArgumentBuilder)Ез.literal("thunder").executes(var0x -> setThunder((Эп)var0x.getSource(), 6000)))
                  .then(
                     Ез.argument("duration", IntegerArgumentType.integer(0, 1000000))
                        .executes(var0x -> setThunder((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "duration") * 20))
                  )
            )
      );
   }
}
