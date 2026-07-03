package sg;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Мр extends Ьм implements Supplier {
   int nextAvailableId;
   int tick;
   Map byId = Maps.newHashMap();
   Oм world;

   @Override
   public ЛЛ write(ЛЛ var1) {
      var1.putInt("NextAvailableID", this.nextAvailableId);
      var1.putInt("Tick", this.tick);
      Мк var2 = new Мк();

      for (2Е var4 : this.byId.values()) {
         ЛЛ var5 = new ЛЛ();
         var4.write(var5);
         var2.add(var5);
      }

      var1.put("Raids", var2);
      return var1;
   }

   public Мр(Oм var1) {
      super(func_234620_a_(var1.getDimensionType()));
      this.world = var1;
      this.nextAvailableId = 1;
      this.markDirty();
   }

   public static String func_234620_a_(ИУ var0) {
      return "raids" + var0.getSuffix();
   }

   public 2Е badOmenTick(ГЕ var1) {
      if (var1.isSpectator()) {
         return null;
      } else if (this.world.getGameRules().getBoolean(вЯ.DISABLE_RAIDS)) {
         return null;
      } else {
         ИУ var2 = var1.world.getDimensionType();
         if (!var2.isHasRaids()) {
            return null;
         } else {
            цМ var3 = var1.getPosition();
            List var4 = this.world.getPointOfInterestManager().func_219146_b(Гш.MATCH_ANY, var3, 64, М1$ф.IS_OCCUPIED).collect(Collectors.toList());
            int var5 = 0;
            Ды var6 = Ды.ZERO;

            for (2ш var8 : var4) {
               цМ var9 = var8.getPos();
               var6 = var6.add((double)var9.getX(), (double)var9.getY(), (double)var9.getZ());
               var5++;
            }

            цМ var11;
            if (var5 > 0) {
               var6 = var6.scale(1.0 / (double)var5);
               var11 = new цМ(var6);
            } else {
               var11 = var3;
            }

            2Е var12 = this.findOrCreateRaid(var1.getServerWorld(), var11);
            boolean var13 = false;
            if (!var12.isStarted()) {
               if (!this.byId.containsKey(var12.getId())) {
                  this.byId.put(var12.getId(), var12);
               }

               var13 = true;
            } else if (var12.getBadOmenLevel() < var12.getMaxLevel()) {
               var13 = true;
            } else {
               var1.removePotionEffect(кЕ.BAD_OMEN);
               var1.connection.sendPacket(new Ь4(var1, (byte)43));
            }

            if (var13) {
               var12.increaseLevel(var1);
               var1.connection.sendPacket(new Ь4(var1, (byte)43));
               if (!var12.func_221297_c()) {
                  var1.addStat(Oс.RAID_TRIGGER);
                  Сl.VOLUNTARY_EXILE.trigger(var1);
               }
            }

            this.markDirty();
            return var12;
         }
      }
   }

   public 2Е get(int var1) {
      return (2Е)this.byId.get(var1);
   }

   public static boolean canJoinRaid(ьЧ var0, 2Е var1) {
      return var0 != null && var1 != null && var1.getWorld() != null
         ? var0.isAlive() && var0.canJoinRaid() && var0.getIdleTime() <= 2400 && var0.world.getDimensionType() == var1.getWorld().getDimensionType()
         : false;
   }

   public 2Е findRaid(цМ var1, int var2) {
      2Е var3 = null;
      double var4 = (double)var2;

      for (2Е var7 : this.byId.values()) {
         double var8 = var7.getCenter().distanceSq(var1);
         if (var7.isActive() && var8 < var4) {
            var3 = var7;
            var4 = var8;
         }
      }

      return var3;
   }

   @Override
   public void read(ЛЛ var1) {
      this.nextAvailableId = var1.getInt("NextAvailableID");
      this.tick = var1.getInt("Tick");
      Мк var2 = var1.getList("Raids", 10);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         ЛЛ var4 = var2.getCompound(var3);
         2Е var5 = new 2Е(this.world, var4);
         this.byId.put(var5.getId(), var5);
      }
   }

   private 2Е findOrCreateRaid(Oм var1, цМ var2) {
      2Е var3 = var1.findRaid(var2);
      return var3 != null ? var3 : new 2Е(this.incrementNextId(), var1, var2);
   }

   private int incrementNextId() {
      return ++this.nextAvailableId;
   }

   public void tick() {
      this.tick++;
      Iterator var1 = this.byId.values().iterator();

      while (var1.hasNext()) {
         2Е var2 = (2Е)var1.next();
         if (this.world.getGameRules().getBoolean(вЯ.DISABLE_RAIDS)) {
            var2.stop();
         }

         if (var2.isStopped()) {
            var1.remove();
            this.markDirty();
         } else {
            var2.tick();
         }
      }

      if (this.tick % 200 == 0) {
         this.markDirty();
      }

      Э9.sendRaids(this.world, this.byId.values());
   }
}
