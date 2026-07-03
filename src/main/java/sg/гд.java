package sg;

public class гд extends Лм implements Ж弟 {
   щЖ CONTAINER_NAME;

   public static void уТ() {
      CONTAINER_NAME = new йа("container.cartography_table");
   }

   protected гд(щя$ф var1) {
      super(var1);
   }

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new фо(var2x, var3x, бС.of(var2, var3)), CONTAINER_NAME);
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.INTERACT_WITH_CARTOGRAPHY_TABLE);
         return _8.CONSUME;
      }
   }
}
