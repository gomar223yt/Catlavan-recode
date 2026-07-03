package catlavan.social;

import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.StringPredicate;
import sg.ж诶;
import sg.西ж;

public class FriendCommand extends AbstractCommand implements McContextHolder {
   String msgFriendListEmpty;
   String msgFriendList;
   String cmdAdd;
   String cmdRemove;
   String cmdList;
   String cmdClear;
   String msgClearEmpty;
   String msgClearSuccess;

   private void printList() {
      FriendListCommand var1 = BiConsumerImpl.й;
      if (var1.getList().isEmpty()) {
         this.sendFeedback(msgFriendListEmpty);
      } else {
         this.sendFeedback(msgFriendList);

         for (StringPredicate var3 : var1.getList()) {
            this.sendFeedback(ж诶.GRAY + var3.getValue());
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length > 1) {
         String var2 = var1[1];
         switch (var2) {
            case cmdAdd:
               String var5 = var1[2];
               this.addFriend(var5);
               break;
            case cmdRemove:
               String var4 = var1[2];
               this.removeFriend(var4);
               break;
            case cmdList:
               this.printList();
               break;
            case cmdClear:
               this.clearFriends();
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

   private void clearFriends() {
      FriendListCommand var1 = BiConsumerImpl.й;
      if (var1.getList().isEmpty()) {
         this.sendFeedback(msgClearEmpty);
      } else {
         var1.clearList();
         this.sendFeedback(msgClearSuccess);
      }
   }

   private void addFriend(String var1) {
      FriendListCommand var2 = BiConsumerImpl.й;
      if (var1.contains(西ж.getInstance().player.getName().getString())) {
         this.sendFeedback(ж诶.RED + "");
      } else if (var2.getList().stream().map(StringPredicate::getValue).toList().contains(var1)) {
         this.sendFeedback(ж诶.RED + var1);
      } else {
         this.sendFeedback(ж诶.GREEN + var1);
         var2.add((String)var1);
      }
   }

   private void removeFriend(String var1) {
      FriendListCommand var2 = BiConsumerImpl.й;
      if (var2.contains((String)var1)) {
         var2.remove((String)var1);
         this.sendFeedback(ж诶.GREEN + var1);
      } else {
         this.sendFeedback(ж诶.RED + var1);
      }
   }

   static {
      ю弟у = "\u0001Ты не можешь добавить себя в друзья -_-";
      ю弟西 = "\u0001\u0001 уже есть в списке друзей";
      ю弟ц = "\u0001\u0001 успешно добавлен в список друзей!";
      ю弟Ш = "\u0001\u0001 удалён из списка друзей";
      ю弟З = "\u0001\u0001 нету в списке друзей";
      ю弟г = "\u0001\u0001";
      ю弟Щ = "\u0001Ошибка в использовании:";
      ю弟ж = "\u0001.friend add \u0001<name>";
      ю弟Х = "\u0001.friend remove \u0001<name>";
      ю弟р = "\u0001.friend list \u0001- показать список друзей";
      ю弟У = "\u0001.friend clear\u0001 - очистка списка друзей";
   }
}
