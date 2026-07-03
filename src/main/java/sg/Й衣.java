package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;

public class Й衣 implements Function {
   SimpleCommandExceptionType ALREADY_STYLE_OF_BOSSBAR;
   static SuggestionProvider SUGGESTIONS_PROVIDER;
   SimpleCommandExceptionType ALREADY_NAME_OF_BOSSBAR;
   SimpleCommandExceptionType BOSSBAR_ALREADY_VISIBLE;
   SimpleCommandExceptionType BOSSBAR_ALREADY_HIDDEN;
   SimpleCommandExceptionType ALREADY_MAX_OF_BOSSBAR;
   DynamicCommandExceptionType BOSS_BAR_ID_TAKEN;
   SimpleCommandExceptionType PLAYERS_ALREADY_ON_BOSSBAR;
   SimpleCommandExceptionType ALREADY_VALUE_OF_BOSSBAR;
   DynamicCommandExceptionType NO_BOSSBAR_WITH_ID;
   SimpleCommandExceptionType ALREADY_COLOR_OF_BOSSBAR;

   private static int setStyle(Эп var0, 3З var1, п必$西 var2) {
      if (var1.getOverlay().equals(var2)) {
         throw ALREADY_STYLE_OF_BOSSBAR.create();
      } else {
         var1.setOverlay(var2);
         var0.sendFeedback(new йа("commands.bossbar.set.style.success", var1.getFormattedName()), true);
         return 0;
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                              "bossbar"
                           )
                           .requires(var0x -> var0x.hasPermissionLevel(2)))
                        .then(
                           Ез.literal("add")
                              .then(
                                 Ез.argument("id", ЖВ.resourceLocation())
                                    .then(
                                       Ез.argument("name", Яъ.component())
                                          .executes(
                                             var0x -> createBossbar((Эп)var0x.getSource(), ЖВ.getResourceLocation(var0x, "id"), Яъ.getComponent(var0x, "name"))
                                          )
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("remove")
                           .then(
                              Ез.argument("id", ЖВ.resourceLocation())
                                 .suggests(SUGGESTIONS_PROVIDER)
                                 .executes(var0x -> removeBossbar((Эп)var0x.getSource(), getBossbar(var0x)))
                           )
                     ))
                  .then(Ез.literal("list").executes(var0x -> listBars((Эп)var0x.getSource()))))
               .then(
                  Ез.literal("set")
                     .then(
                        ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                                "id", ЖВ.resourceLocation()
                                             )
                                             .suggests(SUGGESTIONS_PROVIDER)
                                             .then(
                                                Ез.literal("name")
                                                   .then(
                                                      Ез.argument("name", Яъ.component())
                                                         .executes(var0x -> setName((Эп)var0x.getSource(), getBossbar(var0x), Яъ.getComponent(var0x, "name")))
                                                   )
                                             ))
                                          .then(
                                             ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                                                     "color"
                                                                  )
                                                                  .then(
                                                                     Ез.literal("pink")
                                                                        .executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.PINK))
                                                                  ))
                                                               .then(
                                                                  Ез.literal("blue")
                                                                     .executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.BLUE))
                                                               ))
                                                            .then(
                                                               Ез.literal("red")
                                                                  .executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.RED))
                                                            ))
                                                         .then(
                                                            Ез.literal("green")
                                                               .executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.GREEN))
                                                         ))
                                                      .then(
                                                         Ез.literal("yellow")
                                                            .executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.YELLOW))
                                                      ))
                                                   .then(
                                                      Ез.literal("purple").executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.PURPLE))
                                                   ))
                                                .then(Ез.literal("white").executes(var0x -> setColor((Эп)var0x.getSource(), getBossbar(var0x), п必$ф.WHITE)))
                                          ))
                                       .then(
                                          ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                                            "style"
                                                         )
                                                         .then(
                                                            Ез.literal("progress")
                                                               .executes(var0x -> setStyle((Эп)var0x.getSource(), getBossbar(var0x), п必$西.PROGRESS))
                                                         ))
                                                      .then(
                                                         Ез.literal("notched_6")
                                                            .executes(var0x -> setStyle((Эп)var0x.getSource(), getBossbar(var0x), п必$西.NOTCHED_6))
                                                      ))
                                                   .then(
                                                      Ез.literal("notched_10")
                                                         .executes(var0x -> setStyle((Эп)var0x.getSource(), getBossbar(var0x), п必$西.NOTCHED_10))
                                                   ))
                                                .then(
                                                   Ез.literal("notched_12")
                                                      .executes(var0x -> setStyle((Эп)var0x.getSource(), getBossbar(var0x), п必$西.NOTCHED_12))
                                                ))
                                             .then(
                                                Ез.literal("notched_20").executes(var0x -> setStyle((Эп)var0x.getSource(), getBossbar(var0x), п必$西.NOTCHED_20))
                                             )
                                       ))
                                    .then(
                                       Ез.literal("value")
                                          .then(
                                             Ез.argument("value", IntegerArgumentType.integer(0))
                                                .executes(
                                                   var0x -> setValue((Эп)var0x.getSource(), getBossbar(var0x), IntegerArgumentType.getInteger(var0x, "value"))
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("max")
                                       .then(
                                          Ез.argument("max", IntegerArgumentType.integer(1))
                                             .executes(var0x -> setMax((Эп)var0x.getSource(), getBossbar(var0x), IntegerArgumentType.getInteger(var0x, "max")))
                                       )
                                 ))
                              .then(
                                 Ез.literal("visible")
                                    .then(
                                       Ез.argument("visible", BoolArgumentType.bool())
                                          .executes(
                                             var0x -> setVisibility((Эп)var0x.getSource(), getBossbar(var0x), BoolArgumentType.getBool(var0x, "visible"))
                                          )
                                    )
                              ))
                           .then(
                              ((LiteralArgumentBuilder)Ез.literal("players")
                                    .executes(var0x -> setPlayers((Эп)var0x.getSource(), getBossbar(var0x), Collections.emptyList())))
                                 .then(
                                    Ез.argument("targets", 弟O.players())
                                       .executes(var0x -> setPlayers((Эп)var0x.getSource(), getBossbar(var0x), 弟O.getPlayersAllowingNone(var0x, "targets")))
                                 )
                           )
                     )
               ))
            .then(
               Ез.literal("get")
                  .then(
                     ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("id", ЖВ.resourceLocation())
                                 .suggests(SUGGESTIONS_PROVIDER)
                                 .then(Ез.literal("value").executes(var0x -> getValue((Эп)var0x.getSource(), getBossbar(var0x)))))
                              .then(Ез.literal("max").executes(var0x -> getMax((Эп)var0x.getSource(), getBossbar(var0x)))))
                           .then(Ез.literal("visible").executes(var0x -> getVisibility((Эп)var0x.getSource(), getBossbar(var0x)))))
                        .then(Ез.literal("players").executes(var0x -> getPlayers((Эп)var0x.getSource(), getBossbar(var0x))))
                  )
            )
      );
   }

   private static int setName(Эп var0, 3З var1, щЖ var2) {
      рЗ var3 = ЯЦ.func_240645_a_(var0, var2, (ЪЮ)null, 0);
      if (var1.getName().equals(var3)) {
         throw ALREADY_NAME_OF_BOSSBAR.create();
      } else {
         var1.setName(var3);
         var0.sendFeedback(new йа("commands.bossbar.set.name.success", var1.getFormattedName()), true);
         return 0;
      }
   }

   private static int removeBossbar(Эп var0, 3З var1) {
      诶Л var2 = var0.getServer().getCustomBossEvents();
      var1.removeAllPlayers();
      var2.remove(var1);
      var0.sendFeedback(new йа("commands.bossbar.remove.success", var1.getFormattedName()), true);
      return var2.getBossbars().size();
   }

   private static int setVisibility(Эп var0, 3З var1, boolean var2) {
      if (var1.isVisible() == var2) {
         if (var2) {
            throw BOSSBAR_ALREADY_VISIBLE.create();
         } else {
            throw BOSSBAR_ALREADY_HIDDEN.create();
         }
      } else {
         var1.setVisible(var2);
         if (var2) {
            var0.sendFeedback(new йа("commands.bossbar.set.visible.success.visible", var1.getFormattedName()), true);
         } else {
            var0.sendFeedback(new йа("commands.bossbar.set.visible.success.hidden", var1.getFormattedName()), true);
         }

         return 0;
      }
   }

   private static int setMax(Эп var0, 3З var1, int var2) {
      if (var1.getMax() == var2) {
         throw ALREADY_MAX_OF_BOSSBAR.create();
      } else {
         var1.setMax(var2);
         var0.sendFeedback(new йа("commands.bossbar.set.max.success", var1.getFormattedName(), var2), true);
         return var2;
      }
   }

   private static int listBars(Эп var0) {
      Collection var1 = var0.getServer().getCustomBossEvents().getBossbars();
      if (var1.isEmpty()) {
         var0.sendFeedback(new йа("commands.bossbar.list.bars.none"), false);
      } else {
         var0.sendFeedback(new йа("commands.bossbar.list.bars.some", var1.size(), ЯЦ.func_240649_b_(var1, 3З::getFormattedName)), false);
      }

      return var1.size();
   }

   private static int createBossbar(Эп var0, до var1, щЖ var2) {
      诶Л var3 = var0.getServer().getCustomBossEvents();
      if (var3.get(var1) != null) {
         throw BOSS_BAR_ID_TAKEN.create(var1.toString());
      } else {
         3З var4 = var3.add(var1, ЯЦ.func_240645_a_(var0, var2, (ЪЮ)null, 0));
         var0.sendFeedback(new йа("commands.bossbar.create.success", var4.getFormattedName()), true);
         return var3.getBossbars().size();
      }
   }

   private static int setPlayers(Эп var0, 3З var1, Collection var2) {
      boolean var3 = var1.setPlayers(var2);
      if (!var3) {
         throw PLAYERS_ALREADY_ON_BOSSBAR.create();
      } else {
         if (var1.getPlayers().isEmpty()) {
            var0.sendFeedback(new йа("commands.bossbar.set.players.success.none", var1.getFormattedName()), true);
         } else {
            var0.sendFeedback(
               new йа("commands.bossbar.set.players.success.some", var1.getFormattedName(), var2.size(), ЯЦ.func_240649_b_(var2, М3::getDisplayName)), true
            );
         }

         return var1.getPlayers().size();
      }
   }

   private static int getVisibility(Эп var0, 3З var1) {
      if (var1.isVisible()) {
         var0.sendFeedback(new йа("commands.bossbar.get.visible.visible", var1.getFormattedName()), true);
         return 1;
      } else {
         var0.sendFeedback(new йа("commands.bossbar.get.visible.hidden", var1.getFormattedName()), true);
         return 0;
      }
   }

   private static int getMax(Эп var0, 3З var1) {
      var0.sendFeedback(new йа("commands.bossbar.get.max", var1.getFormattedName(), var1.getMax()), true);
      return var1.getMax();
   }

   private static int setValue(Эп var0, 3З var1, int var2) {
      if (var1.getValue() == var2) {
         throw ALREADY_VALUE_OF_BOSSBAR.create();
      } else {
         var1.setValue(var2);
         var0.sendFeedback(new йа("commands.bossbar.set.value.success", var1.getFormattedName(), var2), true);
         return var2;
      }
   }

   private static int getValue(Эп var0, 3З var1) {
      var0.sendFeedback(new йа("commands.bossbar.get.value", var1.getFormattedName(), var1.getValue()), true);
      return var1.getValue();
   }

   private static int getPlayers(Эп var0, 3З var1) {
      if (var1.getPlayers().isEmpty()) {
         var0.sendFeedback(new йа("commands.bossbar.get.players.none", var1.getFormattedName()), true);
      } else {
         var0.sendFeedback(
            new йа(
               "commands.bossbar.get.players.some", var1.getFormattedName(), var1.getPlayers().size(), ЯЦ.func_240649_b_(var1.getPlayers(), М3::getDisplayName)
            ),
            true
         );
      }

      return var1.getPlayers().size();
   }

   public static void _ч/* $VF was: 9ч*/() {
      BOSS_BAR_ID_TAKEN = new DynamicCommandExceptionType(var0 -> new йа("commands.bossbar.create.failed", var0));
      NO_BOSSBAR_WITH_ID = new DynamicCommandExceptionType(var0 -> new йа("commands.bossbar.unknown", var0));
      PLAYERS_ALREADY_ON_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.players.unchanged"));
      ALREADY_NAME_OF_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.name.unchanged"));
      ALREADY_COLOR_OF_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.color.unchanged"));
      ALREADY_STYLE_OF_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.style.unchanged"));
      ALREADY_VALUE_OF_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.value.unchanged"));
      ALREADY_MAX_OF_BOSSBAR = new SimpleCommandExceptionType(new йа("commands.bossbar.set.max.unchanged"));
      BOSSBAR_ALREADY_HIDDEN = new SimpleCommandExceptionType(new йа("commands.bossbar.set.visibility.unchanged.hidden"));
      BOSSBAR_ALREADY_VISIBLE = new SimpleCommandExceptionType(new йа("commands.bossbar.set.visibility.unchanged.visible"));
      SUGGESTIONS_PROVIDER = (var0, var1) -> Фя.suggestIterable(((Эп)var0.getSource()).getServer().getCustomBossEvents().getIDs(), var1);
   }

   private static int setColor(Эп var0, 3З var1, п必$ф var2) {
      if (var1.getColor().equals(var2)) {
         throw ALREADY_COLOR_OF_BOSSBAR.create();
      } else {
         var1.setColor(var2);
         var0.sendFeedback(new йа("commands.bossbar.set.color.success", var1.getFormattedName()), true);
         return 0;
      }
   }

   public static 3З getBossbar(CommandContext var0) {
      до var1 = ЖВ.getResourceLocation(var0, "id");
      3З var2 = ((Эп)var0.getSource()).getServer().getCustomBossEvents().get(var1);
      if (var2 == null) {
         throw NO_BOSSBAR_WITH_ID.create(var1.toString());
      } else {
         return var2;
      }
   }
}
