package sg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ьИ implements П5 {
   УЗ field_215742_b;
   Logger LOGGER;

   public ьИ(ПO var1) {
      this.field_215742_b = (УЗ)var1.make();
   }

   public static void _ю/* $VF was: 4ю*/() {
      LOGGER = LogManager.getLogger();
   }

   public 1У func_242936_a(2У var1, int var2, int var3) {
      int var4 = this.field_215742_b.getValue(var2, var3);
      мд var5 = б8.getKeyFromID(var4);
      if (var5 == null) {
         throw new IllegalStateException("Unknown biome id emitted by layers: " + var4);
      } else {
         1У var6 = (1У)var1.getValueForKey(var5);
         if (var6 == null) {
            if (Тщ.developmentMode) {
               throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException("Unknown biome id: " + var4));
            } else {
               LOGGER.warn("Unknown biome id: ", var4);
               return (1У)var1.getValueForKey(б8.getKeyFromID(0));
            }
         } else {
            return var6;
         }
      }
   }
}
