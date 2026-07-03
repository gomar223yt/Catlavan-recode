package ru.dreamix.protection;

import dvm.internal.misc.VM;
import java.io.InputStream;
import java.util.function.Supplier;

public class Bootstrapper implements Supplier {
   private static boolean initializeClientData() {
      InputStream var0 = Bootstrapper.class.getResourceAsStream("/Ж.dvm");
      boolean var1 = VM.initialize(var0.readAllBytes());
      if (var0 != null) {
         var0.close();
      }

      return var1;
   }

   public static void startMCP(String var0, String var1, String var2, String var3, String var4) {
      西.а(var0, var1, var2, var3, var4);
   }

   static {
      if (!initializeClientData()) {
         throw new RuntimeException("Error while initializing client data.");
      }
   }
}
