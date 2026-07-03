package sg;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class и5 extends Пх implements эж, O0, чы {
   static 1У[] BIOMES;

   @Override
   public void addEntity(ЪЮ var1) {
   }

   @Override
   public void removeEntityAtIndex(ЪЮ var1, int var2) {
   }

   @Override
   public йщ setBlockState(цМ var1, йщ var2, boolean var3) {
      return null;
   }

   @Override
   public void getEntitiesOfTypeWithinAABB(Class var1, эл var2, List var3, Predicate var4) {
   }

   @Override
   public void removeTileEntity(цМ var1) {
   }

   @Override
   public void getEntitiesWithinAABBForEntity(ЪЮ var1, эл var2, List var3, Predicate var4) {
   }

   @Override
   public 20 getWorldLightManager() {
      return null;
   }

   @Override
   public void markDirty() {
   }

   @Override
   public Тц$И getLocationType() {
      return Тц$И.BORDER;
   }

   @Override
   public boolean isEmptyBetween(int var1, int var2) {
      return true;
   }

   @Override
   public int getLightValue(цМ var1) {
      return 0;
   }

   @Override
   public ев getTileEntity(цМ var1, Пх$西 var2) {
      return null;
   }

   @Override
   public void addTileEntity(цМ var1, ев var2) {
   }

   @Override
   public йщ getBlockState(цМ var1) {
      return Рщ.VOID_AIR.getDefaultState();
   }

   @Override
   public void removeEntity(ЪЮ var1) {
   }

   public и5(Вг var1, ъС var2) {
      super(var1, var2, new 4К(var1.func_241828_r().getRegistry(2У.BIOME_KEY), BIOMES));
   }

   @Override
   public void addTileEntity(ев var1) {
   }

   public static void хI() {
      BIOMES = (1У[])诶У.make(new 1У[4К.BIOMES_SIZE], var0 -> Arrays.fill(var0, б8.PLAINS));
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   public Сй getFluidState(цМ var1) {
      return яЙ.EMPTY.getDefaultState();
   }
}
