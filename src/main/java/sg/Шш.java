package sg;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.function.Predicate;

public class Шш extends е9 implements AutoCloseable, Ж诶 {
   ъе field_195785_b;

   @Override
   public Collection getAllResourceLocations(ЩС var1, String var2, String var3, int var4, Predicate var5) {
      Collection var6 = super.getAllResourceLocations(var1, var2, var3, var4, var5);
      var6.addAll(this.field_195785_b.getFiles(var3, var2, var4, var5));
      return var6;
   }

   @Override
   protected InputStream getInputStreamVanilla(ЩС var1, до var2) {
      if (var1 == ЩС.CLIENT_RESOURCES) {
         File var3 = this.field_195785_b.getFile(var2);
         if (var3 != null && var3.exists()) {
            return new FileInputStream(var3);
         }
      }

      return super.getInputStreamVanilla(var1, var2);
   }

   public Шш(ъе var1) {
      super("minecraft", "realms", "voicechat");
      this.field_195785_b = var1;
   }

   @Override
   public boolean resourceExists(ЩС var1, до var2) {
      if (var1 == ЩС.CLIENT_RESOURCES) {
         File var3 = this.field_195785_b.getFile(var2);
         if (var3 != null && var3.exists()) {
            return true;
         }
      }

      return super.resourceExists(var1, var2);
   }

   @Override
   protected InputStream getInputStreamVanilla(String var1) {
      File var2 = this.field_195785_b.getFile(var1);
      return (InputStream)(var2 != null && var2.exists() ? new FileInputStream(var2) : super.getInputStreamVanilla(var1));
   }
}
