package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Oа implements SuggestionProvider {
   static SuggestionProvider SUGGEST_ADVANCEMENTS;

   private static void addAllChildren(6а var0, List var1) {
      for (6а var3 : var0.getChildren()) {
         var1.add(var3);
         addAllChildren(var3, var1);
      }
   }

   private static int updateCriterion(Эп var0, Collection var1, хЯ var2, 6а var3, String var4) {
      int var5 = 0;
      if (!var3.getCriteria().containsKey(var4)) {
         throw new аЛ(new йа("commands.advancement.criterionNotFound", var3.getDisplayText(), var4));
      } else {
         for (ГЕ var7 : var1) {
            if (var2.applyToCriterion(var7, var3, var4)) {
               var5++;
            }
         }

         if (var5 == 0) {
            if (var1.size() == 1) {
               throw new аЛ(new йа(var2.getPrefix() + ".criterion.to.one.failure", var4, var3.getDisplayText(), ((ГЕ)var1.iterator().next()).getDisplayName()));
            } else {
               throw new аЛ(new йа(var2.getPrefix() + ".criterion.to.many.failure", var4, var3.getDisplayText(), var1.size()));
            }
         } else {
            if (var1.size() == 1) {
               var0.sendFeedback(
                  new йа(var2.getPrefix() + ".criterion.to.one.success", var4, var3.getDisplayText(), ((ГЕ)var1.iterator().next()).getDisplayName()), true
               );
            } else {
               var0.sendFeedback(new йа(var2.getPrefix() + ".criterion.to.many.success", var4, var3.getDisplayText(), var1.size()), true);
            }

            return var5;
         }
      }
   }

   public static void ИР() {
      SUGGEST_ADVANCEMENTS = (var0, var1) -> {
         Collection var2 = ((Эп)var0.getSource()).getServer().getAdvancementManager().getAllAdvancements();
         return Фя.func_212476_a(var2.stream().map(6а::getId), var1);
      };
   }

   private static int forEachAdvancement(Эп var0, Collection var1, хЯ var2, Collection var3) {
      int var4 = 0;

      for (ГЕ var6 : var1) {
         var4 += var2.applyToAdvancements(var6, var3);
      }

      if (var4 == 0) {
         if (var3.size() == 1) {
            if (var1.size() == 1) {
               throw new аЛ(
                  new йа(var2.getPrefix() + ".one.to.one.failure", ((6а)var3.iterator().next()).getDisplayText(), ((ГЕ)var1.iterator().next()).getDisplayName())
               );
            } else {
               throw new аЛ(new йа(var2.getPrefix() + ".one.to.many.failure", ((6а)var3.iterator().next()).getDisplayText(), var1.size()));
            }
         } else if (var1.size() == 1) {
            throw new аЛ(new йа(var2.getPrefix() + ".many.to.one.failure", var3.size(), ((ГЕ)var1.iterator().next()).getDisplayName()));
         } else {
            throw new аЛ(new йа(var2.getPrefix() + ".many.to.many.failure", var3.size(), var1.size()));
         }
      } else {
         if (var3.size() == 1) {
            if (var1.size() == 1) {
               var0.sendFeedback(
                  new йа(var2.getPrefix() + ".one.to.one.success", ((6а)var3.iterator().next()).getDisplayText(), ((ГЕ)var1.iterator().next()).getDisplayName()),
                  true
               );
            } else {
               var0.sendFeedback(new йа(var2.getPrefix() + ".one.to.many.success", ((6а)var3.iterator().next()).getDisplayText(), var1.size()), true);
            }
         } else if (var1.size() == 1) {
            var0.sendFeedback(new йа(var2.getPrefix() + ".many.to.one.success", var3.size(), ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа(var2.getPrefix() + ".many.to.many.success", var3.size(), var1.size()), true);
         }

         return var4;
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("advancement").requires(var0x -> var0x.hasPermissionLevel(2)))
               .then(
                  Ез.literal("grant")
                     .then(
                        ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                          "targets", 弟O.players()
                                       )
                                       .then(
                                          Ез.literal("only")
                                             .then(
                                                ((RequiredArgumentBuilder)Ез.argument("advancement", ЖВ.resourceLocation())
                                                      .suggests(SUGGEST_ADVANCEMENTS)
                                                      .executes(
                                                         var0x -> forEachAdvancement(
                                                               (Эп)var0x.getSource(),
                                                               弟O.getPlayers(var0x, "targets"),
                                                               хЯ.GRANT,
                                                               getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.ONLY)
                                                            )
                                                      ))
                                                   .then(
                                                      Ез.argument("criterion", StringArgumentType.greedyString())
                                                         .suggests(
                                                            (var0x, var1) -> Фя.suggest(ЖВ.getAdvancement(var0x, "advancement").getCriteria().keySet(), var1)
                                                         )
                                                         .executes(
                                                            var0x -> updateCriterion(
                                                                  (Эп)var0x.getSource(),
                                                                  弟O.getPlayers(var0x, "targets"),
                                                                  хЯ.GRANT,
                                                                  ЖВ.getAdvancement(var0x, "advancement"),
                                                                  StringArgumentType.getString(var0x, "criterion")
                                                               )
                                                         )
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("from")
                                          .then(
                                             Ез.argument("advancement", ЖВ.resourceLocation())
                                                .suggests(SUGGEST_ADVANCEMENTS)
                                                .executes(
                                                   var0x -> forEachAdvancement(
                                                         (Эп)var0x.getSource(),
                                                         弟O.getPlayers(var0x, "targets"),
                                                         хЯ.GRANT,
                                                         getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.FROM)
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("until")
                                       .then(
                                          Ез.argument("advancement", ЖВ.resourceLocation())
                                             .suggests(SUGGEST_ADVANCEMENTS)
                                             .executes(
                                                var0x -> forEachAdvancement(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getPlayers(var0x, "targets"),
                                                      хЯ.GRANT,
                                                      getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.UNTIL)
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("through")
                                    .then(
                                       Ез.argument("advancement", ЖВ.resourceLocation())
                                          .suggests(SUGGEST_ADVANCEMENTS)
                                          .executes(
                                             var0x -> forEachAdvancement(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   хЯ.GRANT,
                                                   getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.THROUGH)
                                                )
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("everything")
                                 .executes(
                                    var0x -> forEachAdvancement(
                                          (Эп)var0x.getSource(),
                                          弟O.getPlayers(var0x, "targets"),
                                          хЯ.GRANT,
                                          ((Эп)var0x.getSource()).getServer().getAdvancementManager().getAllAdvancements()
                                       )
                                 )
                           )
                     )
               ))
            .then(
               Ез.literal("revoke")
                  .then(
                     ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                       "targets", 弟O.players()
                                    )
                                    .then(
                                       Ез.literal("only")
                                          .then(
                                             ((RequiredArgumentBuilder)Ез.argument("advancement", ЖВ.resourceLocation())
                                                   .suggests(SUGGEST_ADVANCEMENTS)
                                                   .executes(
                                                      var0x -> forEachAdvancement(
                                                            (Эп)var0x.getSource(),
                                                            弟O.getPlayers(var0x, "targets"),
                                                            хЯ.REVOKE,
                                                            getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.ONLY)
                                                         )
                                                   ))
                                                .then(
                                                   Ез.argument("criterion", StringArgumentType.greedyString())
                                                      .suggests(
                                                         (var0x, var1) -> Фя.suggest(ЖВ.getAdvancement(var0x, "advancement").getCriteria().keySet(), var1)
                                                      )
                                                      .executes(
                                                         var0x -> updateCriterion(
                                                               (Эп)var0x.getSource(),
                                                               弟O.getPlayers(var0x, "targets"),
                                                               хЯ.REVOKE,
                                                               ЖВ.getAdvancement(var0x, "advancement"),
                                                               StringArgumentType.getString(var0x, "criterion")
                                                            )
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("from")
                                       .then(
                                          Ез.argument("advancement", ЖВ.resourceLocation())
                                             .suggests(SUGGEST_ADVANCEMENTS)
                                             .executes(
                                                var0x -> forEachAdvancement(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getPlayers(var0x, "targets"),
                                                      хЯ.REVOKE,
                                                      getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.FROM)
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("until")
                                    .then(
                                       Ез.argument("advancement", ЖВ.resourceLocation())
                                          .suggests(SUGGEST_ADVANCEMENTS)
                                          .executes(
                                             var0x -> forEachAdvancement(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   хЯ.REVOKE,
                                                   getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.UNTIL)
                                                )
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("through")
                                 .then(
                                    Ез.argument("advancement", ЖВ.resourceLocation())
                                       .suggests(SUGGEST_ADVANCEMENTS)
                                       .executes(
                                          var0x -> forEachAdvancement(
                                                (Эп)var0x.getSource(),
                                                弟O.getPlayers(var0x, "targets"),
                                                хЯ.REVOKE,
                                                getMatchingAdvancements(ЖВ.getAdvancement(var0x, "advancement"), Йь.THROUGH)
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("everything")
                              .executes(
                                 var0x -> forEachAdvancement(
                                       (Эп)var0x.getSource(),
                                       弟O.getPlayers(var0x, "targets"),
                                       хЯ.REVOKE,
                                       ((Эп)var0x.getSource()).getServer().getAdvancementManager().getAllAdvancements()
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static List getMatchingAdvancements(6а var0, Йь var1) {
      ArrayList var2 = Lists.newArrayList();
      if (var1.includesParents) {
         for (6а var3 = var0.getParent(); var3 != null; var3 = var3.getParent()) {
            var2.add(var3);
         }
      }

      var2.add(var0);
      if (var1.includesChildren) {
         addAllChildren(var0, var2);
      }

      return var2;
   }
}
