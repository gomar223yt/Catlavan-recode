package sg;

abstract class ЙЭ extends ыц implements 1р {
   Жы mineShaftType;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected йщ getFenceBlock() {
      switch (цЛ.$SwitchMap$net$minecraft$world$gen$feature$structure$MineshaftStructure$Type[this.mineShaftType.ordinal()]) {
         case 1:
         default:
            return Рщ.OAK_FENCE.getDefaultState();
         case 2:
            return Рщ.DARK_OAK_FENCE.getDefaultState();
      }
   }

   protected boolean isSupportingBox(O0 var1, сЮ var2, int var3, int var4, int var5, int var6) {
      for (int var7 = var3; var7 <= var4; var7++) {
         if (this.getBlockStateFromPos(var1, var7, var5 + 1, var6, var2).isAir()) {
            return false;
         }
      }

      return true;
   }

   public ЙЭ(1р var1, int var2, Жы var3) {
      super(var1, var2);
      this.mineShaftType = var3;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      var1.putInt("MST", this.mineShaftType.ordinal());
   }

   public ЙЭ(1р var1, ЛЛ var2) {
      super(var1, var2);
      this.mineShaftType = Жы.byId(var2.getInt("MST"));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected йщ getPlanksBlock() {
      switch (цЛ.$SwitchMap$net$minecraft$world$gen$feature$structure$MineshaftStructure$Type[this.mineShaftType.ordinal()]) {
         case 1:
         default:
            return Рщ.OAK_PLANKS.getDefaultState();
         case 2:
            return Рщ.DARK_OAK_PLANKS.getDefaultState();
      }
   }
}
