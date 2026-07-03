package sg;

import io.netty.buffer.Unpooled;
import java.util.Collection;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Э9 implements Function {
   Logger LOGGER;

   private static void func_229753_a_(Oм var0, 6д var1, до var2) {
      Ат var3 = new Ат(var2, var1);

      for (М3 var5 : var0.getWorld().getPlayers()) {
         ((ГЕ)var5).connection.sendPacket(var3);
      }
   }

   public static void sendBeehiveDebugData(Еф var0) {
   }

   public static void func_229752_a_(Oм var0, цМ var1, String var2, int var3, int var4) {
      6д var5 = new 6д(Unpooled.buffer());
      var5.writeBlockPos(var1);
      var5.writeInt(var3);
      var5.writeString(var2);
      var5.writeInt(var4);
      func_229753_a_(var0, var5, Ат.field_229729_o_);
   }

   public static void sendChuckPos(Oм var0, ъС var1) {
   }

   public static void func_218805_b(Oм var0, цМ var1) {
      func_240840_d_(var0, var1);
   }

   public static void sendLivingEntity(ск var0) {
   }

   public static void func_229751_a_(Oм var0) {
      6д var1 = new 6д(Unpooled.buffer());
      func_229753_a_(var0, var1, Ат.field_229730_p_);
   }

   private static void func_240840_d_(Oм var0, цМ var1) {
   }

   public static void sendGoal(Вг var0, 0Ф var1, Ря var2) {
      if (var0 instanceof Oм) {
      }
   }

   public static void func_218806_a(Вг var0, цМ var1) {
   }

   public static void sendRaids(Oм var0, Collection var1) {
   }

   public static void sendPath(Вг var0, 0Ф var1, жИ var2, float var3) {
   }

   public static void ПД() {
      LOGGER = LogManager.getLogger();
   }

   public static void func_218801_c(Oм var0, цМ var1) {
      func_240840_d_(var0, var1);
   }

   public static void sendStructureStart(Яу var0, 衣д var1) {
   }

   public static void func_229749_a_(7З var0) {
   }

   public static void func_218799_a(Oм var0, цМ var1) {
      func_240840_d_(var0, var1);
   }
}
