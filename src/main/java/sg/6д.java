package sg;

import catlavan.util.OptiFineForgeCompat;
import catlavan.util.Reflector;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.PartialResult;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.ByteProcessor;
import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

public class 6д extends ByteBuf implements ReferenceCounted, Comparable {
   ByteBuf buf;
   Map customData;

   public ByteBuf setIntLE(int var1, int var2) {
      return this.buf.setIntLE(var1, var2);
   }

   public int getUnsignedShortLE(int var1) {
      return this.buf.getUnsignedShortLE(var1);
   }

   public до readResourceLocation() {
      return new до(this.readString(32767));
   }

   public ByteBuf writeMediumLE(int var1) {
      return this.buf.writeMediumLE(var1);
   }

   public ByteBuf writeMedium(int var1) {
      return this.buf.writeMedium(var1);
   }

   public long getUnsignedInt(int var1) {
      return this.buf.getUnsignedInt(var1);
   }

   public CharSequence readCharSequence(int var1, Charset var2) {
      return this.buf.readCharSequence(var1, var2);
   }

   public byte getByte(int var1) {
      return this.buf.getByte(var1);
   }

   public int maxWritableBytes() {
      return this.buf.maxWritableBytes();
   }

   public boolean isWritable() {
      return this.buf.isWritable();
   }

   public ByteBuf readBytes(OutputStream var1, int var2) {
      return this.buf.readBytes(var1, var2);
   }

   public int forEachByteDesc(int var1, int var2, ByteProcessor var3) {
      return this.buf.forEachByteDesc(var1, var2, var3);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.buf.setBytes(var1, var2, var3, var4);
   }

   public int readerIndex() {
      return this.buf.readerIndex();
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      return this.buf.getBytes(var1, var2);
   }

   public ByteBuf resetReaderIndex() {
      return this.buf.resetReaderIndex();
   }

   public short getUnsignedByte(int var1) {
      return this.buf.getUnsignedByte(var1);
   }

   public щЖ readTextComponent() {
      return щЖ$西.getComponentFromJson(this.readString(262144));
   }

   public ByteBuf setMediumLE(int var1, int var2) {
      return this.buf.setMediumLE(var1, var2);
   }

   public ByteBuf writeBytes(ByteBuf var1) {
      return this.buf.writeBytes(var1);
   }

   public long readLong() {
      return this.buf.readLong();
   }

   public boolean release() {
      return this.buf.release();
   }

   public float getFloat(int var1) {
      return this.buf.getFloat(var1);
   }

   public ByteBuf setBytes(int var1, byte[] var2) {
      return this.buf.setBytes(var1, var2);
   }

   public int bytesBefore(byte var1) {
      return this.buf.bytesBefore(var1);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) {
      return this.buf.getBytes(var1, var2, var3);
   }

   public short readUnsignedByte() {
      return this.buf.readUnsignedByte();
   }

   public 6д writeCompoundTag(ЛЛ var1) {
      if (var1 == null) {
         this.writeByte(0);
      } else {
         В1.write(var1, new ByteBufOutputStream(this));
      }

      return this;
   }

   public 6д writeResourceLocation(до var1) {
      this.writeString(var1.toString());
      return this;
   }

   public ByteBuf retain(int var1) {
      return this.buf.retain(var1);
   }

   public ByteBuf markReaderIndex() {
      return this.buf.markReaderIndex();
   }

   public ByteBuf writeBytes(ByteBuffer var1) {
      return this.buf.writeBytes(var1);
   }

   public byte[] array() {
      return this.buf.array();
   }

   public ByteBuf setZero(int var1, int var2) {
      return this.buf.setZero(var1, var2);
   }

   public ЛЛ func_244273_m() {
      return this.func_244272_a(_5.INFINITE);
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) {
      return this.buf.setBytes(var1, var2, var3, var5);
   }

   public int indexOf(int var1, int var2, byte var3) {
      return this.buf.indexOf(var1, var2, var3);
   }

   public int forEachByteDesc(ByteProcessor var1) {
      return this.buf.forEachByteDesc(var1);
   }

   public ByteBufAllocator alloc() {
      return this.buf.alloc();
   }

   public ByteBuf writeZero(int var1) {
      return this.buf.writeZero(var1);
   }

   public void writeBlockRay(8衣 var1) {
      цМ var2 = var1.getPos();
      this.writeBlockPos(var2);
      this.writeEnumValue(var1.getFace());
      Ды var3 = var1.getHitVec();
      this.writeFloat((float)(var3.x - (double)var2.getX()));
      this.writeFloat((float)(var3.y - (double)var2.getY()));
      this.writeFloat((float)(var3.z - (double)var2.getZ()));
      this.writeBoolean(var1.isInside());
   }

   public ByteBuf readBytes(ByteBuf var1, int var2) {
      return this.buf.readBytes(var1, var2);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2) {
      return this.buf.getBytes(var1, var2);
   }

   public byte[] readByteArray() {
      return this.readByteArray(this.readableBytes());
   }

   public 6д writeByteArray(byte[] var1) {
      this.writeVarInt(var1.length);
      this.writeBytes(var1);
      return this;
   }

   public int readUnsignedMediumLE() {
      return this.buf.readUnsignedMediumLE();
   }

   public ByteBuf readBytes(ByteBuf var1) {
      return this.buf.readBytes(var1);
   }

   public boolean readBoolean() {
      return this.buf.readBoolean();
   }

   public int compareTo(ByteBuf var1) {
      return this.buf.compareTo(var1);
   }

   public ByteBuf markWriterIndex() {
      return this.buf.markWriterIndex();
   }

   public String readString() {
      return this.readString(32767);
   }

   public int getUnsignedMediumLE(int var1) {
      return this.buf.getUnsignedMediumLE(var1);
   }

   public int[] readVarIntArray(int var1) {
      int var2 = this.readVarInt();
      if (var2 > var1) {
         throw new DecoderException("VarIntArray with size " + var2 + " is bigger than allowed " + var1);
      } else {
         int[] var3 = new int[var2];

         for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = this.readVarInt();
         }

         return var3;
      }
   }

   public ЛЛ func_244272_a(_5 var1) {
      int var2 = this.readerIndex();
      byte var3 = this.readByte();
      if (var3 == 0) {
         return null;
      } else {
         this.readerIndex(var2);
         return В1.read(new ByteBufInputStream(this), var1);
      }
   }

   public ByteBuf writeLong(long var1) {
      return this.buf.writeLong(var1);
   }

   public int readBytes(GatheringByteChannel var1, int var2) {
      return this.buf.readBytes(var1, var2);
   }

   public мЕ readItemStack() {
      if (!this.readBoolean()) {
         return мЕ.EMPTY;
      } else {
         int var1 = this.readVarInt();
         byte var2 = this.readByte();
         мЕ var3 = new мЕ(ф9.getItemById(var1), var2);
         if (Reflector.iForgeItemStackReadShareTag.3ч()) {
            Reflector.invokeObject(var3, Reflector.iForgeItemStackReadShareTag, this.readCompoundTag());
         } else {
            var3.setTag(this.readCompoundTag());
         }

         return var3;
      }
   }

   public ByteBuf readerIndex(int var1) {
      return this.buf.readerIndex(var1);
   }

   @Override
   public int hashCode() {
      return this.buf.hashCode();
   }

   public Date readTime() {
      return new Date(this.readLong());
   }

   public ByteBuffer nioBuffer() {
      return this.buf.nioBuffer();
   }

   public double getDouble(int var1) {
      return this.buf.getDouble(var1);
   }

   public ByteBuf setChar(int var1, int var2) {
      return this.buf.setChar(var1, var2);
   }

   public 6д writeTime(Date var1) {
      this.writeLong(var1.getTime());
      return this;
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      return this.buf.readBytes(var1);
   }

   public ByteBuf readSlice(int var1) {
      return this.buf.readSlice(var1);
   }

   public ByteBuf writeChar(int var1) {
      return this.buf.writeChar(var1);
   }

   public int writeCharSequence(CharSequence var1, Charset var2) {
      return this.buf.writeCharSequence(var1, var2);
   }

   public int getUnsignedMedium(int var1) {
      return this.buf.getUnsignedMedium(var1);
   }

   public ByteBuf clear() {
      return this.buf.clear();
   }

   public Map getCustomData() {
      return this.customData;
   }

   public ByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return this.buf.readBytes(var1, var2, var3);
   }

   public int readMediumLE() {
      return this.buf.readMediumLE();
   }

   public long readUnsignedIntLE() {
      return this.buf.readUnsignedIntLE();
   }

   public int forEachByte(ByteProcessor var1) {
      return this.buf.forEachByte(var1);
   }

   public ByteBuf setShortLE(int var1, int var2) {
      return this.buf.setShortLE(var1, var2);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return this.buf.setBytes(var1, var2, var3);
   }

   public boolean hasArray() {
      return this.buf.hasArray();
   }

   @Override
   public boolean equals(Object var1) {
      return this.buf.equals(var1);
   }

   public _д/* $VF was: 6д*/(ByteBuf var1) {
      this.buf = var1;
   }

   public Object func_240628_a_(Codec var1) {
      ЛЛ var2 = this.func_244273_m();
      DataResult var3 = var1.parse(аб.INSTANCE, var2);
      if (var3.error().isPresent()) {
         throw new IOException("Failed to decode: " + ((PartialResult)var3.error().get()).message() + " " + var2);
      } else {
         return var3.result().get();
      }
   }

   public ByteBuf touch(Object var1) {
      return this.buf.touch(var1);
   }

   public boolean getBoolean(int var1) {
      return this.buf.getBoolean(var1);
   }

   public int ensureWritable(int var1, boolean var2) {
      return this.buf.ensureWritable(var1, var2);
   }

   @Override
   public String toString() {
      return this.buf.toString();
   }

   public long getUnsignedIntLE(int var1) {
      return this.buf.getUnsignedIntLE(var1);
   }

   public boolean isReadable(int var1) {
      return this.buf.isReadable(var1);
   }

   public boolean release(int var1) {
      return this.buf.release(var1);
   }

   public int bytesBefore(int var1, int var2, byte var3) {
      return this.buf.bytesBefore(var1, var2, var3);
   }

   public ByteBuf duplicate() {
      return this.buf.duplicate();
   }

   public ByteBuf readRetainedSlice(int var1) {
      return this.buf.readRetainedSlice(var1);
   }

   public ByteBuf writeBoolean(boolean var1) {
      return this.buf.writeBoolean(var1);
   }

   public ByteBuf retainedSlice(int var1, int var2) {
      return this.buf.retainedSlice(var1, var2);
   }

   public int readVarInt() {
      int var1 = 0;
      int var2 = 0;

      byte var3;
      do {
         var3 = this.readByte();
         var1 |= (var3 & 127) << var2++ * 7;
         if (var2 > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((var3 & 128) == 128);

      return var1;
   }

   public ByteBuf writeLongLE(long var1) {
      return this.buf.writeLongLE(var1);
   }

   public ByteBuf touch() {
      return this.buf.touch();
   }

   public ByteBuf setBytes(int var1, ByteBuf var2) {
      return this.buf.setBytes(var1, var2);
   }

   public ByteBuf writeShort(int var1) {
      return this.buf.writeShort(var1);
   }

   public ByteBuf copy(int var1, int var2) {
      return this.buf.copy(var1, var2);
   }

   public short readShort() {
      return this.buf.readShort();
   }

   public int writableBytes() {
      return this.buf.writableBytes();
   }

   public short getShort(int var1) {
      return this.buf.getShort(var1);
   }

   public double readDouble() {
      return this.buf.readDouble();
   }

   public ByteBuf setLong(int var1, long var2) {
      return this.buf.setLong(var1, var2);
   }

   public long[] readLongArray(long[] var1) {
      return this.readLongArray(var1, this.readableBytes() / 8);
   }

   public 6д writeString(String var1) {
      return this.writeString(var1, 32767);
   }

   public 6д writeLongArray(long[] var1) {
      this.writeVarInt(var1.length);

      for (long var5 : var1) {
         this.writeLong(var5);
      }

      return this;
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return this.buf.writeBytes(var1, var2, var3);
   }

   public ByteBuf unwrap() {
      return this.buf.unwrap();
   }

   public int readIntLE() {
      return this.buf.readIntLE();
   }

   public цМ readBlockPos() {
      return цМ.fromLong(this.readLong());
   }

   public ByteBuf retainedSlice() {
      return this.buf.retainedSlice();
   }

   public int getInt(int var1) {
      return this.buf.getInt(var1);
   }

   public 6д writeVarLong(long var1) {
      while ((var1 & -128L) != 0L) {
         this.writeByte((int)(var1 & 127L) | 128);
         var1 >>>= 7;
      }

      this.writeByte((int)var1);
      return this;
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      return this.buf.nioBuffers(var1, var2);
   }

   public ByteBuf discardSomeReadBytes() {
      return this.buf.discardSomeReadBytes();
   }

   public 6д writeItemStack(мЕ var1, boolean var2) {
      if (var1.isEmpty()) {
         this.writeBoolean(false);
      } else {
         this.writeBoolean(true);
         ф9 var3 = var1.getItem();
         this.writeVarInt(ф9.getIdFromItem(var3));
         this.writeByte(var1.getCount());
         ЛЛ var4 = null;
         if (OptiFineForgeCompat.isItemDamageable(var3, var1) || var3.shouldSyncTag()) {
            if (var2 && Reflector.iForgeItemStackGetShareTag.3ч()) {
               var4 = (ЛЛ)Reflector.invokeObject(var1, Reflector.iForgeItemStackGetShareTag);
            } else {
               var4 = var1.getTag();
            }
         }

         this.writeCompoundTag(var4);
      }

      return this;
   }

   public char readChar() {
      return this.buf.readChar();
   }

   public ByteBuf readBytes(byte[] var1) {
      return this.buf.readBytes(var1);
   }

   public long readUnsignedInt() {
      return this.buf.readUnsignedInt();
   }

   public 6д writeEnumValue(Enum var1) {
      return this.writeVarInt(var1.ordinal());
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) {
      return this.buf.getBytes(var1, var2, var3);
   }

   public static int getVarIntSize(int var0) {
      for (int var1 = 1; var1 < 5; var1++) {
         if ((var0 & -1 << var1 * 7) == 0) {
            return var1;
         }
      }

      return 5;
   }

   public int getUnsignedShort(int var1) {
      return this.buf.getUnsignedShort(var1);
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      return this.buf.nioBuffer(var1, var2);
   }

   public int writerIndex() {
      return this.buf.writerIndex();
   }

   public int readMedium() {
      return this.buf.readMedium();
   }

   public int getMedium(int var1) {
      return this.buf.getMedium(var1);
   }

   public ByteBuf getBytes(int var1, byte[] var2) {
      return this.buf.getBytes(var1, var2);
   }

   public String readString(int var1) {
      int var2 = this.readVarInt();
      if (var2 > var1 * 4) {
         throw new DecoderException("The received encoded string buffer length is longer than maximum allowed (" + var2 + " > " + var1 * 4 + ")");
      } else if (var2 < 0) {
         throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
      } else {
         String var3 = this.toString(this.readerIndex(), var2, StandardCharsets.UTF_8);
         this.readerIndex(this.readerIndex() + var2);
         if (var3.length() > var1) {
            throw new DecoderException("The received string length is longer than maximum allowed (" + var2 + " > " + var1 + ")");
         } else {
            return var3;
         }
      }
   }

   public ByteBuf asReadOnly() {
      return this.buf.asReadOnly();
   }

   public int refCnt() {
      return this.buf.refCnt();
   }

   public ByteBuf writeFloat(float var1) {
      return this.buf.writeFloat(var1);
   }

   public ByteBuf writeByte(int var1) {
      return this.buf.writeByte(var1);
   }

   public 6д writeItemStack(мЕ var1) {
      return this.writeItemStack(var1, true);
   }

   public long memoryAddress() {
      return this.buf.memoryAddress();
   }

   public long readLongLE() {
      return this.buf.readLongLE();
   }

   public Object getCustomData(String var1) {
      return this.customData == null ? null : this.customData.get(var1);
   }

   public ByteBuf setInt(int var1, int var2) {
      return this.buf.setInt(var1, var2);
   }

   public 6д writeUniqueId(UUID var1) {
      this.writeLong(var1.getMostSignificantBits());
      this.writeLong(var1.getLeastSignificantBits());
      return this;
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      return this.buf.setBytes(var1, var2, var3, var4);
   }

   public ByteBuf writeInt(int var1) {
      return this.buf.writeInt(var1);
   }

   public ByteBuf order(ByteOrder var1) {
      return this.buf.order(var1);
   }

   public byte readByte() {
      return this.buf.readByte();
   }

   public ByteBuf capacity(int var1) {
      return this.buf.capacity(var1);
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      return this.buf.readBytes(var1, var2, var3);
   }

   public Гд readSectionPos() {
      return Гд.from(this.readLong());
   }

   public short getShortLE(int var1) {
      return this.buf.getShortLE(var1);
   }

   public byte[] readByteArray(int var1) {
      int var2 = this.readVarInt();
      if (var2 > var1) {
         throw new DecoderException("ByteArray with size " + var2 + " is bigger than allowed " + var1);
      } else {
         byte[] var3 = new byte[var2];
         this.readBytes(var3);
         return var3;
      }
   }

   public long readVarLong() {
      long var1 = 0L;
      int var3 = 0;

      byte var4;
      do {
         var4 = this.readByte();
         var1 |= (long)(var4 & 127) << var3++ * 7;
         if (var3 > 10) {
            throw new RuntimeException("VarLong too big");
         }
      } while ((var4 & 128) == 128);

      return var1;
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      return this.buf.getBytes(var1, var2, var3, var4);
   }

   public void setCustomData(Map var1) {
      this.customData = var1;
   }

   public 6д writeString(String var1, int var2) {
      byte[] var3 = var1.getBytes(StandardCharsets.UTF_8);
      if (var3.length > var2) {
         throw new EncoderException("String too big (was " + var3.length + " bytes encoded, max " + var2 + ")");
      } else {
         this.writeVarInt(var3.length);
         this.writeBytes(var3);
         return this;
      }
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) {
      return this.buf.setBytes(var1, var2, var3);
   }

   public 6д writeVarInt(int var1) {
      while ((var1 & -128) != 0) {
         this.writeByte(var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.writeByte(var1);
      return this;
   }

   public ByteBuf resetWriterIndex() {
      return this.buf.resetWriterIndex();
   }

   public long getLongLE(int var1) {
      return this.buf.getLongLE(var1);
   }

   public int[] readVarIntArray() {
      return this.readVarIntArray(this.readableBytes());
   }

   public ByteBuf writeDouble(double var1) {
      return this.buf.writeDouble(var1);
   }

   public long[] readLongArray(long[] var1, int var2) {
      int var3 = this.readVarInt();
      if (var1 == null || var1.length != var3) {
         if (var3 > var2) {
            throw new DecoderException("LongArray with size " + var3 + " is bigger than allowed " + var2);
         }

         var1 = new long[var3];
      }

      for (int var4 = 0; var4 < var1.length; var4++) {
         var1[var4] = this.readLong();
      }

      return var1;
   }

   public ByteBuf writeBytes(byte[] var1) {
      return this.buf.writeBytes(var1);
   }

   public long getLong(int var1) {
      return this.buf.getLong(var1);
   }

   public int bytesBefore(int var1, byte var2) {
      return this.buf.bytesBefore(var1, var2);
   }

   public boolean isReadOnly() {
      return this.buf.isReadOnly();
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      return this.buf.internalNioBuffer(var1, var2);
   }

   public ByteBuf skipBytes(int var1) {
      return this.buf.skipBytes(var1);
   }

   public ByteBuf discardReadBytes() {
      return this.buf.discardReadBytes();
   }

   public ByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return this.buf.writeBytes(var1, var2, var3);
   }

   public ByteBuf ensureWritable(int var1) {
      return this.buf.ensureWritable(var1);
   }

   public ЛЛ readCompoundTag() {
      return this.func_244272_a(new _5(2097152L));
   }

   public ByteBuf writerIndex(int var1) {
      return this.buf.writerIndex(var1);
   }

   public ByteBuf setFloat(int var1, float var2) {
      return this.buf.setFloat(var1, var2);
   }

   public boolean hasMemoryAddress() {
      return this.buf.hasMemoryAddress();
   }

   public CharSequence getCharSequence(int var1, int var2, Charset var3) {
      return this.buf.getCharSequence(var1, var2, var3);
   }

   public int readUnsignedShort() {
      return this.buf.readUnsignedShort();
   }

   public UUID readUniqueId() {
      return new UUID(this.readLong(), this.readLong());
   }

   public String toString(Charset var1) {
      return this.buf.toString(var1);
   }

   public 6д writeTextComponent(щЖ var1) {
      return this.writeString(щЖ$西.toJson(var1), 262144);
   }

   public ByteBuf retainedDuplicate() {
      return this.buf.retainedDuplicate();
   }

   public ByteBuf writeIntLE(int var1) {
      return this.buf.writeIntLE(var1);
   }

   public ByteBuf setByte(int var1, int var2) {
      return this.buf.setByte(var1, var2);
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      return this.buf.setBytes(var1, var2);
   }

   public float readFloat() {
      return this.buf.readFloat();
   }

   public int writeBytes(InputStream var1, int var2) {
      return this.buf.writeBytes(var1, var2);
   }

   public int nioBufferCount() {
      return this.buf.nioBufferCount();
   }

   public ByteBuf slice(int var1, int var2) {
      return this.buf.slice(var1, var2);
   }

   public int maxCapacity() {
      return this.buf.maxCapacity();
   }

   public ByteBuf slice() {
      return this.buf.slice();
   }

   public ByteBuf setShort(int var1, int var2) {
      return this.buf.setShort(var1, var2);
   }

   public void func_240629_a_(Codec var1, Object var2) {
      DataResult var3 = var1.encodeStart(аб.INSTANCE, var2);
      if (var3.error().isPresent()) {
         throw new IOException("Failed to encode: " + ((PartialResult)var3.error().get()).message() + " " + var2);
      } else {
         this.writeCompoundTag((ЛЛ)var3.result().get());
      }
   }

   public ByteBuf retain() {
      return this.buf.retain();
   }

   public int readUnsignedMedium() {
      return this.buf.readUnsignedMedium();
   }

   public boolean isWritable(int var1) {
      return this.buf.isWritable(var1);
   }

   public ByteBuf setLongLE(int var1, long var2) {
      return this.buf.setLongLE(var1, var2);
   }

   public int readUnsignedShortLE() {
      return this.buf.readUnsignedShortLE();
   }

   public int arrayOffset() {
      return this.buf.arrayOffset();
   }

   public int readableBytes() {
      return this.buf.readableBytes();
   }

   public ByteBuf setBoolean(int var1, boolean var2) {
      return this.buf.setBoolean(var1, var2);
   }

   public int setCharSequence(int var1, CharSequence var2, Charset var3) {
      return this.buf.setCharSequence(var1, var2, var3);
   }

   public char getChar(int var1) {
      return this.buf.getChar(var1);
   }

   public _д/* $VF was: 6д*/(ByteBuf var1, Map var2) {
      this.buf = var1;
      this.customData = var2;
   }

   public ByteOrder order() {
      return this.buf.order();
   }

   public int setBytes(int var1, InputStream var2, int var3) {
      return this.buf.setBytes(var1, var2, var3);
   }

   public int readBytes(FileChannel var1, long var2, int var4) {
      return this.buf.readBytes(var1, var2, var4);
   }

   public int writeBytes(ScatteringByteChannel var1, int var2) {
      return this.buf.writeBytes(var1, var2);
   }

   public int writeBytes(FileChannel var1, long var2, int var4) {
      return this.buf.writeBytes(var1, var2, var4);
   }

   public ByteBuf setIndex(int var1, int var2) {
      return this.buf.setIndex(var1, var2);
   }

   public int getIntLE(int var1) {
      return this.buf.getIntLE(var1);
   }

   public ByteBuffer[] nioBuffers() {
      return this.buf.nioBuffers();
   }

   public String toString(int var1, int var2, Charset var3) {
      return this.buf.toString(var1, var2, var3);
   }

   public ByteBuf copy() {
      return this.buf.copy();
   }

   public ByteBuf setMedium(int var1, int var2) {
      return this.buf.setMedium(var1, var2);
   }

   public 8衣 readBlockRay() {
      цМ var1 = this.readBlockPos();
      弟l var2 = (弟l)this.readEnumValue(弟l.class);
      float var3 = this.readFloat();
      float var4 = this.readFloat();
      float var5 = this.readFloat();
      boolean var6 = this.readBoolean();
      return new 8衣(new Ды((double)var1.getX() + (double)var3, (double)var1.getY() + (double)var4, (double)var1.getZ() + (double)var5), var2, var1, var6);
   }

   public short readShortLE() {
      return this.buf.readShortLE();
   }

   public boolean isReadable() {
      return this.buf.isReadable();
   }

   public ByteBuf readBytes(int var1) {
      return this.buf.readBytes(var1);
   }

   public int getMediumLE(int var1) {
      return this.buf.getMediumLE(var1);
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) {
      return this.buf.getBytes(var1, var2, var3, var5);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2) {
      return this.buf.writeBytes(var1, var2);
   }

   public ByteBuf setDouble(int var1, double var2) {
      return this.buf.setDouble(var1, var2);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return this.buf.getBytes(var1, var2, var3);
   }

   public ByteBuf writeShortLE(int var1) {
      return this.buf.writeShortLE(var1);
   }

   public 6д writeVarIntArray(int[] var1) {
      this.writeVarInt(var1.length);

      for (int var5 : var1) {
         this.writeVarInt(var5);
      }

      return this;
   }

   public Enum readEnumValue(Class var1) {
      return ((Enum[])var1.getEnumConstants())[this.readVarInt()];
   }

   public int capacity() {
      return this.buf.capacity();
   }

   public boolean isDirect() {
      return this.buf.isDirect();
   }

   public int forEachByte(int var1, int var2, ByteProcessor var3) {
      return this.buf.forEachByte(var1, var2, var3);
   }

   public 6д writeBlockPos(цМ var1) {
      this.writeLong(var1.toLong());
      return this;
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.buf.getBytes(var1, var2, var3, var4);
   }

   public int readInt() {
      return this.buf.readInt();
   }
}
