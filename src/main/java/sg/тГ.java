package sg;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.lang.constant.Constable;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

public class тГ extends п必 implements Constable, Comparable {
   Set players = Sets.newHashSet();
   boolean createFog;
   boolean playEndBossMusic;
   Set readOnlyPlayers = Collections.unmodifiableSet(this.players);
   boolean visible = true;
   float percent;
   boolean darkenSky;
   п必$ф color;
   п必$西 overlay;
   щЖ name;

   public void removeAllPlayers() {
      if (!this.players.isEmpty()) {
         for (ГЕ var2 : Lists.newArrayList(this.players)) {
            this.removePlayer(var2);
         }
      }
   }

   @Override
   public п必 setCreateFog(boolean var1) {
      if (var1 != this.createFog) {
         super.setCreateFog(var1);
         this.sendUpdate(уН.UPDATE_PROPERTIES);
      }

      return this;
   }

   @Override
   public п必 setPlayEndBossMusic(boolean var1) {
      if (var1 != this.playEndBossMusic) {
         super.setPlayEndBossMusic(var1);
         this.sendUpdate(уН.UPDATE_PROPERTIES);
      }

      return this;
   }

   public тГ(щЖ var1, п必$ф var2, п必$西 var3) {
      super(УХ.getRandomUUID(), var1, var2, var3);
   }

   public Collection getPlayers() {
      return this.readOnlyPlayers;
   }

   public void setVisible(boolean var1) {
      if (var1 != this.visible) {
         this.visible = var1;

         for (ГЕ var3 : this.players) {
            var3.connection.sendPacket(new Рж(var1 ? уН.ADD : уН.REMOVE, this));
         }
      }
   }

   @Override
   public void setPercent(float var1) {
      if (var1 != this.percent) {
         super.setPercent(var1);
         this.sendUpdate(уН.UPDATE_PCT);
      }
   }

   @Override
   public п必 setDarkenSky(boolean var1) {
      if (var1 != this.darkenSky) {
         super.setDarkenSky(var1);
         this.sendUpdate(уН.UPDATE_PROPERTIES);
      }

      return this;
   }

   public void removePlayer(ГЕ var1) {
      if (this.players.remove(var1) && this.visible) {
         var1.connection.sendPacket(new Рж(уН.REMOVE, this));
      }
   }

   @Override
   public void setColor(п必$ф var1) {
      if (var1 != this.color) {
         super.setColor(var1);
         this.sendUpdate(уН.UPDATE_STYLE);
      }
   }

   @Override
   public void setOverlay(п必$西 var1) {
      if (var1 != this.overlay) {
         super.setOverlay(var1);
         this.sendUpdate(уН.UPDATE_STYLE);
      }
   }

   public boolean isVisible() {
      return this.visible;
   }

   public void addPlayer(ГЕ var1) {
      if (this.players.add(var1) && this.visible) {
         var1.connection.sendPacket(new Рж(уН.ADD, this));
      }
   }

   @Override
   public void setName(щЖ var1) {
      if (!Objects.equal(var1, this.name)) {
         super.setName(var1);
         this.sendUpdate(уН.UPDATE_NAME);
      }
   }

   private void sendUpdate(уН var1) {
      if (this.visible) {
         Рж var2 = new Рж(var1, this);

         for (ГЕ var4 : this.players) {
            var4.connection.sendPacket(var2);
         }
      }
   }
}
