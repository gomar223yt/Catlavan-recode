package catlavan.util;

import catlavan.network.ViaVersionManager;
import java.io.File;
import java.util.LinkedList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class VideoCaptureBuilder implements BooleanSupplier {
   File outputFile;
   Integer quality;
   LinkedList steps = new LinkedList();
   BooleanSupplier condition;
   Supplier progressSupplier;
   Consumer progressConsumer;
   Consumer errorConsumer;
   Consumer completionConsumer;

   public void build() {
      if (ViaVersionManager.getInstance() == null) {
         if (this.outputFile != null && this.quality != null) {
            new ViaVersionManager(
               this.steps,
               this.outputFile,
               this.quality,
               this.condition,
               this.progressSupplier,
               this.progressConsumer,
               this.errorConsumer,
               this.completionConsumer
            );
         }
      }
   }

   public VideoCaptureBuilder withCompletionConsumer(Consumer var1) {
      this.completionConsumer = var1;
      return this;
   }

   public VideoCaptureBuilder withFile(File var1) {
      this.outputFile = var1;
      return this;
   }

   public static VideoCaptureBuilder create() {
      return new VideoCaptureBuilder();
   }

   public VideoCaptureBuilder withQuality(int var1) {
      this.quality = var1;
      return this;
   }

   public VideoCaptureBuilder withProgressSupplier(Supplier var1) {
      this.progressSupplier = var1;
      return this;
   }

   public VideoCaptureBuilder withStepAt(PlatformLoader var1, int var2) {
      this.steps.add(var2, var1);
      return this;
   }

   public VideoCaptureBuilder withProgressConsumer(Consumer var1) {
      this.progressConsumer = var1;
      return this;
   }

   public VideoCaptureBuilder withStep(PlatformLoader var1) {
      this.steps.add(var1);
      return this;
   }

   public VideoCaptureBuilder withCondition(BooleanSupplier var1) {
      this.condition = var1;
      return this;
   }

   public VideoCaptureBuilder withErrorConsumer(Consumer var1) {
      this.errorConsumer = var1;
      return this;
   }

   public VideoCaptureBuilder() {
      this.steps.add(ViaVersionManager.viaVersionPlatform);
      this.steps.add(ViaVersionManager.viaBackwardsPlatform);
   }
}
