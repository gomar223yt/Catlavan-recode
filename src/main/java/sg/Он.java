package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;

public class Он implements Function {
   SimpleCommandExceptionType SEE_FRIENDLY_INVISIBLES_ALREADY_ON;
   SimpleCommandExceptionType SEE_FRIENDLY_INVISIBLES_ALREADY_OFF;
   SimpleCommandExceptionType FRIENDLY_FIRE_ALREADY_ON;
   SimpleCommandExceptionType FRIENDLY_FIRE_ALREADY_OFF;
   SimpleCommandExceptionType COLOR_NO_CHANGE;
   SimpleCommandExceptionType NAMETAG_VISIBILITY_NO_CHANGE;
   SimpleCommandExceptionType DUPLICATE_TEAM_NAME;
   DynamicCommandExceptionType TEAM_NAME_TOO_LONG;
   SimpleCommandExceptionType EMPTY_NO_CHANGE;
   SimpleCommandExceptionType NAME_NO_CHANGE;
   SimpleCommandExceptionType DEATH_MESSAGE_VISIBILITY_NO_CHANGE;
   SimpleCommandExceptionType COLLISION_NO_CHANGE;

   private static int setPrefix(Эп var0, а6 var1, щЖ var2) {
      var1.setPrefix(var2);
      var0.sendFeedback(new йа("commands.team.option.prefix.success", var2), false);
      return 1;
   }

   private static int setCanSeeFriendlyInvisibles(Эп var0, а6 var1, boolean var2) {
      if (var1.getSeeFriendlyInvisiblesEnabled() == var2) {
         if (var2) {
            throw SEE_FRIENDLY_INVISIBLES_ALREADY_ON.create();
         } else {
            throw SEE_FRIENDLY_INVISIBLES_ALREADY_OFF.create();
         }
      } else {
         var1.setSeeFriendlyInvisiblesEnabled(var2);
         var0.sendFeedback(new йа("commands.team.option.seeFriendlyInvisibles." + (var2 ? "enabled" : "disabled"), var1.func_237501_d_()), true);
         return 0;
      }
   }

   private static int setAllowFriendlyFire(Эп var0, а6 var1, boolean var2) {
      if (var1.getAllowFriendlyFire() == var2) {
         if (var2) {
            throw FRIENDLY_FIRE_ALREADY_ON.create();
         } else {
            throw FRIENDLY_FIRE_ALREADY_OFF.create();
         }
      } else {
         var1.setAllowFriendlyFire(var2);
         var0.sendFeedback(new йа("commands.team.option.friendlyfire." + (var2 ? "enabled" : "disabled"), var1.func_237501_d_()), true);
         return 0;
      }
   }

   private static int listMembers(Эп var0, а6 var1) {
      Collection var2 = var1.getMembershipCollection();
      if (var2.isEmpty()) {
         var0.sendFeedback(new йа("commands.team.list.members.empty", var1.func_237501_d_()), false);
      } else {
         var0.sendFeedback(new йа("commands.team.list.members.success", var1.func_237501_d_(), var2.size(), ЯЦ.makeGreenSortedList(var2)), false);
      }

      return var2.size();
   }

   private static int joinTeam(Эп var0, а6 var1, Collection var2) {
      lп var3 = var0.getServer().getScoreboard();

      for (String var5 : var2) {
         var3.addPlayerToTeam(var5, var1);
      }

      if (var2.size() == 1) {
         var0.sendFeedback(new йа("commands.team.join.success.single", var2.iterator().next(), var1.func_237501_d_()), true);
      } else {
         var0.sendFeedback(new йа("commands.team.join.success.multiple", var2.size(), var1.func_237501_d_()), true);
      }

      return var2.size();
   }

   private static int setColor(Эп var0, а6 var1, ж诶 var2) {
      if (var1.getColor() == var2) {
         throw COLOR_NO_CHANGE.create();
      } else {
         var1.setColor(var2);
         var0.sendFeedback(new йа("commands.team.option.color.success", var1.func_237501_d_(), var2.getFriendlyName()), true);
         return 0;
      }
   }

   private static int setNameTagVisibility(Эп var0, а6 var1, sg.ъА.ф var2) {
      if (var1.getNameTagVisibility() == var2) {
         throw NAMETAG_VISIBILITY_NO_CHANGE.create();
      } else {
         var1.setNameTagVisibility(var2);
         var0.sendFeedback(new йа("commands.team.option.nametagVisibility.success", var1.func_237501_d_(), var2.getDisplayName()), true);
         return 0;
      }
   }

   public static void чо() {
      DUPLICATE_TEAM_NAME = new SimpleCommandExceptionType(new йа("commands.team.add.duplicate"));
      TEAM_NAME_TOO_LONG = new DynamicCommandExceptionType(var0 -> new йа("commands.team.add.longName", var0));
      EMPTY_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.empty.unchanged"));
      NAME_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.option.name.unchanged"));
      COLOR_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.option.color.unchanged"));
      FRIENDLY_FIRE_ALREADY_ON = new SimpleCommandExceptionType(new йа("commands.team.option.friendlyfire.alreadyEnabled"));
      FRIENDLY_FIRE_ALREADY_OFF = new SimpleCommandExceptionType(new йа("commands.team.option.friendlyfire.alreadyDisabled"));
      SEE_FRIENDLY_INVISIBLES_ALREADY_ON = new SimpleCommandExceptionType(new йа("commands.team.option.seeFriendlyInvisibles.alreadyEnabled"));
      SEE_FRIENDLY_INVISIBLES_ALREADY_OFF = new SimpleCommandExceptionType(new йа("commands.team.option.seeFriendlyInvisibles.alreadyDisabled"));
      NAMETAG_VISIBILITY_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.option.nametagVisibility.unchanged"));
      DEATH_MESSAGE_VISIBILITY_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.option.deathMessageVisibility.unchanged"));
      COLLISION_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.team.option.collisionRule.unchanged"));
   }

   private static int emptyTeam(Эп var0, а6 var1) {
      lп var2 = var0.getServer().getScoreboard();
      ArrayList var3 = Lists.newArrayList(var1.getMembershipCollection());
      if (var3.isEmpty()) {
         throw EMPTY_NO_CHANGE.create();
      } else {
         for (String var5 : var3) {
            var2.removePlayerFromTeam(var5, var1);
         }

         var0.sendFeedback(new йа("commands.team.empty.success", var3.size(), var1.func_237501_d_()), true);
         return var3.size();
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                    "team"
                                 )
                                 .requires(var0x -> var0x.hasPermissionLevel(2)))
                              .then(
                                 ((LiteralArgumentBuilder)Ез.literal("list").executes(var0x -> listTeams((Эп)var0x.getSource())))
                                    .then(Ез.argument("team", ьЪ.team()).executes(var0x -> listMembers((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"))))
                              ))
                           .then(
                              Ез.literal("add")
                                 .then(
                                    ((RequiredArgumentBuilder)Ез.argument("team", StringArgumentType.word())
                                          .executes(var0x -> addTeam((Эп)var0x.getSource(), StringArgumentType.getString(var0x, "team"))))
                                       .then(
                                          Ез.argument("displayName", Яъ.component())
                                             .executes(
                                                var0x -> addTeam(
                                                      (Эп)var0x.getSource(), StringArgumentType.getString(var0x, "team"), Яъ.getComponent(var0x, "displayName")
                                                   )
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("remove")
                              .then(Ез.argument("team", ьЪ.team()).executes(var0x -> removeTeam((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"))))
                        ))
                     .then(
                        Ез.literal("empty").then(Ез.argument("team", ьЪ.team()).executes(var0x -> emptyTeam((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"))))
                     ))
                  .then(
                     Ез.literal("join")
                        .then(
                           ((RequiredArgumentBuilder)Ез.argument("team", ьЪ.team())
                                 .executes(
                                    var0x -> joinTeam(
                                          (Эп)var0x.getSource(),
                                          ьЪ.getTeam(var0x, "team"),
                                          Collections.singleton(((Эп)var0x.getSource()).assertIsEntity().getScoreboardName())
                                       )
                                 ))
                              .then(
                                 Ез.argument("members", Ши.scoreHolders())
                                    .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                    .executes(var0x -> joinTeam((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), Ши.getScoreHolder(var0x, "members")))
                              )
                        )
                  ))
               .then(
                  Ез.literal("leave")
                     .then(
                        Ез.argument("members", Ши.scoreHolders())
                           .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                           .executes(var0x -> leaveFromTeams((Эп)var0x.getSource(), Ши.getScoreHolder(var0x, "members")))
                     )
               ))
            .then(
               Ез.literal("modify")
                  .then(
                     ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                                   "team", ьЪ.team()
                                                )
                                                .then(
                                                   Ез.literal("displayName")
                                                      .then(
                                                         Ез.argument("displayName", Яъ.component())
                                                            .executes(
                                                               var0x -> setDisplayName(
                                                                     (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), Яъ.getComponent(var0x, "displayName")
                                                                  )
                                                            )
                                                      )
                                                ))
                                             .then(
                                                Ез.literal("color")
                                                   .then(
                                                      Ез.argument("value", го.color())
                                                         .executes(
                                                            var0x -> setColor((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), го.getColor(var0x, "value"))
                                                         )
                                                   )
                                             ))
                                          .then(
                                             Ез.literal("friendlyFire")
                                                .then(
                                                   Ез.argument("allowed", BoolArgumentType.bool())
                                                      .executes(
                                                         var0x -> setAllowFriendlyFire(
                                                               (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), BoolArgumentType.getBool(var0x, "allowed")
                                                            )
                                                      )
                                                )
                                          ))
                                       .then(
                                          Ез.literal("seeFriendlyInvisibles")
                                             .then(
                                                Ез.argument("allowed", BoolArgumentType.bool())
                                                   .executes(
                                                      var0x -> setCanSeeFriendlyInvisibles(
                                                            (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), BoolArgumentType.getBool(var0x, "allowed")
                                                         )
                                                   )
                                             )
                                       ))
                                    .then(
                                       ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("nametagVisibility")
                                                   .then(
                                                      Ез.literal("never")
                                                         .executes(
                                                            var0x -> setNameTagVisibility((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.NEVER)
                                                         )
                                                   ))
                                                .then(
                                                   Ез.literal("hideForOtherTeams")
                                                      .executes(
                                                         var0x -> setNameTagVisibility(
                                                               (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.HIDE_FOR_OTHER_TEAMS
                                                            )
                                                      )
                                                ))
                                             .then(
                                                Ез.literal("hideForOwnTeam")
                                                   .executes(
                                                      var0x -> setNameTagVisibility((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.HIDE_FOR_OWN_TEAM)
                                                   )
                                             ))
                                          .then(
                                             Ез.literal("always")
                                                .executes(var0x -> setNameTagVisibility((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.ALWAYS))
                                          )
                                    ))
                                 .then(
                                    ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("deathMessageVisibility")
                                                .then(
                                                   Ез.literal("never")
                                                      .executes(
                                                         var0x -> setDeathMessageVisibility((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.NEVER)
                                                      )
                                                ))
                                             .then(
                                                Ез.literal("hideForOtherTeams")
                                                   .executes(
                                                      var0x -> setDeathMessageVisibility(
                                                            (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.HIDE_FOR_OTHER_TEAMS
                                                         )
                                                   )
                                             ))
                                          .then(
                                             Ез.literal("hideForOwnTeam")
                                                .executes(
                                                   var0x -> setDeathMessageVisibility(
                                                         (Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.HIDE_FOR_OWN_TEAM
                                                      )
                                                )
                                          ))
                                       .then(
                                          Ез.literal("always")
                                             .executes(var0x -> setDeathMessageVisibility((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), sg.ъА.ф.ALWAYS))
                                       )
                                 ))
                              .then(
                                 ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("collisionRule")
                                             .then(
                                                Ез.literal("never")
                                                   .executes(var0x -> setCollisionRule((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), ъА$西.NEVER))
                                             ))
                                          .then(
                                             Ез.literal("pushOwnTeam")
                                                .executes(var0x -> setCollisionRule((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), ъА$西.PUSH_OWN_TEAM))
                                          ))
                                       .then(
                                          Ез.literal("pushOtherTeams")
                                             .executes(var0x -> setCollisionRule((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), ъА$西.PUSH_OTHER_TEAMS))
                                       ))
                                    .then(
                                       Ез.literal("always").executes(var0x -> setCollisionRule((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), ъА$西.ALWAYS))
                                    )
                              ))
                           .then(
                              Ез.literal("prefix")
                                 .then(
                                    Ез.argument("prefix", Яъ.component())
                                       .executes(var0x -> setPrefix((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), Яъ.getComponent(var0x, "prefix")))
                                 )
                           ))
                        .then(
                           Ез.literal("suffix")
                              .then(
                                 Ез.argument("suffix", Яъ.component())
                                    .executes(var0x -> setSuffix((Эп)var0x.getSource(), ьЪ.getTeam(var0x, "team"), Яъ.getComponent(var0x, "suffix")))
                              )
                        )
                  )
            )
      );
   }

   private static int setDisplayName(Эп var0, а6 var1, щЖ var2) {
      if (var1.getDisplayName().equals(var2)) {
         throw NAME_NO_CHANGE.create();
      } else {
         var1.setDisplayName(var2);
         var0.sendFeedback(new йа("commands.team.option.name.success", var1.func_237501_d_()), true);
         return 0;
      }
   }

   private static int listTeams(Эп var0) {
      Collection var1 = var0.getServer().getScoreboard().getTeams();
      if (var1.isEmpty()) {
         var0.sendFeedback(new йа("commands.team.list.teams.empty"), false);
      } else {
         var0.sendFeedback(new йа("commands.team.list.teams.success", var1.size(), ЯЦ.func_240649_b_(var1, а6::func_237501_d_)), false);
      }

      return var1.size();
   }

   private static int setSuffix(Эп var0, а6 var1, щЖ var2) {
      var1.setSuffix(var2);
      var0.sendFeedback(new йа("commands.team.option.suffix.success", var2), false);
      return 1;
   }

   private static int addTeam(Эп var0, String var1, щЖ var2) {
      lп var3 = var0.getServer().getScoreboard();
      if (var3.getTeam(var1) != null) {
         throw DUPLICATE_TEAM_NAME.create();
      } else if (var1.length() > 16) {
         throw TEAM_NAME_TOO_LONG.create(16);
      } else {
         а6 var4 = var3.createTeam(var1);
         var4.setDisplayName(var2);
         var0.sendFeedback(new йа("commands.team.add.success", var4.func_237501_d_()), true);
         return var3.getTeams().size();
      }
   }

   private static int addTeam(Эп var0, String var1) {
      return addTeam(var0, var1, new аЖ(var1));
   }

   private static int setCollisionRule(Эп var0, а6 var1, ъА$西 var2) {
      if (var1.getCollisionRule() == var2) {
         throw COLLISION_NO_CHANGE.create();
      } else {
         var1.setCollisionRule(var2);
         var0.sendFeedback(new йа("commands.team.option.collisionRule.success", var1.func_237501_d_(), var2.getDisplayName()), true);
         return 0;
      }
   }

   private static int leaveFromTeams(Эп var0, Collection var1) {
      lп var2 = var0.getServer().getScoreboard();

      for (String var4 : var1) {
         var2.removePlayerFromTeams(var4);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.team.leave.success.single", var1.iterator().next()), true);
      } else {
         var0.sendFeedback(new йа("commands.team.leave.success.multiple", var1.size()), true);
      }

      return var1.size();
   }

   private static int removeTeam(Эп var0, а6 var1) {
      lп var2 = var0.getServer().getScoreboard();
      var2.removeTeam(var1);
      var0.sendFeedback(new йа("commands.team.remove.success", var1.func_237501_d_()), true);
      return var2.getTeams().size();
   }

   private static int setDeathMessageVisibility(Эп var0, а6 var1, sg.ъА.ф var2) {
      if (var1.getDeathMessageVisibility() == var2) {
         throw DEATH_MESSAGE_VISIBILITY_NO_CHANGE.create();
      } else {
         var1.setDeathMessageVisibility(var2);
         var0.sendFeedback(new йа("commands.team.option.deathMessageVisibility.success", var1.func_237501_d_(), var2.getDisplayName()), true);
         return 0;
      }
   }
}
