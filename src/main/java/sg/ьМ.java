package sg;

import S5iauy.Xe8;
import catlavan.util.AbstractCommand;
import catlavan.util.BotManager;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class ьМ extends AbstractCommand implements McContextHolder {
   String Но;
   String Нй;
   String НТ;
   String Н5;
   String Н6;
   String ХЩ;
   String Нш;
   String Ут;
   String УO;
   String НЙ;
   String Н诶;
   Map юа = new HashMap();
   String р1;
   String рИ;
   String рЙ;
   String Нд;
   String Нк;
   String Н1;
   String НИ;
   String Н4;
   String Нэ;
   String НБ;
   String Н8;
   String Нб;
   String НФ;
   西ж К;
   String Уш;
   static String ЩЮ;
   String У7;
   String Уъ;
   String УТ;
   String р5;
   String р6;
   String рЯ;
   String НЮ;
   String рХ;
   String рУ;
   String НЯ;
   String НЫ;
   String НП;
   long УФ;
   String Уд;
   String ХН;
   String У2;
   String Уи;
   String УЧ;
   String НК;
   String Нт;
   String У4;
   String Хь;
   String Х3;
   String Уп;
   String УЬ;
   String рВ;
   String р8;
   String р弟;
   String рб;
   String рЦ;
   String У8;
   String Уо;
   String рс;
   int рР;
   String УЛ;
   String рх;
   String р2;
   String ри;
   String рЧ;
   String рЬ;
   String р7;
   String ръ;
   static String ЩР;
   static String Щм;
   static String Щл;
   static String Щ必;
   static String ЩЕ;
   static String Щу;
   static String Щ西;
   static String Щц;
   static String ЩШ;
   static String ЩЗ;
   static String Щь;
   static String ЩЭ;
   static String Щг;
   static int ЩI = 65535;
   static String Щн;
   static String ЩЩ;
   static String Щж;
   static String ЩХ;
   static String Щр;
   static String ЩУ;
   static String ЩН;
   static String Щ_;
   static String ЩЛ;
   static String жю;
   static String жй;
   static String жЪ;
   static String жя;
   static String жы;
   static String жФ;
   static String жд;
   static String жк;
   static String жф;
   static String жГ;
   static String жа;
   static String жА;
   static String же;
   static String жЖ;
   static String жК;
   static String жт;
   static String жO;
   static String ж3;
   static String ж衣;
   static String жС;
   static String жч;
   static String жо;
   static String ж9;
   static String жш;
   static String ж0;
   static String жД;
   static String ж4;
   static String жэ;
   static String жБ;
   static String жВ;
   static String ж8;
   static String ж弟;
   static String жб;
   static String жЦ;
   static String жв;
   static String жх;
   static String ж2;
   static String жи;
   static String жЧ;
   static String жп;
   static String жЬ;
   static String ж7;
   static String жъ;
   static String жТ;
   static String ж5;
   static String ж6;
   static String жЯ;
   static String жЫ;
   static String жП;
   static String жl;
   static String ж1;
   static String жИ;
   static String жщ;
   static String жЙ;
   static String ж诶;
   static String жз;
   static String жО;
   static String жЮ;
   static String жМ;
   static String жс;
   static String жР;
   static String жм;
   static String жл;
   static String ж必;
   static String жЕ;
   static String жу;
   static String ж西;
   static String жц;
   static String жШ;
   static String жЗ;
   static String жь;
   static String жЭ;
   static String жг;
   static String жI;
   static String жн;
   static String жЩ;
   static String жж;
   static String жХ;
   static String жр;
   static String жУ;
   static String жН;
   static String ж_;
   static String жЛ;
   static String Хю;
   static String Хй;
   static String ХЪ;
   static String Хя;
   static String Хы;
   static String ХФ;
   static String Хд;
   static String Хк;
   static String Хф;
   static String ХГ;
   static String Ха;
   static String ХА;
   static String Хе;
   static String ХЖ;
   static String ХК;
   static String Хт;
   static String ХO;
   String У0;
   String Х衣;
   String ХД;
   String ХВ;
   String ХЦ;
   String ХЯ;
   String Х1;
   String ХИ;
   String ХЙ;
   String Х诶;
   String Ущ;
   String УЙ;
   String У诶;
   String УО;
   String Ул;
   String УБ;
   String УВ;
   String рЪ;
   AtomicReference й = new AtomicReference();
   AtomicBoolean я = new AtomicBoolean(false);
   String У5;
   String У6;
   String Хц;
   String ХШ;
   String Уж;
   String УХ;
   String У弟;
   String Уб;
   String рг;
   String рн;
   String Ур;
   String Н9;
   String НЦ;
   CommandDispatcher я = new CommandDispatcher();
   String рШ;
   String Уе;
   String УЖ;
   String УК;
   String Ув;
   String Ух;
   String Хз;
   String НЖ;
   String ЩМ;
   String Щс;
   String Н衣;
   String Нч;
   String Нв;
   String Н2;
   String Ни;
   String Уэ;
   String УЦ;
   String Нс;
   String УЯ;
   String УЫ;
   String УП;
   String Уl;
   String Ус;
   long УР;
   String Ню;
   String Уя;
   String Уф;
   String УГ;
   String Уа;
   String УА;
   String На;
   String Не;
   String ре;
   String рЖ;
   String рт;
   String рO;
   String рм;
   String р必;
   long рЕ;
   String рц;
   String Н0;
   String рЭ;
   String НЬ;
   String Нъ;
   String НЧ;
   String ря;
   String ры;
   long рФ;
   long рд;
   long рк;

   private void ФФ() {
      if (OЙ.Ъ != null && OЙ.Ъ.юу != null && !OЙ.Ъ.юу.isEmpty()) {
         Л9 var1 = new Л9();
         String var2 = К.getCurrentServerData() != null ? К.getCurrentServerData().serverIP : р6;
         String[] var3 = var2.split(рЯ);
         String var4 = var3[0];
         int var5 = var3.length > 1 ? Integer.parseInt(var3[1]) : 25565;
         var1.1(var4, var5, OЙ.Ъ);
         this.сЫ(var4 + var5);
      } else {
         this.5ы(р5);
      }
   }

   private Фя Й() {
      Нг var1 = К.getConnection();
      return var1 != null ? var1.getSuggestionProvider() : new н西(null, К);
   }

   private static LiteralArgumentBuilder _/* $VF was: 0*/(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   private void _Р/* $VF was: 5Р*/(String var1) {
      if (!var1.equalsIgnoreCase(рХ)) {
         Iн var5 = BotManager.findBotByName((String)var1);
         if (var5 == null) {
            this.5ы(var1 + "");
         } else {
            var5.ыЖ = false;
            this.сЫ(sg.ж诶.RED + var1);
         }
      } else {
         int var2 = 0;

         for (Iн var4 : BotManager.botList) {
            var4.ыЖ = false;
            var2++;
         }

         if (var2 > 0) {
            this.сЫ("" + sg.ж诶.RED + var2 + sg.ж诶.RESET);
         } else {
            this.5ы(рУ);
         }
      }
   }

   private void ФЛ() {
      int var1 = 0;

      for (Iн var3 : BotManager.botList) {
         if (var3.й instanceof IЯ) {
            var3.3(new 0е());
            var1++;
         }
      }

      if (var1 > 0) {
         this.сЫ("" + sg.ж诶.RED + var1 + sg.ж诶.RESET);
      } else {
         this.5ы(ХН);
      }
   }

   public void сЫ(String var1) {
      ChatMessageUtil.sendRawComponent(new аЖ(var1));
   }

   private void _с/* $VF was: 5с*/(String var1) {
      е_ var2 = (е_)this.юа.get(var1);
      if (var2 == null) {
         this.5ы(var1 + "");
      } else {
         var2.Ле();
         this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
      }
   }

   private void В(String var1, String var2) {
      Iн var3 = BotManager.findBotByName((String)var1);
      if (var3 == null) {
         this.5ы(var1 + "");
      } else {
         Object var4 = null;
         var4 = (Лм)2У.BLOCK.getOptional(new до(Xe8.бх<"makeConcatWithConstants">(var2.toLowerCase()))).orElse(null);
         if (var4 == null) {
            this.5ы(Xe8.бя<"makeConcatWithConstants">(var2));
         } else {
            OИ var5 = new OИ();
            var5.а((Лм)var4);
            var3.3(var5);
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET + sg.ж诶.GOLD + var2);
         }
      }
   }

   private void _я/* $VF was: 5я*/(String var1) {
      boolean var2 = BotManager.activeList.removeIf(var1x -> var1x.ь() != null && var1x.ь().я != null && var1x.ь().я.getName().getString().equals(var1));
      if (var2) {
         this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
      } else {
         this.5ы(Хь);
      }
   }

   private static List м() {
      ArrayList var0 = new ArrayList();
      var0.add(Х3);
      var0.addAll(В());
      return var0;
   }

   private void Фз() {
      Object var1 = OЙ.Ъ1 ? sg.ж诶.GREEN + "" : sg.ж诶.RED + "";
      String var2 = OЙ.Ъ != null && OЙ.Ъ.юу != null && !OЙ.Ъ.юу.isEmpty() ? OЙ.Ъ.юу : рВ;
      String var3 = OЙ.Ъ != null ? OЙ.Ъ.й.name() : р8;
      String var4 = OЙ.Ъ != null && OЙ.Ъ.ю西 != null && !OЙ.Ъ.ю西.isEmpty() ? OЙ.Ъ.ю西 : р弟;
      String var5 = OЙ.Ъ != null && OЙ.Ъ.юц != null && !OЙ.Ъ.юц.isEmpty() ? рб : рЦ;
      this.сЫ(var1 + sg.ж诶.RESET + var3 + var2 + var4 + var5);
   }

   private boolean _8/* $VF was: 58*/(String var1) {
      String[] var2 = var1.split(рс);
      if (var2.length != 2) {
         return false;
      } else {
         int var3 = Integer.parseInt(var2[1]);
         return var3 >= 0 && var3 <= рР && !var2[0].isEmpty();
      }
   }

   private int Й(String var1, String var2, String var3, String var4) {
      boolean var5;
      if (!var1.equalsIgnoreCase(рх) && !var1.equalsIgnoreCase(р2)) {
         if (!var1.equalsIgnoreCase(ри) && !var1.equalsIgnoreCase(рЧ)) {
            this.5ы(Xe8.бц<"makeConcatWithConstants">(var1));
            return 1;
         }

         var5 = false;
      } else {
         var5 = true;
      }

      if (!this.58(var2)) {
         this.5ы(рЬ);
         return 1;
      } else {
         OЙ.Ъ = new юЭ(var5, var2, var3, var4);
         бх.Ть();
         this.сЫ((var5 ? р7 : ръ) + sg.ж诶.AQUA + var2);
         return 1;
      }
   }

   private void Й(LiteralArgumentBuilder var1) {
      var1.executes(var1x -> {
         this.Ф5();
         return 1;
      });
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(ЩР).then(0(Щм).executes(var1x -> {
         мО.ЪТ();
         this.сЫ(sg.ж诶.YELLOW + "");
         return 1;
      }))).then(0(Щл).executes(var1x -> {
         if (мО.щВ()) {
            this.сЫ(sg.ж诶.YELLOW + "");
         } else {
            this.5ы(Нс);
         }

         return 1;
      }))).then(0(Щ必).executes(var1x -> {
         if (мО.щш()) {
            this.сЫ(sg.ж诶.GREEN + "");
         } else {
            this.5ы(НЮ);
         }

         return 1;
      }))).then(Й(ЩЕ, IntegerArgumentType.integer(1, 100)).then(Й(Щу, StringArgumentType.greedyString()).executes(var1x -> {
         int var2 = IntegerArgumentType.getInteger(var1x, НЙ);
         String var3 = StringArgumentType.getString(var1x, Н诶);
         мО.Ъ(var2, var3);
         this.сЫ("" + sg.ж诶.RED + var2 + sg.ж诶.RESET + var3);
         return 1;
      }))));
      var1.then(0(Щ西).then(Й(Щц, StringArgumentType.word()).then(Й(ЩШ, StringArgumentType.greedyString()).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Н1);
         String var3 = StringArgumentType.getString(var1x, НИ);
         мО.г((String)var2, var3);
         this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET + var3);
         return 1;
      }))));
      var1.then(
         0(ЩЗ).then(Й(Щь, StringArgumentType.word()).then(Й(ЩЭ, StringArgumentType.word()).then(Й(Щг, IntegerArgumentType.integer(1, ЩI)).executes(var1x -> {
            Object var2 = StringArgumentType.getString(var1x, НЯ);
            String var3 = StringArgumentType.getString(var1x, НЫ);
            int var4 = IntegerArgumentType.getInteger(var1x, НП);
            мО.Ъ((String)var2, var3, var4);
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET + var3 + var4);
            return 1;
         }))))
      );
      var1.then(((LiteralArgumentBuilder)0(Щн).then(0(ЩЩ).executes(var1x -> {
         this.Й(this.й, this.я);
         return 1;
      }))).then(Й(Щж, StringArgumentType.word()).then(Й(ЩХ, StringArgumentType.word()).then(Й(Щр, IntegerArgumentType.integer(1)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, НТ);
         String var3 = StringArgumentType.getString(var1x, Н5);
         int var4 = IntegerArgumentType.getInteger(var1x, Н6);
         this.Л(var2, var3, var4);
         return 1;
      })))));
      var1.then(0(ЩУ).then(Й(ЩН, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, НЬ);
         boolean var3 = BotManager.botList.stream().anyMatch(var1xx -> var1xx.я != null && var1xx.я.getName().getString().equals(var2));
         if (var3) {
            мО.Щ((String)var2);
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET);
         } else {
            this.5ы(Нъ);
         }

         return 1;
      })));
      var1.then(0(Щ_).executes(var1x -> {
         if (BotManager.botList.isEmpty()) {
            this.5ы(НЧ);
         } else {
            мО.Ът();
            this.сЫ(sg.ж诶.GOLD + "");
         }

         return 1;
      }));
      var1.then(0(ЩЛ).then(Й(жю, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Нв);

         for (Iн var4 : BotManager.botList) {
            if (var4.ы.й.гР().equals(var2)) {
               if (К.currentScreen != null) {
                  К.displayGuiScreen((мн)null);
               }

               К.renderViewEntity = var4.ы.й;
               К.loadWorld(var4.ы.й);
               this.сЫ(sg.ж诶.RED + var2);
               return 1;
            }
         }

         if (BotManager.botList.isEmpty()) {
            this.5ы(Н2);
         } else {
            this.5ы(Ни);
         }

         return 1;
      })));
      var1.then(0(жй).executes(var1x -> {
         if (К.currentScreen != null) {
            К.displayGuiScreen((мн)null);
         }

         К.loadWorld(К.world);
         К.renderViewEntity = К.player;
         if (К.player != null) {
            К.player.movementInput = new гЦ(К.gameSettings);
            К.player.moveForward = 0.0F;
            К.player.moveStrafing = 0.0F;
            К.player.setJumping(false);
         }

         this.сЫ(НЦ);
         return 1;
      }));
      var1.then(
         0(жЪ)
            .then(
               Й(жя, StringArgumentType.word())
                  .suggests((var0, var1x) -> Фя.suggest(м(), var1x))
                  .then(Й(жы, StringArgumentType.greedyString()).executes(var1x -> {
                     Object var2 = StringArgumentType.getString(var1x, Н4);
                     String var3 = StringArgumentType.getString(var1x, Нэ);
                     if (var2.equalsIgnoreCase(НБ)) {
                        int var4 = 0;

                        for (Iн var6 : BotManager.botList) {
                           var6.ы.й.М(var3);
                           var4++;
                        }

                        if (var4 > 0) {
                           this.сЫ("" + sg.ж诶.RED + var4 + sg.ж诶.RESET);
                        } else {
                           this.5ы(Н8);
                        }
                     } else {
                        Iн var7 = BotManager.findBotByName((String)var2);
                        if (var7 != null && var7.я != null) {
                           var7.я.М(var3);
                           this.сЫ(sg.ж诶.RED + var2);
                           return 1;
                        }

                        this.5ы(Нб);
                     }

                     return 1;
                  }))
            )
      );
      var1.then(0(жФ).executes(var1x -> {
         this.ФЙ();
         return 1;
      }));
      var1.then(0(жд).then(Й(жк, StringArgumentType.word()).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Н0);
         BotManager.setMasterName((String)var2);
         this.сЫ(sg.ж诶.GREEN + var2);
         return 1;
      })));
      var1.then(((LiteralArgumentBuilder)0(жф).then(0(жГ).then(Й(жа, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Нш);
         this.5ц(var2);
         return 1;
      })))).then(0(жА).then(Й(же, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Н9);
         this.5я(var2);
         return 1;
      }))));
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(жЖ).then(0(жК).executes(var1x -> {
         this.Ф0();
         return 1;
      }))).then(0(жт).then(Й(жO, StringArgumentType.word()).executes(var1x -> {
         this.54(StringArgumentType.getString(var1x, Но));
         return 1;
      })))).then(0(ж3).then(Й(ж衣, StringArgumentType.word()).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Н衣);
         int var3 = 0;

         for (Iн var5 : BotManager.botList) {
            var5.3(new Гн(var2));
            var3++;
         }

         if (var3 > 0) {
            this.сЫ("" + sg.ж诶.RED + var3 + sg.ж诶.RESET + sg.ж诶.AQUA + var2);
         } else {
            this.5ы(Нч);
         }

         return 1;
      })))).then(Й(жС, StringArgumentType.word()).suggests(ьМ::Ы).then(Й(жч, StringArgumentType.word()).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, НК);
         String var3 = StringArgumentType.getString(var1x, Нт);
         Iн var4 = BotManager.findBotByName((String)var2);
         if (var4 == null) {
            this.5ы(var2 + "");
         } else {
            var4.3(new Гн(var3));
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET + sg.ж诶.AQUA + var3);
         }

         return 1;
      }))));
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(жо).then(0(ж9).executes(var1x -> {
         this.ФЛ();
         return 1;
      }))).then(0(жш).then(Й(ж0, StringArgumentType.word()).executes(var1x -> {
         this.5А(StringArgumentType.getString(var1x, НЖ));
         return 1;
      })))).then(0(жД).then(Й(ж4, StringArgumentType.word()).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, На);
         int var3 = 0;

         for (Iн var5 : BotManager.botList) {
            var5.3(new IЯ(var2));
            var3++;
         }

         if (var3 > 0) {
            this.сЫ("" + sg.ж诶.RED + var3 + sg.ж诶.RESET + sg.ж诶.RED + var2);
         } else {
            this.5ы(Не);
         }

         return 1;
      })))).then(Й(жэ, StringArgumentType.word()).suggests(ьМ::Ы).then(Й(жБ, StringArgumentType.word()).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Нд);
         String var3 = StringArgumentType.getString(var1x, Нк);
         Iн var4 = BotManager.findBotByName((String)var2);
         if (var4 == null) {
            this.5ы(var2 + "");
         } else {
            var4.3(new IЯ(var3));
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET + sg.ж诶.RED + var3);
         }

         return 1;
      }))));
      var1.then(((LiteralArgumentBuilder)0(жВ).then(0(ж8).executes(var1x -> {
         int var2 = 0;

         for (Iн var4 : BotManager.botList) {
            var4.3(new 0е());
            var2++;
         }

         if (var2 > 0) {
            this.сЫ("" + sg.ж诶.RED + var2 + sg.ж诶.RESET);
         } else {
            this.5ы(НФ);
         }

         return 1;
      }))).then(Й(ж弟, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Нй);
         Iн var3 = BotManager.findBotByName((String)var2);
         if (var3 == null) {
            this.5ы(var2 + "");
         } else {
            var3.3(new 0е());
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET);
         }

         return 1;
      })));
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(жб).then(0(жЦ).executes(var1x -> {
         this.Ф1();
         return 1;
      }))).then(0(жв).then(Й(жх, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         this.5必(StringArgumentType.getString(var1x, Ню));
         return 1;
      })))).then(0(ж2).executes(var1x -> {
         int var2 = 0;

         for (Iн var4 : BotManager.botList) {
            var4.3(new ВЦ());
            var2++;
         }

         if (var2 > 0) {
            this.сЫ("" + sg.ж诶.RED + var2 + sg.ж诶.RESET);
         } else {
            this.5ы(УЛ);
         }

         return 1;
      }))).then(Й(жи, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         Object var2 = StringArgumentType.getString(var1x, Ур);
         Iн var3 = BotManager.findBotByName((String)var2);
         if (var3 == null) {
            this.5ы(var2 + "");
            return 1;
         } else {
            var3.3(new ВЦ());
            this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET);
            return 1;
         }
      })));
      var1.then(
         0(жЧ)
            .then(Й(жп, StringArgumentType.word()).suggests((var0, var1x) -> Фя.suggest(м(), var1x)).then(Й(жЬ, StringArgumentType.word()).executes(var1x -> {
               String var2 = StringArgumentType.getString(var1x, Уж);
               String var3 = StringArgumentType.getString(var1x, УХ);
               this.О(var2, var3);
               return 1;
            })))
      );
      var1.then(
         ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(ж7)
                           .then(0(жъ).executes(var1x -> {
                              BotManager.setAutoSpawnEnabled(true);
                              BotManager.setMovementEnabled(true);
                              this.сЫ(sg.ж诶.GREEN + "");
                              this.сЫ(sg.ж诶.GRAY + "");
                              return 1;
                           })))
                        .then(0(жТ).executes(var1x -> {
                           BotManager.setAutoSpawnEnabled(false);
                           BotManager.setMovementEnabled(false);
                           this.сЫ(sg.ж诶.RED + "");
                           return 1;
                        })))
                     .then(0(ж5).executes(var1x -> {
                        boolean var2 = BotManager.isAutoSpawnEnabled();
                        boolean var3 = BotManager.isMovementEnabled();
                        String var4 = var2 ? sg.ж诶.GREEN + "" : sg.ж诶.RED + "";
                        String var5 = var3 ? sg.ж诶.GREEN + "" : sg.ж诶.RED + "";
                        Object var6 = BotManager.getSpawnCommand();
                        int var7 = BotManager.getRespawnIntervalSeconds() / 1000 / 60;
                        this.сЫ(Xe8.фМ<"makeConcatWithConstants">(var4));
                        this.сЫ(Xe8.фн<"makeConcatWithConstants">(var5));
                        this.сЫ(sg.ж诶.AQUA + var6);
                        this.сЫ("" + sg.ж诶.YELLOW + var7);
                        this.сЫ(sg.ж诶.YELLOW + "");
                        return 1;
                     })))
                  .then(0(ж6).then(Й(жЯ, StringArgumentType.greedyString()).executes(var1x -> {
                     Object var2 = StringArgumentType.getString(var1x, Ул);
                     BotManager.setSpawnCommand((String)var2);
                     this.сЫ(sg.ж诶.AQUA + var2);
                     return 1;
                  }))))
               .then(0(жЫ).then(Й(жП, IntegerArgumentType.integer(1)).executes(var1x -> {
                  int var2 = IntegerArgumentType.getInteger(var1x, Ус);
                  BotManager.setRespawnInterval((long)(var2 * 60) * УР);
                  this.сЫ("" + sg.ж诶.YELLOW + var2);
                  return 1;
               }))))
            .then(((LiteralArgumentBuilder)0(жl).then(0(ж1).executes(var1x -> {
               BotManager.setMovementEnabled(true);
               this.сЫ(sg.ж诶.GREEN + "");
               return 1;
            }))).then(0(жИ).executes(var1x -> {
               BotManager.setMovementEnabled(false);
               this.сЫ(sg.ж诶.RED + "");
               return 1;
            })))
      );
      var1.then(
         ((LiteralArgumentBuilder)0(жщ)
               .then(
                  0(жЙ)
                     .then(
                        Й(ж诶, IntegerArgumentType.integer())
                           .then(Й(жз, IntegerArgumentType.integer()).then(Й(жО, IntegerArgumentType.integer()).executes(var1x -> {
                              int var2 = IntegerArgumentType.getInteger(var1x, Ущ);
                              int var3 = IntegerArgumentType.getInteger(var1x, УЙ);
                              int var4 = IntegerArgumentType.getInteger(var1x, У诶);
                              int var5 = 0;

                              for (Iн var7 : BotManager.botList) {
                                 if (var7 != null) {
                                    var7.3(new зф(var2, var3, var4));
                                    var5++;
                                 }
                              }

                              if (var5 > 0) {
                                 this.сЫ("" + sg.ж诶.RED + var5 + sg.ж诶.RESET + sg.ж诶.YELLOW + var2 + var3 + var4);
                              } else {
                                 this.5ы(УО);
                              }

                              return 1;
                           })))
                     )
               ))
            .then(
               Й(жЮ, StringArgumentType.word())
                  .suggests(ьМ::Ы)
                  .then(
                     Й(жМ, IntegerArgumentType.integer())
                        .then(Й(жс, IntegerArgumentType.integer()).then(Й(жР, IntegerArgumentType.integer()).executes(var1x -> {
                           Object var2 = StringArgumentType.getString(var1x, УЯ);
                           int var3 = IntegerArgumentType.getInteger(var1x, УЫ);
                           int var4 = IntegerArgumentType.getInteger(var1x, УП);
                           int var5 = IntegerArgumentType.getInteger(var1x, Уl);
                           Iн var6 = BotManager.findBotByName((String)var2);
                           if (var6 == null) {
                              this.5ы(var2 + "");
                           } else {
                              var6.3(new зф(var3, var4, var5));
                              this.сЫ(sg.ж诶.RED + var2 + sg.ж诶.RESET + sg.ж诶.YELLOW + var3 + var4 + var5);
                           }

                           return 1;
                        })))
                  )
            )
      );
      var1.then(((LiteralArgumentBuilder)0(жм).then(0(жл).then(((RequiredArgumentBuilder)Й(ж必, IntegerArgumentType.integer(1)).executes(var1x -> {
         int var2 = IntegerArgumentType.getInteger(var1x, У5);
         this.Й(У6, var2, 1);
         return 1;
      })).then(Й(жЕ, IntegerArgumentType.integer(1)).executes(var1x -> {
         int var2 = IntegerArgumentType.getInteger(var1x, У7);
         int var3 = IntegerArgumentType.getInteger(var1x, Уъ);
         this.Й(УТ, var2, var3);
         return 1;
      }))))).then(Й(жу, StringArgumentType.word()).suggests(ьМ::Ы).then(((RequiredArgumentBuilder)Й(ж西, IntegerArgumentType.integer(1)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Уп);
         int var3 = IntegerArgumentType.getInteger(var1x, УЬ);
         this.Й(var2, var3, 1);
         return 1;
      })).then(Й(жц, IntegerArgumentType.integer(1)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, У2);
         int var3 = IntegerArgumentType.getInteger(var1x, Уи);
         int var4 = IntegerArgumentType.getInteger(var1x, УЧ);
         this.Й(var2, var3, var4);
         return 1;
      })))));
      var1.then(0(жШ).then(Й(жЗ, StringArgumentType.word()).suggests(ьМ::Ы).then(Й(жь, StringArgumentType.word()).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Ув);
         String var3 = StringArgumentType.getString(var1x, Ух);
         this.В(var2, var3);
         return 1;
      }))));
      var1.then(((LiteralArgumentBuilder)0(жЭ).then(((LiteralArgumentBuilder)0(жг).then(((LiteralArgumentBuilder)0(жI).executes(var1x -> {
         this.Ф(УЦ, 100);
         return 1;
      })).then(Й(жн, IntegerArgumentType.integer(1)).executes(var1x -> {
         int var2 = IntegerArgumentType.getInteger(var1x, У弟);
         this.Ф(Уб, var2);
         return 1;
      })))).then(((RequiredArgumentBuilder)Й(жЩ, StringArgumentType.word()).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, У8);
         this.Ф(var2, 100);
         return 1;
      })).then(Й(жж, IntegerArgumentType.integer(1)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, УБ);
         int var3 = IntegerArgumentType.getInteger(var1x, УВ);
         this.Ф(var2, var3);
         return 1;
      }))))).then(((LiteralArgumentBuilder)0(жХ).then(0(жр).executes(var1x -> {
         this.5Р(Уэ);
         return 1;
      }))).then(Й(жУ, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, У4);
         this.5Р(var2);
         return 1;
      }))));
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(жН).then(0(ж_).then(Й(жЛ, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, У0);
         Iн var3 = BotManager.findBotByName(var2);
         if (var3 == null) {
            this.5ы(Xe8.фы<"makeConcatWithConstants">(var2));
         } else {
            this.Й(var2, var3);
         }

         return 1;
      })))).then(0(Хю).then(Й(Хй, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Уш);
         this.5с(var2);
         return 1;
      })))).then(0(ХЪ).then(Й(Хя, StringArgumentType.word()).suggests(ьМ::Ы).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, Уо);
         Iн var3 = BotManager.findBotByName(var2);
         if (var3 == null) {
            this.5ы(Xe8.фI<"makeConcatWithConstants">(var2));
         } else {
            this.0(var2, var3);
         }

         return 1;
      }))));
      var1.then(
         ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)0(
                                    Хы
                                 )
                                 .then(0(ХФ).executes(var1x -> {
                                    this.Фз();
                                    return 1;
                                 })))
                              .then(0(Хд).executes(var1x -> {
                                 OЙ.Ъ1 = true;
                                 бх.Ть();
                                 this.сЫ(sg.ж诶.GREEN + "");
                                 return 1;
                              })))
                           .then(0(Хк).executes(var1x -> {
                              OЙ.Ъ1 = true;
                              бх.Ть();
                              this.сЫ(sg.ж诶.GREEN + "");
                              return 1;
                           })))
                        .then(0(Хф).executes(var1x -> {
                           OЙ.Ъ1 = false;
                           бх.Ть();
                           this.сЫ(sg.ж诶.RED + "");
                           return 1;
                        })))
                     .then(0(ХГ).executes(var1x -> {
                        OЙ.Ъ1 = false;
                        бх.Ть();
                        this.сЫ(sg.ж诶.RED + "");
                        return 1;
                     })))
                  .then(0(Ха).then(Й(ХА, StringArgumentType.word()).then(((RequiredArgumentBuilder)Й(Хе, StringArgumentType.word()).executes(var1x -> {
                     String var2 = StringArgumentType.getString(var1x, Ут);
                     String var3 = StringArgumentType.getString(var1x, УO);
                     return this.Й(var2, var3, "", "");
                  })).then(((RequiredArgumentBuilder)Й(ХЖ, StringArgumentType.word()).executes(var1x -> {
                     String var2 = StringArgumentType.getString(var1x, Уе);
                     String var3 = StringArgumentType.getString(var1x, УЖ);
                     String var4 = StringArgumentType.getString(var1x, УК);
                     return this.Й(var2, var3, var4, "");
                  })).then(Й(ХК, StringArgumentType.word()).executes(var1x -> {
                     String var2 = StringArgumentType.getString(var1x, Уф);
                     String var3 = StringArgumentType.getString(var1x, УГ);
                     String var4 = StringArgumentType.getString(var1x, Уа);
                     String var5 = StringArgumentType.getString(var1x, УА);
                     return this.Й(var2, var3, var4, var5);
                  })))))))
               .then(0(Хт).executes(var1x -> {
                  this.ФФ();
                  return 1;
               })))
            .then(0(ХO).executes(var1x -> {
               this.Фч();
               return 1;
            }))
      );
   }

   private void Ф5() {
      this.сЫ(Х衣);
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.GRAY + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(ХД);
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(ХВ);
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(ХЦ);
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(ХЯ);
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(Х1);
      this.сЫ(ХИ);
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(ХЙ);
      this.сЫ(Х诶);
   }

   private void Ф1() {
      int var1 = 0;

      for (Iн var3 : BotManager.botList) {
         if (var3.й instanceof ВЦ) {
            var3.3(new 0е());
            var1++;
         }
      }

      if (var1 > 0) {
         this.сЫ("" + sg.ж诶.RED + var1 + sg.ж诶.RESET);
      } else {
         this.5ы(рЪ);
      }
   }

   private void _ц/* $VF was: 5ц*/(String var1) {
      Iн var2 = BotManager.findBotByName((String)var1);
      if (var2 != null) {
         boolean var3 = BotManager.activeList
            .stream()
            .anyMatch(var1x -> var1x.ь() != null && var1x.ь().я != null && var1x.ь().я.getName().getString().equals(var1));
         if (!var3) {
            BotManager.activeList.add(new Ф1(var2));
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         } else {
            this.5ы(Хц);
         }
      } else {
         this.5ы(ХШ);
      }
   }

   private void Ф(String var1, int var2) {
      if (!var1.equalsIgnoreCase(рг)) {
         Iн var6 = BotManager.findBotByName((String)var1);
         if (var6 == null) {
            this.5ы(var1 + "");
         } else {
            var6.ыЖ = true;
            var6.е西 = var2;
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET + sg.ж诶.YELLOW + var2 + var2 / 20);
         }
      } else {
         int var3 = 0;

         for (Iн var5 : BotManager.botList) {
            var5.ыЖ = true;
            var5.е西 = var2;
            var3++;
         }

         if (var3 > 0) {
            this.сЫ("" + sg.ж诶.RED + var3 + sg.ж诶.RESET + sg.ж诶.YELLOW + var2 + var2 / 20);
         } else {
            this.5ы(рн);
         }
      }
   }

   private void Ф0() {
      int var1 = 0;

      for (Iн var3 : BotManager.botList) {
         if (var3.й instanceof Гн) {
            var3.3(new 0е());
            var1++;
         }
      }

      if (var1 > 0) {
         this.сЫ("" + sg.ж诶.RED + var1 + sg.ж诶.RESET);
      } else {
         this.5ы(ХЩ);
      }
   }

   private void _/* $VF was: 0*/(String var1, Iн var2) {
      е_ var3 = (е_)this.юа.get(var1);
      if (var3 != null && !var3.бь()) {
         var2.3(var3);
         this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
      } else {
         this.5ы(var1 + "");
      }
   }

   private void Фч() {
      this.сЫ(sg.ж诶.GOLD + "");
      this.сЫ(sg.ж诶.GRAY + "");
      this.сЫ(р1);
      this.сЫ(рИ);
      this.сЫ(sg.ж诶.RED + "");
      this.сЫ(рЙ);
      this.сЫ(sg.ж诶.GRAY + "");
      this.сЫ(sg.ж诶.WHITE + "");
      this.сЫ(sg.ж诶.WHITE + "");
      this.сЫ(sg.ж诶.WHITE + "");
      this.сЫ(sg.ж诶.WHITE + "");
   }

   private void Й(String var1, Iн var2) {
      е_ var3 = this.юа.computeIfAbsent(var1, var0 -> new е_());
      цМ var4 = К.player.getPosition();
      var3.С(var4);
      this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET + sg.ж诶.GREEN + var4.getX() + var4.getY() + var4.getZ());
   }

   private void _必/* $VF was: 5必*/(String var1) {
      Iн var2 = BotManager.findBotByName((String)var1);
      if (var2 == null) {
         this.5ы(var1 + "");
      } else {
         if (var2.й instanceof ВЦ) {
            var2.3(new 0е());
            this.сЫ(sg.ж诶.RED + var1);
         } else {
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         }
      }
   }

   public void Й(CommandDispatcher var1) {
      LiteralArgumentBuilder var2 = 0(ЩЮ);
      this.Й(var2);
      var1.register(var2);
   }

   public ьМ() {
      this.Й(this.я);
   }

   private List Й(Path var1) {
      List var2 = Files.readAllLines(var1, StandardCharsets.UTF_8);
      ArrayList var3 = new ArrayList();

      for (String var5 : var2) {
         String var6 = var5 == null ? "" : var5.trim();
         if (!var6.isEmpty() && !var6.startsWith(рШ)) {
            var3.add(var6);
         }
      }

      return var3;
   }

   private static List В() {
      if (BotManager.botList != null && !BotManager.botList.isEmpty()) {
         LinkedHashSet var0 = new LinkedHashSet();

         for (Iн var2 : BotManager.botList) {
            if (var2 != null) {
               if (var2.ы != null && var2.ы.й != null) {
                  String var4 = var2.ы.й.гР();
                  if (var4 != null && !var4.isEmpty()) {
                     var0.add(var4);
                  }
               } else if (var2.я != null) {
                  String var3 = var2.я.getName().getString();
                  if (var3 != null && !var3.isEmpty()) {
                     var0.add(var3);
                  }
               }
            }
         }

         return new ArrayList(var0);
      } else {
         return Collections.emptyList();
      }
   }

   public static void _Ф/* $VF was: 7Ф*/() {
      К = 西ж.getInstance();
   }

   private void ФЙ() {
      if (BotManager.botList.isEmpty()) {
         this.5ы(Хз);
      } else {
         this.сЫ(sg.ж诶.GOLD + "");
         LinkedHashSet var1 = new LinkedHashSet();

         for (Iн var3 : BotManager.botList) {
            if (var3 != null && var3.я != null) {
               Object var4 = var3.я.getName().getString();
               if (var1.add(var4)) {
                  boolean var5 = BotManager.activeList
                     .stream()
                     .anyMatch(var1x -> var1x.ь() != null && var1x.ь().я != null && var1x.ь().я.getName().getString().equals(var4));
                  String var6 = "";
                  if (var3.й instanceof Гн) {
                     var6 = sg.ж诶.AQUA + "";
                  } else if (var3.й instanceof IЯ) {
                     var6 = sg.ж诶.RED + "";
                  } else if (var3.й instanceof 0е) {
                     var6 = sg.ж诶.GRAY + "";
                  } else if (var3.й instanceof е_) {
                     var6 = sg.ж诶.GREEN + "";
                  } else if (var3.й instanceof OИ) {
                     var6 = sg.ж诶.GOLD + "";
                  } else if (var3.й instanceof ВЦ) {
                     var6 = sg.ж诶.LIGHT_PURPLE + "";
                  } else if (var3.й instanceof зф) {
                     зф var7 = (зф)var3.й;
                     цМ var8 = var7.Б();
                     var6 = "" + sg.ж诶.YELLOW + var8.getX() + var8.getY() + var8.getZ();
                  }

                  String var9 = var5 ? sg.ж诶.GREEN + "" : "";
                  this.сЫ(sg.ж诶.RED + var4 + sg.ж诶.RESET + var9 + var6);
               }
            }
         }
      }
   }

   public void В(String[] var1) {
      String var2 = String.join(ЩМ, var1);
      if (var2.startsWith(Щс)) {
         var2 = var2.substring(1);
      }

      this.я.execute(var2, this.Й());
   }

   private void _4/* $VF was: 54*/(String var1) {
      Iн var2 = BotManager.findBotByName((String)var1);
      if (var2 == null) {
         this.5ы(var1 + "");
      } else {
         if (var2.й instanceof Гн) {
            var2.3(new 0е());
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         } else {
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         }
      }
   }

   private static RequiredArgumentBuilder Й(String var0, ArgumentType var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   public void В5() {
      this.Ф5();
   }

   private void _ы/* $VF was: 5ы*/(String var1) {
      ChatMessageUtil.sendRawComponent(new аЖ(var1).setStyle(衣8.EMPTY.applyFormatting(sg.ж诶.RED)));
   }

   private void _А/* $VF was: 5А*/(String var1) {
      Iн var2 = BotManager.findBotByName((String)var1);
      if (var2 == null) {
         this.5ы(var1 + "");
      } else {
         if (var2.й instanceof IЯ) {
            var2.3(new 0е());
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         } else {
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET);
         }
      }
   }

   private void О(String var1, String var2) {
      if (var1.equalsIgnoreCase(ре)) {
         if (BotManager.botList.isEmpty()) {
            this.5ы(рЖ);
         } else {
            new Thread(() -> {
               int var2x = 0;

               for (Iн var4 : BotManager.botList) {
                  if (var4 != null && var4.ы != null && var4.ы.й != null) {
                     if (var2x > 0) {
                        Thread.sleep(УФ);
                     }

                     String var5 = var4.ы.й.гР();
                     BotManager.method446(var5, var2);
                     var4.ы.й.М(Уд);
                     var2x++;
                  }
               }

               if (var2x > 0) {
                  this.сЫ("" + sg.ж诶.RED + var2x + sg.ж诶.RESET + sg.ж诶.AQUA + var2);
               }
            }).start();
         }
      } else {
         Iн var3 = BotManager.findBotByName((String)var1);
         if (var3 == null) {
            this.5ы(var1 + "");
         } else if (var3.ы != null && var3.ы.й != null) {
            BotManager.method446(var3.ы.й.гР(), var2);
            var3.ы.й.М(рO);
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET + sg.ж诶.AQUA + var2);
         } else {
            this.5ы(рт);
         }
      }
   }

   private void Л(String var1, String var2, int var3) {
      if (this.й.get() != null && ((Thread)this.й.get()).isAlive()) {
         this.5ы(рм);
      } else {
         Path var4 = Paths.get(var1);
         if (!Files.exists(var4)) {
            this.5ы(Xe8.бШ<"makeConcatWithConstants">(var1));
         } else {
            List var5 = this.Й(var4);
            if (var5.isEmpty()) {
               this.5ы(р必);
            } else {
               long var6 = (long)var3 * рЕ;
               this.сЫ("" + sg.ж诶.GREEN + var5.size() + sg.ж诶.RESET + sg.ж诶.YELLOW + var3 + sg.ж诶.RESET);
               this.сЫ("" + sg.ж诶.GRAY + sg.ж诶.RED + sg.ж诶.GRAY);
               this.я.set(false);
               Thread var8 = new Thread(() -> {
                  int var5x = 0;

                  for (Object var7 : var5) {
                     if (this.я.get()) {
                        this.сЫ("" + sg.ж诶.YELLOW + var5x);
                        this.й.set(null);
                        this.я.set(false);
                        return;
                     }

                     мО.г((String)var7, var2);
                     this.сЫ(sg.ж诶.AQUA + var7 + sg.ж诶.GRAY + ++var5x + var5.size());
                     Thread.sleep(var6);
                  }

                  this.сЫ("" + sg.ж诶.GREEN + var5x);
                  this.й.set(null);
                  this.я.set(false);
               }, рц);
               this.й.set(var8);
               var8.start();
            }
         }
      }
   }

   private static CompletableFuture Ы(CommandContext var0, SuggestionsBuilder var1) {
      return Фя.suggest(В(), var1);
   }

   private void Й(AtomicReference var1, AtomicBoolean var2) {
      Thread var3 = (Thread)var1.get();
      if (var3 != null && var3.isAlive()) {
         var2.set(true);
         var3.interrupt();
         this.сЫ(sg.ж诶.YELLOW + "");
      } else {
         this.5ы(рЭ);
      }
   }

   private void Й(String var1, int var2, int var3) {
      if (var1.equalsIgnoreCase(ря)) {
         if (BotManager.botList.isEmpty()) {
            this.5ы(ры);
         } else {
            int var10 = 0;
            int var5 = 0;
            long var6 = Math.max(рФ, Math.min(рд, (long)var3 * рк));

            for (Iн var9 : BotManager.botList) {
               if (var9 != null && var9.ы != null && var9.ы.й != null) {
                  var9.3(new ШЫ(var2, var3, (long)var5 * var6));
                  var10++;
                  var5++;
               }
            }

            if (var10 > 0) {
               this.сЫ("" + sg.ж诶.RED + var10 + sg.ж诶.RESET + sg.ж诶.AQUA + var2 + sg.ж诶.RESET + sg.ж诶.YELLOW + var3 + sg.ж诶.RESET + sg.ж诶.YELLOW + var6);
            }
         }
      } else {
         Iн var4 = BotManager.findBotByName((String)var1);
         if (var4 == null) {
            this.5ы(var1 + "");
         } else if (var4.ы != null && var4.ы.й != null) {
            var4.3(new ШЫ(var2, var3));
            this.сЫ(sg.ж诶.RED + var1 + sg.ж诶.RESET + sg.ж诶.AQUA + var2 + sg.ж诶.RESET + sg.ж诶.YELLOW + var3);
         } else {
            this.5ы(var1 + "");
         }
      }
   }

   static {
      ХС = "\u0001Подключение:";
      Хч = " .bot connect \u0001<имя> <ip>";
      Хо = " .bot connectWithPort \u0001<имя> <ip> <порт>";
      Х9 = " .bot connectfast \u0001<файл.txt> <ip> <интервал_сек>";
      Хш = " .bot connectfast stop \u0001— остановить массовый запуск";
      Х0 = " .bot start \u0001<кол-во> <ip[:port]>";
      Х4 = " .bot password \u0001<пароль>";
      Хэ = "\u0001Управление/чат:";
      ХБ = " .bot control \u0001<имя>";
      Х8 = " .bot chat \u0001<имя> <сообщение>";
      Х弟 = " .bot chat all \u0001<сообщение>";
      Хб = " .bot tapemouse add|remove \u0001<имя>";
      Хв = "\u0001Поведение:";
      Хх = " .bot follow \u0001<имя_бота> <имя_цели|stop|stopall|all>";
      Х2 = " .bot attack \u0001<имя_бота> <имя_цели|stop|stopall|all>";
      Хи = " .bot idle \u0001<имя_бота|all>";
      ХЧ = " .bot goto \u0001<имя_бота|all> <x> <y> <z>";
      Хп = " .bot rebreak \u0001<имя_бота|all|stop|stopall>";
      ХЬ = " .bot patrol add|clear|start \u0001<имя_бота>";
      Х7 = " .bot autojoingrief \u0001<ник|all> <номер_грифа> [интервал_сек]";
      Хъ = " .bot mining \u0001<имя_бота> <minecraft:block>";
      ХТ = " .bot rejoin \u0001enable|disable <имя_бота|all> [тики]";
      Х5 = "\u0001Прочее:";
      Х6 = " .bot stop \u0001<имя>";
      ХЫ = " .bot pay \u0001<имя_бота|all> <имя_цели>";
      ХП = " .bot antiafk \u0001enable|disable|status|setcommand <cmd>|setinterval <мин>|walk enable|disable";
      Хl = "\u0001Прокси:";
      Хщ = " .bot proxy set \u0001<socks4|socks5> <ip:port> [user] [pass]";
      ХО = "\u0001Список подключенных ботов:";
      ХЮ = "\u0001 [Follow]";
      ХМ = "\u0001 [Attack]";
      Хс = "\u0001 [Idle]";
      ХР = "\u0001 [Patrol]";
      Хм = "\u0001 [Mining]";
      Хл = "\u0001 [CyclicRebreak]";
      Х必 = "\u0001 [Goto X:\u0001 Y:\u0001 Z:\u0001]";
      ХЕ = "\u0001 [TapeMouse]";
      Ху = " - \u0001\u0001\u0001\u0001\u0001";
      Х西 = "Бот \u0001\u0001\u0001 добавлен в TapeMouse";
      ХЗ = "Бот \u0001\u0001\u0001 удалён из TapeMouse";
      ХЭ = "Бот с именем \u0001 не найден!";
      Хг = "Бот \u0001\u0001\u0001 больше не следует за целью";
      ХI = "Бот \u0001\u0001\u0001 не находится в режиме следования";
      Хн = "Режим следования отключен у \u0001\u0001\u0001 ботов";
      Хж = "Бот с именем \u0001 не найден!";
      ХХ = "Бот \u0001\u0001\u0001 больше не атакует цель";
      Хр = "Бот \u0001\u0001\u0001 не находится в режиме атаки";
      ХУ = "Режим атаки отключен у \u0001\u0001\u0001 ботов";
      Х_ = "Бот с именем \u0001 не найден!";
      ХЛ = "Rebreak выключен для \u0001\u0001";
      рю = "Бот \u0001\u0001\u0001 не в режиме Rebreak.";
      рй = "Rebreak выключен у \u0001\u0001\u0001 ботов";
      рф = "AutoJoinGrief включен для \u0001\u0001\u0001 ботов. Гриф: \u0001#\u0001\u0001, интервал: \u0001\u0001с\u0001, step: \u0001\u0001мс";
      рГ = "Бот с именем \u0001 не найден!";
      ра = "Бот \u0001 не имеет активного соединения!";
      рА = "AutoJoinGrief включен для бота \u0001\u0001\u0001. Гриф: \u0001#\u0001\u0001, интервал: \u0001\u0001с";
      рК = "Бот с именем \u0001 не найден!";
      р3 = "Запрос баланса отправлен боту \u0001\u0001\u0001, цель: \u0001\u0001";
      р衣 = "Бот с именем \u0001 не найден!";
      рС = "minecraft:\u0001";
      рч = "Блок с именем \u0001 не найден!";
      ро = "Бот \u0001\u0001\u0001 теперь добывает \u0001\u0001";
      р9 = "Точка патрулирования добавлена для бота \u0001\u0001\u0001 на \u0001X:\u0001 Y:\u0001 Z:\u0001";
      рш = "У бота \u0001 нет точек патрулирования";
      р0 = "Все точки патрулирования для бота \u0001\u0001\u0001 были удалены";
      рД = "У бота \u0001 нет точек патрулирования";
      р4 = "Бот \u0001\u0001\u0001 начал патрулирование";
      рэ = "\u0001включён";
      рБ = "\u0001выключен";
      рв = "Прокси: \u0001\u0001, тип: \u0001, адрес: \u0001, user: \u0001, pass: \u0001";
      рп = "Неизвестный тип: \u0001. Допустимо: socks4, socks5";
      рТ = "Прокси сохранён: тип \u0001, адрес \u0001\u0001";
      рЫ = "Запущен тест прокси к \u0001:\u0001; проверьте окно Proxy или лог.";
      рП = "\u0001Прокси - справка";
      рl = "\u0001Команды:";
      рщ = " .bot proxy set \u0001<socks4|socks5> <ip:port> [user] [pass]";
      р诶 = "\u0001Примеры:";
      рз = "  \u0001.bot proxy set socks5 127.0.0.1:9050";
      рО = "  \u0001.bot proxy set socks5 127.0.0.1:9050 user pass";
      рЮ = "  \u0001.bot proxy enable";
      рМ = "  \u0001.bot start 5 my.server.com:25565";
      рл = "Файл не найден: \u0001";
      ру = "Starting \u0001\u0001\u0001 bots with interval \u0001\u0001\u0001 sec";
      р西 = "\u0001Use \u0001.bot connectfast stop\u0001 to stop";
      рЗ = "Ошибка чтения файла: \u0001";
      рь = "\u0001Остановка массового запуска ботов...";
      рI = "Rejoin включён для \u0001\u0001\u0001 ботов. Задержка: \u0001\u0001 тиков (\u0001 сек)";
      рЩ = "Бот с именем \u0001 не найден!";
      рж = "Rejoin включён для бота \u0001\u0001\u0001. Задержка: \u0001\u0001 тиков (\u0001 сек)";
      рр = "Rejoin выключен для \u0001\u0001\u0001 ботов";
      рН = "Бот с именем \u0001 не найден!";
      р_ = "Rejoin выключен для бота \u0001\u0001";
      рЛ = "\u0001Массовый запуск остановлен! Запущено: \u0001 ботов";
      Ую = "Запущен бот: \u0001\u0001\u0001 (\u0001/\u0001)";
      Уй = "Ошибка при запуске \u0001: \u0001";
      УЪ = "\u0001Массовый запуск остановлен! Запущено: \u0001 ботов";
      Уы = "\u0001Все боты запущены! Всего: \u0001";
      Ук = "Запрос баланса отправлен \u0001\u0001\u0001 ботам. Цель: \u0001\u0001";
      У3 = "Прокси \u0001выключен";
      У衣 = "Прокси \u0001выключен";
      УС = "Прокси \u0001включён";
      Уч = "Прокси \u0001включён";
      У9 = "Бот с именем \u0001 не найден!";
      УД = "Бот с именем \u0001 не найден!";
      У1 = "Бот с именем \u0001 не найден!";
      УИ = "Бот \u0001\u0001\u0001 идёт к точке \u0001X:\u0001 Y:\u0001 Z:\u0001";
      Уз = "Все боты (\u0001\u0001\u0001) идут к точке \u0001X:\u0001 Y:\u0001 Z:\u0001";
      УЮ = "\u0001Anti-AFK Walk выключен";
      УМ = "\u0001Anti-AFK Walk включен (шаг каждые 3 мин)";
      Ум = "Anti-AFK интервал установлен: \u0001\u0001 минут";
      У必 = "Anti-AFK команда установлена: \u0001\u0001";
      УЕ = "\u0001включен";
      Уу = "\u0001выключен";
      У西 = "\u0001включен";
      Уц = "\u0001выключен";
      УШ = "Anti-AFK: \u0001";
      УЗ = "Anti-AFK Walk: \u0001";
      Уь = "Command: \u0001\u0001";
      УЭ = "Interval command: \u0001\u0001 minutes";
      Уг = "Step interval: \u00013 minutes (forward/back)";
      УI = "\u0001Anti-AFK выключен";
      Ун = "\u0001Anti-AFK включен для всех ботов";
      УЩ = "\u0001Боты будут делать шаг вперёд/назад каждые 3 минуты";
      УУ = "Бот с именем \u0001 не найден!";
      УН = "Бот \u0001\u0001\u0001 включил CyclicRebreak";
      У_ = "Все боты (\u0001\u0001\u0001) включили CyclicRebreak";
      НЪ = "Бот с именем \u0001 не найден!";
      Ня = "Бот \u0001\u0001\u0001 теперь находится в режиме ожидания";
      Ны = "Все боты (\u0001\u0001\u0001) переведены в режим ожидания";
      Нф = "Бот с именем \u0001 не найден!";
      НГ = "Бот \u0001\u0001\u0001 теперь атакует \u0001\u0001";
      НА = "Все боты (\u0001\u0001\u0001) теперь атакуют \u0001\u0001";
      НO = "Бот с именем \u0001 не найден!";
      Н3 = "Бот \u0001\u0001\u0001 теперь следует за \u0001\u0001";
      НС = "Все боты (\u0001\u0001\u0001) теперь следуют за \u0001\u0001";
      НД = "Пароль для ботов установлен: \u0001\u0001";
      НВ = "Сообщение отправлено от имени \u0001\u0001\u0001 ботов";
      Н弟 = "Сообщение отправлено от имени бота \u0001\u0001";
      Нх = "Управление передано боту \u0001\u0001";
      Нп = "\u0001Все боты были отключены.";
      Н7 = "Бот \u0001\u0001\u0001 был отключен.";
      Нl = "Бот \u0001\u0001\u0001 подключается к \u0001:\u0001";
      Нщ = "Бот \u0001\u0001\u0001 подключается к \u0001";
      Нз = "Запускаю \u0001\u0001\u0001 ботов на \u0001";
      НО = "\u0001Очередь запуска через .bot start возобновлена";
      НМ = "\u0001Очередь запуска через .bot start поставлена на паузу";
      НР = "\u0001Очередь запуска через .bot start остановлена";
   }
}
