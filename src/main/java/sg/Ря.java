package sg;

import catlavan.util.SetIntersectionUtil;
import com.google.common.collect.Sets;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ря implements Consumer {
   EnumSet disabledFlags;
   Supplier profiler;
   Set goals;
   Map flagGoals = new EnumMap<>(др$西.class);
   static вм DUMMY;
   Logger LOGGER;
   int tickRate;

   private static boolean allPreemptedBy(вм var0, EnumSet var1, Map var2) {
      if (var1.isEmpty()) {
         return true;
      } else {
         for (др$西 var4 : var1) {
            вм var5 = var2.getOrDefault(var4, DUMMY);
            if (!var5.isPreemptedBy(var0)) {
               return false;
            }
         }

         return true;
      }
   }

   public void removeGoal(др var1) {
      this.goals.stream().filter(var1x -> var1x.getGoal() == var1).filter(вм::isRunning).forEach(вм::resetTask);
      this.goals.removeIf(var1x -> var1x.getGoal() == var1);
   }

   public Stream getRunningGoals() {
      return this.goals.stream().filter(вм::isRunning);
   }

   public static void жЯ() {
      LOGGER = LogManager.getLogger();
      DUMMY = new Ря$西(Integer.MAX_VALUE, new Ря$ф());
   }

   public void setFlag(др$西 var1, boolean var2) {
      if (var2) {
         this.enableFlag(var1);
      } else {
         this.disableFlag(var1);
      }
   }

   private static void resetTasks(вм var0, EnumSet var1, Map var2) {
      if (!var1.isEmpty()) {
         for (др$西 var4 : var1) {
            вм var5 = var2.getOrDefault(var4, DUMMY);
            var5.resetTask();
            var2.put(var4, var0);
         }
      }
   }

   public Ря(Supplier var1) {
      this.goals = Sets.newLinkedHashSet();
      this.disabledFlags = EnumSet.noneOf(др$西.class);
      this.tickRate = 3;
      this.profiler = var1;
   }

   public void disableFlag(др$西 var1) {
      this.disabledFlags.add(var1);
   }

   public void tick() {
      Эъ var1 = (Эъ)this.profiler.get();
      var1.startSection("goalCleanup");
      if (this.goals.size() > 0) {
         for (вм var3 : this.goals) {
            if (var3.isRunning()
               && (!var3.isRunning() || SetIntersectionUtil.hasIntersection(var3.getMutexFlags(), this.disabledFlags) || !var3.shouldContinueExecuting())) {
               var3.resetTask();
            }
         }
      }

      if (this.flagGoals.size() > 0) {
         this.flagGoals.forEach((var1x, var2) -> {
            if (!var2.isRunning()) {
               this.flagGoals.remove(var1x);
            }
         });
      }

      var1.endSection();
      var1.startSection("goalUpdate");
      if (this.goals.size() > 0) {
         for (вм var6 : this.goals) {
            if (!var6.isRunning()
               && SetIntersectionUtil.isDisjoint(var6.getMutexFlags(), this.disabledFlags)
               && allPreemptedBy(var6, var6.getMutexFlags(), this.flagGoals)
               && var6.shouldExecute()) {
               resetTasks(var6, var6.getMutexFlags(), this.flagGoals);
               var6.startExecuting();
            }
         }
      }

      var1.endSection();
      var1.startSection("goalTick");
      if (this.goals.size() > 0) {
         for (вм var7 : this.goals) {
            if (var7.isRunning()) {
               var7.tick();
            }
         }
      }

      var1.endSection();
   }

   public void enableFlag(др$西 var1) {
      this.disabledFlags.remove(var1);
   }

   public void addGoal(int var1, др var2) {
      this.goals.add(new вм(var1, var2));
   }
}
