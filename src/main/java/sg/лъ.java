package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.function.Predicate;

public class лъ implements Predicate {
   SimpleCommandExceptionType FAILED_EXCEPTION;

   public static void Д2() {
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.particle.failed"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("particle").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("name", хЫ.particle())
                     .executes(
                        var0x -> spawnParticle(
                              (Эп)var0x.getSource(),
                              хЫ.getParticle(var0x, "name"),
                              ((Эп)var0x.getSource()).getPos(),
                              Ды.ZERO,
                              0.0F,
                              0,
                              false,
                              ((Эп)var0x.getSource()).getServer().getPlayerList().getPlayers()
                           )
                     ))
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("pos", РЖ.vec3())
                           .executes(
                              var0x -> spawnParticle(
                                    (Эп)var0x.getSource(),
                                    хЫ.getParticle(var0x, "name"),
                                    РЖ.getVec3(var0x, "pos"),
                                    Ды.ZERO,
                                    0.0F,
                                    0,
                                    false,
                                    ((Эп)var0x.getSource()).getServer().getPlayerList().getPlayers()
                                 )
                           ))
                        .then(
                           Ез.argument("delta", РЖ.vec3(false))
                              .then(
                                 Ез.argument("speed", FloatArgumentType.floatArg(0.0F))
                                    .then(
                                       ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("count", IntegerArgumentType.integer(0))
                                                .executes(
                                                   var0x -> spawnParticle(
                                                         (Эп)var0x.getSource(),
                                                         хЫ.getParticle(var0x, "name"),
                                                         РЖ.getVec3(var0x, "pos"),
                                                         РЖ.getVec3(var0x, "delta"),
                                                         FloatArgumentType.getFloat(var0x, "speed"),
                                                         IntegerArgumentType.getInteger(var0x, "count"),
                                                         false,
                                                         ((Эп)var0x.getSource()).getServer().getPlayerList().getPlayers()
                                                      )
                                                ))
                                             .then(
                                                ((LiteralArgumentBuilder)Ез.literal("force")
                                                      .executes(
                                                         var0x -> spawnParticle(
                                                               (Эп)var0x.getSource(),
                                                               хЫ.getParticle(var0x, "name"),
                                                               РЖ.getVec3(var0x, "pos"),
                                                               РЖ.getVec3(var0x, "delta"),
                                                               FloatArgumentType.getFloat(var0x, "speed"),
                                                               IntegerArgumentType.getInteger(var0x, "count"),
                                                               true,
                                                               ((Эп)var0x.getSource()).getServer().getPlayerList().getPlayers()
                                                            )
                                                      ))
                                                   .then(
                                                      Ез.argument("viewers", 弟O.players())
                                                         .executes(
                                                            var0x -> spawnParticle(
                                                                  (Эп)var0x.getSource(),
                                                                  хЫ.getParticle(var0x, "name"),
                                                                  РЖ.getVec3(var0x, "pos"),
                                                                  РЖ.getVec3(var0x, "delta"),
                                                                  FloatArgumentType.getFloat(var0x, "speed"),
                                                                  IntegerArgumentType.getInteger(var0x, "count"),
                                                                  true,
                                                                  弟O.getPlayers(var0x, "viewers")
                                                               )
                                                         )
                                                   )
                                             ))
                                          .then(
                                             ((LiteralArgumentBuilder)Ез.literal("normal")
                                                   .executes(
                                                      var0x -> spawnParticle(
                                                            (Эп)var0x.getSource(),
                                                            хЫ.getParticle(var0x, "name"),
                                                            РЖ.getVec3(var0x, "pos"),
                                                            РЖ.getVec3(var0x, "delta"),
                                                            FloatArgumentType.getFloat(var0x, "speed"),
                                                            IntegerArgumentType.getInteger(var0x, "count"),
                                                            false,
                                                            ((Эп)var0x.getSource()).getServer().getPlayerList().getPlayers()
                                                         )
                                                   ))
                                                .then(
                                                   Ез.argument("viewers", 弟O.players())
                                                      .executes(
                                                         var0x -> spawnParticle(
                                                               (Эп)var0x.getSource(),
                                                               хЫ.getParticle(var0x, "name"),
                                                               РЖ.getVec3(var0x, "pos"),
                                                               РЖ.getVec3(var0x, "delta"),
                                                               FloatArgumentType.getFloat(var0x, "speed"),
                                                               IntegerArgumentType.getInteger(var0x, "count"),
                                                               false,
                                                               弟O.getPlayers(var0x, "viewers")
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static int spawnParticle(Эп var0, Х5 var1, Ды var2, Ды var3, float var4, int var5, boolean var6, Collection var7) {
      int var8 = 0;

      for (ГЕ var10 : var7) {
         if (var0.getWorld().spawnParticle(var10, var1, var6, var2.x, var2.y, var2.z, var5, var3.x, var3.y, var3.z, (double)var4)) {
            var8++;
         }
      }

      if (var8 == 0) {
         throw FAILED_EXCEPTION.create();
      } else {
         var0.sendFeedback(new йа("commands.particle.success", 2У.PARTICLE_TYPE.getKey(var1.getType()).toString()), true);
         return var8;
      }
   }
}
