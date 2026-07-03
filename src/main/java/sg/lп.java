package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class lп extends ЯЕ implements Supplier {
   ОЮ server;
   Set addedObjectives = Sets.newHashSet();
   Runnable[] dirtyRunnables = new Runnable[0];

   protected void markSaveDataDirty() {
      for (Runnable var4 : this.dirtyRunnables) {
         var4.run();
      }
   }

   public lп(ОЮ var1) {
      this.server = var1;
   }

   @Override
   public void onTeamChanged(а6 var1) {
      super.onTeamChanged(var1);
      this.server.getPlayerList().sendPacketToAllPlayers(new 诶И(var1, 2));
      this.markSaveDataDirty();
   }

   public List getCreatePackets(зI var1) {
      ArrayList var2 = Lists.newArrayList();
      var2.add(new Нш(var1, 0));

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.getObjectiveInDisplaySlot(var3) == var1) {
            var2.add(new Ио(var3, var1));
         }
      }

      for (Пе var4 : this.getSortedScores(var1)) {
         var2.add(new ьЙ(lп$西.CHANGE, var4.getObjective().getName(), var4.getPlayerName(), var4.getScorePoints()));
      }

      return var2;
   }

   @Override
   public boolean addPlayerToTeam(String var1, а6 var2) {
      if (super.addPlayerToTeam(var1, var2)) {
         this.server.getPlayerList().sendPacketToAllPlayers(new 诶И(var2, Arrays.asList(var1), 3));
         this.markSaveDataDirty();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void onPlayerRemoved(String var1) {
      super.onPlayerRemoved(var1);
      this.server.getPlayerList().sendPacketToAllPlayers(new ьЙ(lп$西.REMOVE, (String)null, var1, 0));
      this.markSaveDataDirty();
   }

   @Override
   public void onObjectiveAdded(зI var1) {
      super.onObjectiveAdded(var1);
      this.markSaveDataDirty();
   }

   public void addObjective(зI var1) {
      List var2 = this.getCreatePackets(var1);

      for (ГЕ var4 : this.server.getPlayerList().getPlayers()) {
         for (Вя var6 : var2) {
            var4.connection.sendPacket(var6);
         }
      }

      this.addedObjectives.add(var1);
   }

   @Override
   public void removePlayerFromTeam(String var1, а6 var2) {
      super.removePlayerFromTeam(var1, var2);
      this.server.getPlayerList().sendPacketToAllPlayers(new 诶И(var2, Arrays.asList(var1), 4));
      this.markSaveDataDirty();
   }

   @Override
   public void onScoreChanged(Пе var1) {
      super.onScoreChanged(var1);
      if (this.addedObjectives.contains(var1.getObjective())) {
         this.server.getPlayerList().sendPacketToAllPlayers(new ьЙ(lп$西.CHANGE, var1.getObjective().getName(), var1.getPlayerName(), var1.getScorePoints()));
      }

      this.markSaveDataDirty();
   }

   @Override
   public void onTeamRemoved(а6 var1) {
      super.onTeamRemoved(var1);
      this.server.getPlayerList().sendPacketToAllPlayers(new 诶И(var1, 1));
      this.markSaveDataDirty();
   }

   public int getObjectiveDisplaySlotCount(зI var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.getObjectiveInDisplaySlot(var3) == var1) {
            var2++;
         }
      }

      return var2;
   }

   @Override
   public void setObjectiveInDisplaySlot(int var1, зI var2) {
      зI var3 = this.getObjectiveInDisplaySlot(var1);
      super.setObjectiveInDisplaySlot(var1, var2);
      if (var3 != var2 && var3 != null) {
         if (this.getObjectiveDisplaySlotCount(var3) > 0) {
            this.server.getPlayerList().sendPacketToAllPlayers(new Ио(var1, var2));
         } else {
            this.sendDisplaySlotRemovalPackets(var3);
         }
      }

      if (var2 != null) {
         if (this.addedObjectives.contains(var2)) {
            this.server.getPlayerList().sendPacketToAllPlayers(new Ио(var1, var2));
         } else {
            this.addObjective(var2);
         }
      }

      this.markSaveDataDirty();
   }

   @Override
   public void onObjectiveChanged(зI var1) {
      super.onObjectiveChanged(var1);
      if (this.addedObjectives.contains(var1)) {
         this.server.getPlayerList().sendPacketToAllPlayers(new Нш(var1, 2));
      }

      this.markSaveDataDirty();
   }

   public List getDestroyPackets(зI var1) {
      ArrayList var2 = Lists.newArrayList();
      var2.add(new Нш(var1, 1));

      for (int var3 = 0; var3 < 19; var3++) {
         if (this.getObjectiveInDisplaySlot(var3) == var1) {
            var2.add(new Ио(var3, var1));
         }
      }

      return var2;
   }

   @Override
   public void onObjectiveRemoved(зI var1) {
      super.onObjectiveRemoved(var1);
      if (this.addedObjectives.contains(var1)) {
         this.sendDisplaySlotRemovalPackets(var1);
      }

      this.markSaveDataDirty();
   }

   @Override
   public void onPlayerScoreRemoved(String var1, зI var2) {
      super.onPlayerScoreRemoved(var1, var2);
      if (this.addedObjectives.contains(var2)) {
         this.server.getPlayerList().sendPacketToAllPlayers(new ьЙ(lп$西.REMOVE, var2.getName(), var1, 0));
      }

      this.markSaveDataDirty();
   }

   public void addDirtyRunnable(Runnable var1) {
      this.dirtyRunnables = Arrays.copyOf(this.dirtyRunnables, this.dirtyRunnables.length + 1);
      this.dirtyRunnables[this.dirtyRunnables.length - 1] = var1;
   }

   public void sendDisplaySlotRemovalPackets(зI var1) {
      List var2 = this.getDestroyPackets(var1);

      for (ГЕ var4 : this.server.getPlayerList().getPlayers()) {
         for (Вя var6 : var2) {
            var4.connection.sendPacket(var6);
         }
      }

      this.addedObjectives.remove(var1);
   }

   @Override
   public void onTeamAdded(а6 var1) {
      super.onTeamAdded(var1);
      this.server.getPlayerList().sendPacketToAllPlayers(new 诶И(var1, 0));
      this.markSaveDataDirty();
   }
}
