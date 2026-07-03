package sg;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

class тЫ$ж implements Consumer {
   ЪЮ entity;
   тЫ this$0;
   Set trackingPlayers;
   ИЫ entry;
   int range;
   Гд pos;

   public void sendToTrackingAndSelf(Вя var1) {
      this.sendToAllTracking(var1);
      if (this.entity instanceof ГЕ) {
         ((ГЕ)this.entity).connection.sendPacket(var1);
      }
   }

   public тЫ$ж(тЫ var1, ЪЮ var2, int var3, int var4, boolean var5) {
      this.this$0 = var1;
      super();
      this.trackingPlayers = Sets.newHashSet();
      this.entry = new ИЫ(var1.world, var2, var4, var5, this::sendToAllTracking);
      this.entity = var2;
      this.range = var3;
      this.pos = Гд.from(var2);
   }

   public void removeAllTrackers() {
      for (ГЕ var2 : this.trackingPlayers) {
         this.entry.untrack(var2);
      }
   }

   private int func_241091_a_(int var1) {
      return this.this$0.world.getServer().func_230512_b_(var1);
   }

   public void updateTrackingState(List var1) {
      for (ГЕ var3 : var1) {
         this.updateTrackingState(var3);
      }
   }

   public void sendToAllTracking(Вя var1) {
      for (ГЕ var3 : this.trackingPlayers) {
         var3.connection.sendPacket(var1);
      }
   }

   @Override
   public int hashCode() {
      return this.entity.getEntityId();
   }

   public void updateTrackingState(ГЕ var1) {
      if (var1 != this.entity) {
         Ды var2 = var1.getPositionVec().subtract(this.entry.getDecodedPosition());
         int var3 = Math.min(this.func_229843_b_(), (this.this$0.viewDistance - 1) * 16);
         boolean var4 = var2.x >= (double)(-var3)
            && var2.x <= (double)var3
            && var2.z >= (double)(-var3)
            && var2.z <= (double)var3
            && this.entity.isSpectatedByPlayer(var1);
         if (var4) {
            boolean var5 = this.entity.forceSpawn;
            if (!var5) {
               ъС var6 = new ъС(this.entity.chunkCoordX, this.entity.chunkCoordZ);
               Тц var7 = this.this$0.func_219219_b(var6.asLong());
               if (var7 != null && var7.getChunkIfComplete() != null) {
                  var5 = тЫ.func_219215_b(var6, var1, false) <= this.this$0.viewDistance;
               }
            }

            if (var5 && this.trackingPlayers.add(var1)) {
               this.entry.track(var1);
            }
         } else if (this.trackingPlayers.remove(var1)) {
            this.entry.untrack(var1);
         }
      }
   }

   private int func_229843_b_() {
      Collection var1 = this.entity.getRecursivePassengers();
      int var2 = this.range;

      for (ЪЮ var4 : var1) {
         int var5 = var4.getType().func_233602_m_() * 16;
         if (var5 > var2) {
            var2 = var5;
         }
      }

      return this.func_241091_a_(var2);
   }

   public void removeTracker(ГЕ var1) {
      if (this.trackingPlayers.remove(var1)) {
         this.entry.untrack(var1);
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof тЫ$ж ? ((тЫ$ж)var1).entity.getEntityId() == this.entity.getEntityId() : false;
   }
}
