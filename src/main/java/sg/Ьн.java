package sg;

import java.io.Closeable;
import java.io.IOException;

public class Ьн implements AutoCloseable, Closeable {
   IOException exception;
   Зж metadata;
   Н3 nativeImage;

   public Ьн(IOException var1) {
      this.exception = var1;
      this.metadata = null;
      this.nativeImage = null;
   }

   public Ьн(Зж var1, Н3 var2) {
      this.exception = null;
      this.metadata = var1;
      this.nativeImage = var2;
   }

   public Зж getMetadata() {
      return this.metadata;
   }

   public static Ьн getTextureData(Йу var0, до var1) {
      Ьо var2 = var0.getResource(var1);
      Н3 var3 = Н3.read(var2.getInputStream());
      Object var4 = null;
      var4 = (Зж)var2.getMetadata(Зж.SERIALIZER);
      Ьн var5 = new Ьн((Зж)var4, var3);
      if (var2 != null) {
         var2.close();
      }

      return var5;
   }

   public void checkException() {
      if (this.exception != null) {
         throw this.exception;
      }
   }

   public Н3 getNativeImage() {
      if (this.exception != null) {
         throw this.exception;
      } else {
         return this.nativeImage;
      }
   }

   @Override
   public void close() {
      if (this.nativeImage != null) {
         this.nativeImage.close();
      }
   }
}
