package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class O必 implements BiFunction {
   boolean currentWorldOnly;
   boolean checkPermission;
   String username;
   UUID uuid;
   Function positionGetter;
   boolean self;
   boolean includeNonPlayers;
   int limit;
   Predicate filter;
   ЯЫ distance;
   эл aabb;
   BiConsumer sorter;
   1Х type;

   public boolean isWorldLimited() {
      return this.currentWorldOnly;
   }

   private void checkPermission(Эп var1) {
      if (this.checkPermission && !var1.hasPermissionLevel(2)) {
         throw 弟O.SELECTOR_NOT_ALLOWED.create();
      }
   }

   public List selectPlayers(Эп var1) {
      this.checkPermission(var1);
      if (this.username != null) {
         ГЕ var8 = var1.getServer().getPlayerList().getPlayerByUsername(this.username);
         return (List)(var8 == null ? Collections.emptyList() : Lists.newArrayList(new ГЕ[]{var8}));
      } else if (this.uuid != null) {
         ГЕ var7 = var1.getServer().getPlayerList().getPlayerByUUID(this.uuid);
         return (List)(var7 == null ? Collections.emptyList() : Lists.newArrayList(new ГЕ[]{var7}));
      } else {
         Ды var2 = (Ды)this.positionGetter.apply(var1.getPos());
         Predicate var3 = this.updateFilter(var2);
         if (this.self) {
            if (var1.getEntity() instanceof ГЕ) {
               ГЕ var9 = (ГЕ)var1.getEntity();
               if (var3.test(var9)) {
                  return Lists.newArrayList(new ГЕ[]{var9});
               }
            }

            return Collections.emptyList();
         } else {
            Object var4;
            if (this.isWorldLimited()) {
               var4 = var1.getWorld().getPlayers(var3::test);
            } else {
               var4 = Lists.newArrayList();

               for (ГЕ var6 : var1.getServer().getPlayerList().getPlayers()) {
                  if (var3.test(var6)) {
                     var4.add(var6);
                  }
               }
            }

            return this.sortAndLimit(var2, (List)var4);
         }
      }
   }

   public boolean includesEntities() {
      return this.includeNonPlayers;
   }

   public O必(
      int var1,
      boolean var2,
      boolean var3,
      Predicate var4,
      ЯЫ var5,
      Function var6,
      эл var7,
      BiConsumer var8,
      boolean var9,
      String var10,
      UUID var11,
      1Х var12,
      boolean var13
   ) {
      this.limit = var1;
      this.includeNonPlayers = var2;
      this.currentWorldOnly = var3;
      this.filter = var4;
      this.distance = var5;
      this.positionGetter = var6;
      this.aabb = var7;
      this.sorter = var8;
      this.self = var9;
      this.username = var10;
      this.uuid = var11;
      this.type = var12;
      this.checkPermission = var13;
   }

   private List sortAndLimit(Ды var1, List var2) {
      if (var2.size() > 1) {
         this.sorter.accept(var1, var2);
      }

      return var2.subList(0, Math.min(this.limit, var2.size()));
   }

   public boolean isSelfSelector() {
      return this.self;
   }

   public static рЗ joinNames(List var0) {
      return ЯЦ.func_240649_b_(var0, ЪЮ::getDisplayName);
   }

   public ЪЮ selectOne(Эп var1) {
      this.checkPermission(var1);
      List var2 = this.select(var1);
      if (var2.isEmpty()) {
         throw 弟O.ENTITY_NOT_FOUND.create();
      } else if (var2.size() > 1) {
         throw 弟O.TOO_MANY_ENTITIES.create();
      } else {
         return (ЪЮ)var2.get(0);
      }
   }

   public int getLimit() {
      return this.limit;
   }

   private void getEntities(List var1, Oм var2, Ды var3, Predicate var4) {
      if (this.aabb != null) {
         var1.addAll(var2.getEntitiesWithinAABB(this.type, this.aabb.offset(var3), var4));
      } else {
         var1.addAll(var2.getEntities(this.type, var4));
      }
   }

   public ГЕ selectOnePlayer(Эп var1) {
      this.checkPermission(var1);
      List var2 = this.selectPlayers(var1);
      if (var2.size() != 1) {
         throw 弟O.PLAYER_NOT_FOUND.create();
      } else {
         return (ГЕ)var2.get(0);
      }
   }

   private Predicate updateFilter(Ды var1) {
      Predicate var2 = this.filter;
      if (this.aabb != null) {
         эл var3 = this.aabb.offset(var1);
         var2 = var2.and(var1x -> var3.intersects(var1x.getBoundingBox()));
      }

      if (!this.distance.isUnbounded()) {
         var2 = var2.and(var2x -> this.distance.testSquared(var2x.getDistanceSq(var1)));
      }

      return var2;
   }

   public List select(Эп var1) {
      this.checkPermission(var1);
      if (!this.includeNonPlayers) {
         return this.selectPlayers(var1);
      } else if (this.username != null) {
         ГЕ var8 = var1.getServer().getPlayerList().getPlayerByUsername(this.username);
         return (List)(var8 == null ? Collections.emptyList() : Lists.newArrayList(new ГЕ[]{var8}));
      } else if (this.uuid != null) {
         for (Oм var9 : var1.getServer().getWorlds()) {
            ЪЮ var10 = var9.getEntityByUuid(this.uuid);
            if (var10 != null) {
               return Lists.newArrayList(new ЪЮ[]{var10});
            }
         }

         return Collections.emptyList();
      } else {
         Ды var2 = (Ды)this.positionGetter.apply(var1.getPos());
         Predicate var3 = this.updateFilter(var2);
         if (this.self) {
            return (List)(var1.getEntity() != null && var3.test(var1.getEntity()) ? Lists.newArrayList(new ЪЮ[]{var1.getEntity()}) : Collections.emptyList());
         } else {
            ArrayList var4 = Lists.newArrayList();
            if (this.isWorldLimited()) {
               this.getEntities(var4, var1.getWorld(), var2, var3);
            } else {
               for (Oм var6 : var1.getServer().getWorlds()) {
                  this.getEntities(var4, var6, var2, var3);
               }
            }

            return this.sortAndLimit(var2, var4);
         }
      }
   }
}
