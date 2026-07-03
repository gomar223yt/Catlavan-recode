package sg;

import catlavan.config.CfgCommand;
import catlavan.module.DisableAllCommand;
import catlavan.module.movement.TeleportCommand;
import catlavan.module.movement.TeleportUpCommand;
import catlavan.module.player.HelpCommand;
import catlavan.module.player.MacroCommand;
import catlavan.module.world.AutoBuyCommand;
import catlavan.module.world.GriefJoinerCommand;
import catlavan.social.FriendCommand;
import catlavan.util.AbstractCommand;
import catlavan.util.AutoRegionCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.BindCommand;
import catlavan.util.ChatMessageUtil;
import catlavan.util.GpsCommand;
import catlavan.util.HubCommand;
import catlavan.util.KeyBindingRegistry;
import catlavan.util.StaffCommand;
import catlavan.util.StringPredicate;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class фи implements Command {
   CommandDispatcher й;
   List Ф = new ArrayList();
   static Command й;
   static SuggestionProvider й;
   static SuggestionProvider Ъ;
   static SuggestionProvider я;
   static SuggestionProvider ы;
   static SuggestionProvider Ф;
   static SuggestionProvider д;
   static SuggestionProvider к;
   static SuggestionProvider ф;
   static SuggestionProvider Г;
   String юдП;
   String юдl;
   boolean р;
   static String юФл;
   static String юФ必;
   static String юФЕ;
   static String юФу;
   static String юФ西;
   static String юФц;
   static String юФШ;
   static String юФЗ;
   static String юФь;
   static String юФЭ;
   static String юФг;
   static String юФI;
   static String юФн;
   static String юФЩ;
   static String юФж;
   static String юФХ;
   static String юФр;
   static String юФУ;
   static String юФН;
   static String юФ_;
   static String юФЛ;
   static String юдю;
   static String юдй;
   static String юдЪ;
   static String юдя;
   static String юды;
   static String юдФ;
   static String юдд;
   static String юдк;
   static String юдф;
   static String юдГ;
   static String юда;
   static String юдА;
   static String юде;
   static String юдЖ;
   static String юдК;
   static String юдт;
   static String юдO;
   static String юд3;
   static String юд衣;
   static String юдС;
   static String юдч;
   static String юдо;
   static String юд9;
   static String юдш;
   static String юд0;
   static String юдД;
   static String юд4;
   static String юдэ;
   static String юдБ;
   static String юдВ;
   static String юд8;
   static String юд弟;
   static String юдб;
   static String юдЦ;
   static String юдв;
   static String юдх;
   static String юд2;
   static String юди;
   static String юдЧ;
   static String юдп;
   static String юдЬ;
   static String юд7;
   static String юдъ;
   static String юдТ;
   static String юд5;
   static String юд6;
   static String юдЯ;
   static String юдЫ;

   public CommandDispatcher Ч() {
      return this.й;
   }

   public void Тэ() {
      this.Ф.clear();
      this.Ф
         .addAll(
            Arrays.asList(
               new CfgCommand(),
               new BindCommand(),
               new MacroCommand(),
               new FriendCommand(),
               new StaffCommand(),
               new GpsCommand(),
               new GriefJoinerCommand(),
               new AutoBuyCommand(),
               new AutoRegionCommand(),
               new HubCommand(),
               new TeleportUpCommand(),
               new TeleportCommand(),
               new DisableAllCommand(),
               new м_(),
               new HelpCommand()
            )
         );
      this.Тд();
   }

   public фи() {
      this.й = new CommandDispatcher();
   }

   private static RequiredArgumentBuilder Н(String var0) {
      return RequiredArgumentBuilder.argument(var0, IntegerArgumentType.integer());
   }

   private static RequiredArgumentBuilder Ч(String var0) {
      return RequiredArgumentBuilder.argument(var0, StringArgumentType.word());
   }

   private static LiteralArgumentBuilder Ч(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   private static CompletableFuture Ч(Stream var0, SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      var0.filter(var0x -> var0x != null && !var0x.isEmpty()).sorted(String.CASE_INSENSITIVE_ORDER).forEach(var2x -> {
         String var3 = StringArgumentType.escapeIfRequired(var2x);
         String var4 = var2x.toLowerCase(Locale.ROOT);
         String var5 = var3.toLowerCase(Locale.ROOT);
         if (var4.startsWith(var2) || var5.startsWith(var2)) {
            var1.suggest(var3);
         }
      });
      return var1.buildFuture();
   }

   public static void о弟() {
      й = var0 -> 1;
      й = (var0, var1) -> Фя.suggest(((Фя)var0.getSource()).getPlayerNames(), var1);
      Ъ = (var0, var1) -> Фя.suggest(KeyBindingRegistry.codeByName.keySet().stream().sorted(String.CASE_INSENSITIVE_ORDER), var1);
      я = (var0, var1) -> Ч(BiConsumerImpl.й == null ? Stream.empty() : BiConsumerImpl.й.getModules().stream().map(var0x -> var0x.name), var1);
      ы = (var0, var1) -> Ч(
            BiConsumerImpl.й == null ? Stream.empty() : BiConsumerImpl.й.getModules().stream().filter(var0x -> var0x.keyBind != 0).map(var0x -> var0x.name),
            var1
         );
      Ф = (var0, var1) -> Фя.suggest(BiConsumerImpl.й == null ? List.of() : BiConsumerImpl.й.listConfigs(), var1);
      д = (var0, var1) -> Фя.suggest(BiConsumerImpl.й == null ? List.of() : BiConsumerImpl.й.listProfiles(), var1);
      к = (var0, var1) -> Фя.suggest(BiConsumerImpl.й == null ? Stream.empty() : BiConsumerImpl.й.getList().stream().map(StringPredicate::getValue), var1);
      ф = (var0, var1) -> Фя.suggest(BiConsumerImpl.й == null ? Stream.empty() : BiConsumerImpl.й.getList().stream(), var1);
      Г = (var0, var1) -> Фя.suggest(
            BiConsumerImpl.й == null
               ? Stream.empty()
               : BiConsumerImpl.й
                  .getMacros()
                  .stream()
                  .map(var0x -> KeyBindingRegistry.getDisplayName(var0x.getValue()).toUpperCase(Locale.ROOT))
                  .distinct()
                  .sorted(String.CASE_INSENSITIVE_ORDER),
            var1
         );
   }

   public void I(String var1) {
      String var2 = var1.trim();
      boolean var3 = BiConsumerImpl.й != null && BiConsumerImpl.й.module101 != null && BiConsumerImpl.й.module101.enabled;
      if (var2.startsWith(String.valueOf('.')) && !var3) {
         String var4 = var2.length() > 1 ? var2.substring(1).split(юдП, 2)[0] : "";

         for (AbstractCommand var6 : this.щ()) {
            if (var6.name.equalsIgnoreCase(var4)) {
               var6.execute(var2.split(юдl));
               this.р = true;
               return;
            }
         }

         ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
         ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + "");
         this.р = true;
      } else {
         this.р = false;
      }
   }

   private static RequiredArgumentBuilder щ(String var0) {
      return RequiredArgumentBuilder.argument(var0, StringArgumentType.string());
   }

   private void Тд() {
      this.й.register((LiteralArgumentBuilder)Ч(юФл).executes(й));
      this.й.register((LiteralArgumentBuilder)Ч(юФ必).executes(й));
      this.й.register((LiteralArgumentBuilder)Ч(юФЕ).executes(й));
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юФу)
                           .then(Ч(юФ西).executes(й)))
                        .then(Ч(юФц).executes(й)))
                     .then(Ч(юФШ).then(Ч(юФЗ).suggests(Ф).executes(й))))
                  .then(Ч(юФь).then(Ч(юФЭ).executes(й))))
               .then(Ч(юФг).then(Ч(юФI).suggests(Ф).executes(й)))
         );
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юФн)
                           .then(Ч(юФЩ).executes(й)))
                        .then(Ч(юФж).executes(й)))
                     .then(Ч(юФХ).then(Ч(юФр).suggests(д).executes(й))))
                  .then(Ч(юФУ).then(Ч(юФН).executes(й))))
               .then(Ч(юФ_).then(Ч(юФЛ).suggests(д).executes(й)))
         );
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юдю).then(Ч(юдй).executes(й)))
                     .then(Ч(юдЪ).executes(й)))
                  .then(Ч(юдя).then(щ(юды).suggests(я).then(Ч(юдФ).suggests(Ъ).executes(й)))))
               .then(Ч(юдд).then(щ(юдк).suggests(ы).then(Ч(юдф).suggests(Ъ).executes(й))))
         );
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юдГ).then(Ч(юда).executes(й)))
                     .then(Ч(юдА).executes(й)))
                  .then(Ч(юде).then(Ч(юдЖ).suggests(Ъ).then(г(юдК).executes(й)))))
               .then(Ч(юдт).then(Ч(юдO).suggests(Г).executes(й)))
         );
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юд3).then(Ч(юд衣).executes(й)))
                     .then(Ч(юдС).executes(й)))
                  .then(Ч(юдч).then(Ч(юдо).suggests(й).executes(й))))
               .then(Ч(юд9).then(Ч(юдш).suggests(к).executes(й)))
         );
      this.й
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юд0).then(Ч(юдД).executes(й)))
                     .then(Ч(юд4).executes(й)))
                  .then(Ч(юдэ).then(Ч(юдБ).suggests(й).executes(й))))
               .then(Ч(юдВ).then(Ч(юд8).suggests(ф).executes(й)))
         );
      this.й.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юд弟).then(Ч(юдб).executes(й))).then(Н(юдЦ).then(Н(юдв).executes(й))));
      this.й.register((LiteralArgumentBuilder)Ч(юдх).then(Н(юд2).then(Н(юди).then(Н(юдЧ).then(Ч(юдп).then(Ч(юдЬ).suggests(й).executes(й)))))));
      this.й.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ч(юд7).then(Ч(юдъ).executes(й))).then(Ч(юдТ, 1).executes(й)));
      this.й.register((LiteralArgumentBuilder)Ч(юд5).then(е(юд6).executes(й)));
      this.й.register((LiteralArgumentBuilder)Ч(юдЯ).then(е(юдЫ).executes(й)));
      new ьМ().Й(this.й);
   }

   private static RequiredArgumentBuilder г(String var0) {
      return RequiredArgumentBuilder.argument(var0, StringArgumentType.greedyString());
   }

   private static RequiredArgumentBuilder е(String var0) {
      return RequiredArgumentBuilder.argument(var0, DoubleArgumentType.doubleArg());
   }

   public List щ() {
      return this.Ф;
   }

   private static RequiredArgumentBuilder Ч(String var0, int var1) {
      return RequiredArgumentBuilder.argument(var0, IntegerArgumentType.integer(var1));
   }

   static {
      й = 0;
      юд1 = "\u0001Команда не найдена!";
      юдИ = "\u0001Список всех команд: .help";
   }
}
