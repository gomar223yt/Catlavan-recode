package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.function.Function;

public class 7й implements Function {
   DynamicCommandExceptionType field_241045_b_;
   DynamicCommandExceptionType field_241044_a_;

   private static int func_241049_a_(Эп var0, до var1) {
      1У var2 = (1У)var0.getServer().func_244267_aX().getRegistry(2У.BIOME_KEY).getOptional(var1).orElseThrow(() -> field_241044_a_.create(var1));
      цМ var3 = new цМ(var0.getPos());
      цМ var4 = var0.getWorld().func_241116_a_(var2, var3, 6400, 8);
      String var5 = var1.toString();
      if (var4 == null) {
         throw field_241045_b_.create(var5);
      } else {
         return 6诶.func_241054_a_(var0, var5, var3, var4, "commands.locatebiome.success");
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("locatebiome").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("biome", ЖВ.resourceLocation())
                  .suggests(ЭБ.field_239574_d_)
                  .executes(var0x -> func_241049_a_((Эп)var0x.getSource(), (до)var0x.getArgument("biome", до.class)))
            )
      );
   }

   public static void ъЛ() {
      field_241044_a_ = new DynamicCommandExceptionType(var0 -> new йа("commands.locatebiome.invalid", var0));
      field_241045_b_ = new DynamicCommandExceptionType(var0 -> new йа("commands.locatebiome.notFound", var0));
   }
}
