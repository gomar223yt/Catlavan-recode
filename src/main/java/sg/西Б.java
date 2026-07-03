package sg;

import java.util.Random;

public interface 西Б extends 衣弟 {
   default void func_230547_a_(цМ var1, Лм var2) {
   }

   Д0 getWorldInfo();

   default яl getDifficulty() {
      return this.getWorldInfo().getDifficulty();
   }

   void playSound(М3 var1, цМ var2, бВ var3, А衣 var4, float var5, float var6);

   void playEvent(М3 var1, int var2, цМ var3, int var4);

   void addParticle(Х5 var1, double var2, double var4, double var6, double var8, double var10, double var12);

   ГI getChunkProvider();

   default long func_241851_ab() {
      return this.getWorldInfo().getDayTime();
   }

   Random getRandom();

   еЦ getPendingBlockTicks();

   default int func_234938_ad_() {
      return this.getDimensionType().getLogicalHeight();
   }

   default boolean chunkExists(int var1, int var2) {
      return this.getChunkProvider().chunkExists(var1, var2);
   }

   жД getDifficultyForLocation(цМ var1);

   еЦ getPendingFluidTicks();

   default void playEvent(int var1, цМ var2, int var3) {
      this.playEvent((М3)null, var1, var2, var3);
   }
}
