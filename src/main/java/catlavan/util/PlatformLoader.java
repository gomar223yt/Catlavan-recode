package catlavan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.logging.Logger;

public class PlatformLoader implements BooleanSupplier {
   String platformName;
   BooleanSupplier presenceCheck;
   Runnable initRunnable;
   Consumer postLoadConsumer;
   static int loadedCount = 2;
   static List loadedPlatforms;

   public String getName() {
      return this.platformName;
   }

   public PlatformLoader(String var1, BooleanSupplier var2, Runnable var3, Consumer var4) {
      this.platformName = var1;
      this.presenceCheck = var2;
      this.initRunnable = var3;
      this.postLoadConsumer = var4;
   }

   public static void initPlatformList() {
      loadedCount = 0;
      loadedPlatforms = new ArrayList();
   }

   public void load(Logger var1) {
      if (this.presenceCheck.getAsBoolean()) {
         this.initRunnable.run();
         var1.info("Loaded Platform " + this.platformName);
         loadedCount++;
      } else {
         var1.severe("Platform " + this.platformName + " is not present");
      }
   }

   public void runPostLoad() {
      if (this.postLoadConsumer != null) {
         this.postLoadConsumer.accept(loadedPlatforms);
      }
   }

   public PlatformLoader(String var1, BooleanSupplier var2, Runnable var3) {
      this(var1, var2, var3, null);
   }
}
