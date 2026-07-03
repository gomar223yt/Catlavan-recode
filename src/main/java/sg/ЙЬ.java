package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType.Function;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class ЙЬ implements Function {
   Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
   SimpleCommandExceptionType FAILED_EXCEPTION;
   Iи AIR;

   private static int doFill(Эп var0, сЮ var1, Iи var2, ЖЯ var3, Predicate var4) {
      int var5 = var1.getXSize() * var1.getYSize() * var1.getZSize();
      if (var5 > 32768) {
         throw TOO_BIG_EXCEPTION.create(32768, var5);
      } else {
         ArrayList var6 = Lists.newArrayList();
         Oм var7 = var0.getWorld();
         int var8 = 0;

         for (цМ var10 : цМ.getAllInBoxMutable(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ)) {
            if (var4 == null || var4.test(new ъМ(var7, var10, true))) {
               Iи var11 = var3.filter.filter(var1, var10, var2, var7);
               if (var11 != null) {
                  ев var12 = var7.getTileEntity(var10);
                  诶л.clearObj(var12);
                  if (var11.place(var7, var10, 2)) {
                     var6.add(var10.toImmutable());
                     var8++;
                  }
               }
            }
         }

         for (цМ var14 : var6) {
            Лм var15 = var7.getBlockState(var14).getBlock();
            var7.func_230547_a_(var14, var15);
         }

         if (var8 == 0) {
            throw FAILED_EXCEPTION.create();
         } else {
            var0.sendFeedback(new йа("commands.fill.success", var8), true);
            return var8;
         }
      }
   }

   public static void _9/* $VF was: 69*/() {
      TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.fill.toobig", var0, var1));
      AIR = new Iи(Рщ.AIR.getDefaultState(), Collections.emptySet(), (ЛЛ)null);
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.fill.failed"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("fill").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("from", ам.blockPos())
                  .then(
                     Ез.argument("to", ам.blockPos())
                        .then(
                           ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                                "block", щЕ.blockState()
                                             )
                                             .executes(
                                                var0x -> doFill(
                                                      (Эп)var0x.getSource(),
                                                      new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                      щЕ.getBlockState(var0x, "block"),
                                                      ЖЯ.REPLACE,
                                                      (Predicate)null
                                                   )
                                             ))
                                          .then(
                                             ((LiteralArgumentBuilder)Ез.literal("replace")
                                                   .executes(
                                                      var0x -> doFill(
                                                            (Эп)var0x.getSource(),
                                                            new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                            щЕ.getBlockState(var0x, "block"),
                                                            ЖЯ.REPLACE,
                                                            (Predicate)null
                                                         )
                                                   ))
                                                .then(
                                                   Ез.argument("filter", яж.blockPredicate())
                                                      .executes(
                                                         var0x -> doFill(
                                                               (Эп)var0x.getSource(),
                                                               new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                               щЕ.getBlockState(var0x, "block"),
                                                               ЖЯ.REPLACE,
                                                               яж.getBlockPredicate(var0x, "filter")
                                                            )
                                                      )
                                                )
                                          ))
                                       .then(
                                          Ез.literal("keep")
                                             .executes(
                                                var0x -> doFill(
                                                      (Эп)var0x.getSource(),
                                                      new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                      щЕ.getBlockState(var0x, "block"),
                                                      ЖЯ.REPLACE,
                                                      var0xx -> var0xx.getWorld().isAirBlock(var0xx.getPos())
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("outline")
                                          .executes(
                                             var0x -> doFill(
                                                   (Эп)var0x.getSource(),
                                                   new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                   щЕ.getBlockState(var0x, "block"),
                                                   ЖЯ.OUTLINE,
                                                   (Predicate)null
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("hollow")
                                       .executes(
                                          var0x -> doFill(
                                                (Эп)var0x.getSource(),
                                                new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                                щЕ.getBlockState(var0x, "block"),
                                                ЖЯ.HOLLOW,
                                                (Predicate)null
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("destroy")
                                    .executes(
                                       var0x -> doFill(
                                             (Эп)var0x.getSource(),
                                             new сЮ(ам.getLoadedBlockPos(var0x, "from"), ам.getLoadedBlockPos(var0x, "to")),
                                             щЕ.getBlockState(var0x, "block"),
                                             ЖЯ.DESTROY,
                                             (Predicate)null
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }
}
