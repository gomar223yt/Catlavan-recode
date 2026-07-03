package sg;

import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.shorts.ShortArraySet;
import it.unimi.dsi.fastutil.shorts.ShortSet;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class Тц implements Constable, Comparable {
   static Either MISSING_CHUNK;
   static CompletableFuture MISSING_CHUNK_FUTURE;
   Either UNLOADED_CHUNK;
   static CompletableFuture UNLOADED_CHUNK_FUTURE;
   static List CHUNK_STATUS_LIST;
   static Тц$И[] LOCATION_TYPES;
   AtomicReferenceArray field_219312_g;
   int prevChunkLevel;
   int chunkLevel;
   boolean accessible;
   CompletableFuture borderFuture;
   CompletableFuture tickingFuture;
   CompletableFuture entityTickingFuture;
   ъС pos;
   Тц$ж field_219327_v;
   int field_219318_m;
   CompletableFuture field_219315_j;
   ShortSet[] field_244383_q;
   20 lightManager;
   Тц$西 playerProvider;
   int skyLightChangeMask;
   int blockLightChangeMask;
   boolean field_244382_p;
   boolean field_244384_x;

   public static void мк() {
      MISSING_CHUNK = Either.right(Тц$Л.UNLOADED);
      MISSING_CHUNK_FUTURE = CompletableFuture.completedFuture(MISSING_CHUNK);
      UNLOADED_CHUNK = Either.right(Тц$Л.UNLOADED);
      UNLOADED_CHUNK_FUTURE = CompletableFuture.completedFuture(UNLOADED_CHUNK);
      CHUNK_STATUS_LIST = РМ.getAll();
      LOCATION_TYPES = Тц$И.values();
   }

   public static РМ getChunkStatusFromLevel(int var0) {
      return var0 < 33 ? РМ.FULL : РМ.getStatus(var0 - 33);
   }

   public CompletableFuture func_219301_a(РМ var1) {
      CompletableFuture var2 = (CompletableFuture)this.field_219312_g.get(var1.ordinal());
      return var2 == null ? MISSING_CHUNK_FUTURE : var2;
   }

   protected void processUpdates(тЫ var1) {
      РМ var2 = getChunkStatusFromLevel(this.prevChunkLevel);
      РМ var3 = getChunkStatusFromLevel(this.chunkLevel);
      boolean var4 = this.prevChunkLevel <= тЫ.MAX_LOADED_LEVEL;
      boolean var5 = this.chunkLevel <= тЫ.MAX_LOADED_LEVEL;
      Тц$И var6 = getLocationTypeFromLevel(this.prevChunkLevel);
      Тц$И var7 = getLocationTypeFromLevel(this.chunkLevel);
      if (var4) {
         Either var8 = Either.right(new Тц$ф(this));

         for (int var9 = var5 ? var3.ordinal() + 1 : 0; var9 <= var2.ordinal(); var9++) {
            CompletableFuture var10 = (CompletableFuture)this.field_219312_g.get(var9);
            if (var10 != null) {
               var10.complete(var8);
            } else {
               this.field_219312_g.set(var9, CompletableFuture.completedFuture(var8));
            }
         }
      }

      boolean var14 = var6.isAtLeast(Тц$И.BORDER);
      boolean var15 = var7.isAtLeast(Тц$И.BORDER);
      this.accessible |= var15;
      if (!var14 && var15) {
         this.borderFuture = var1.func_222961_b(this);
         this.chain(this.borderFuture);
      }

      if (var14 && !var15) {
         CompletableFuture var16 = this.borderFuture;
         this.borderFuture = UNLOADED_CHUNK_FUTURE;
         this.chain(var16.thenApply(var1x -> var1x.ifLeft(var1::func_222973_a)));
      }

      boolean var17 = var6.isAtLeast(Тц$И.TICKING);
      boolean var11 = var7.isAtLeast(Тц$И.TICKING);
      if (!var17 && var11) {
         this.tickingFuture = var1.func_219179_a(this);
         this.chain(this.tickingFuture);
      }

      if (var17 && !var11) {
         this.tickingFuture.complete(UNLOADED_CHUNK);
         this.tickingFuture = UNLOADED_CHUNK_FUTURE;
      }

      boolean var12 = var6.isAtLeast(Тц$И.ENTITY_TICKING);
      boolean var13 = var7.isAtLeast(Тц$И.ENTITY_TICKING);
      if (!var12 && var13) {
         if (this.entityTickingFuture != UNLOADED_CHUNK_FUTURE) {
            throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException());
         }

         this.entityTickingFuture = var1.func_219188_b(this.pos);
         this.chain(this.entityTickingFuture);
      }

      if (var12 && !var13) {
         this.entityTickingFuture.complete(UNLOADED_CHUNK);
         this.entityTickingFuture = UNLOADED_CHUNK_FUTURE;
      }

      this.field_219327_v.func_219066_a(this.pos, this::func_219281_j, this.chunkLevel, this::func_219275_d);
      this.prevChunkLevel = this.chunkLevel;
   }

   public РМ func_219285_d() {
      for (int var1 = CHUNK_STATUS_LIST.size() - 1; var1 >= 0; var1--) {
         РМ var2 = (РМ)CHUNK_STATUS_LIST.get(var1);
         CompletableFuture var3 = this.func_219301_a(var2);
         if (var3.getNow(MISSING_CHUNK).left().isPresent()) {
            return var2;
         }
      }

      return null;
   }

   public int getChunkLevel() {
      return this.chunkLevel;
   }

   public CompletableFuture func_225410_b(РМ var1) {
      return getChunkStatusFromLevel(this.chunkLevel).isAtLeast(var1) ? this.func_219301_a(var1) : MISSING_CHUNK_FUTURE;
   }

   private void func_219275_d(int var1) {
      this.field_219318_m = var1;
   }

   public boolean isAccessible() {
      return this.accessible;
   }

   public CompletableFuture getTickingFuture() {
      return this.tickingFuture;
   }

   public Тц(ъС var1, int var2, 20 var3, Тц$ж var4, Тц$西 var5) {
      this.field_219312_g = new AtomicReferenceArray(CHUNK_STATUS_LIST.size());
      this.borderFuture = UNLOADED_CHUNK_FUTURE;
      this.tickingFuture = UNLOADED_CHUNK_FUTURE;
      this.entityTickingFuture = UNLOADED_CHUNK_FUTURE;
      this.field_219315_j = CompletableFuture.completedFuture((чы)null);
      this.field_244383_q = new ShortSet[16];
      this.pos = var1;
      this.lightManager = var3;
      this.field_219327_v = var4;
      this.playerProvider = var5;
      this.prevChunkLevel = тЫ.MAX_LOADED_LEVEL + 1;
      this.chunkLevel = this.prevChunkLevel;
      this.field_219318_m = this.prevChunkLevel;
      this.setChunkLevel(var2);
   }

   public ъС getPosition() {
      return this.pos;
   }

   public void markLightChanged(ЮЦ var1, int var2) {
      Пх var3 = this.getChunkIfComplete();
      if (var3 != null) {
         var3.setModified(true);
         if (var1 == ЮЦ.SKY) {
            this.skyLightChangeMask |= 1 << var2 - -1;
         } else {
            this.blockLightChangeMask |= 1 << var2 - -1;
         }
      }
   }

   public CompletableFuture func_219276_a(РМ var1, тЫ var2) {
      int var3 = var1.ordinal();
      CompletableFuture var4 = (CompletableFuture)this.field_219312_g.get(var3);
      if (var4 != null) {
         Either var5 = (Either)var4.getNow((Either)null);
         if (var5 == null || var5.left().isPresent()) {
            return var4;
         }
      }

      if (getChunkStatusFromLevel(this.chunkLevel).isAtLeast(var1)) {
         CompletableFuture var6 = var2.func_219244_a(this, var1);
         this.chain(var6);
         this.field_219312_g.set(var3, var6);
         return var6;
      } else {
         return var4 == null ? MISSING_CHUNK_FUTURE : var4;
      }
   }

   public CompletableFuture getEntityTickingFuture() {
      return this.entityTickingFuture;
   }

   public int func_219281_j() {
      return this.field_219318_m;
   }

   public Пх getChunkIfComplete() {
      CompletableFuture var1 = this.getTickingFuture();
      Either var2 = (Either)var1.getNow((Either)null);
      return var2 == null ? null : (Пх)var2.left().orElse((Пх)null);
   }

   private void chain(CompletableFuture var1) {
      this.field_219315_j = this.field_219315_j.thenCombine(var1, (var0, var1x) -> (чы)var1x.map(var0x -> var0x, var1xx -> var0));
   }

   public CompletableFuture getBorderFuture() {
      return this.borderFuture;
   }

   private void sendToTracking(Вя var1, boolean var2) {
      this.playerProvider.getTrackingPlayers(this.pos, var2).forEach(var1x -> var1x.connection.sendPacket(var1));
   }

   public Тц$И func_219300_g() {
      return getLocationTypeFromLevel(this.chunkLevel);
   }

   public void func_244386_a(цМ var1) {
      Пх var2 = this.getChunkIfComplete();
      if (var2 != null) {
         byte var3 = (byte)Гд.toChunk(var1.getY());
         if (this.field_244383_q[var3] == null) {
            this.field_244382_p = true;
            this.field_244383_q[var3] = new ShortArraySet();
         }

         this.field_244383_q[var3].add(Гд.toRelativeOffset(var1));
      }
   }

   public чы func_219287_e() {
      for (int var1 = CHUNK_STATUS_LIST.size() - 1; var1 >= 0; var1--) {
         РМ var2 = (РМ)CHUNK_STATUS_LIST.get(var1);
         CompletableFuture var3 = this.func_219301_a(var2);
         if (!var3.isCompletedExceptionally()) {
            Optional var4 = var3.getNow(MISSING_CHUNK).left();
            if (var4.isPresent()) {
               return (чы)var4.get();
            }
         }
      }

      return null;
   }

   public void func_219294_a(нС var1) {
      for (int var2 = 0; var2 < this.field_219312_g.length(); var2++) {
         CompletableFuture var3 = (CompletableFuture)this.field_219312_g.get(var2);
         if (var3 != null) {
            Optional var4 = var3.getNow(MISSING_CHUNK).left();
            if (var4.isPresent() && var4.get() instanceof ьI) {
               this.field_219312_g.set(var2, CompletableFuture.completedFuture(Either.left(var1)));
            }
         }
      }

      this.chain(CompletableFuture.completedFuture(Either.left(var1.getChunk())));
   }

   private void sendTileEntity(Вг var1, цМ var2) {
      ев var3 = var1.getTileEntity(var2);
      if (var3 != null) {
         Щх var4 = var3.getUpdatePacket();
         if (var4 != null) {
            this.sendToTracking(var4, false);
         }
      }
   }

   public CompletableFuture func_219302_f() {
      return this.field_219315_j;
   }

   public void setChunkLevel(int var1) {
      this.chunkLevel = var1;
   }

   public void sendChanges(Пх var1) {
      if (this.field_244382_p || this.skyLightChangeMask != 0 || this.blockLightChangeMask != 0) {
         Вг var2 = var1.getWorld();
         int var3 = 0;

         for (int var4 = 0; var4 < this.field_244383_q.length; var4++) {
            var3 += this.field_244383_q[var4] != null ? this.field_244383_q[var4].size() : 0;
         }

         this.field_244384_x |= var3 >= 64;
         if (this.skyLightChangeMask != 0 || this.blockLightChangeMask != 0) {
            this.sendToTracking(new ДЩ(var1.getPos(), this.lightManager, this.skyLightChangeMask, this.blockLightChangeMask, true), !this.field_244384_x);
            this.skyLightChangeMask = 0;
            this.blockLightChangeMask = 0;
         }

         for (int var9 = 0; var9 < this.field_244383_q.length; var9++) {
            ShortSet var5 = this.field_244383_q[var9];
            if (var5 != null) {
               Гд var6 = Гд.from(var1.getPos(), var9);
               if (var5.size() == 1) {
                  цМ var7 = var6.func_243647_g(var5.iterator().nextShort());
                  йщ var8 = var2.getBlockState(var7);
                  this.sendToTracking(new еГ(var7, var8), false);
                  this.func_244385_a(var2, var7, var8);
               } else {
                  кН var10 = var1.getSections()[var6.getY()];
                  АГ var11 = new АГ(var6, var5, var10, this.field_244384_x);
                  this.sendToTracking(var11, false);
                  var11.func_244310_a((var2x, var3x) -> this.func_244385_a(var2, var2x, var3x));
               }

               this.field_244383_q[var9] = null;
            }
         }

         this.field_244382_p = false;
      }
   }

   private void func_244385_a(Вг var1, цМ var2, йщ var3) {
      if (var3.getBlock().isTileEntityProvider()) {
         this.sendTileEntity(var1, var2);
      }
   }

   public void updateAccessible() {
      this.accessible = getLocationTypeFromLevel(this.chunkLevel).isAtLeast(Тц$И.BORDER);
   }

   public static Тц$И getLocationTypeFromLevel(int var0) {
      return LOCATION_TYPES[УХ.clamp(33 - var0 + 1, 0, LOCATION_TYPES.length - 1)];
   }
}
