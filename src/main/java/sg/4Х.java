package sg;

import it.unimi.dsi.fastutil.shorts.ShortList;
import it.unimi.dsi.fastutil.shorts.ShortListIterator;
import java.util.function.Function;
import java.util.function.Predicate;

public class 4Х implements еЦ {
   ShortList[] packedPositions = new ShortList[16];
   ъС pos;
   Predicate filter;

   @Override
   public boolean isTickPending(цМ var1, Object var2) {
      return false;
   }

   public void postProcess(еЦ var1, Function var2) {
      for (int var3 = 0; var3 < this.packedPositions.length; var3++) {
         if (this.packedPositions[var3] != null) {
            ShortListIterator var4 = this.packedPositions[var3].iterator();

            while (var4.hasNext()) {
               Short var5 = (Short)var4.next();
               цМ var6 = ьI.unpackToWorld(var5, var3, this.pos);
               var1.scheduleTick(var6, var2.apply(var6), 0);
            }

            this.packedPositions[var3].clear();
         }
      }
   }

   @Override
   public boolean isTickScheduled(цМ var1, Object var2) {
      return false;
   }

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3, 7я var4) {
      чы.getList(this.packedPositions, var1.getY() >> 4).add(ьI.packToLocal(var1));
   }

   public _Х/* $VF was: 4Х*/(Predicate var1, ъС var2, Мк var3) {
      this.filter = var1;
      this.pos = var2;

      for (int var4 = 0; var4 < var3.size(); var4++) {
         Мк var5 = var3.getList(var4);

         for (int var6 = 0; var6 < var5.size(); var6++) {
            чы.getList(this.packedPositions, var4).add(var5.getShort(var6));
         }
      }
   }

   public _Х/* $VF was: 4Х*/(Predicate var1, ъС var2) {
      this(var1, var2, new Мк());
   }

   public Мк write() {
      return Ещ.toNbt(this.packedPositions);
   }
}
