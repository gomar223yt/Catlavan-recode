package sg;

import java.util.function.Predicate;

public class ъМ implements Predicate {
   ев tileEntity;
   boolean tileEntityInitialized;
   да world;
   цМ pos;
   йщ state;
   boolean forceLoad;

   public ев getTileEntity() {
      if (this.tileEntity == null && !this.tileEntityInitialized) {
         this.tileEntity = this.world.getTileEntity(this.pos);
         this.tileEntityInitialized = true;
      }

      return this.tileEntity;
   }

   public static Predicate hasState(Predicate var0) {
      return var1 -> var1 != null && var0.test(var1.getBlockState());
   }

   public да getWorld() {
      return this.world;
   }

   public йщ getBlockState() {
      if (this.state == null && (this.forceLoad || this.world.isBlockLoaded(this.pos))) {
         this.state = this.world.getBlockState(this.pos);
      }

      return this.state;
   }

   public ъМ(да var1, цМ var2, boolean var3) {
      this.world = var1;
      this.pos = var2.toImmutable();
      this.forceLoad = var3;
   }

   public цМ getPos() {
      return this.pos;
   }
}
