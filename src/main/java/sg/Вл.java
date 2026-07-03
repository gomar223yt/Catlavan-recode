package sg;

public class Вл implements 西I {
   цМ pos;
   Ды centerPos;

   @Override
   public цМ getBlockPos() {
      return this.pos;
   }

   @Override
   public Ды getPos() {
      return this.centerPos;
   }

   public Вл(цМ var1) {
      this.pos = var1;
      this.centerPos = Ды.copyCentered(var1);
   }

   @Override
   public boolean isVisibleTo(ск var1) {
      return true;
   }

   @Override
   public String toString() {
      return "BlockPosTracker{blockPos=" + this.pos + ", centerPosition=" + this.centerPos + "}";
   }
}
