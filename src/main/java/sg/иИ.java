package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class иИ implements Йу {
   List resourcePacks = Lists.newArrayList();
   ЩС type;
   String namespace;
   static Logger LOGGER;

   public void addResourcePack(Ж诶 var1) {
      this.resourcePacks.add(var1);
   }

   private void checkResourcePath(до var1) {
      if (!this.func_219541_f(var1)) {
         throw new IOException("Invalid relative path to resource: " + var1);
      }
   }

   public иИ(ЩС var1, String var2) {
      this.type = var1;
      this.namespace = var2;
   }

   private boolean func_219541_f(до var1) {
      return !var1.getPath().contains("..");
   }

   protected InputStream getInputStream(до var1, Ж诶 var2) {
      InputStream var3 = var2.getResourceStream(this.type, var1);
      return (InputStream)(LOGGER.isDebugEnabled() ? new оП(var3, var1, var2.getName()) : var3);
   }

   @Override
   public Ьо getResource(до var1) {
      this.checkResourcePath(var1);
      Ж诶 var2 = null;
      до var3 = getLocationMcmeta(var1);

      for (int var4 = this.resourcePacks.size() - 1; var4 >= 0; var4--) {
         Ж诶 var5 = (Ж诶)this.resourcePacks.get(var4);
         if (var2 == null && var5.resourceExists(this.type, var3)) {
            var2 = var5;
         }

         if (var5.resourceExists(this.type, var1)) {
            InputStream var6 = null;
            if (var2 != null) {
               var6 = this.getInputStream(var3, var2);
            }

            return new кИ(var5.getName(), var1, this.getInputStream(var1, var5), var6);
         }
      }

      throw new FileNotFoundException(var1.toString());
   }

   @Override
   public Collection getAllResourceLocations(String var1, Predicate var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Ж诶 var5 : this.resourcePacks) {
         var3.addAll(var5.getAllResourceLocations(this.type, this.namespace, var1, Integer.MAX_VALUE, var2));
      }

      Collections.sort(var3);
      return var3;
   }

   @Override
   public List getAllResources(до var1) {
      this.checkResourcePath(var1);
      ArrayList var2 = Lists.newArrayList();
      до var3 = getLocationMcmeta(var1);

      for (Ж诶 var5 : this.resourcePacks) {
         if (var5.resourceExists(this.type, var1)) {
            InputStream var6 = var5.resourceExists(this.type, var3) ? this.getInputStream(var3, var5) : null;
            var2.add(new кИ(var5.getName(), var1, this.getInputStream(var1, var5), var6));
         }
      }

      if (var2.isEmpty()) {
         throw new FileNotFoundException(var1.toString());
      } else {
         return var2;
      }
   }

   static до getLocationMcmeta(до var0) {
      return new до(var0.getNamespace(), var0.getPath() + ".mcmeta");
   }

   @Override
   public Set getResourceNamespaces() {
      return ImmutableSet.of(this.namespace);
   }

   @Override
   public boolean hasResource(до var1) {
      if (!this.func_219541_f(var1)) {
         return false;
      } else {
         for (int var2 = this.resourcePacks.size() - 1; var2 >= 0; var2--) {
            Ж诶 var3 = (Ж诶)this.resourcePacks.get(var2);
            if (var3.resourceExists(this.type, var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static void ЗП() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public Stream getResourcePackStream() {
      return this.resourcePacks.stream();
   }
}
