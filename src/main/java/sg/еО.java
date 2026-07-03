package sg;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class еО implements AutoCloseable {
   IntBuffer offsets;
   Path field_227124_d_;
   FileChannel dataFile;
   Logger LOGGER;
   ByteBuffer field_227126_f_ = ByteBuffer.allocateDirect(8192);
   ДС field_227128_i_ = new ДС();
   Хм field_227125_e_;
   IntBuffer chunkTimestamps;
   ByteBuffer field_227123_b_;

   private int getOffset(ъС var1) {
      return this.offsets.get(getIndex(var1));
   }

   private static int func_227142_b_(int var0) {
      return var0 >> 8 & 16777215;
   }

   private static int func_227144_c_(int var0) {
      return (var0 + 4096 - 1) / 4096;
   }

   private Path func_227145_e_(ъС var1) {
      String var2 = "c." + var1.x + "." + var1.z + ".mcc";
      return this.field_227124_d_.resolve(var2);
   }

   public void func_235985_a_() {
      this.dataFile.force(true);
   }

   private DataInputStream func_227133_a_(ъС var1, byte var2) {
      Path var3 = this.func_227145_e_(var1);
      if (!Files.isRegularFile(var3)) {
         LOGGER.error("External chunk path {} is not file", var3);
         return null;
      } else {
         return this.func_227134_a_(var1, var2, Files.newInputStream(var3));
      }
   }

   public еО(Path var1, Path var2, Хм var3, boolean var4) {
      this.field_227125_e_ = var3;
      if (!Files.isDirectory(var2)) {
         throw new IllegalArgumentException("Expected directory, got " + var2.toAbsolutePath());
      } else {
         this.field_227124_d_ = var2;
         this.offsets = this.field_227126_f_.asIntBuffer();
         ((Buffer)this.offsets).limit(1024);
         ((Buffer)this.field_227126_f_).position(4096);
         this.chunkTimestamps = this.field_227126_f_.asIntBuffer();
         if (var4) {
            this.dataFile = FileChannel.open(var1, StandardOpenOption.CREATE, StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.DSYNC);
         } else {
            this.dataFile = FileChannel.open(var1, StandardOpenOption.CREATE, StandardOpenOption.READ, StandardOpenOption.WRITE);
         }

         this.field_227128_i_.func_227120_a_(0, 2);
         ((Buffer)this.field_227126_f_).position(0);
         int var5 = this.dataFile.read(this.field_227126_f_, 0L);
         if (var5 != -1) {
            if (var5 != 8192) {
               LOGGER.warn("Region file {} has truncated header: {}", var1, var5);
            }

            long var6 = Files.size(var1);

            for (int var8 = 0; var8 < 1024; var8++) {
               int var9 = this.offsets.get(var8);
               if (var9 != 0) {
                  int var10 = func_227142_b_(var9);
                  int var11 = func_227131_a_(var9);
                  if (var10 < 2) {
                     LOGGER.warn("Region file {} has invalid sector at index: {}; sector {} overlaps with header", var1, var8, var10);
                     this.offsets.put(var8, 0);
                  } else if (var11 == 0) {
                     LOGGER.warn("Region file {} has an invalid sector at index: {}; size has to be > 0", var1, var8);
                     this.offsets.put(var8, 0);
                  } else if ((long)var10 * 4096L > var6) {
                     LOGGER.warn("Region file {} has an invalid sector at index: {}; sector {} is out of bounds", var1, var8, var10);
                     this.offsets.put(var8, 0);
                  } else {
                     this.field_227128_i_.func_227120_a_(var10, var11);
                  }
               }
            }
         }
      }
   }

   @Override
   public void close() {
      this.func_227143_c_();
      this.dataFile.force(true);
      this.dataFile.close();
   }

   private static int func_227131_a_(int var0) {
      return var0 & 0xFF;
   }

   private static boolean func_227130_a_(byte var0) {
      return (var0 & 128) != 0;
   }

   protected synchronized void func_227135_a_(ъС var1, ByteBuffer var2) {
      int var3 = getIndex(var1);
      int var4 = this.offsets.get(var3);
      int var5 = func_227142_b_(var4);
      int var6 = func_227131_a_(var4);
      int var7 = var2.remaining();
      int var8 = func_227144_c_(var7);
      int var9;
      еО$ф var10;
      if (var8 >= 256) {
         Path var11 = this.func_227145_e_(var1);
         LOGGER.warn("Saving oversized chunk {} ({} bytes} to external file {}", var1, var7, var11);
         var8 = 1;
         var9 = this.field_227128_i_.func_227119_a_(var8);
         var10 = this.func_227138_a_(var11, var2);
         ByteBuffer var12 = this.func_227129_a_();
         this.dataFile.write(var12, (long)(var9 * 4096));
      } else {
         var9 = this.field_227128_i_.func_227119_a_(var8);
         var10 = () -> Files.deleteIfExists(this.func_227145_e_(var1));
         this.dataFile.write(var2, (long)(var9 * 4096));
      }

      int var13 = (int)(诶У.millisecondsSinceEpoch() / 1000L);
      this.offsets.put(var3, this.func_227132_a_(var9, var8));
      this.chunkTimestamps.put(var3, var13);
      this.func_227140_b_();
      var10.run();
      if (var5 != 0) {
         this.field_227128_i_.func_227121_b_(var5, var6);
      }
   }

   private void func_227140_b_() {
      ((Buffer)this.field_227126_f_).position(0);
      this.dataFile.write(this.field_227126_f_, 0L);
   }

   private static byte func_227141_b_(byte var0) {
      return (byte)(var0 & -129);
   }

   public еО(File var1, File var2, boolean var3) {
      this(var1.toPath(), var2.toPath(), Хм.field_227159_b_, var3);
   }

   private ByteBuffer func_227129_a_() {
      ByteBuffer var1 = ByteBuffer.allocate(5);
      var1.putInt(1);
      var1.put((byte)(this.field_227125_e_.func_227165_a_() | 128));
      ((Buffer)var1).flip();
      return var1;
   }

   private int func_227132_a_(int var1, int var2) {
      return var1 << 8 | var2;
   }

   private static ByteArrayInputStream func_227137_a_(ByteBuffer var0, int var1) {
      return new ByteArrayInputStream(var0.array(), var0.position(), var1);
   }

   public boolean func_222662_b(ъС var1) {
      int var2 = this.getOffset(var1);
      if (var2 == 0) {
         return false;
      } else {
         int var3 = func_227142_b_(var2);
         int var4 = func_227131_a_(var2);
         ByteBuffer var5 = ByteBuffer.allocate(5);
         this.dataFile.read(var5, (long)(var3 * 4096));
         ((Buffer)var5).flip();
         if (var5.remaining() != 5) {
            return false;
         } else {
            int var6 = var5.getInt();
            byte var7 = var5.get();
            if (func_227130_a_(var7)) {
               if (!Хм.func_227170_b_(func_227141_b_(var7))) {
                  return false;
               }

               if (!Files.isRegularFile(this.func_227145_e_(var1))) {
                  return false;
               }
            } else {
               if (!Хм.func_227170_b_(var7)) {
                  return false;
               }

               if (var6 == 0) {
                  return false;
               }

               int var8 = var6 - 1;
               if (var8 < 0 || var8 > 4096 * var4) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private еО$ф func_227138_a_(Path var1, ByteBuffer var2) {
      Path var3 = Files.createTempFile(this.field_227124_d_, "tmp", (String)null);
      FileChannel var4 = FileChannel.open(var3, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
      ((Buffer)var2).position(5);
      var4.write(var2);
      if (var4 != null) {
         var4.close();
      }

      return () -> Files.move(var3, var1, StandardCopyOption.REPLACE_EXISTING);
   }

   public synchronized DataInputStream func_222666_a(ъС var1) {
      int var2 = this.getOffset(var1);
      if (var2 == 0) {
         return null;
      } else {
         int var3 = func_227142_b_(var2);
         int var4 = func_227131_a_(var2);
         int var5 = var4 * 4096;
         ByteBuffer var6 = ByteBuffer.allocate(var5);
         this.dataFile.read(var6, (long)(var3 * 4096));
         ((Buffer)var6).flip();
         if (var6.remaining() < 5) {
            LOGGER.error("Chunk {} header is truncated: expected {} but read {}", var1, var5, var6.remaining());
            return null;
         } else {
            int var7 = var6.getInt();
            byte var8 = var6.get();
            if (var7 == 0) {
               LOGGER.warn("Chunk {} is allocated, but stream is missing", var1);
               return null;
            } else {
               int var9 = var7 - 1;
               if (func_227130_a_(var8)) {
                  if (var9 != 0) {
                     LOGGER.warn("Chunk has both internal and external streams");
                  }

                  return this.func_227133_a_(var1, func_227141_b_(var8));
               } else if (var9 > var6.remaining()) {
                  LOGGER.error("Chunk {} stream is truncated: expected {} but read {}", var1, var9, var6.remaining());
                  return null;
               } else if (var9 < 0) {
                  LOGGER.error("Declared size {} of chunk {} is negative", var7, var1);
                  return null;
               } else {
                  return this.func_227134_a_(var1, var8, func_227137_a_(var6, var9));
               }
            }
         }
      }
   }

   private DataInputStream func_227134_a_(ъС var1, byte var2, InputStream var3) {
      Хм var4 = Хм.func_227166_a_(var2);
      if (var4 == null) {
         LOGGER.error("Chunk {} has invalid chunk stream version {}", var1, var2);
         return null;
      } else {
         return new DataInputStream(new BufferedInputStream(var4.func_227168_a_(var3)));
      }
   }

   public DataOutputStream func_222661_c(ъС var1) {
      return new DataOutputStream(new BufferedOutputStream(this.field_227125_e_.func_227169_a_(new еО$西(this, var1))));
   }

   public static void жж() {
      LOGGER = LogManager.getLogger();
      field_227123_b_ = ByteBuffer.allocateDirect(1);
   }

   private void func_227143_c_() {
      int var1 = (int)this.dataFile.size();
      int var2 = func_227144_c_(var1) * 4096;
      if (var1 != var2) {
         ByteBuffer var3 = field_227123_b_.duplicate();
         ((Buffer)var3).position(0);
         this.dataFile.write(var3, (long)(var2 - 1));
      }
   }

   private static int getIndex(ъС var0) {
      return var0.getRegionPositionX() + var0.getRegionPositionZ() * 32;
   }

   public boolean contains(ъС var1) {
      return this.getOffset(var1) != 0;
   }
}
