package sg;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.function.BooleanSupplier;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class В1 implements BooleanSupplier {
   private static 衣弟 read(DataInput var0, int var1, _5 var2) {
      byte var3 = var0.readByte();
      if (var3 == 0) {
         return жу.INSTANCE;
      } else {
         var0.readUTF();
         return гЧ.getGetTypeByID(var3).readNBT(var0, var1, var2);
      }
   }

   public static void write(ЛЛ var0, DataOutput var1) {
      writeTag(var0, var1);
   }

   public static ЛЛ readCompressed(File var0) {
      FileInputStream var2 = new FileInputStream(var0);
      ЛЛ var1 = readCompressed(var2);
      var2.close();
      return var1;
   }

   public static ЛЛ read(File var0) {
      if (!var0.exists()) {
         return null;
      } else {
         FileInputStream var2 = new FileInputStream(var0);
         DataInputStream var3 = new DataInputStream(var2);
         ЛЛ var1 = read(var3, _5.INFINITE);
         var3.close();
         var2.close();
         return var1;
      }
   }

   public static void writeCompressed(ЛЛ var0, OutputStream var1) {
      DataOutputStream var2 = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(var1)));
      write(var0, var2);
      var2.close();
   }

   public static void writeCompressed(ЛЛ var0, File var1) {
      FileOutputStream var2 = new FileOutputStream(var1);
      writeCompressed(var0, var2);
      var2.close();
   }

   public static void write(ЛЛ var0, File var1) {
      FileOutputStream var2 = new FileOutputStream(var1);
      DataOutputStream var3 = new DataOutputStream(var2);
      write(var0, var3);
      var3.close();
      var2.close();
   }

   public static ЛЛ read(DataInput var0, _5 var1) {
      衣弟 var2 = read(var0, 0, var1);
      if (var2 instanceof ЛЛ) {
         return (ЛЛ)var2;
      } else {
         throw new IOException("Root tag must be a named compound tag");
      }
   }

   private static void writeTag(衣弟 var0, DataOutput var1) {
      var1.writeByte(var0.getId());
      if (var0.getId() != 0) {
         var1.writeUTF("");
         var0.write(var1);
      }
   }

   public static ЛЛ readCompressed(InputStream var0) {
      DataInputStream var2 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(var0)));
      ЛЛ var1 = read(var2, _5.INFINITE);
      var2.close();
      return var1;
   }

   public static ЛЛ read(DataInput var0) {
      return read(var0, _5.INFINITE);
   }
}
