package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Random;
import java.util.function.ToDoubleFunction;

public class ью extends Юо implements ToDoubleFunction {
   2Е raid;

   public ью(int var1, int var2) {
      super(ImmutableMap.of(), var1, var2);
   }

   protected void resetTask(Oм var1, йИ var2, long var3) {
      this.raid = null;
      var2.getBrain().updateActivity(var1.getDayTime(), var1.getGameTime());
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      цМ var3 = var2.getPosition();
      this.raid = var1.findRaid(var3);
      return this.raid != null && this.raid.isVictory() && _Ш.func_226306_a_(var1, var2, var3);
   }

   private мЕ makeFirework(лЗ var1, int var2) {
      мЕ var3 = new мЕ(оТ.FIREWORK_ROCKET, 1);
      мЕ var4 = new мЕ(оТ.FIREWORK_STAR);
      ЛЛ var5 = var4.getOrCreateChildTag("Explosion");
      ArrayList var6 = Lists.newArrayList();
      var6.add(var1.getFireworkColor());
      var5.putIntArray("Colors", var6);
      var5.putByte("Type", (byte)у弟.BURST.getIndex());
      ЛЛ var7 = var3.getOrCreateChildTag("Fireworks");
      Мк var8 = new Мк();
      ЛЛ var9 = var4.getChildTag("Explosion");
      if (var9 != null) {
         var8.add(var9);
      }

      var7.putByte("Flight", (byte)var2);
      if (!var8.isEmpty()) {
         var7.put("Explosions", var8);
      }

      return var3;
   }

   protected boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return this.raid != null && !this.raid.isStopped();
   }

   protected void updateTask(Oм var1, йИ var2, long var3) {
      Random var5 = var2.getRNG();
      if (var5.nextInt(100) == 0) {
         var2.playCelebrateSound();
      }

      if (var5.nextInt(200) == 0 && _Ш.func_226306_a_(var1, var2, var2.getPosition())) {
         лЗ var6 = (лЗ)诶У.getRandomObject(лЗ.values(), var5);
         int var7 = var5.nextInt(3);
         мЕ var8 = this.makeFirework(var6, var7);
         па var9 = new па(var2.world, var2, var2.getPosX(), var2.getPosYEye(), var2.getPosZ(), var8);
         var2.world.addEntity(var9);
      }
   }
}
