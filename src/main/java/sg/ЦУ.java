package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.function.Function;

public class ЦУ implements Function {
   Dynamic2CommandExceptionType INVALID_LEVEL;
   DynamicCommandExceptionType INCOMPATIBLE_ENCHANTS_EXCEPTION;
   DynamicCommandExceptionType ITEMLESS_EXCEPTION;
   DynamicCommandExceptionType NONLIVING_ENTITY_EXCEPTION;
   SimpleCommandExceptionType FAILED_EXCEPTION;

   private static int enchant(Эп var0, Collection var1, жЭ var2, int var3) {
      if (var3 > var2.getMaxLevel()) {
         throw INVALID_LEVEL.create(var3, var2.getMaxLevel());
      } else {
         int var4 = 0;

         for (ЪЮ var6 : var1) {
            if (var6 instanceof ск) {
               ск var7 = (ск)var6;
               мЕ var8 = var7.getHeldItemMainhand();
               if (!var8.isEmpty()) {
                  if (var2.canApply(var8) && ЯО.areAllCompatibleWith(ЯО.getEnchantments(var8).keySet(), var2)) {
                     var8.addEnchantment(var2, var3);
                     var4++;
                  } else if (var1.size() == 1) {
                     throw INCOMPATIBLE_ENCHANTS_EXCEPTION.create(var8.getItem().getDisplayName(var8).getString());
                  }
               } else if (var1.size() == 1) {
                  throw ITEMLESS_EXCEPTION.create(var7.getName().getString());
               }
            } else if (var1.size() == 1) {
               throw NONLIVING_ENTITY_EXCEPTION.create(var6.getName().getString());
            }
         }

         if (var4 == 0) {
            throw FAILED_EXCEPTION.create();
         } else {
            if (var1.size() == 1) {
               var0.sendFeedback(new йа("commands.enchant.success.single", var2.getDisplayName(var3), ((ЪЮ)var1.iterator().next()).getDisplayName()), true);
            } else {
               var0.sendFeedback(new йа("commands.enchant.success.multiple", var2.getDisplayName(var3), var1.size()), true);
            }

            return var4;
         }
      }
   }

   public static void _ъ/* $VF was: 7ъ*/() {
      NONLIVING_ENTITY_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.enchant.failed.entity", var0));
      ITEMLESS_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.enchant.failed.itemless", var0));
      INCOMPATIBLE_ENCHANTS_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("commands.enchant.failed.incompatible", var0));
      INVALID_LEVEL = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.enchant.failed.level", var0, var1));
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.enchant.failed"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("enchant").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("targets", 弟O.entities())
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("enchantment", щШ.enchantment())
                           .executes(var0x -> enchant((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), щШ.getEnchantment(var0x, "enchantment"), 1)))
                        .then(
                           Ез.argument("level", IntegerArgumentType.integer(0))
                              .executes(
                                 var0x -> enchant(
                                       (Эп)var0x.getSource(),
                                       弟O.getEntities(var0x, "targets"),
                                       щШ.getEnchantment(var0x, "enchantment"),
                                       IntegerArgumentType.getInteger(var0x, "level")
                                    )
                              )
                        )
                  )
            )
      );
   }
}
