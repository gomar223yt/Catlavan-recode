package catlavan.module.player;

import S5iauy.Xe8;
import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.KeyBindingRegistry;
import catlavan.util.McContextHolder;
import catlavan.util.NamedPredicate;
import sg.ж诶;

public class MacroCommand extends AbstractCommand implements McContextHolder {
   String CMD_ADD;
   String CMD_REMOVE;
   String CMD_CLEAR;
   String CMD_LIST;
   String ARG_SEPARATOR;
   String MSG_MACRO_LIST_EMPTY;

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1) {
         String var2 = var1[1];
         switch (var2) {
            case CMD_ADD:
               String var8 = var1[2].toUpperCase();
               Object var10 = null;
               var10 = (Integer)KeyBindingRegistry.codeByName.get(var8);
               if (var10 != null) {
                  StringBuilder var6 = new StringBuilder();

                  for (int var7 = 3; var7 < var1.length; var7++) {
                     var6.append(var1[var7]).append(ARG_SEPARATOR);
                  }

                  BiConsumerImpl.й.addMacro(new NamedPredicate(var6.toString(), var10));
                  this.sendFeedback("" + ж诶.WHITE + ж诶.RED + var1[2].toUpperCase() + ж诶.WHITE + ж诶.RED + var6);
               } else {
                  this.sendFeedback(Xe8.Е必<"makeConcatWithConstants">(var8));
               }
               break;
            case CMD_REMOVE:
               String var4 = var1[2].toUpperCase();
               Object var5 = null;
               var5 = (Integer)KeyBindingRegistry.codeByName.get(var4);
               if (var5 != null) {
                  this.sendFeedback("" + ж诶.GREEN + ж诶.WHITE + ж诶.RED + var1[2]);
                  BiConsumerImpl.й.removeMacroByKey(var5);
               } else {
                  this.sendFeedback(Xe8.Е_<"makeConcatWithConstants">(var4));
               }
               break;
            case CMD_CLEAR:
               if (BiConsumerImpl.й.getMacros().isEmpty()) {
                  this.sendFeedback(ж诶.RED + "");
               } else {
                  this.sendFeedback(ж诶.GREEN + "");
                  BiConsumerImpl.й.getMacros().clear();
                  BiConsumerImpl.й.saveToFile();
               }
               break;
            case CMD_LIST:
               if (BiConsumerImpl.й.getMacros().isEmpty()) {
                  this.sendFeedback(MSG_MACRO_LIST_EMPTY);
               } else {
                  this.sendFeedback(ж诶.GRAY + "");
                  BiConsumerImpl.й
                     .getMacros()
                     .forEach(
                        var1x -> this.sendFeedback(
                              "" + ж诶.WHITE + ж诶.RED + var1x.getName() + ж诶.GRAY + ж诶.WHITE + KeyBindingRegistry.getDisplayName(var1x.getValue()).toUpperCase()
                           )
                     );
               }
         }
      } else {
         this.printUsage();
      }
   }

   @Override
   public void printUsage() {
      this.sendFeedback(ж诶.GRAY + "");
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED);
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
   }

   static {
      юпж = "\u0001Добавлен макрос на кнопку \u0001''\u0001''\u0001 для команды \u0001\u0001";
      юпХ = "Не найдена кнопка с названием ''\u0001''";
      юпр = "\u0001Макрос \u0001был удален с кнопки \u0001\"\u0001\"";
      юпУ = "Не найдена кнопка с названием \u0001";
      юпН = "\u0001Список макросов пуст";
      юп_ = "\u0001Список макросов был очищен ";
      юЬю = "\u0001Список макросов: ";
      юЬй = "\u0001Ошибка в использовании:";
      юЬЪ = "\u0001.macro add \u0001<клавиша> <name>";
      юЬя = "\u0001.macro remove \u0001<клавиша>";
      юЬы = "\u0001.macro list \u0001 - показать список макросов";
      юЬФ = "\u0001.macro clear\u0001 - очистка всех макросов";
      юЬд = "\u0001Команда: \u0001\u0001\u0001клавиша: \u0001\u0001";
   }
}
