package catlavan.config;

import S5iauy.Xe8;
import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import java.io.File;
import sg.ж诶;

public class CfgCommand extends AbstractCommand implements McContextHolder {
   String CMD_LOAD;
   String CMD_SAVE;
   String CMD_REMOVE;
   String CMD_LIST;
   String CMD_DIR;
   String CMD_AUTO_CONFIG;
   String MSG_LIST_EMPTY;

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1) {
         ConfigManager var2 = BiConsumerImpl.й;
         String var3 = var1[1];
         switch (var3) {
            case CMD_LOAD:
               String var13 = var1[2];
               var2.loadConfig(var13, false);
               break;
            case CMD_SAVE:
               String var12 = var1[2];
               var2.saveConfig(var12);
               this.sendFeedback(ж诶.RED + var1[2] + ж诶.RESET);
               if (BiConsumerImpl.й != null && BiConsumerImpl.й != null) {
                  BiConsumerImpl.й.saveConfig(CMD_AUTO_CONFIG);
               }
               break;
            case CMD_REMOVE:
               String var11 = var1[2];
               var2.deleteConfig(var11);
               this.sendFeedback(ж诶.RED + var1[2] + ж诶.RESET);
               break;
            case CMD_LIST:
               if (var2.listConfigs().isEmpty()) {
                  this.sendFeedback(MSG_LIST_EMPTY);
                  return;
               }

               File[] var5 = ConfigManager.field_ioFile.listFiles();
               if (var5 != null) {
                  int var6 = 0;

                  for (File var10 : var5) {
                     if (var10.isFile()) {
                        if (var6 == 0) {
                           this.sendFeedback(ж诶.GRAY + "");
                        }

                        this.sendFeedback(++var6 + var10.getName());
                     }
                  }
               }
               break;
            case CMD_DIR:
               Runtime.getRuntime().exec(Xe8.гю<"makeConcatWithConstants">(ConfigManager.field_ioFile.getAbsolutePath()));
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
      юЬO = "Конфигурация \u0001\u0001\u0001 была успешно сохранена";
      юЬ衣 = "Конфигурация \u0001\u0001\u0001 успешно удалена";
      юЬС = "Не удалось удалить кфг с именем \u0001 возможно её просто нету";
      юЬо = "\u0001Ваш список конфигураций:";
      юЬ9 = "\u0001. \u0001";
      юЬш = "explorer \u0001";
      юЬ0 = "\u0001Ошибка в использовании:";
      юЬД = "\u0001.cfg load \u0001<название>";
      юЬ4 = "\u0001.cfg save \u0001<название>";
      юЬэ = "\u0001.cfg remove \u0001<название>";
      юЬБ = "\u0001.cfg list\u0001 - показать список конфигов";
      юЬВ = "\u0001.cfg dir\u0001 - открывает папку конфигов";
   }
}
