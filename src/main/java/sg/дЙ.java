package sg;

public class дЙ implements чр {
   public дЙ(до var1) {
      this.field_216318_a = var1;
   }

   public void run(ОЮ var1, лI var2, long var3) {
      эБ var5 = var1.getFunctionManager();
      var5.get(this.field_216318_a).ifPresent(var1x -> var5.execute(var1x, var5.getCommandSource()));
   }
}
