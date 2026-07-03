package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ЧР implements еЦ {
   @Override
   public boolean isTickScheduled(цМ var1, Object var2) {
      return false;
   }

   private ЧР(Function var1, List var2) {
      this.ticks = var2;
      this.toId = var1;
   }

   public void func_234855_a_(еЦ var1) {
      this.ticks.forEach(var1x -> var1.scheduleTick(var1x.field_234858_a_, var1x.field_234861_d_, var1x.field_234859_b_, var1x.field_234860_c_));
   }

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3, 7я var4) {
      this.ticks.add(new ЫБ(var2, var1, var3, var4));
   }

   public Мк func_234857_b_() {
      Мк var1 = new Мк();

      for (ЫБ var3 : this.ticks) {
         ЛЛ var4 = new ЛЛ();
         var4.putString("i", ((до)this.toId.apply(var3.field_234861_d_)).toString());
         var4.putInt("x", var3.field_234858_a_.getX());
         var4.putInt("y", var3.field_234858_a_.getY());
         var4.putInt("z", var3.field_234858_a_.getZ());
         var4.putInt("t", var3.field_234859_b_);
         var4.putInt("p", var3.field_234860_c_.getPriority());
         var1.add(var4);
      }

      return var1;
   }

   @Override
   public boolean isTickPending(цМ var1, Object var2) {
      return false;
   }

   public static ЧР create(Мк var0, Function var1, Function var2) {
      ArrayList var3 = Lists.newArrayList();

      for (int var4 = 0; var4 < var0.size(); var4++) {
         ЛЛ var5 = var0.getCompound(var4);
         Object var6 = var2.apply(new до(var5.getString("i")));
         if (var6 != null) {
            цМ var7 = new цМ(var5.getInt("x"), var5.getInt("y"), var5.getInt("z"));
            var3.add(new ЫБ(var6, var7, var5.getInt("t"), 7я.getPriority(var5.getInt("p"))));
         }
      }

      return new ЧР(var1, var3);
   }

   public ЧР(Function var1, List var2, long var3) {
      this(
         var1,
         var2.stream()
            .map(var2x -> new ЫБ(var2x.getTarget(), var2x.position, (int)(var2x.field_235017_b_ - var3), var2x.priority))
            .collect(Collectors.toList())
      );
   }
}
