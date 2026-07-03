package sg;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;

public class 6Ш implements Command {
   SimpleCommandExceptionType FAILED_EXCEPTION;

   public static void ийШ() {
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.playsound.failed"));
   }

   private static LiteralArgumentBuilder buildCategorySubcommand(А衣 var0) {
      return (LiteralArgumentBuilder)Ез.literal(var0.getName())
         .then(
            ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                  .executes(
                     var1 -> playSound(
                           (Эп)var1.getSource(),
                           弟O.getPlayers(var1, "targets"),
                           ЖВ.getResourceLocation(var1, "sound"),
                           var0,
                           ((Эп)var1.getSource()).getPos(),
                           1.0F,
                           1.0F,
                           0.0F
                        )
                  ))
               .then(
                  ((RequiredArgumentBuilder)Ез.argument("pos", РЖ.vec3())
                        .executes(
                           var1 -> playSound(
                                 (Эп)var1.getSource(),
                                 弟O.getPlayers(var1, "targets"),
                                 ЖВ.getResourceLocation(var1, "sound"),
                                 var0,
                                 РЖ.getVec3(var1, "pos"),
                                 1.0F,
                                 1.0F,
                                 0.0F
                              )
                        ))
                     .then(
                        ((RequiredArgumentBuilder)Ез.argument("volume", FloatArgumentType.floatArg(0.0F))
                              .executes(
                                 var1 -> playSound(
                                       (Эп)var1.getSource(),
                                       弟O.getPlayers(var1, "targets"),
                                       ЖВ.getResourceLocation(var1, "sound"),
                                       var0,
                                       РЖ.getVec3(var1, "pos"),
                                       (Float)var1.getArgument("volume", Float.class),
                                       1.0F,
                                       0.0F
                                    )
                              ))
                           .then(
                              ((RequiredArgumentBuilder)Ез.argument("pitch", FloatArgumentType.floatArg(0.0F, 2.0F))
                                    .executes(
                                       var1 -> playSound(
                                             (Эп)var1.getSource(),
                                             弟O.getPlayers(var1, "targets"),
                                             ЖВ.getResourceLocation(var1, "sound"),
                                             var0,
                                             РЖ.getVec3(var1, "pos"),
                                             (Float)var1.getArgument("volume", Float.class),
                                             (Float)var1.getArgument("pitch", Float.class),
                                             0.0F
                                          )
                                    ))
                                 .then(
                                    Ез.argument("minVolume", FloatArgumentType.floatArg(0.0F, 1.0F))
                                       .executes(
                                          var1 -> playSound(
                                                (Эп)var1.getSource(),
                                                弟O.getPlayers(var1, "targets"),
                                                ЖВ.getResourceLocation(var1, "sound"),
                                                var0,
                                                РЖ.getVec3(var1, "pos"),
                                                (Float)var1.getArgument("volume", Float.class),
                                                (Float)var1.getArgument("pitch", Float.class),
                                                (Float)var1.getArgument("minVolume", Float.class)
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   public static void register(CommandDispatcher var0) {
      RequiredArgumentBuilder var1 = Ез.argument("sound", ЖВ.resourceLocation()).suggests(ЭБ.AVAILABLE_SOUNDS);

      for (А衣 var5 : А衣.values()) {
         var1.then(buildCategorySubcommand(var5));
      }

      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("playsound").requires(var0x -> var0x.hasPermissionLevel(2))).then(var1));
   }

   private static int playSound(Эп var0, Collection var1, до var2, А衣 var3, Ды var4, float var5, float var6, float var7) {
      double var8 = Math.pow(var5 > 1.0F ? (double)(var5 * 16.0F) : 16.0, 2.0);
      int var10 = 0;

      for (ГЕ var12 : var1) {
         double var15 = var4.x - var12.getPosX();
         double var17 = var4.y - var12.getPosY();
         double var19 = var4.z - var12.getPosZ();
         double var21 = var15 * var15 + var17 * var17 + var19 * var19;
         Ды var13 = var4;
         float var14 = var5;
         if (var21 > var8) {
            if (var7 <= 0.0F) {
               continue;
            }

            double var23 = (double)УХ.sqrt(var21);
            var13 = new Ды(var12.getPosX() + var15 / var23 * 2.0, var12.getPosY() + var17 / var23 * 2.0, var12.getPosZ() + var19 / var23 * 2.0);
            var14 = var7;
         }

         var12.connection.sendPacket(new г_(var2, var3, var13, var14, var6));
         var10++;
      }

      if (var10 == 0) {
         throw FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.playsound.success.single", var2, ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.playsound.success.multiple", var2, var1.size()), true);
         }

         return var10;
      }
   }
}
