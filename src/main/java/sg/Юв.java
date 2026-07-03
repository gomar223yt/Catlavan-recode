package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.function.Function;

public class Юв implements Function {
   DynamicCommandExceptionType FAILED_EXCEPTION;

   public static int setDifficulty(Эп var0, яl var1) {
      ОЮ var2 = var0.getServer();
      if (var2.func_240793_aU_().getDifficulty() == var1) {
         throw FAILED_EXCEPTION.create(var1.getTranslationKey());
      } else {
         var2.setDifficultyForAllWorlds(var1, true);
         var0.sendFeedback(new йа("commands.difficulty.success", var1.getDisplayName()), true);
         return 0;
      }
   }

   public static void lэс() {
      FAILED_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.difficulty.failure", var0));
   }

   public static void register(CommandDispatcher var0) {
      LiteralArgumentBuilder var1 = Ез.literal("difficulty");

      for (яl var5 : яl.values()) {
         var1.then(Ез.literal(var5.getTranslationKey()).executes(var1x -> setDifficulty((Эп)var1x.getSource(), var5)));
      }

      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.requires(var0x -> var0x.hasPermissionLevel(2))).executes(var0x -> {
         яl var1x = ((Эп)var0x.getSource()).getWorld().getDifficulty();
         ((Эп)var0x.getSource()).sendFeedback(new йа("commands.difficulty.query", var1x.getDisplayName()), false);
         return var1x.getId();
      }));
   }
}
