package sg;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.ListBuilder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public abstract class Э衣 implements DynamicOps {
   DynamicOps ops;

   public Object createByteList(ByteBuffer var1) {
      return this.ops.createByteList(var1);
   }

   public DataResult getByteBuffer(Object var1) {
      return this.ops.getByteBuffer(var1);
   }

   public Object createFloat(float var1) {
      return this.ops.createFloat(var1);
   }

   public Object createIntList(IntStream var1) {
      return this.ops.createIntList(var1);
   }

   public DataResult getNumberValue(Object var1) {
      return this.ops.getNumberValue(var1);
   }

   public Object createLong(long var1) {
      return this.ops.createLong(var1);
   }

   public boolean compressMaps() {
      return this.ops.compressMaps();
   }

   public Object remove(Object var1, String var2) {
      return this.ops.remove(var1, var2);
   }

   public DataResult getStringValue(Object var1) {
      return this.ops.getStringValue(var1);
   }

   public Object createList(Stream var1) {
      return this.ops.createList(var1);
   }

   protected Э衣(DynamicOps var1) {
      this.ops = var1;
   }

   public DataResult getBooleanValue(Object var1) {
      return this.ops.getBooleanValue(var1);
   }

   public DataResult getList(Object var1) {
      return this.ops.getList(var1);
   }

   public Object createBoolean(boolean var1) {
      return this.ops.createBoolean(var1);
   }

   public Object createLongList(LongStream var1) {
      return this.ops.createLongList(var1);
   }

   public DataResult getStream(Object var1) {
      return this.ops.getStream(var1);
   }

   public Object createMap(Stream var1) {
      return this.ops.createMap(var1);
   }

   public Object createShort(short var1) {
      return this.ops.createShort(var1);
   }

   public ListBuilder listBuilder() {
      return this.ops.listBuilder();
   }

   public Object convertTo(DynamicOps var1, Object var2) {
      return this.ops.convertTo(var1, var2);
   }

   public Object empty() {
      return this.ops.empty();
   }

   public DataResult getMapValues(Object var1) {
      return this.ops.getMapValues(var1);
   }

   public Object createDouble(double var1) {
      return this.ops.createDouble(var1);
   }

   public DataResult getIntStream(Object var1) {
      return this.ops.getIntStream(var1);
   }

   public DataResult mergeToList(Object var1, Object var2) {
      return this.ops.mergeToList(var1, var2);
   }

   public DataResult mergeToList(Object var1, List var2) {
      return this.ops.mergeToList(var1, var2);
   }

   public DataResult mergeToMap(Object var1, MapLike var2) {
      return this.ops.mergeToMap(var1, var2);
   }

   public DataResult mergeToMap(Object var1, Object var2, Object var3) {
      return this.ops.mergeToMap(var1, var2, var3);
   }

   public Object createByte(byte var1) {
      return this.ops.createByte(var1);
   }

   public Object createNumeric(Number var1) {
      return this.ops.createNumeric(var1);
   }

   public Object createString(String var1) {
      return this.ops.createString(var1);
   }

   public DataResult getMap(Object var1) {
      return this.ops.getMap(var1);
   }

   public Object createInt(int var1) {
      return this.ops.createInt(var1);
   }

   public DataResult getMapEntries(Object var1) {
      return this.ops.getMapEntries(var1);
   }

   public DataResult getLongStream(Object var1) {
      return this.ops.getLongStream(var1);
   }

   public RecordBuilder mapBuilder() {
      return this.ops.mapBuilder();
   }
}
