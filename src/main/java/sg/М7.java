package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Predicate;

public class М7 implements Predicate {
   SimpleCommandExceptionType FAILED_EXCEPTION;

   public static void _O/* $VF was: 7O*/() {
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.setblock.failed"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("setblock").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("pos", ам.blockPos())
                  .then(
                     ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("block", щЕ.blockState())
                                 .executes(
                                    var0x -> setBlock(
                                          (Эп)var0x.getSource(),
                                          ам.getLoadedBlockPos(var0x, "pos"),
                                          щЕ.getBlockState(var0x, "block"),
                                          ГА.REPLACE,
                                          (Predicate)null
                                       )
                                 ))
                              .then(
                                 Ез.literal("destroy")
                                    .executes(
                                       var0x -> setBlock(
                                             (Эп)var0x.getSource(),
                                             ам.getLoadedBlockPos(var0x, "pos"),
                                             щЕ.getBlockState(var0x, "block"),
                                             ГА.DESTROY,
                                             (Predicate)null
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("keep")
                                 .executes(
                                    var0x -> setBlock(
                                          (Эп)var0x.getSource(),
                                          ам.getLoadedBlockPos(var0x, "pos"),
                                          щЕ.getBlockState(var0x, "block"),
                                          ГА.REPLACE,
                                          var0xx -> var0xx.getWorld().isAirBlock(var0xx.getPos())
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("replace")
                              .executes(
                                 var0x -> setBlock(
                                       (Эп)var0x.getSource(), ам.getLoadedBlockPos(var0x, "pos"), щЕ.getBlockState(var0x, "block"), ГА.REPLACE, (Predicate)null
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static int setBlock(Эп var0, цМ var1, Iи var2, ГА var3, Predicate var4) {
      Oм var5 = var0.getWorld();
      if (var4 != null && !var4.test(new ъМ(var5, var1, true))) {
         throw FAILED_EXCEPTION.create();
      } else {
         boolean var6;
         if (var3 == ГА.DESTROY) {
            var5.destroyBlock(var1, true);
            var6 = !var2.getState().isAir() || !var5.getBlockState(var1).isAir();
         } else {
            ев var7 = var5.getTileEntity(var1);
            诶л.clearObj(var7);
            var6 = true;
         }

         if (var6 && !var2.place(var5, var1, 2)) {
            throw FAILED_EXCEPTION.create();
         } else {
            var5.func_230547_a_(var1, var2.getState().getBlock());
            var0.sendFeedback(new йа("commands.setblock.success", var1.getX(), var1.getY(), var1.getZ()), true);
            return 1;
         }
      }
   }
}
