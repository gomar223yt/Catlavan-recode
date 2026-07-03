package sg;

public class Э2 extends 8 implements Ж弟 {
   public Э2(Лм var1, ф9$西 var2) {
      super(var1, var2);
   }

   @Override
   public _8 onItemUse(西П var1) {
      return _8.PASS;
   }

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      8衣 var4 = rayTrace(var1, var2, Л.SOURCE_ONLY);
      8衣 var5 = var4.withPosition(var4.getPos().up());
      _8 var6 = super.onItemUse(new 西П(var2, var3, var5));
      return new ащ(var6, var2.getHeldItem(var3));
   }
}
