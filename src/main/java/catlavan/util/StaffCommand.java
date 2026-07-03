package catlavan.util;

import catlavan.social.StaffListCommand;
import sg.ж诶;

public class StaffCommand extends AbstractCommand implements McContextHolder {
   String CMD_ADD;
   String CMD_REMOVE;
   String field_String;
   String CMD_LIST;

   private void listStaff() {
      StaffListCommand var1 = BiConsumerImpl.й;
      this.sendFeedback(ж诶.GRAY + "");

      for (Object var3 : var1.getList()) {
         this.sendFeedback(ж诶.WHITE + var3);
      }
   }

   private void clearStaff() {
      StaffListCommand var1 = BiConsumerImpl.й;
      if (var1.getList().isEmpty()) {
         this.sendFeedback(ж诶.RED + "");
      } else {
         var1.loadFromFile();
         this.sendFeedback(ж诶.GREEN + "");
      }
   }

   private void addStaff(String var1) {
      StaffListCommand var2 = BiConsumerImpl.й;
      if (var2.getList().contains(var1)) {
         this.sendFeedback(ж诶.RED + "");
      } else {
         var2.add(var1);
         this.sendFeedback("" + ж诶.GREEN + ж诶.WHITE + var1 + ж诶.GREEN);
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

   private void removeStaff(String var1) {
      StaffListCommand var2 = BiConsumerImpl.й;
      if (var2.getList().contains(var1)) {
         var2.remove(var1);
         this.sendFeedback("" + ж诶.GREEN + ж诶.WHITE + var1 + ж诶.GREEN);
      } else {
         this.sendFeedback(ж诶.RED + "");
      }
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length >= 2) {
         String var2 = var1[1].toLowerCase();
         switch (var2) {
            case CMD_ADD:
               this.addStaff(var1[2]);
               break;
            case CMD_REMOVE:
               this.removeStaff(var1[2]);
               break;
            case field_String:
               this.clearStaff();
               break;
            case CMD_LIST:
               this.listStaff();
         }
      } else {
         this.printUsage();
      }
   }

   static {
      Ию = "\u0001Этот игрок уже есть в Staff List!";
      Ий = "\u0001Игрок \u0001\u0001\u0001 добавлен в Staff List";
      ИЪ = "\u0001Ник \u0001\u0001\u0001 удален из Staff List";
      Ия = "\u0001Этого игрока нет в Staff List!";
      Иы = "\u0001Staff List пуст!";
      ИФ = "\u0001Staff List очищен";
      Ид = "\u0001Список Staff List:";
      Ик = "\u0001\u0001";
      Иф = "\u0001Ошибка в использовании:";
      ИГ = "\u0001.staff add \u0001<name>";
      Иа = "\u0001.staff remove \u0001<name>";
      ИА = "\u0001.staff list \u0001 - показать список стаффа";
      Ие = "\u0001.staff clear\u0001 - очистка всего списка стаффа";
   }
}
