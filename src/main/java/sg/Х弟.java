package sg;

import com.google.common.base.Function;
import com.google.common.base.Functions;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.Х弟.西;

public class Х弟 implements JsonSerializer, JsonDeserializer {
   Set roots;
   Map advancements = Maps.newHashMap();
   西 listener;
   Set nonRoots;
   static Logger LOGGER;

   public Iterable getRoots() {
      return this.roots;
   }

   public 6а getAdvancement(до var1) {
      return (6а)this.advancements.get(var1);
   }

   public void loadAdvancements(Map var1) {
      Function var2 = Functions.forMap(this.advancements, (6а)null);

      while (!var1.isEmpty()) {
         boolean var3 = false;
         Iterator var4 = var1.entrySet().iterator();

         while (var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            до var6 = (до)var5.getKey();
            6а$西 var7 = (6а$西)var5.getValue();
            if (var7.resolveParent(var2)) {
               6а var8 = var7.build(var6);
               this.advancements.put(var6, var8);
               var3 = true;
               var4.remove();
               if (var8.getParent() == null) {
                  this.roots.add(var8);
                  if (this.listener != null) {
                     this.listener.rootAdvancementAdded(var8);
                  }
               } else {
                  this.nonRoots.add(var8);
                  if (this.listener != null) {
                     this.listener.nonRootAdvancementAdded(var8);
                  }
               }
            }
         }

         if (!var3) {
            for (Entry var10 : var1.entrySet()) {
               LOGGER.error("Couldn't load advancement {}: {}", var10.getKey(), var10.getValue());
            }
            break;
         }
      }

      LOGGER.info("Loaded {} advancements", this.advancements.size());
   }

   public void clear() {
      this.advancements.clear();
      this.roots.clear();
      this.nonRoots.clear();
      if (this.listener != null) {
         this.listener.advancementsCleared();
      }
   }

   public void setListener(西 var1) {
      this.listener = var1;
      if (var1 != null) {
         for (6а var3 : this.roots) {
            var1.rootAdvancementAdded(var3);
         }

         for (6а var5 : this.nonRoots) {
            var1.nonRootAdvancementAdded(var5);
         }
      }
   }

   public Collection getAll() {
      return this.advancements.values();
   }

   public Х弟() {
      this.roots = Sets.newLinkedHashSet();
      this.nonRoots = Sets.newLinkedHashSet();
   }

   public static void Ъя() {
      LOGGER = LogManager.getLogger();
   }

   private void remove(6а var1) {
      for (6а var3 : var1.getChildren()) {
         this.remove(var3);
      }

      LOGGER.info("Forgot about advancement {}", var1.getId());
      this.advancements.remove(var1.getId());
      if (var1.getParent() == null) {
         this.roots.remove(var1);
         if (this.listener != null) {
            this.listener.rootAdvancementRemoved(var1);
         }
      } else {
         this.nonRoots.remove(var1);
         if (this.listener != null) {
            this.listener.nonRootAdvancementRemoved(var1);
         }
      }
   }

   public void removeAll(Set var1) {
      for (до var3 : var1) {
         6а var4 = (6а)this.advancements.get(var3);
         if (var4 == null) {
            LOGGER.warn("Told to remove advancement {} but I don't know what that is", var3);
         } else {
            this.remove(var4);
         }
      }
   }
}
