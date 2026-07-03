package sg;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class ЗЦ implements AutoCloseable {
   яб resourceManager = new пI(ЩС.SERVER_DATA);
   фП recipeManager = new фП();
   _з tagManager = new _з();
   Зl lootPredicateManager = new Зl();
   Эк lootTableManager = new Эк(this.lootPredicateManager);
   3В advancementManager = new 3В(this.lootPredicateManager);
   Ез commands;
   ч8 functionReloader;
   static CompletableFuture field_240951_a_;

   public void updateTags() {
      this.tagManager.getTagCollectionSupplier().updateTags();
   }

   public static void Ъы() {
      field_240951_a_ = CompletableFuture.completedFuture(фг.INSTANCE);
   }

   public 3В getAdvancementManager() {
      return this.advancementManager;
   }

   public static CompletableFuture func_240961_a_(List var0, Ез$西 var1, int var2, Executor var3, Executor var4) {
      ЗЦ var5 = new ЗЦ(var1, var2);
      CompletableFuture var6 = var5.resourceManager.reloadResourcesAndThen(var3, var4, var0, field_240951_a_);
      return var6.whenComplete((var1x, var2x) -> {
         if (var2x != null) {
            var5.close();
         }
      }).thenApply(var1x -> var5);
   }

   public ЗЦ(Ез$西 var1, int var2) {
      this.commands = new Ез(var1);
      this.functionReloader = new ч8(var2, this.commands.getDispatcher());
      this.resourceManager.addReloadListener(this.tagManager);
      this.resourceManager.addReloadListener(this.lootPredicateManager);
      this.resourceManager.addReloadListener(this.recipeManager);
      this.resourceManager.addReloadListener(this.lootTableManager);
      this.resourceManager.addReloadListener(this.functionReloader);
      this.resourceManager.addReloadListener(this.advancementManager);
   }

   public Йу getResourceManager() {
      return this.resourceManager;
   }

   public фП getRecipeManager() {
      return this.recipeManager;
   }

   @Override
   public void close() {
      this.resourceManager.close();
   }

   public ца func_244358_d() {
      return this.tagManager.getTagCollectionSupplier();
   }

   public ч8 getFunctionReloader() {
      return this.functionReloader;
   }

   public Эк getLootTableManager() {
      return this.lootTableManager;
   }

   public Зl getLootPredicateManager() {
      return this.lootPredicateManager;
   }

   public Ез getCommandManager() {
      return this.commands;
   }
}
