package catlavan.util;

import S5iauy.Xe8;
import catlavan.module.Module;
import sg.ж诶;

public class BindCommand extends AbstractCommand implements McContextHolder {
   String CMD_ADD;
   String CMD_REMOVE;
   String CMD_LIST;
   String CMD_CLEAR;
   String quoteOpen;
   String quoteClose;

   @Override
   public void execute(String[] var1) {
      if (var1.length < 2) {
         this.printUsage();
      } else {
         String var2 = var1[1].toLowerCase();
         switch (var2) {
            case CMD_ADD:
               if (var1.length < 4) {
                  this.printUsage();
                  return;
               }

               String var9 = var1[var1.length - 1];
               String var12 = this.stripQuotes(this.joinArgs(var1, 2, var1.length - 1));
               this.bindKey(var12, var9);
               break;
            case CMD_REMOVE:
               if (var1.length < 4) {
                  this.printUsage();
                  return;
               }

               String var8 = var1[var1.length - 1];
               String var11 = this.stripQuotes(this.joinArgs(var1, 2, var1.length - 1));
               this.unbindKey(var11, var8);
               break;
            case CMD_LIST:
               this.sendFeedback(ж诶.GRAY + "");

               for (Module var10 : BiConsumerImpl.й.getModules()) {
                  if (var10.keyBind != 0) {
                     String var6 = KeyBindingRegistry.getDisplayName(var10.keyBind);
                     this.sendFeedback(var10.name + ж诶.GRAY + ж诶.WHITE + var6.toUpperCase());
                  }
               }
               break;
            case CMD_CLEAR:
               for (Module var5 : BiConsumerImpl.й.getModules()) {
                  var5.keyBind = 0;
               }
               break;
            default:
               this.printUsage();
         }
      }
   }

   private void bindKey(String var1, String var2) {
      Integer var3 = (Integer)KeyBindingRegistry.codeByName.get(var2.toUpperCase());
      Module var4 = BiConsumerImpl.й.getModuleByName(var1);
      if (var3 == null) {
         this.sendFeedback(Xe8.зю<"makeConcatWithConstants">(var2));
      } else if (var4 == null) {
         this.sendFeedback(Xe8.зк<"makeConcatWithConstants">(var1));
      } else {
         var4.keyBind = var3;
         this.sendFeedback(ж诶.RED + var2.toUpperCase() + ж诶.WHITE + ж诶.RED + var4.name);
      }
   }

   private String stripQuotes(String var1) {
      String var2 = var1.trim();
      if (var2.length() >= 2 && var2.startsWith(quoteOpen) && var2.endsWith(quoteClose)) {
         var2 = var2.substring(1, var2.length() - 1);
      }

      return var2;
   }

   @Override
   public void printUsage() {
      this.sendFeedback(ж诶.GRAY + "");
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED);
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
   }

   private void unbindKey(String var1, String var2) {
      Module var3 = BiConsumerImpl.й.getModuleByName(var1);
      if (var3 == null) {
         this.sendFeedback(Xe8.з5<"makeConcatWithConstants">(var1));
      } else {
         var3.keyBind = 0;
         this.sendFeedback(ж诶.RED + var2.toUpperCase() + ж诶.RESET + ж诶.RED + var3.name);
      }
   }

   private String joinArgs(String[] var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder();

      for (int var5 = var2; var5 < var3; var5++) {
         if (var4.length() > 0) {
            var4.append(' ');
         }

         var4.append(var1[var5]);
      }

      return var4.toString();
   }

   static {
      Йl = "\u0001Список всех модулей с привязанными клавишами:";
      Й1 = "\u0001\u0001 клавиша: \u0001\u0001";
      ЙИ = "Клавиша \u0001 не была найдена!";
      Йщ = "Модуль \u0001 не был найден";
      ЙЙ = "Клавиша \u0001\u0001\u0001 была привязана к модулю \u0001\u0001";
      Й诶 = "Модуль \u0001 не был найден";
      Йз = "Клавиша \u0001\u0001\u0001 была отвязана от модуля \u0001\u0001";
      ЙМ = "\u0001Ошибка в использовании:";
      Йс = "\u0001.bind add \u0001<name> <key>";
      ЙР = "\u0001.bind remove \u0001<name> <key>";
      Йм = "\u0001.bind list \u0001 - показать список биндов";
      Йл = "\u0001.bind clear\u0001 - очистка всех биндов";
   }
}
