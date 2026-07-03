package sg;

import com.google.common.base.Joiner;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType.Function;
import it.unimi.dsi.fastutil.longs.LongSet;

public class и西 implements Function {
   Dynamic2CommandExceptionType TOO_BIG_EXCEPTION;
   Dynamic2CommandExceptionType QUERY_FAILURE_EXCEPTION;
   SimpleCommandExceptionType FAILED_ADD_EXCEPTION;
   SimpleCommandExceptionType REMOVE_FAILED_EXCEPTION;

   public static void Бг() {
      TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.forceload.toobig", var0, var1));
      QUERY_FAILURE_EXCEPTION = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.forceload.query.failure", var0, var1));
      FAILED_ADD_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.forceload.added.failure"));
      REMOVE_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.forceload.removed.failure"));
   }

   private static int doAddOrRemove(Эп var0, 6с var1, 6с var2, boolean var3) {
      int var4 = Math.min(var1.x, var2.x);
      int var5 = Math.min(var1.z, var2.z);
      int var6 = Math.max(var1.x, var2.x);
      int var7 = Math.max(var1.z, var2.z);
      if (var4 >= -30000000 && var5 >= -30000000 && var6 < 30000000 && var7 < 30000000) {
         int var8 = var4 >> 4;
         int var9 = var5 >> 4;
         int var10 = var6 >> 4;
         int var11 = var7 >> 4;
         long var12 = ((long)(var10 - var8) + 1L) * ((long)(var11 - var9) + 1L);
         if (var12 > 256L) {
            throw TOO_BIG_EXCEPTION.create(256, var12);
         } else {
            Oм var14 = var0.getWorld();
            мд var15 = var14.getDimensionKey();
            ъС var16 = null;
            int var17 = 0;

            for (int var18 = var8; var18 <= var10; var18++) {
               for (int var19 = var9; var19 <= var11; var19++) {
                  boolean var20 = var14.forceChunk(var18, var19, var3);
                  if (var20) {
                     var17++;
                     if (var16 == null) {
                        var16 = new ъС(var18, var19);
                     }
                  }
               }
            }

            if (var17 == 0) {
               throw (var3 ? FAILED_ADD_EXCEPTION : REMOVE_FAILED_EXCEPTION).create();
            } else {
               if (var17 == 1) {
                  var0.sendFeedback(new йа("commands.forceload." + (var3 ? "added" : "removed") + ".single", var16, var15.getLocation()), true);
               } else {
                  ъС var21 = new ъС(var8, var9);
                  ъС var22 = new ъС(var10, var11);
                  var0.sendFeedback(new йа("commands.forceload." + (var3 ? "added" : "removed") + ".multiple", var17, var15.getLocation(), var21, var22), true);
               }

               return var17;
            }
         }
      } else {
         throw ам.POS_OUT_OF_WORLD.create();
      }
   }

   private static int doQuery(Эп var0, 6с var1) {
      ъС var2 = new ъС(var1.x >> 4, var1.z >> 4);
      Oм var3 = var0.getWorld();
      мд var4 = var3.getDimensionKey();
      boolean var5 = var3.getForcedChunks().contains(var2.asLong());
      if (var5) {
         var0.sendFeedback(new йа("commands.forceload.query.success", var2, var4.getLocation()), false);
         return 1;
      } else {
         throw QUERY_FAILURE_EXCEPTION.create(var2, var4.getLocation());
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("forceload")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     Ез.literal("add")
                        .then(
                           ((RequiredArgumentBuilder)Ез.argument("from", лД.columnPos())
                                 .executes(var0x -> doAddOrRemove((Эп)var0x.getSource(), лД.fromBlockPos(var0x, "from"), лД.fromBlockPos(var0x, "from"), true)))
                              .then(
                                 Ез.argument("to", лД.columnPos())
                                    .executes(var0x -> doAddOrRemove((Эп)var0x.getSource(), лД.fromBlockPos(var0x, "from"), лД.fromBlockPos(var0x, "to"), true))
                              )
                        )
                  ))
               .then(
                  ((LiteralArgumentBuilder)Ез.literal("remove")
                        .then(
                           ((RequiredArgumentBuilder)Ез.argument("from", лД.columnPos())
                                 .executes(var0x -> doAddOrRemove((Эп)var0x.getSource(), лД.fromBlockPos(var0x, "from"), лД.fromBlockPos(var0x, "from"), false)))
                              .then(
                                 Ез.argument("to", лД.columnPos())
                                    .executes(
                                       var0x -> doAddOrRemove((Эп)var0x.getSource(), лД.fromBlockPos(var0x, "from"), лД.fromBlockPos(var0x, "to"), false)
                                    )
                              )
                        ))
                     .then(Ез.literal("all").executes(var0x -> removeAll((Эп)var0x.getSource())))
               ))
            .then(
               ((LiteralArgumentBuilder)Ез.literal("query").executes(var0x -> doList((Эп)var0x.getSource())))
                  .then(Ез.argument("pos", лД.columnPos()).executes(var0x -> doQuery((Эп)var0x.getSource(), лД.fromBlockPos(var0x, "pos"))))
            )
      );
   }

   private static int doList(Эп var0) {
      Oм var1 = var0.getWorld();
      мд var2 = var1.getDimensionKey();
      LongSet var3 = var1.getForcedChunks();
      int var4 = var3.size();
      if (var4 > 0) {
         String var5 = Joiner.on(", ").join(var3.stream().sorted().map(ъС::new).map(ъС::toString).iterator());
         if (var4 == 1) {
            var0.sendFeedback(new йа("commands.forceload.list.single", var2.getLocation(), var5), false);
         } else {
            var0.sendFeedback(new йа("commands.forceload.list.multiple", var4, var2.getLocation(), var5), false);
         }
      } else {
         var0.sendErrorMessage(new йа("commands.forceload.added.none", var2.getLocation()));
      }

      return var4;
   }

   private static int removeAll(Эп var0) {
      Oм var1 = var0.getWorld();
      мд var2 = var1.getDimensionKey();
      LongSet var3 = var1.getForcedChunks();
      var3.forEach(var1x -> var1.forceChunk(ъС.getX(var1x), ъС.getZ(var1x), false));
      var0.sendFeedback(new йа("commands.forceload.removed.all", var2.getLocation()), true);
      return 0;
   }
}
