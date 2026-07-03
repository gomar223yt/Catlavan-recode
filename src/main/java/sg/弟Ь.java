package sg;

import java.util.Random;

public class 弟Ь extends 5ы implements Ж弟, 4ь {
   static 9Ы SHAPE;

   @Override
   public boolean isReplaceable(йщ var1, Хц var2) {
      return false;
   }

   @Override
   public ев createNewTileEntity(O0 var1) {
      return new Кф();
   }

   @Override
   public мЕ getItem(O0 var1, цМ var2, йщ var3) {
      return мЕ.EMPTY;
   }

   @Override
   public void animateTick(йщ var1, Вг var2, цМ var3, Random var4) {
      double var5 = (double)var3.getX() + var4.nextDouble();
      double var7 = (double)var3.getY() + 0.8;
      double var9 = (double)var3.getZ() + var4.nextDouble();
      var2.addParticle(ъН.SMOKE, var5, var7, var9, 0.0, 0.0, 0.0);
   }

   public static void ИГ() {
      SHAPE = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 12.0, 16.0);
   }

   protected 弟Ь(щя$ф var1) {
      super(var1);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      if (var2 instanceof Oм
         && !var4.isPassenger()
         && !var4.isBeingRidden()
         && var4.isNonBoss()
         && OЯ.compare(
            OЯ.create(var4.getBoundingBox().offset((double)(-var3.getX()), (double)(-var3.getY()), (double)(-var3.getZ()))), var1.getShape(var2, var3), 弟3.AND
         )) {
         мд var5 = var2.getDimensionKey() == Вг.THE_END ? Вг.OVERWORLD : Вг.THE_END;
         Oм var6 = ((Oм)var2).getServer().getWorld(var5);
         if (var6 == null) {
            return;
         }

         var4.changeDimension(var6);
      }
   }
}
