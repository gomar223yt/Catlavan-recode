package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Рт implements Function {
   DynamicCommandExceptionType UNKNOWN_DATA_PACK_EXCEPTION;
   DynamicCommandExceptionType ENABLE_FAILED_EXCEPTION;
   DynamicCommandExceptionType DISABLE_FAILED_EXCEPTION;
   static SuggestionProvider SUGGEST_ENABLED_PACK;
   static SuggestionProvider field_241028_e_;

   private static int disablePack(Эп var0, эд var1) {
      9Э var2 = var0.getServer().getResourcePacks();
      ArrayList var3 = Lists.newArrayList(var2.getEnabledPacks());
      var3.remove(var1);
      var0.sendFeedback(new йа("commands.datapack.modify.disable", var1.getChatLink(true)), true);
      Щз.func_241062_a_(var3.stream().map(эд::getName).collect(Collectors.toList()), var0);
      return var3.size();
   }

   public static void 诶ъ() {
      UNKNOWN_DATA_PACK_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.datapack.unknown", var0));
      ENABLE_FAILED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.datapack.enable.failed", var0));
      DISABLE_FAILED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.datapack.disable.failed", var0));
      SUGGEST_ENABLED_PACK = (var0, var1) -> Фя.suggest(
            ((Эп)var0.getSource()).getServer().getResourcePacks().func_232621_d_().stream().map(StringArgumentType::escapeIfRequired), var1
         );
      field_241028_e_ = (var0, var1) -> {
         9Э var2 = ((Эп)var0.getSource()).getServer().getResourcePacks();
         Collection var3 = var2.func_232621_d_();
         return Фя.suggest(var2.func_232616_b_().stream().filter(var1x -> !var3.contains(var1x)).map(StringArgumentType::escapeIfRequired), var1);
      };
   }

   private static int listAvailablePacks(Эп var0) {
      9Э var1 = var0.getServer().getResourcePacks();
      var1.reloadPacksFromFinders();
      Collection var2 = var1.getEnabledPacks();
      Collection var3 = var1.getAllPacks();
      List var4 = var3.stream().filter(var1x -> !var2.contains(var1x)).collect(Collectors.toList());
      if (var4.isEmpty()) {
         var0.sendFeedback(new йа("commands.datapack.list.available.none"), false);
      } else {
         var0.sendFeedback(new йа("commands.datapack.list.available.success", var4.size(), ЯЦ.func_240649_b_(var4, var0x -> var0x.getChatLink(false))), false);
      }

      return var4.size();
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("datapack")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     Ез.literal("enable")
                        .then(
                           ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                             "name", StringArgumentType.string()
                                          )
                                          .suggests(field_241028_e_)
                                          .executes(
                                             var0x -> enablePack(
                                                   (Эп)var0x.getSource(),
                                                   parsePackInfo(var0x, "name", true),
                                                   (var0xx, var1) -> var1.getPriority().insert(var0xx, var1, var0xxx -> var0xxx, false)
                                                )
                                          ))
                                       .then(
                                          Ез.literal("after")
                                             .then(
                                                Ез.argument("existing", StringArgumentType.string())
                                                   .suggests(SUGGEST_ENABLED_PACK)
                                                   .executes(
                                                      var0x -> enablePack(
                                                            (Эп)var0x.getSource(),
                                                            parsePackInfo(var0x, "name", true),
                                                            (var1, var2) -> var1.add(var1.indexOf(parsePackInfo(var0x, "existing", false)) + 1, var2)
                                                         )
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("before")
                                          .then(
                                             Ез.argument("existing", StringArgumentType.string())
                                                .suggests(SUGGEST_ENABLED_PACK)
                                                .executes(
                                                   var0x -> enablePack(
                                                         (Эп)var0x.getSource(),
                                                         parsePackInfo(var0x, "name", true),
                                                         (var1, var2) -> var1.add(var1.indexOf(parsePackInfo(var0x, "existing", false)), var2)
                                                      )
                                                )
                                          )
                                    ))
                                 .then(Ез.literal("last").executes(var0x -> enablePack((Эп)var0x.getSource(), parsePackInfo(var0x, "name", true), List::add))))
                              .then(
                                 Ез.literal("first")
                                    .executes(
                                       var0x -> enablePack((Эп)var0x.getSource(), parsePackInfo(var0x, "name", true), (var0xx, var1) -> var0xx.add(0, var1))
                                    )
                              )
                        )
                  ))
               .then(
                  Ез.literal("disable")
                     .then(
                        Ез.argument("name", StringArgumentType.string())
                           .suggests(SUGGEST_ENABLED_PACK)
                           .executes(var0x -> disablePack((Эп)var0x.getSource(), parsePackInfo(var0x, "name", false)))
                     )
               ))
            .then(
               ((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("list").executes(var0x -> listAllPacks((Эп)var0x.getSource())))
                     .then(Ез.literal("available").executes(var0x -> listAvailablePacks((Эп)var0x.getSource()))))
                  .then(Ез.literal("enabled").executes(var0x -> listEnabledPacks((Эп)var0x.getSource())))
            )
      );
   }

   private static int listEnabledPacks(Эп var0) {
      9Э var1 = var0.getServer().getResourcePacks();
      var1.reloadPacksFromFinders();
      Collection var2 = var1.getEnabledPacks();
      if (var2.isEmpty()) {
         var0.sendFeedback(new йа("commands.datapack.list.enabled.none"), false);
      } else {
         var0.sendFeedback(new йа("commands.datapack.list.enabled.success", var2.size(), ЯЦ.func_240649_b_(var2, var0x -> var0x.getChatLink(true))), false);
      }

      return var2.size();
   }

   private static int listAllPacks(Эп var0) {
      return listEnabledPacks(var0) + listAvailablePacks(var0);
   }

   private static эд parsePackInfo(CommandContext var0, String var1, boolean var2) {
      String var3 = StringArgumentType.getString(var0, var1);
      9Э var4 = ((Эп)var0.getSource()).getServer().getResourcePacks();
      эд var5 = var4.getPackInfo(var3);
      if (var5 == null) {
         throw UNKNOWN_DATA_PACK_EXCEPTION.create(var3);
      } else {
         boolean var6 = var4.getEnabledPacks().contains(var5);
         if (var2 && var6) {
            throw ENABLE_FAILED_EXCEPTION.create(var3);
         } else if (!var2 && !var6) {
            throw DISABLE_FAILED_EXCEPTION.create(var3);
         } else {
            return var5;
         }
      }
   }

   private static int enablePack(Эп var0, эд var1, O9 var2) {
      9Э var3 = var0.getServer().getResourcePacks();
      ArrayList var4 = Lists.newArrayList(var3.getEnabledPacks());
      var2.apply(var4, var1);
      var0.sendFeedback(new йа("commands.datapack.modify.enable", var1.getChatLink(true)), true);
      Щз.func_241062_a_(var4.stream().map(эд::getName).collect(Collectors.toList()), var0);
      return var4.size();
   }
}
