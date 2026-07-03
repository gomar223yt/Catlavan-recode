package sg;

import com.google.common.base.Charsets;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import sg.цф.西;

public class цф implements AutoCloseable {
   static ByteBuffer field_232996_c_;
   FileChannel field_232994_a_;
   FileLock field_232995_b_;

   public static boolean func_232999_b_(Path var0) {
      Path var1 = var0.resolve("session.lock");
      FileChannel var2 = FileChannel.open(var1, StandardOpenOption.WRITE);
      FileLock var3 = var2.tryLock();
      boolean var4 = var3 == null;
      if (var3 != null) {
         var3.close();
      }

      if (var2 != null) {
         var2.close();
      }

      return var4;
   }

   public static цф func_232998_a_(Path var0) {
      Path var1 = var0.resolve("session.lock");
      if (!Files.isDirectory(var0)) {
         Files.createDirectories(var0);
      }

      FileChannel var2 = FileChannel.open(var1, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
      var2.write(field_232996_c_.duplicate());
      var2.force(true);
      FileLock var3 = var2.tryLock();
      if (var3 == null) {
         throw 西.func_233000_a_(var1);
      } else {
         return new цф(var2, var3);
      }
   }

   private цф(FileChannel var1, FileLock var2) {
      this.field_232994_a_ = var1;
      this.field_232995_b_ = var2;
   }

   public boolean func_232997_a_() {
      return this.field_232995_b_.isValid();
   }

   @Override
   public void close() {
      if (this.field_232995_b_.isValid()) {
         this.field_232995_b_.release();
      }

      if (this.field_232994_a_.isOpen()) {
         this.field_232994_a_.close();
      }
   }

   public static void ФЗ() {
      byte[] var0 = "☃".getBytes(Charsets.UTF_8);
      field_232996_c_ = ByteBuffer.allocateDirect(var0.length);
      field_232996_c_.put(var0);
      ((Buffer)field_232996_c_).flip();
   }
}
