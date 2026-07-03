package sg;

public class кк extends Лм implements Ж弟 {
   щЖ CONTAINER_NAME;

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new эЩ(var2x, var3x, бС.of(var2, var3)), CONTAINER_NAME);
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.INTERACT_WITH_CRAFTING_TABLE);
         return _8.CONSUME;
      }
   }

   protected кк(щя$ф var1) {
      super(var1);
   }

   public static void КЬ() {
      CONTAINER_NAME = new йа("container.crafting");
   }
}
