package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import sg.эБ.西;

public class эБ {
   List tickFunctions;
   static до TICK_TAG_ID;
   boolean loadFunctionsRun;
   ОЮ server;
   boolean isExecuting;
   ArrayDeque commandQueue = new ArrayDeque();
   List commandChain = Lists.newArrayList();
   ч8 reloader;
   static до LOAD_TAG_ID;

   private void clearAndResetTickFunctions(ч8 var1) {
      this.tickFunctions.clear();
      this.tickFunctions.addAll(var1.func_240942_b_().getTagByID(TICK_TAG_ID).getAllElements());
      this.loadFunctionsRun = true;
   }

   public int getMaxCommandChainLength() {
      return this.server.getGameRules().getInt(вЯ.MAX_COMMAND_CHAIN_LENGTH);
   }

   public int execute(тЖ var1, Эп var2) {
      int var3 = this.getMaxCommandChainLength();
      if (this.isExecuting) {
         if (this.commandQueue.size() + this.commandChain.size() < var3) {
            this.commandChain.add(new 西(this, var2, new sg.тЖ.ф(var1)));
         }

         return 0;
      } else {
         this.isExecuting = true;
         int var4 = 0;
         sg.тЖ.Л[] var5 = var1.getEntries();

         for (int var6 = var5.length - 1; var6 >= 0; var6--) {
            this.commandQueue.push(new 西(this, var2, var5[var6]));
         }

         while (!this.commandQueue.isEmpty()) {
            西 var9 = (西)this.commandQueue.removeFirst();
            this.server.getProfiler().startSection(var9::toString);
            var9.execute(this.commandQueue, var3);
            if (!this.commandChain.isEmpty()) {
               Lists.reverse(this.commandChain).forEach(this.commandQueue::addFirst);
               this.commandChain.clear();
            }

            this.server.getProfiler().endSection();
            if (++var4 >= var3) {
               this.commandQueue.clear();
               this.commandChain.clear();
               this.isExecuting = false;
               return var4;
            }
         }

         this.commandQueue.clear();
         this.commandChain.clear();
         this.isExecuting = false;
         return var4;
      }
   }

   private void executeAndProfile(Collection var1, до var2) {
      this.server.getProfiler().startSection(var2::toString);

      for (тЖ var4 : var1) {
         this.execute(var4, this.getCommandSource());
      }

      this.server.getProfiler().endSection();
   }

   public void tick() {
      this.executeAndProfile(this.tickFunctions, TICK_TAG_ID);
      if (this.loadFunctionsRun) {
         this.loadFunctionsRun = false;
         List var1 = this.reloader.func_240942_b_().getTagByID(LOAD_TAG_ID).getAllElements();
         this.executeAndProfile(var1, LOAD_TAG_ID);
      }
   }

   public Optional get(до var1) {
      return this.reloader.func_240940_a_(var1);
   }

   public CommandDispatcher getCommandDispatcher() {
      return this.server.getCommandManager().getDispatcher();
   }

   public Эп getCommandSource() {
      return this.server.getCommandSource().withPermissionLevel(2).withFeedbackDisabled();
   }

   public эБ(ОЮ var1, ч8 var2) {
      this.tickFunctions = Lists.newArrayList();
      this.server = var1;
      this.reloader = var2;
      this.clearAndResetTickFunctions(var2);
   }

   public Iterable getFunctionTagIdentifiers() {
      return this.reloader.func_240942_b_().getRegisteredTags();
   }

   public static void цА() {
      TICK_TAG_ID = new до("tick");
      LOAD_TAG_ID = new до("load");
   }

   public void setFunctionReloader(ч8 var1) {
      this.reloader = var1;
      this.clearAndResetTickFunctions(var1);
   }

   public еъ getFunctionTag(до var1) {
      return this.reloader.func_240943_b_(var1);
   }

   public Iterable getFunctionIdentifiers() {
      return this.reloader.func_240931_a_().keySet();
   }
}
