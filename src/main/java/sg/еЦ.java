package sg;

public interface еЦ extends ют$西 {
   boolean isTickScheduled(цМ var1, Object var2);

   void scheduleTick(цМ var1, Object var2, int var3, 7я var4);

   boolean isTickPending(цМ var1, Object var2);

   default void scheduleTick(цМ var1, Object var2, int var3) {
      this.scheduleTick(var1, var2, var3, 7я.NORMAL);
   }
}
