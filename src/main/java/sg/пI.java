package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.util.Supplier;

public class пI implements Йу, AutoCloseable, яб {
   List resourcePacks;
   ЩС type;
   Set resourceNamespaces;
   Map namespaceResourceManagers = Maps.newHashMap();
   static Logger LOGGER;
   List initTaskQueue;
   List reloadListeners = Lists.newArrayList();

   public void addResourcePack(Ж诶 var1) {
      this.resourcePacks.add(var1);

      for (String var3 : var1.getResourceNamespaces(this.type)) {
         this.resourceNamespaces.add(var3);
         иИ var4 = (иИ)this.namespaceResourceManagers.get(var3);
         if (var4 == null) {
            var4 = new иИ(this.type, var3);
            this.namespaceResourceManagers.put(var3, var4);
         }

         var4.addResourcePack(var1);
      }
   }

   @Override
   public Set getResourceNamespaces() {
      return this.resourceNamespaces;
   }

   @Override
   public void close() {
      this.clearResourceNamespaces();
   }

   @Override
   public Stream getResourcePackStream() {
      return this.resourcePacks.stream();
   }

   @Override
   public List getAllResources(до var1) {
      Йу var2 = (Йу)this.namespaceResourceManagers.get(var1.getNamespace());
      if (var2 != null) {
         return var2.getAllResources(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   protected в1 initializeAsyncReloader(Executor var1, Executor var2, List var3, CompletableFuture var4) {
      Object var5;
      if (LOGGER.isDebugEnabled()) {
         var5 = new БШ(this, Lists.newArrayList(var3), var1, var2, var4);
      } else {
         var5 = сР.create(this, Lists.newArrayList(var3), var1, var2, var4);
      }

      this.initTaskQueue.clear();
      return (в1)var5;
   }

   @Override
   public Collection getAllResourceLocations(String var1, Predicate var2) {
      HashSet var3 = Sets.newHashSet();

      for (иИ var5 : this.namespaceResourceManagers.values()) {
         var3.addAll(var5.getAllResourceLocations(var1, var2));
      }

      ArrayList var6 = Lists.newArrayList(var3);
      Collections.sort(var6);
      return var6;
   }

   public static void Ч2() {
      LOGGER = LogManager.getLogger();
   }

   public пI(ЩС var1) {
      this.initTaskQueue = Lists.newArrayList();
      this.resourceNamespaces = Sets.newLinkedHashSet();
      this.resourcePacks = Lists.newArrayList();
      this.type = var1;
   }

   public void addReloadListener(ОI var1) {
      this.reloadListeners.add(var1);
      this.initTaskQueue.add(var1);
   }

   @Override
   public Ьо getResource(до var1) {
      Йу var2 = (Йу)this.namespaceResourceManagers.get(var1.getNamespace());
      if (var2 != null) {
         return var2.getResource(var1);
      } else {
         throw new FileNotFoundException(var1.toString());
      }
   }

   @Override
   public boolean hasResource(до var1) {
      Йу var2 = (Йу)this.namespaceResourceManagers.get(var1.getNamespace());
      return var2 != null ? var2.hasResource(var1) : false;
   }

   private void clearResourceNamespaces() {
      this.namespaceResourceManagers.clear();
      this.resourceNamespaces.clear();
      this.resourcePacks.forEach(Ж诶::close);
      this.resourcePacks.clear();
   }

   public в1 reloadResources(Executor var1, Executor var2, CompletableFuture var3, List var4) {
      this.clearResourceNamespaces();
      LOGGER.info("Reloading ResourceManager: {}", new Supplier[]{() -> var4.stream().map(Ж诶::getName).collect(Collectors.joining(", "))});

      for (Ж诶 var6 : var4) {
         this.addResourcePack(var6);
      }

      return this.initializeAsyncReloader(var1, var2, this.reloadListeners, var3);
   }
}
