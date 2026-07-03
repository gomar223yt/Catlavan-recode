package sg;

public class СТ implements Ес {
   щЖ OPTIONS_ON;
   щЖ OPTIONS_OFF;
   щЖ GUI_DONE;
   щЖ GUI_CANCEL;
   щЖ GUI_YES;
   щЖ GUI_NO;
   щЖ GUI_PROCEED;
   щЖ GUI_BACK;
   щЖ CONNECTION_FAILED;

   public static щЖ optionsEnabled(boolean var0) {
      return var0 ? OPTIONS_ON : OPTIONS_OFF;
   }

   public static рЗ getComposedOptionMessage(щЖ var0, boolean var1) {
      return new йа(var1 ? "options.on.composed" : "options.off.composed", var0);
   }

   public static void Вй() {
      OPTIONS_ON = new йа("options.on");
      OPTIONS_OFF = new йа("options.off");
      GUI_DONE = new йа("gui.done");
      GUI_CANCEL = new йа("gui.cancel");
      GUI_YES = new йа("gui.yes");
      GUI_NO = new йа("gui.no");
      GUI_PROCEED = new йа("gui.proceed");
      GUI_BACK = new йа("gui.back");
      CONNECTION_FAILED = new йа("connect.failed");
   }
}
