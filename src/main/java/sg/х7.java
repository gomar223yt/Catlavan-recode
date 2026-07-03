package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Collection;
import java.util.Locale;
import java.util.function.Predicate;

public class х7 implements Predicate {
   private static int show(Эп var0, Collection var1, щЖ var2, 2Ю var3) {
      for (ГЕ var5 : var1) {
         var5.connection.sendPacket(new ГO(var3, ЯЦ.func_240645_a_(var0, var2, var5, 0)));
      }

      if (var1.size() == 1) {
         var0.sendFeedback(
            new йа("commands.title.show." + var3.name().toLowerCase(Locale.ROOT) + ".single", ((ГЕ)var1.iterator().next()).getDisplayName()), true
         );
      } else {
         var0.sendFeedback(new йа("commands.title.show." + var3.name().toLowerCase(Locale.ROOT) + ".multiple", var1.size()), true);
      }

      return var1.size();
   }

   private static int setTimes(Эп var0, Collection var1, int var2, int var3, int var4) {
      ГO var5 = new ГO(var2, var3, var4);

      for (ГЕ var7 : var1) {
         var7.connection.sendPacket(var5);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.title.times.single", ((ГЕ)var1.iterator().next()).getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.title.times.multiple", var1.size()), true);
      }

      return var1.size();
   }

   private static int reset(Эп var0, Collection var1) {
      ГO var2 = new ГO(2Ю.RESET, (щЖ)null);

      for (ГЕ var4 : var1) {
         var4.connection.sendPacket(var2);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.title.reset.single", ((ГЕ)var1.iterator().next()).getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.title.reset.multiple", var1.size()), true);
      }

      return var1.size();
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("title").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                    "targets", 弟O.players()
                                 )
                                 .then(Ез.literal("clear").executes(var0x -> clear((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets")))))
                              .then(Ез.literal("reset").executes(var0x -> reset((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets")))))
                           .then(
                              Ез.literal("title")
                                 .then(
                                    Ез.argument("title", Яъ.component())
                                       .executes(
                                          var0x -> show((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Яъ.getComponent(var0x, "title"), 2Ю.TITLE)
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("subtitle")
                              .then(
                                 Ез.argument("title", Яъ.component())
                                    .executes(
                                       var0x -> show((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Яъ.getComponent(var0x, "title"), 2Ю.SUBTITLE)
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("actionbar")
                           .then(
                              Ез.argument("title", Яъ.component())
                                 .executes(var0x -> show((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Яъ.getComponent(var0x, "title"), 2Ю.ACTIONBAR))
                           )
                     ))
                  .then(
                     Ез.literal("times")
                        .then(
                           Ез.argument("fadeIn", IntegerArgumentType.integer(0))
                              .then(
                                 Ез.argument("stay", IntegerArgumentType.integer(0))
                                    .then(
                                       Ез.argument("fadeOut", IntegerArgumentType.integer(0))
                                          .executes(
                                             var0x -> setTimes(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   IntegerArgumentType.getInteger(var0x, "fadeIn"),
                                                   IntegerArgumentType.getInteger(var0x, "stay"),
                                                   IntegerArgumentType.getInteger(var0x, "fadeOut")
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static int clear(Эп var0, Collection var1) {
      ГO var2 = new ГO(2Ю.CLEAR, (щЖ)null);

      for (ГЕ var4 : var1) {
         var4.connection.sendPacket(var2);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.title.cleared.single", ((ГЕ)var1.iterator().next()).getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.title.cleared.multiple", var1.size()), true);
      }

      return var1.size();
   }
}
