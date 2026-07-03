package sg;

public interface ЩЧ {
   boolean setBlockState(цМ var1, йщ var2, int var3, int var4);

   default boolean destroyBlock(цМ var1, boolean var2) {
      return this.destroyBlock(var1, var2, (ЪЮ)null);
   }

   boolean removeBlock(цМ var1, boolean var2);

   default boolean destroyBlock(цМ var1, boolean var2, ЪЮ var3) {
      return this.destroyBlock(var1, var2, var3, 512);
   }

   default boolean setBlockState(цМ var1, йщ var2, int var3) {
      return this.setBlockState(var1, var2, var3, 512);
   }

   boolean destroyBlock(цМ var1, boolean var2, ЪЮ var3, int var4);

   default boolean addEntity(ЪЮ var1) {
      return false;
   }
}
