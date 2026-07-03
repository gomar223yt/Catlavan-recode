package sg;

import java.lang.constant.Constable;

public class щЩ$西 implements Constable, Comparable {
   boolean isSolid;
   Б9 pushReaction = Б9.NORMAL;
   boolean isReplaceable;
   boolean blocksMovement = true;
   Чг color;
   boolean isLiquid;
   boolean isOpaque;
   boolean canBurn;

   public щЩ$西 notSolid() {
      this.isSolid = false;
      return this;
   }

   protected щЩ$西 pushBlocks() {
      this.pushReaction = Б9.BLOCK;
      return this;
   }

   public щЩ$西 replaceable() {
      this.isReplaceable = true;
      return this;
   }

   public щЩ$西 doesNotBlockMovement() {
      this.blocksMovement = false;
      return this;
   }

   public щЩ build() {
      return new щЩ(this.color, this.isLiquid, this.isSolid, this.blocksMovement, this.isOpaque, this.canBurn, this.isReplaceable, this.pushReaction);
   }

   public щЩ$西(Чг var1) {
      this.isSolid = true;
      this.isOpaque = true;
      this.color = var1;
   }

   private щЩ$西 notOpaque() {
      this.isOpaque = false;
      return this;
   }

   protected щЩ$西 pushDestroys() {
      this.pushReaction = Б9.DESTROY;
      return this;
   }

   public щЩ$西 liquid() {
      this.isLiquid = true;
      return this;
   }

   protected щЩ$西 flammable() {
      this.canBurn = true;
      return this;
   }
}
