package sg;

public class дЛ extends кк implements Ж弟 {
   щЖ CONTAINER_NAME;

   public static void 西з() {
      CONTAINER_NAME = new йа("container.upgrade");
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.field_232864_aE_);
         return _8.CONSUME;
      }
   }

   protected дЛ(щя$ф var1) {
      super(var1);
   }

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new 3ъ(var2x, var3x, бС.of(var2, var3)), CONTAINER_NAME);
   }
}
