package sg;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Collection;

public class Нд implements Command {
   public static void register(CommandDispatcher var0) {
      RequiredArgumentBuilder var1 = (RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
            .executes(var0x -> stopSound((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), (А衣)null, (до)null)))
         .then(
            Ез.literal("*")
               .then(
                  Ез.argument("sound", ЖВ.resourceLocation())
                     .suggests(ЭБ.AVAILABLE_SOUNDS)
                     .executes(var0x -> stopSound((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), (А衣)null, ЖВ.getResourceLocation(var0x, "sound")))
               )
         );

      for (А衣 var5 : А衣.values()) {
         var1.then(
            ((LiteralArgumentBuilder)Ез.literal(var5.getName())
                  .executes(var1x -> stopSound((Эп)var1x.getSource(), 弟O.getPlayers(var1x, "targets"), var5, (до)null)))
               .then(
                  Ез.argument("sound", ЖВ.resourceLocation())
                     .suggests(ЭБ.AVAILABLE_SOUNDS)
                     .executes(var1x -> stopSound((Эп)var1x.getSource(), 弟O.getPlayers(var1x, "targets"), var5, ЖВ.getResourceLocation(var1x, "sound")))
               )
         );
      }

      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("stopsound").requires(var0x -> var0x.hasPermissionLevel(2))).then(var1));
   }

   private static int stopSound(Эп var0, Collection var1, А衣 var2, до var3) {
      衣и var4 = new 衣и(var3, var2);

      for (ГЕ var6 : var1) {
         var6.connection.sendPacket(var4);
      }

      if (var2 != null) {
         if (var3 != null) {
            var0.sendFeedback(new йа("commands.stopsound.success.source.sound", var3, var2.getName()), true);
         } else {
            var0.sendFeedback(new йа("commands.stopsound.success.source.any", var2.getName()), true);
         }
      } else if (var3 != null) {
         var0.sendFeedback(new йа("commands.stopsound.success.sourceless.sound", var3), true);
      } else {
         var0.sendFeedback(new йа("commands.stopsound.success.sourceless.any"), true);
      }

      return var1.size();
   }
}
