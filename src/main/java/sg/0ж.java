package sg;

import com.google.common.collect.Iterables;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.ParsedCommandNode;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Map;

public class 0ж implements Command {
   SimpleCommandExceptionType FAILED_EXCEPTION;

   public static void register(CommandDispatcher var0) {
      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("help").executes(var1 -> {
         Map var2 = var0.getSmartUsage(var0.getRoot(), (Эп)var1.getSource());

         for (String var4 : var2.values()) {
            ((Эп)var1.getSource()).sendFeedback(new аЖ("/" + var4), false);
         }

         return var2.size();
      })).then(Ез.argument("command", StringArgumentType.greedyString()).executes(var1 -> {
         ParseResults var2 = var0.parse(StringArgumentType.getString(var1, "command"), (Эп)var1.getSource());
         if (var2.getContext().getNodes().isEmpty()) {
            throw FAILED_EXCEPTION.create();
         } else {
            Map var3 = var0.getSmartUsage(((ParsedCommandNode)Iterables.getLast(var2.getContext().getNodes())).getNode(), (Эп)var1.getSource());

            for (String var5 : var3.values()) {
               ((Эп)var1.getSource()).sendFeedback(new аЖ("/" + var2.getReader().getString() + " " + var5), false);
            }

            return var3.size();
         }
      })));
   }

   public static void _6/* $VF was: 16*/() {
      FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.help.failed"));
   }
}
