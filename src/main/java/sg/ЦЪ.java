package sg;

public class ЦЪ implements чр {
   public ЦЪ(до var1) {
      this.tagName = var1;
   }

   public void run(ОЮ var1, лI var2, long var3) {
      эБ var5 = var1.getFunctionManager();
      еъ var6 = var5.getFunctionTag(this.tagName);

      for (тЖ var8 : var6.getAllElements()) {
         var5.execute(var8, var5.getCommandSource());
      }
   }
}
