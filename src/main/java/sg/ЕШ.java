package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ЕШ implements еЦ {
   Queue pendingTickListEntriesThisTick;
   Set pendingTickListEntriesHashSet = Sets.newHashSet();
   TreeSet pendingTickListEntriesTreeSet = Sets.newTreeSet(Ъl.func_223192_a());
   List entriesRunThisTick;
   Predicate filter;
   Function serializer;
   Oм world;
   Consumer tickFunction;

   private List getEntries(List var1, Collection var2, сЮ var3, boolean var4) {
      Iterator var5 = var2.iterator();

      while (var5.hasNext()) {
         Ъl var6 = (Ъl)var5.next();
         цМ var7 = var6.position;
         if (var7.getX() >= var3.minX && var7.getX() < var3.maxX && var7.getZ() >= var3.minZ && var7.getZ() < var3.maxZ) {
            if (var4) {
               var5.remove();
            }

            if (var1 == null) {
               var1 = Lists.newArrayList();
            }

            var1.add(var6);
         }
      }

      return (List)var1;
   }

   @Override
   public boolean isTickPending(цМ var1, Object var2) {
      return this.pendingTickListEntriesThisTick.contains(new Ъl(var1, var2));
   }

   @Override
   public boolean isTickScheduled(цМ var1, Object var2) {
      return this.pendingTickListEntriesHashSet.contains(new Ъl(var1, var2));
   }

   public void copyTicks(сЮ var1, цМ var2) {
      for (Ъl var4 : this.getPending(var1, false, false)) {
         if (var1.isVecInside(var4.position)) {
            цМ var5 = var4.position.add(var2);
            Object var6 = var4.getTarget();
            this.addEntry(new Ъl(var5, var6, var4.field_235017_b_, var4.priority));
         }
      }
   }

   public int func_225420_a() {
      return this.pendingTickListEntriesHashSet.size();
   }

   public ЕШ(Oм var1, Predicate var2, Function var3, Consumer var4) {
      this.pendingTickListEntriesThisTick = Queues.newArrayDeque();
      this.entriesRunThisTick = Lists.newArrayList();
      this.filter = var2;
      this.serializer = var3;
      this.world = var1;
      this.tickFunction = var4;
   }

   private void addEntry(Ъl var1) {
      if (!this.pendingTickListEntriesHashSet.contains(var1)) {
         this.pendingTickListEntriesHashSet.add(var1);
         this.pendingTickListEntriesTreeSet.add(var1);
      }
   }

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3, 7я var4) {
      if (!this.filter.test(var2)) {
         this.addEntry(new Ъl(var1, var2, (long)var3 + this.world.getGameTime(), var4));
      }
   }

   public List getPending(сЮ var1, boolean var2, boolean var3) {
      List var4 = this.getEntries((List)null, this.pendingTickListEntriesTreeSet, var1, var2);
      if (var2 && var4 != null) {
         this.pendingTickListEntriesHashSet.removeAll(var4);
      }

      var4 = this.getEntries(var4, this.pendingTickListEntriesThisTick, var1, var2);
      if (!var3) {
         var4 = this.getEntries(var4, this.entriesRunThisTick, var1, var2);
      }

      return var4 == null ? Collections.emptyList() : var4;
   }

   public List getPending(ъС var1, boolean var2, boolean var3) {
      int var4 = (var1.x << 4) - 2;
      int var5 = var4 + 16 + 2;
      int var6 = (var1.z << 4) - 2;
      int var7 = var6 + 16 + 2;
      return this.getPending(new сЮ(var4, 0, var6, var5, 256, var7), var2, var3);
   }

   public void tick() {
      int var1 = this.pendingTickListEntriesTreeSet.size();
      if (var1 != this.pendingTickListEntriesHashSet.size()) {
         throw new IllegalStateException("TickNextTick list out of synch");
      } else {
         if (var1 > 65536) {
            var1 = 65536;
         }

         л必 var2 = this.world.getChunkProvider();
         Iterator var3 = this.pendingTickListEntriesTreeSet.iterator();
         this.world.getProfiler().startSection("cleaning");

         while (var1 > 0 && var3.hasNext()) {
            Ъl var4 = (Ъl)var3.next();
            if (var4.field_235017_b_ > this.world.getGameTime()) {
               break;
            }

            if (var2.canTick(var4.position)) {
               var3.remove();
               this.pendingTickListEntriesHashSet.remove(var4);
               this.pendingTickListEntriesThisTick.add(var4);
               var1--;
            }
         }

         this.world.getProfiler().endStartSection("ticking");

         Ъl var8;
         while ((var8 = (Ъl)this.pendingTickListEntriesThisTick.poll()) != null) {
            if (var2.canTick(var8.position)) {
               this.entriesRunThisTick.add(var8);
               this.tickFunction.accept(var8);
            } else {
               this.scheduleTick(var8.position, var8.getTarget(), 0);
            }
         }

         this.world.getProfiler().endSection();
         this.entriesRunThisTick.clear();
         this.pendingTickListEntriesThisTick.clear();
      }
   }

   public Мк func_219503_a(ъС var1) {
      List var2 = this.getPending(var1, false, true);
      return func_219502_a(this.serializer, var2, this.world.getGameTime());
   }

   private static Мк func_219502_a(Function var0, Iterable var1, long var2) {
      Мк var4 = new Мк();

      for (Ъl var6 : var1) {
         ЛЛ var7 = new ЛЛ();
         var7.putString("i", ((до)var0.apply(var6.getTarget())).toString());
         var7.putInt("x", var6.position.getX());
         var7.putInt("y", var6.position.getY());
         var7.putInt("z", var6.position.getZ());
         var7.putInt("t", (int)(var6.field_235017_b_ - var2));
         var7.putInt("p", var6.priority.getPriority());
         var4.add(var7);
      }

      return var4;
   }
}
