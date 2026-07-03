package catlavan.util;

import sg.ж诶;
import sg.р0;

public abstract class AbstractCommand implements McContextHolder {
   String name = this.getClass().getAnnotation(р0.class).name();
   String descriptionRu = this.getClass().getAnnotation(р0.class).descriptionRU();

   public void sendFeedback(String var1) {
      ChatMessageUtil.sendPrefixedMessage(ж诶.WHITE + var1);
   }

   public abstract void printUsage();

   public abstract void execute(String[] var1);

   static {
      ю8н = "\u0001\u0001";
   }
}
