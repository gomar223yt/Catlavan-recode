package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Щз implements Predicate {
   Logger field_241057_a_;

   private static Collection func_241058_a_(9Э var0, ьа var1, Collection var2) {
      var0.reloadPacksFromFinders();
      ArrayList var3 = Lists.newArrayList(var2);
      List var4 = var1.getDatapackCodec().getDisabled();

      for (String var6 : var0.func_232616_b_()) {
         if (!var4.contains(var6) && !var3.contains(var6)) {
            var3.add(var6);
         }
      }

      return var3;
   }

   public static void register(CommandDispatcher var0) {
      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("reload").requires(var0x -> var0x.hasPermissionLevel(2))).executes(var0x -> {
         Эп var1 = (Эп)var0x.getSource();
         ОЮ var2 = var1.getServer();
         9Э var3 = var2.getResourcePacks();
         ьа var4 = var2.func_240793_aU_();
         Collection var5 = var3.func_232621_d_();
         Collection var6 = func_241058_a_(var3, var4, var5);
         var1.sendFeedback(new йа("commands.reload.success"), true);
         func_241062_a_(var6, var1);
         return 0;
      }));
   }

   public static void func_241062_a_(Collection var0, Эп var1) {
      var1.getServer().func_240780_a_(var0).exceptionally(var1x -> {
         field_241057_a_.warn("Failed to execute reload", var1x);
         var1.sendErrorMessage(new йа("commands.reload.failure"));
         return null;
      });
   }

   public static void с衣() {
      field_241057_a_ = LogManager.getLogger();
   }
}
