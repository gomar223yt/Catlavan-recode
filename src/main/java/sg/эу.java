package sg;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;

public class эу implements Command {
   DynamicCommandExceptionType SINGLE_FAILED_EXCEPTION;
   DynamicCommandExceptionType MULTIPLE_FAILED_EXCEPTION;

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("clear").requires(var0x -> var0x.hasPermissionLevel(2)))
               .executes(var0x -> clearInventory((Эп)var0x.getSource(), Collections.singleton(((Эп)var0x.getSource()).asPlayer()), var0xx -> true, -1)))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                     .executes(var0x -> clearInventory((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), var0xx -> true, -1)))
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("item", Г.itemPredicate())
                           .executes(var0x -> clearInventory((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), Г.getItemPredicate(var0x, "item"), -1)))
                        .then(
                           Ез.argument("maxCount", IntegerArgumentType.integer(0))
                              .executes(
                                 var0x -> clearInventory(
                                       (Эп)var0x.getSource(),
                                       弟O.getPlayers(var0x, "targets"),
                                       Г.getItemPredicate(var0x, "item"),
                                       IntegerArgumentType.getInteger(var0x, "maxCount")
                                    )
                              )
                        )
                  )
            )
      );
   }

   public static void нЩ() {
      SINGLE_FAILED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("clear.failed.single", var0));
      MULTIPLE_FAILED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("clear.failed.multiple", var0));
   }

   private static int clearInventory(Эп var0, Collection var1, Predicate var2, int var3) {
      int var4 = 0;

      for (ГЕ var6 : var1) {
         var4 += var6.inventory.func_234564_a_(var2, var3, var6.container.func_234641_j_());
         var6.openContainer.detectAndSendChanges();
         var6.container.onCraftMatrixChanged(var6.inventory);
         var6.updateHeldItem();
      }

      if (var4 == 0) {
         if (var1.size() == 1) {
            throw SINGLE_FAILED_EXCEPTION.create(((ГЕ)var1.iterator().next()).getName());
         } else {
            throw MULTIPLE_FAILED_EXCEPTION.create(var1.size());
         }
      } else {
         if (var3 == 0) {
            if (var1.size() == 1) {
               var0.sendFeedback(new йа("commands.clear.test.single", var4, ((ГЕ)var1.iterator().next()).getDisplayName()), true);
            } else {
               var0.sendFeedback(new йа("commands.clear.test.multiple", var4, var1.size()), true);
            }
         } else if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.clear.success.single", var4, ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.clear.success.multiple", var4, var1.size()), true);
         }

         return var4;
      }
   }
}
