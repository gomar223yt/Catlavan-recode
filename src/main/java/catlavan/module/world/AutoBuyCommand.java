package catlavan.module.world;

import S5iauy.Xe8;
import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import java.util.List;
import sg.ж诶;

public class AutoBuyCommand extends AbstractCommand implements McContextHolder {
   String CMD_LOAD;
   String CMD_REMOVE;
   String CMD_SAVE;
   String CMD_DIR;
   String CMD_LIST;

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1) {
         String var2 = var1[1];
         switch (var2) {
            case CMD_LOAD:
               String var10 = var1[2];
               BiConsumerImpl.й.loadProfile(var10, BiConsumerImpl.й.snipeTargets);
               ChatMessageUtil.sendPrefixedMessage(ж诶.RED + var1[2] + ж诶.RESET);
               break;
            case CMD_REMOVE:
               String var9 = var1[2];
               BiConsumerImpl.й.deleteProfile(var9);
               this.sendFeedback(ж诶.RED + var1[2] + ж诶.RESET);
               break;
            case CMD_SAVE:
               String var8 = var1[2];
               BiConsumerImpl.й.method5389(var8, BiConsumerImpl.й.snipeTargets);
               this.sendFeedback(ж诶.RED + var1[2] + ж诶.RESET);
               break;
            case CMD_DIR:
               Runtime.getRuntime().exec(Xe8.фЗ<"makeConcatWithConstants">(BiConsumerImpl.й.baseDir.getAbsolutePath()));
               break;
            case CMD_LIST:
               List var4 = BiConsumerImpl.й.listProfiles();
               int var5 = 0;
               ChatMessageUtil.sendPrefixedMessage(ж诶.GRAY + "");

               for (String var7 : var4) {
                  ChatMessageUtil.sendPrefixedMessage("" + ++var5 + ж诶.RED + var7);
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
      this.sendFeedback("" + ж诶.WHITE + ж诶.RED);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
      this.sendFeedback("" + ж诶.WHITE + ж诶.GRAY);
   }

   static {
      ЛК = "Конфигурация \u0001\u0001\u0001 успешно была загружена";
      Лт = "Конфигурация \u0001\u0001\u0001 успешно удалена";
      ЛO = "Конфигурация \u0001\u0001\u0001 была успешно сохранена";
      Л3 = "explorer \u0001";
      Л衣 = "\u0001Список всех конфигураций:";
      ЛС = "\u0001. Конфигурация: \u0001\u0001";
      Лч = "\u0001Ошибка в использовании:";
      Ло = "\u0001.autobuy load \u0001<название>";
      Л9 = "\u0001.autobuy remove \u0001<название>";
      Лш = "\u0001.autobuy save \u0001<название>";
      Л0 = "\u0001.autobuy list \u0001- список всех конфигов";
      ЛД = "\u0001.autobuy dir \u0001- папка конфигов";
   }
}
