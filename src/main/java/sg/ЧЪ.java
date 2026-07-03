package sg;

import java.util.List;

public class ЧЪ extends ф9 implements Ж弟 {
   Лм block;

   @Override
   public void addInformation(мЕ var1, Вг var2, List var3, Яа var4) {
      super.addInformation(var1, var2, var3, var4);
      this.block.addInformation(var1, var2, var3, var4);
   }

   @Override
   public String getTranslationKey() {
      return this.block.getTranslationKey();
   }

   public ЧЪ(Лм var1, ф9$西 var2) {
      super(var2);
      this.block = var1;
   }
}
