package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Predicate;

public class 弟9 implements Predicate {
   SimpleCommandExceptionType field_241075_b_;
   SimpleCommandExceptionType SUMMON_FAILED;
   SimpleCommandExceptionType field_244378_b;

   private static int summonEntity(Эп var0, до var1, Ды var2, ЛЛ var3, boolean var4) {
      цМ var5 = new цМ(var2);
      if (!Вг.isInvalidPosition(var5)) {
         throw field_241075_b_.create();
      } else {
         ЛЛ var6 = var3.copy();
         var6.putString("id", var1.toString());
         Oм var7 = var0.getWorld();
         ЪЮ var8 = 1Х.loadEntityAndExecute(var6, var7, var1x -> {
            var1x.setLocationAndAngles(var2.x, var2.y, var2.z, var1x.rotationYaw, var1x.rotationPitch);
            return var1x;
         });
         if (var8 == null) {
            throw SUMMON_FAILED.create();
         } else {
            if (var4 && var8 instanceof 0Ф) {
               ((0Ф)var8).onInitialSpawn(var0.getWorld(), var0.getWorld().getDifficultyForLocation(var8.getPosition()), Ар.COMMAND, (бс)null, (ЛЛ)null);
            }

            if (!var7.func_242106_g(var8)) {
               throw field_244378_b.create();
            } else {
               var0.sendFeedback(new йа("commands.summon.success", var8.getDisplayName()), true);
               return 1;
            }
         }
      }
   }

   public static void 弟С() {
      SUMMON_FAILED = new SimpleCommandExceptionType(new йа("commands.summon.failed"));
      field_244378_b = new SimpleCommandExceptionType(new йа("commands.summon.failed.uuid"));
      field_241075_b_ = new SimpleCommandExceptionType(new йа("commands.summon.invalidPosition"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("summon").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("entity", 2l.entitySummon())
                     .suggests(ЭБ.SUMMONABLE_ENTITIES)
                     .executes(var0x -> summonEntity((Эп)var0x.getSource(), 2l.getEntityId(var0x, "entity"), ((Эп)var0x.getSource()).getPos(), new ЛЛ(), true)))
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("pos", РЖ.vec3())
                           .executes(var0x -> summonEntity((Эп)var0x.getSource(), 2l.getEntityId(var0x, "entity"), РЖ.getVec3(var0x, "pos"), new ЛЛ(), true)))
                        .then(
                           Ез.argument("nbt", мЫ.nbt())
                              .executes(
                                 var0x -> summonEntity(
                                       (Эп)var0x.getSource(), 2l.getEntityId(var0x, "entity"), РЖ.getVec3(var0x, "pos"), мЫ.getNbt(var0x, "nbt"), false
                                    )
                              )
                        )
                  )
            )
      );
   }
}
