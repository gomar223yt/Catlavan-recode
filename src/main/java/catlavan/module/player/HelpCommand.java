package catlavan.module.player;

import catlavan.util.AbstractCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import sg.ж诶;
import sg.р0;

public class HelpCommand extends AbstractCommand implements McContextHolder {
   @Override
   public void printUsage() {
   }

   @Override
   public void execute(String[] var1) {
      for (AbstractCommand var3 : BiConsumerImpl.й.щ()) {
         if (!(var3 instanceof HelpCommand)) {
            String var4 = var3.getClass().getAnnotation(р0.class).descriptionRU();
            if (BiConsumerImpl.юь) {
               var4 = var3.getClass().getAnnotation(р0.class).descriptionEN();
            }

            ChatMessageUtil.sendPrefixedMessage(ж诶.WHITE + var3.name + ж诶.GRAY + var4);
         }
      }
   }

   static {
      эп = "\u0001.\u0001\u0001 - \u0001";
   }
}
