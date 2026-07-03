package catlavan.module;

import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;

public class DisableAllCommand extends AbstractCommand implements McContextHolder {
   String SUCCESS_MESSAGE;

   @Override
   public void execute(String[] var1) {
      if (var1.length == 1) {
         BiConsumerImpl.й.getModules().stream().filter(var0 -> var0.enabled).forEach(var0 -> var0.setEnabled(false));
         ChatMessageUtil.sendPrefixedMessage(SUCCESS_MESSAGE);
      } else {
         this.printUsage();
      }
   }

   @Override
   public void printUsage() {
   }
}
