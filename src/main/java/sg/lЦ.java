package sg;

import catlavan.util.BiomeRegistry;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lЦ {
   boolean dirty;
   ReadWriteLock lock;
   Map entries = Maps.newHashMap();
   boolean empty;
   1У spawnBiome;
   цМ spawnPosition;
   ЪЮ entity;
   static Logger LOGGER;
   static Map NEXT_ID_MAP;

   public List getDirty() {
      ArrayList var1 = null;
      if (this.dirty) {
         this.lock.readLock().lock();

         for (lЦ$西 var3 : this.entries.values()) {
            if (var3.isDirty()) {
               var3.setDirty(false);
               if (var1 == null) {
                  var1 = Lists.newArrayList();
               }

               var1.add(var3.copy());
            }
         }

         this.lock.readLock().unlock();
      }

      this.dirty = false;
      return var1;
   }

   public static List readEntries(6д var0) {
      ArrayList var1 = null;

      short var2;
      while ((var2 = var0.readUnsignedByte()) != 255) {
         if (var1 == null) {
            var1 = Lists.newArrayList();
         }

         int var3 = var0.readVarInt();
         Чм var4 = КМ.getSerializer(var3);
         if (var4 == null) {
            throw new DecoderException("Unknown serializer type " + var3);
         }

         var1.add(makeDataEntry(var0, var2, var4));
      }

      return var1;
   }

   public List getAll() {
      ArrayList var1 = null;
      this.lock.readLock().lock();

      for (lЦ$西 var3 : this.entries.values()) {
         if (var1 == null) {
            var1 = Lists.newArrayList();
         }

         var1.add(var3.copy());
      }

      this.lock.readLock().unlock();
      return var1;
   }

   public void register(чщ var1, Object var2) {
      int var3 = var1.getId();
      if (var3 > 254) {
         throw new IllegalArgumentException("Data value id is too big with " + var3 + "! (Max is 254)");
      } else if (this.entries.containsKey(var3)) {
         throw new IllegalArgumentException("Duplicate id value for " + var3 + "!");
      } else if (КМ.getSerializerId(var1.getSerializer()) < 0) {
         throw new IllegalArgumentException("Unregistered serializer " + var1.getSerializer() + " for " + var3 + "!");
      } else {
         this.setEntry(var1, var2);
      }
   }

   public lЦ(ЪЮ var1) {
      this.lock = new ReentrantReadWriteLock();
      this.empty = true;
      this.spawnBiome = BiomeRegistry.defaultBiome;
      this.spawnPosition = цМ.ZERO;
      this.entity = var1;
   }

   public static void ТТл() {
      LOGGER = LogManager.getLogger();
      NEXT_ID_MAP = Maps.newHashMap();
   }

   public void setEntryValues(List var1) {
      this.lock.writeLock().lock();

      for (lЦ$西 var3 : var1) {
         lЦ$西 var4 = (lЦ$西)this.entries.get(var3.getKey().getId());
         if (var4 != null) {
            this.setEntryValue(var4, var3);
            this.entity.notifyDataManagerChange(var3.getKey());
         }
      }

      this.lock.writeLock().unlock();
      this.dirty = true;
   }

   private void setEntry(чщ var1, Object var2) {
      lЦ$西 var3 = new lЦ$西(var1, var2);
      this.lock.writeLock().lock();
      this.entries.put(var1.getId(), var3);
      this.empty = false;
      this.lock.writeLock().unlock();
   }

   public boolean isEmpty() {
      return this.empty;
   }

   public static чщ createKey(Class var0, Чм var1) {
      if (LOGGER.isDebugEnabled()) {
         Class var2 = Class.forName(Thread.currentThread().getStackTrace()[2].getClassName());
         if (!var2.equals(var0)) {
            LOGGER.debug("defineId called for: {} from {}", var0, var2, new RuntimeException());
         }
      }

      int var5;
      if (NEXT_ID_MAP.containsKey(var0)) {
         var5 = (Integer)NEXT_ID_MAP.get(var0) + 1;
      } else {
         int var3 = 0;
         Class var4 = var0;

         while (var4 != ЪЮ.class) {
            var4 = var4.getSuperclass();
            if (NEXT_ID_MAP.containsKey(var4)) {
               var3 = (Integer)NEXT_ID_MAP.get(var4) + 1;
               break;
            }
         }

         var5 = var3;
      }

      if (var5 > 254) {
         throw new IllegalArgumentException("Data value id is too big with " + var5 + "! (Max is 254)");
      } else {
         NEXT_ID_MAP.put(var0, var5);
         return var1.createKey(var5);
      }
   }

   private void setEntryValue(lЦ$西 var1, lЦ$西 var2) {
      if (!Objects.equals(var2.key.getSerializer(), var1.key.getSerializer())) {
         throw new IllegalStateException(
            String.format(
               "Invalid entity data item type for field %d on entity %s: old=%s(%s), new=%s(%s)",
               var1.key.getId(),
               this.entity,
               var1.value,
               var1.value.getClass(),
               var2.value,
               var2.value.getClass()
            )
         );
      } else {
         var1.setValue(var2.getValue());
      }
   }

   public void set(чщ var1, Object var2) {
      lЦ$西 var3 = this.getEntry(var1);
      if (ObjectUtils.notEqual(var2, var3.getValue())) {
         var3.setValue(var2);
         this.entity.notifyDataManagerChange(var1);
         var3.setDirty(true);
         this.dirty = true;
      }
   }

   public boolean isDirty() {
      return this.dirty;
   }

   private static lЦ$西 makeDataEntry(6д var0, int var1, Чм var2) {
      return new lЦ$西(var2.createKey(var1), var2.read(var0));
   }

   private static void writeEntry(6д var0, lЦ$西 var1) {
      чщ var2 = var1.getKey();
      int var3 = КМ.getSerializerId(var2.getSerializer());
      if (var3 < 0) {
         throw new EncoderException("Unknown serializer type " + var2.getSerializer());
      } else {
         var0.writeByte(var2.getId());
         var0.writeVarInt(var3);
         var2.getSerializer().write(var0, var1.getValue());
      }
   }

   private lЦ$西 getEntry(чщ var1) {
      this.lock.readLock().lock();
      lЦ$西 var2 = (lЦ$西)this.entries.get(var1.getId());
      this.lock.readLock().unlock();
      return var2;
   }

   public static void writeEntries(List var0, 6д var1) {
      if (var0 != null) {
         int var2 = 0;

         for (int var3 = var0.size(); var2 < var3; var2++) {
            writeEntry(var1, (lЦ$西)var0.get(var2));
         }
      }

      var1.writeByte(255);
   }

   public Object get(чщ var1) {
      return this.getEntry(var1).getValue();
   }

   public void setClean() {
      this.dirty = false;
      this.lock.readLock().lock();

      for (lЦ$西 var2 : this.entries.values()) {
         var2.setDirty(false);
      }

      this.lock.readLock().unlock();
   }
}
