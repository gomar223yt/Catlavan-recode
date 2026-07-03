package sg;

import com.google.gson.JsonObject;

public class й3 extends г implements Щм {
   static до ID;

   public 西Р deserializeTrigger(JsonObject var1, дН var2, 5м var3) {
      эя var4 = эя.deserialize(var1.get("location"));
      Ют var5 = Ют.deserialize(var1.get("item"));
      return new 西Р(var2, var4, var5);
   }

   public static void ГТ() {
      ID = new до("item_used_on_block");
   }

   public void test(ГЕ var1, цМ var2, мЕ var3) {
      йщ var4 = var1.getServerWorld().getBlockState(var2);
      this.triggerListeners(var1, var4x -> var4x.test(var4, var1.getServerWorld(), var2, var3));
   }

   @Override
   public до getId() {
      return ID;
   }
}
