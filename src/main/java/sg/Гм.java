package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.Supplier;

public class Гм extends Щы implements Supplier {
   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.SECONDARY_JOB_SITE);
   }

   protected void update(Oм var1, йИ var2) {
      мд var3 = var1.getDimensionKey();
      цМ var4 = var2.getPosition();
      ArrayList var5 = Lists.newArrayList();
      byte var6 = 4;

      for (int var7 = -4; var7 <= 4; var7++) {
         for (int var8 = -2; var8 <= 2; var8++) {
            for (int var9 = -4; var9 <= 4; var9++) {
               цМ var10 = var4.add(var7, var8, var9);
               if (var2.getVillagerData().getProfession().getRelatedWorldBlocks().contains(var1.getBlockState(var10).getBlock())) {
                  var5.add(ъ5.getPosition(var3, var10));
               }
            }
         }
      }

      ЭО var11 = var2.getBrain();
      if (!var5.isEmpty()) {
         var11.setMemory(кы.SECONDARY_JOB_SITE, var5);
      } else {
         var11.removeMemory(кы.SECONDARY_JOB_SITE);
      }
   }

   public Гм() {
      super(40);
   }
}
