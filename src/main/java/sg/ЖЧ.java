package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.function.Function;

public class ЖЧ implements Function {
   SimpleCommandExceptionType field_229824_a_;
   DynamicCommandExceptionType field_229825_b_;

   private static int func_229829_a_(Эп var0, ЪЮ var1, ГЕ var2) {
      if (var2 == var1) {
         throw field_229824_a_.create();
      } else if (var2.interactionManager.getGameType() != ТШ.SPECTATOR) {
         throw field_229825_b_.create(var2.getDisplayName());
      } else {
         var2.setSpectatingEntity(var1);
         if (var1 != null) {
            var0.sendFeedback(new йа("commands.spectate.success.started", var1.getDisplayName()), false);
         } else {
            var0.sendFeedback(new йа("commands.spectate.success.stopped"), false);
         }

         return 1;
      }
   }

   public static void _ш必/* $VF was: 4ш必*/() {
      field_229824_a_ = new SimpleCommandExceptionType(new йа("commands.spectate.self"));
      field_229825_b_ = new DynamicCommandExceptionType(var0 -> new йа("commands.spectate.not_spectator", var0));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("spectate").requires(var0x -> var0x.hasPermissionLevel(2)))
               .executes(var0x -> func_229829_a_((Эп)var0x.getSource(), (ЪЮ)null, ((Эп)var0x.getSource()).asPlayer())))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("target", 弟O.entity())
                     .executes(var0x -> func_229829_a_((Эп)var0x.getSource(), 弟O.getEntity(var0x, "target"), ((Эп)var0x.getSource()).asPlayer())))
                  .then(
                     Ез.argument("player", 弟O.player())
                        .executes(var0x -> func_229829_a_((Эп)var0x.getSource(), 弟O.getEntity(var0x, "target"), 弟O.getPlayer(var0x, "player")))
                  )
            )
      );
   }
}
