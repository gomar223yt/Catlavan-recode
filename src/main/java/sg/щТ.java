package sg;

import java.util.Collection;

public class щТ extends ф9 implements Ж弟 {
   @Override
   public boolean hasEffect(мЕ var1) {
      return true;
   }

   private static String func_195957_a(йщ var0, ЩФ var1) {
      return var1.getName(var0.get(var1));
   }

   private void handleClick(М3 var1, йщ var2, 西Б var3, цМ var4, boolean var5, мЕ var6) {
      if (var1.canUseCommandBlock()) {
         Лм var7 = var2.getBlock();
         4ч var8 = var7.getStateContainer();
         Collection var9 = var8.getProperties();
         String var10 = 2У.BLOCK.getKey(var7).toString();
         if (var9.isEmpty()) {
            sendMessage(var1, new йа(this.getTranslationKey() + ".empty", var10));
         } else {
            ЛЛ var11 = var6.getOrCreateChildTag("DebugProperty");
            String var12 = var11.getString(var10);
            ЩФ var13 = var8.getProperty(var12);
            if (var5) {
               if (var13 == null) {
                  var13 = (ЩФ)var9.iterator().next();
               }

               йщ var14 = cycleProperty(var2, var13, var1.isSecondaryUseActive());
               var3.setBlockState(var4, var14, 18);
               sendMessage(var1, new йа(this.getTranslationKey() + ".update", var13.getName(), func_195957_a(var14, var13)));
            } else {
               var13 = (ЩФ)getAdjacentValue(var9, var13, var1.isSecondaryUseActive());
               String var16 = var13.getName();
               var11.putString(var10, var16);
               sendMessage(var1, new йа(this.getTranslationKey() + ".select", var16, func_195957_a(var2, var13)));
            }
         }
      }
   }

   public щТ(ф9$西 var1) {
      super(var1);
   }

   private static void sendMessage(М3 var0, щЖ var1) {
      ((ГЕ)var0).func_241151_a_(var1, ОО.GAME_INFO, 诶У.DUMMY_UUID);
   }

   private static Object getAdjacentValue(Iterable var0, Object var1, boolean var2) {
      return var2 ? 诶У.getElementBefore(var0, var1) : 诶У.getElementAfter(var0, var1);
   }

   @Override
   public boolean canPlayerBreakBlockWhileHolding(йщ var1, Вг var2, цМ var3, М3 var4) {
      if (!var2.isRemote) {
         this.handleClick(var4, var1, var2, var3, false, var4.getHeldItem(ф.MAIN_HAND));
      }

      return false;
   }

   private static йщ cycleProperty(йщ var0, ЩФ var1, boolean var2) {
      return (йщ)var0.with(var1, (Comparable)getAdjacentValue(var1.getAllowedValues(), var0.get(var1), var2));
   }

   @Override
   public _8 onItemUse(西П var1) {
      М3 var2 = var1.getPlayer();
      Вг var3 = var1.getWorld();
      if (!var3.isRemote && var2 != null) {
         цМ var4 = var1.getPos();
         this.handleClick(var2, var3.getBlockState(var4), var3, var4, true, var1.getItem());
      }

      return _8.func_233537_a_(var3.isRemote);
   }
}
