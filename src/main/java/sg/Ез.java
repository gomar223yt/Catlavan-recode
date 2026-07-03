package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import de.maxhenkel.voicechat.command.VoicechatCommands;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ез implements JsonSerializer, JsonDeserializer {
   CommandDispatcher dispatcher = new CommandDispatcher();
   static Logger LOGGER;

   private void commandSourceNodesToSuggestionNodes(CommandNode var1, CommandNode var2, Эп var3, Map var4) {
      for (CommandNode var6 : var1.getChildren()) {
         if (var6.canUse(var3)) {
            ArgumentBuilder var7 = var6.createBuilder();
            var7.requires(var0 -> true);
            if (var7.getCommand() != null) {
               var7.executes(var0 -> 0);
            }

            if (var7 instanceof RequiredArgumentBuilder) {
               RequiredArgumentBuilder var8 = (RequiredArgumentBuilder)var7;
               if (var8.getSuggestionsProvider() != null) {
                  var8.suggests(ЭБ.ensureKnown(var8.getSuggestionsProvider()));
               }
            }

            if (var7.getRedirect() != null) {
               var7.redirect((CommandNode)var4.get(var7.getRedirect()));
            }

            CommandNode var9 = var7.build();
            var4.put(var6, var9);
            var2.addChild(var9);
            if (!var6.getChildren().isEmpty()) {
               this.commandSourceNodesToSuggestionNodes(var6, var9, var3, var4);
            }
         }
      }
   }

   public CommandDispatcher getDispatcher() {
      return this.dispatcher;
   }

   public static LiteralArgumentBuilder literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   public static void ш衣() {
      LOGGER = LogManager.getLogger();
   }

   public Ез(Ез$西 var1) {
      Oа.register(this.dispatcher);
      О2.register(this.dispatcher);
      lЯ.register(this.dispatcher);
      Й衣.register(this.dispatcher);
      эу.register(this.dispatcher);
      ЧВ.register(this.dispatcher);
      7в.register(this.dispatcher);
      Рт.register(this.dispatcher);
      пФ.register(this.dispatcher);
      衣Е.register(this.dispatcher);
      Юв.register(this.dispatcher);
      衣в.register(this.dispatcher);
      р必.register(this.dispatcher);
      ЦУ.register(this.dispatcher);
      ВШ.register(this.dispatcher);
      ЙЬ.register(this.dispatcher);
      и西.register(this.dispatcher);
      Ч2.register(this.dispatcher);
      ТЮ.register(this.dispatcher);
      ж衣.register(this.dispatcher);
      зэ.register(this.dispatcher);
      0ж.register(this.dispatcher);
      Н1.register(this.dispatcher);
      必.register(this.dispatcher);
      Ъм.register(this.dispatcher);
      6诶.register(this.dispatcher);
      7й.register(this.dispatcher);
      Ю_.register(this.dispatcher);
      вк.register(this.dispatcher);
      лъ.register(this.dispatcher);
      6Ш.register(this.dispatcher);
      Щз.register(this.dispatcher);
      АЦ.register(this.dispatcher);
      ЩО.register(this.dispatcher);
      11.register(this.dispatcher);
      Р1.register(this.dispatcher);
      пl.register(this.dispatcher);
      лЫ.register(this.dispatcher, var1 != Ез$西.INTEGRATED);
      М7.register(this.dispatcher);
      9ь.register(this.dispatcher);
      必а.register(this.dispatcher);
      ЖЧ.register(this.dispatcher);
      жк.register(this.dispatcher);
      Нд.register(this.dispatcher);
      弟9.register(this.dispatcher);
      ця.register(this.dispatcher);
      Он.register(this.dispatcher);
      5е.register(this.dispatcher);
      ХЬ.register(this.dispatcher);
      аЙ.register(this.dispatcher);
      衣С.register(this.dispatcher);
      х7.register(this.dispatcher);
      Нъ.register(this.dispatcher);
      фр.register(this.dispatcher);
      ьг.register(this.dispatcher);
      if (Тщ.developmentMode) {
         Ж8.register(this.dispatcher);
      }

      if (var1.field_237220_e_) {
         西Ы.register(this.dispatcher);
         ЦЬ.register(this.dispatcher);
         Цх.register(this.dispatcher);
         В5.register(this.dispatcher);
         Юж.register(this.dispatcher);
         сЕ.register(this.dispatcher);
         Ця.register(this.dispatcher);
         Г1.register(this.dispatcher);
         I6.register(this.dispatcher);
         ьД.register(this.dispatcher);
         ЦЛ.register(this.dispatcher);
         Съ.register(this.dispatcher);
         т5.register(this.dispatcher);
      }

      if (var1.field_237219_d_) {
         фЯ.register(this.dispatcher);
      }

      VoicechatCommands.register(this.dispatcher);
      this.dispatcher
         .findAmbiguities(
            (var1x, var2, var3, var4) -> LOGGER.warn(
                  "Ambiguity between arguments {} and {} with inputs: {}", this.dispatcher.getPath(var2), this.dispatcher.getPath(var3), var4
               )
         );
      this.dispatcher.setConsumer((var0, var1x, var2) -> ((Эп)var0.getSource()).onCommandComplete(var0, var1x, var2));
   }

   public void send(ГЕ var1) {
      HashMap var2 = Maps.newHashMap();
      RootCommandNode var3 = new RootCommandNode();
      var2.put(this.dispatcher.getRoot(), var3);
      this.commandSourceNodesToSuggestionNodes(this.dispatcher.getRoot(), var3, var1.getCommandSource(), var2);
      var1.connection.sendPacket(new l6(var3));
   }

   public static void func_242986_b() {
      RootCommandNode var0 = new Ез(Ез$西.ALL).getDispatcher().getRoot();
      Set var1 = Б.func_243511_a(var0);
      Set var2 = var1.stream().filter(var0x -> !Б.func_243510_a(var0x)).collect(Collectors.toSet());
      if (!var2.isEmpty()) {
         LOGGER.warn("Missing type registration for following arguments:\n {}", var2.stream().map(var0x -> "\t" + var0x).collect(Collectors.joining(",\n")));
         throw new IllegalStateException("Unregistered argument types");
      }
   }

   public int handleCommand(Эп var1, String var2) {
      StringReader var3 = new StringReader(var2);
      if (var3.canRead() && var3.peek() == '/') {
         var3.skip();
      }

      var1.getServer().getProfiler().startSection(var2);
      int var4 = this.dispatcher.execute(var3, var1);
      var1.getServer().getProfiler().endSection();
      return var4;
   }

   public static RequiredArgumentBuilder argument(String var0, ArgumentType var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   public static Predicate predicate(sg.Ез.ф var0) {
      return var1 -> {
         var0.parse(new StringReader(var1));
         return true;
      };
   }

   public static CommandSyntaxException func_227481_a_(ParseResults var0) {
      if (!var0.getReader().canRead()) {
         return null;
      } else if (var0.getExceptions().size() == 1) {
         return (CommandSyntaxException)var0.getExceptions().values().iterator().next();
      } else {
         return var0.getContext().getRange().isEmpty()
            ? CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownCommand().createWithContext(var0.getReader())
            : CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(var0.getReader());
      }
   }
}
