package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Collection;
import java.util.function.Predicate;

public class зэ implements Predicate {
   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("give").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("targets", 弟O.players())
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("item", 6У.item())
                           .executes(var0x -> giveItem((Эп)var0x.getSource(), 6У.getItem(var0x, "item"), 弟O.getPlayers(var0x, "targets"), 1)))
                        .then(
                           Ез.argument("count", IntegerArgumentType.integer(1))
                              .executes(
                                 var0x -> giveItem(
                                       (Эп)var0x.getSource(),
                                       6У.getItem(var0x, "item"),
                                       弟O.getPlayers(var0x, "targets"),
                                       IntegerArgumentType.getInteger(var0x, "count")
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static int giveItem(Эп var0, йП var1, Collection var2, int var3) {
      for (ГЕ var5 : var2) {
         int var6 = var3;

         while (var6 > 0) {
            int var7 = Math.min(var1.getItem().getMaxStackSize(), var6);
            var6 -= var7;
            мЕ var8 = var1.createStack(var7, false);
            boolean var9 = var5.inventory.addItemStackToInventory(var8);
            if (var9 && var8.isEmpty()) {
               var8.setCount(1);
               нр var11 = var5.dropItem(var8, false);
               if (var11 != null) {
                  var11.makeFakeItem();
               }

               var5.world
                  .playSound(
                     (М3)null,
                     var5.getPosX(),
                     var5.getPosY(),
                     var5.getPosZ(),
                     фы.ENTITY_ITEM_PICKUP,
                     А衣.PLAYERS,
                     0.2F,
                     ((var5.getRNG().nextFloat() - var5.getRNG().nextFloat()) * 0.7F + 1.0F) * 2.0F
                  );
               var5.container.detectAndSendChanges();
            } else {
               нр var10 = var5.dropItem(var8, false);
               if (var10 != null) {
                  var10.setNoPickupDelay();
                  var10.setOwnerId(var5.getUniqueID());
               }
            }
         }
      }

      if (var2.size() == 1) {
         var0.sendFeedback(
            new йа("commands.give.success.single", var3, var1.createStack(var3, false).getTextComponent(), ((ГЕ)var2.iterator().next()).getDisplayName()), true
         );
      } else {
         var0.sendFeedback(new йа("commands.give.success.single", var3, var1.createStack(var3, false).getTextComponent(), var2.size()), true);
      }

      return var2.size();
   }
}
