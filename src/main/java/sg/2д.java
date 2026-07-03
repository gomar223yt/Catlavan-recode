package sg;

public class 2д extends ф9 implements Ж弟 {
   static мж MINECART_DISPENSER_BEHAVIOR;
   Жъ minecartType;

   public static void ЙИ() {
      MINECART_DISPENSER_BEHAVIOR = new м西();
   }

   @Override
   public _8 onItemUse(西П var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      йщ var4 = var2.getBlockState(var3);
      if (!var4.isIn(Еи.RAILS)) {
         return _8.FAIL;
      } else {
         мЕ var5 = var1.getItem();
         if (!var2.isRemote) {
            ЯO var6 = var4.getBlock() instanceof гl ? (ЯO)var4.get(((гl)var4.getBlock()).getShapeProperty()) : ЯO.NORTH_SOUTH;
            double var7 = 0.0;
            if (var6.isAscending()) {
               var7 = 0.5;
            }

            Ьй var9 = Ьй.create(var2, (double)var3.getX() + 0.5, (double)var3.getY() + 0.0625 + var7, (double)var3.getZ() + 0.5, this.minecartType);
            if (var5.hasDisplayName()) {
               var9.setCustomName(var5.getDisplayName());
            }

            var2.addEntity(var9);
         }

         var5.shrink(1);
         return _8.func_233537_a_(var2.isRemote);
      }
   }

   public _д/* $VF was: 2д*/(Жъ var1, ф9$西 var2) {
      super(var2);
      this.minecartType = var1;
      О.registerDispenseBehavior(this, MINECART_DISPENSER_BEHAVIOR);
   }
}
