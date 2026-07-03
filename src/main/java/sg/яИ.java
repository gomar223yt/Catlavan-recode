package sg;

import catlavan.network.PacketRunnable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class яИ implements Runnable {
   static мд lastDimensionType;
   Logger LOGGER;

   public static void checkThreadAndEnqueue(Вя var0, 2о var1, Oм var2) {
      checkThreadAndEnqueue(var0, var1, var2.getServer());
   }

   public static void checkThreadAndEnqueue(Вя var0, 2о var1, щГ var2) {
      if (!var2.isOnExecutionThread()) {
         var2.execute(new PacketRunnable(var0, () -> {
            clientPreProcessPacket(var0);
            if (var1.getNetworkManager().isChannelOpen()) {
               var0.processPacket(var1);
            } else {
               LOGGER.debug("Ignoring packet due to disconnection: " + var0);
            }
         }));
         throw щс.INSTANCE;
      } else {
         clientPreProcessPacket(var0);
      }
   }

   protected static void clientPreProcessPacket(Вя var0) {
      if (var0 instanceof ЛУ) {
         西ж.getInstance().worldRenderer.onPlayerPositionSet();
      }

      if (var0 instanceof зР) {
         зР var1 = (зР)var0;
         lastDimensionType = var1.func_240827_c_();
      } else if (var0 instanceof аЮ) {
         аЮ var2 = (аЮ)var0;
         lastDimensionType = var2.func_240819_i_();
      } else {
         lastDimensionType = null;
      }
   }

   public static void _Ч/* $VF was: 0Ч*/() {
      LOGGER = LogManager.getLogger();
      lastDimensionType = null;
   }
}
