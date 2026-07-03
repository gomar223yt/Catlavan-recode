package sg;

import java.util.List;

public class Яр extends ф9 implements Ж弟 {
   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      var2.setActiveHand(var3);
      return ащ.resultConsume(var4);
   }

   @Override
   public boolean getIsRepairable(мЕ var1, мЕ var2) {
      return П_.PLANKS.contains(var2.getItem()) || super.getIsRepairable(var1, var2);
   }

   @Override
   public int getUseDuration(мЕ var1) {
      return 72000;
   }

   @Override
   public 0Щ getUseAction(мЕ var1) {
      return 0Щ.BLOCK;
   }

   public static лЗ getColor(мЕ var0) {
      return лЗ.byId(var0.getOrCreateChildTag("BlockEntityTag").getInt("Base"));
   }

   public Яр(ф9$西 var1) {
      super(var1);
      О.registerDispenseBehavior(this, _Ь.DISPENSER_BEHAVIOR);
   }

   @Override
   public void addInformation(мЕ var1, Вг var2, List var3, Яа var4) {
      弟Е.appendHoverTextFromTileEntityTag(var1, var3);
   }

   @Override
   public String getTranslationKey(мЕ var1) {
      return var1.getChildTag("BlockEntityTag") != null ? this.getTranslationKey() + "." + getColor(var1).getTranslationKey() : super.getTranslationKey(var1);
   }
}
