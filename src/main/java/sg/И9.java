package sg;

import java.util.UUID;

public class И9 implements 6к {
   西ж mc;

   public И9(西ж var1) {
      this.mc = var1;
   }

   @Override
   public void say(ОО var1, щЖ var2, UUID var3) {
      if (var1 != ОО.CHAT) {
         this.mc.ingameGUI.getChatGUI().printChatMessage(var2);
      } else {
         this.mc.ingameGUI.getChatGUI().func_238495_b_(var2);
      }
   }
}
