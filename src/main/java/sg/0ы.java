package sg;

import com.google.common.collect.Lists;
import java.util.LinkedList;

public class 0ы extends Лм implements Ж弟 {
   private boolean absorb(Вг var1, цМ var2) {
      LinkedList var3 = Lists.newLinkedList();
      var3.add(new ШЦ(var2, 0));
      int var4 = 0;

      while (!var3.isEmpty()) {
         ШЦ var5 = (ШЦ)var3.poll();
         цМ var6 = (цМ)var5.getA();
         int var7 = (Integer)var5.getB();

         for (弟l var11 : 弟l.values()) {
            цМ var12 = var6.offset(var11);
            йщ var13 = var1.getBlockState(var12);
            Сй var14 = var1.getFluidState(var12);
            щЩ var15 = var13.getMaterial();
            if (var14.isTagged(оI.WATER)) {
               if (var13.getBlock() instanceof 6ь && ((6ь)var13.getBlock()).pickupFluid(var1, var12, var13) != яЙ.EMPTY) {
                  var4++;
                  if (var7 < 6) {
                     var3.add(new ШЦ(var12, var7 + 1));
                  }
               } else if (var13.getBlock() instanceof 63) {
                  var1.setBlockState(var12, Рщ.AIR.getDefaultState(), 3);
                  var4++;
                  if (var7 < 6) {
                     var3.add(new ШЦ(var12, var7 + 1));
                  }
               } else if (var15 == щЩ.OCEAN_PLANT || var15 == щЩ.SEA_GRASS) {
                  ев var16 = var13.getBlock().isTileEntityProvider() ? var1.getTileEntity(var12) : null;
                  spawnDrops(var13, var1, var12, var16);
                  var1.setBlockState(var12, Рщ.AIR.getDefaultState(), 3);
                  var4++;
                  if (var7 < 6) {
                     var3.add(new ШЦ(var12, var7 + 1));
                  }
               }
            }
         }

         if (var4 > 64) {
            break;
         }
      }

      return var4 > 0;
   }

   protected void tryAbsorb(Вг var1, цМ var2) {
      if (this.absorb(var1, var2)) {
         var1.setBlockState(var2, Рщ.WET_SPONGE.getDefaultState(), 2);
         var1.playEvent(2001, var2, Лм.getStateId(Рщ.WATER.getDefaultState()));
      }
   }

   protected _ы/* $VF was: 0ы*/(щя$ф var1) {
      super(var1);
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      this.tryAbsorb(var2, var3);
      super.neighborChanged(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         this.tryAbsorb(var2, var3);
      }
   }
}
