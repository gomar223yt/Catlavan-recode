package sg;

import catlavan.util.Reflector;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ВБ {
   ВБ$Л playerChunkTracker;
   ВБ$西 playerTicketTracker;
   ВБ$ф ticketTracker;
   Set chunkHolders;
   LongSet chunkPositions;
   long currentTime;
   Long2ObjectOpenHashMap tickets;
   Long2ObjectOpenHashMap forcedTickets;
   Long2ObjectMap playersByChunkPos = new Long2ObjectOpenHashMap();
   6К field_219384_l;
   Г9 field_219385_m;
   Г9 field_219386_n;
   Executor field_219388_p;
   Logger LOGGER;
   int PLAYER_TICKET_LEVEL;

   public boolean processUpdates(тЫ var1) {
      this.playerChunkTracker.processAllUpdates();
      this.playerTicketTracker.processAllUpdates();
      int var2 = Integer.MAX_VALUE - this.ticketTracker.func_215493_a(Integer.MAX_VALUE);
      boolean var3 = var2 != 0;
      if (var3) {
      }

      if (!this.chunkHolders.isEmpty()) {
         this.chunkHolders.forEach(var1x -> var1x.processUpdates(var1));
         this.chunkHolders.clear();
         return true;
      } else {
         if (!this.chunkPositions.isEmpty()) {
            LongIterator var4 = this.chunkPositions.iterator();

            while (var4.hasNext()) {
               long var5 = var4.nextLong();
               if (this.getTicketSet(var5).stream().anyMatch(var0 -> var0.getType() == бв.PLAYER)) {
                  Тц var7 = var1.func_219220_a(var5);
                  if (var7 == null) {
                     throw new IllegalStateException();
                  }

                  CompletableFuture var8 = var7.getEntityTickingFuture();
                  var8.thenAccept(var3x -> this.field_219388_p.execute(() -> this.field_219386_n.enqueue(6К.func_219073_a(() -> {
                        }, var5, false))));
               }
            }

            this.chunkPositions.clear();
         }

         return var3;
      }
   }

   public void registerTicking(бв var1, ъС var2, int var3, Object var4) {
      85 var5 = (85)Reflector.blockEntityCtor.method7148(var1, 33 - var3, var4, true);
      this.register(var2.asLong(), var5);
   }

   protected void tick() {
      this.currentTime++;
      ObjectIterator var1 = this.tickets.long2ObjectEntrySet().fastIterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         if (((4ц)var2.getValue()).removeIf(var1x -> var1x.isExpired(this.currentTime))) {
            this.ticketTracker.updateSourceLevel(var2.getLongKey(), getLevel((4ц)var2.getValue()), false);
         }

         if (((4ц)var2.getValue()).isEmpty()) {
            var1.remove();
         }
      }
   }

   public void releaseTicking(бв var1, ъС var2, int var3, Object var4) {
      85 var5 = (85)Reflector.blockEntityCtor.method7148(var1, 33 - var3, var4, true);
      this.release(var2.asLong(), var5);
   }

   public void registerWithLevel(бв var1, ъС var2, int var3, Object var4) {
      this.register(var2.asLong(), new 85(var1, var3, var4));
   }

   protected String func_225413_c(long var1) {
      4ц var3 = (4ц)this.tickets.get(var1);
      String var4;
      if (var3 != null && !var3.isEmpty()) {
         var4 = ((85)var3.getSmallest()).toString();
      } else {
         var4 = "no_ticket";
      }

      return var4;
   }

   public boolean isOutsideSpawningRadius(long var1) {
      this.playerChunkTracker.processAllUpdates();
      return this.playerChunkTracker.chunksInRange.containsKey(var1);
   }

   private void release(long var1, 85 var3) {
      4ц var4 = this.getTicketSet(var1);
      if (var4.remove(var3)) {
      }

      if (var4.isEmpty()) {
         this.tickets.remove(var1);
      }

      this.ticketTracker.updateSourceLevel(var1, getLevel(var4), false);
      if (Reflector.invokeBoolean(var3, Reflector.iForgeBlockStateShouldDisplayFluidOverlay2)) {
         4ц var5 = (4ц)this.forcedTickets.get(var1);
         if (var5 != null) {
            var5.remove(var3);
         }
      }
   }

   private void register(long var1, 85 var3) {
      4ц var4 = this.getTicketSet(var1);
      int var5 = getLevel(var4);
      85 var6 = (85)var4.func_226175_a_(var3);
      var6.setTimestamp(this.currentTime);
      if (var3.getLevel() < var5) {
         this.ticketTracker.updateSourceLevel(var1, var3.getLevel(), true);
      }

      if (Reflector.invokeBoolean(var3, Reflector.iForgeBlockStateShouldDisplayFluidOverlay2)) {
         4ц var7 = (4ц)this.forcedTickets.computeIfAbsent(var1, var0 -> 4ц.newSet(4));
         var7.func_226175_a_(var6);
      }
   }

   protected ВБ(Executor var1, Executor var2) {
      this.tickets = new Long2ObjectOpenHashMap();
      this.ticketTracker = new ВБ$ф(this);
      this.playerChunkTracker = new ВБ$Л(this, 8);
      this.playerTicketTracker = new ВБ$西(this, 65);
      this.chunkHolders = Sets.newHashSet();
      this.chunkPositions = new LongOpenHashSet();
      this.forcedTickets = new Long2ObjectOpenHashMap();
      Г9 var3 = Г9.inline("player ticket throttler", var2::execute);
      6К var4 = new 6К(ImmutableList.of(var3), var1, 4);
      this.field_219384_l = var4;
      this.field_219385_m = var4.func_219087_a(var3, true);
      this.field_219386_n = var4.func_219091_a(var3);
      this.field_219388_p = var2;
   }

   protected void setViewDistance(int var1) {
      this.playerTicketTracker.setViewDistance(var1);
   }

   public void releaseWithLevel(бв var1, ъС var2, int var3, Object var4) {
      85 var5 = new 85(var1, var3, var4);
      this.release(var2.asLong(), var5);
   }

   private static int getLevel(4ц var0) {
      return !var0.isEmpty() ? ((85)var0.getSmallest()).getLevel() : тЫ.MAX_LOADED_LEVEL + 1;
   }

   protected abstract boolean contains(long var1);

   private 4ц getTicketSet(long var1) {
      return (4ц)this.tickets.computeIfAbsent(var1, var0 -> 4ц.newSet(4));
   }

   public void release(бв var1, ъС var2, int var3, Object var4) {
      85 var5 = new 85(var1, 33 - var3, var4);
      this.release(var2.asLong(), var5);
   }

   public void register(бв var1, ъС var2, int var3, Object var4) {
      this.register(var2.asLong(), new 85(var1, 33 - var3, var4));
   }

   public int getSpawningChunksCount() {
      this.playerChunkTracker.processAllUpdates();
      return this.playerChunkTracker.chunksInRange.size();
   }

   protected abstract Тц getChunkHolder(long var1);

   protected abstract Тц setChunkLevel(long var1, int var3, Тц var4, int var5);

   public static void ддн() {
      LOGGER = LogManager.getLogger();
      PLAYER_TICKET_LEVEL = 33 + РМ.getDistance(РМ.FULL) - 2;
   }

   public boolean shouldForceTicks(long var1) {
      4ц var3 = (4ц)this.forcedTickets.get(var1);
      return var3 != null && !var3.isEmpty();
   }

   public void removePlayer(Гд var1, ГЕ var2) {
      long var3 = var1.asChunkPos().asLong();
      ObjectSet var5 = (ObjectSet)this.playersByChunkPos.get(var3);
      var5.remove(var2);
      if (var5.isEmpty()) {
         this.playersByChunkPos.remove(var3);
         this.playerChunkTracker.updateSourceLevel(var3, Integer.MAX_VALUE, false);
         this.playerTicketTracker.updateSourceLevel(var3, Integer.MAX_VALUE, false);
      }
   }

   protected void forceChunk(ъС var1, boolean var2) {
      85 var3 = new 85(бв.FORCED, 31, var1);
      if (var2) {
         this.register(var1.asLong(), var3);
      } else {
         this.release(var1.asLong(), var3);
      }
   }

   public String func_225412_c() {
      return this.field_219384_l.func_225396_a();
   }

   public void updatePlayerPosition(Гд var1, ГЕ var2) {
      long var3 = var1.asChunkPos().asLong();
      ((ObjectSet)this.playersByChunkPos.computeIfAbsent(var3, var0 -> new ObjectOpenHashSet())).add(var2);
      this.playerChunkTracker.updateSourceLevel(var3, 0, true);
      this.playerTicketTracker.updateSourceLevel(var3, 0, true);
   }
}
