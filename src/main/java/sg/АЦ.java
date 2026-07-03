package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;

public class АЦ implements Predicate {
   SimpleCommandExceptionType GIVE_FAILED_EXCEPTION;
   SimpleCommandExceptionType TAKE_FAILED_EXCEPTION;

   private static int giveRecipes(Эп var0, Collection var1, Collection var2) {
      int var3 = 0;

      for (ГЕ var5 : var1) {
         var3 += var5.unlockRecipes(var2);
      }

      if (var3 == 0) {
         throw GIVE_FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.recipe.give.success.single", var2.size(), ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.recipe.give.success.multiple", var2.size(), var1.size()), true);
         }

         return var3;
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("recipe").requires(var0x -> var0x.hasPermissionLevel(2)))
               .then(
                  Ез.literal("give")
                     .then(
                        ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                              .then(
                                 Ез.argument("recipe", ЖВ.resourceLocation())
                                    .suggests(ЭБ.ALL_RECIPES)
                                    .executes(
                                       var0x -> giveRecipes(
                                             (Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Collections.singleton(ЖВ.getRecipe(var0x, "recipe"))
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("*")
                                 .executes(
                                    var0x -> giveRecipes(
                                          (Эп)var0x.getSource(),
                                          弟O.getPlayers(var0x, "targets"),
                                          ((Эп)var0x.getSource()).getServer().getRecipeManager().getRecipes()
                                       )
                                 )
                           )
                     )
               ))
            .then(
               Ез.literal("take")
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                           .then(
                              Ез.argument("recipe", ЖВ.resourceLocation())
                                 .suggests(ЭБ.ALL_RECIPES)
                                 .executes(
                                    var0x -> takeRecipes(
                                          (Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Collections.singleton(ЖВ.getRecipe(var0x, "recipe"))
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("*")
                              .executes(
                                 var0x -> takeRecipes(
                                       (Эп)var0x.getSource(),
                                       弟O.getPlayers(var0x, "targets"),
                                       ((Эп)var0x.getSource()).getServer().getRecipeManager().getRecipes()
                                    )
                              )
                        )
                  )
            )
      );
   }

   public static void ф7() {
      GIVE_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.recipe.give.failed"));
      TAKE_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.recipe.take.failed"));
   }

   private static int takeRecipes(Эп var0, Collection var1, Collection var2) {
      int var3 = 0;

      for (ГЕ var5 : var1) {
         var3 += var5.resetRecipes(var2);
      }

      if (var3 == 0) {
         throw TAKE_FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.recipe.take.success.single", var2.size(), ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.recipe.take.success.multiple", var2.size(), var1.size()), true);
         }

         return var3;
      }
   }
}
