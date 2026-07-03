package sg;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.PeekingIterator;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class аб implements DynamicOps {
   аб INSTANCE;

   public DataResult getLongStream(衣弟 var1) {
      return var1 instanceof 7н ? DataResult.success(Arrays.stream(((7н)var1).getAsLongArray())) : super.getLongStream(var1);
   }

   public 衣弟 createFloat(float var1) {
      return нх.valueOf(var1);
   }

   public DataResult getNumberValue(衣弟 var1) {
      return var1 instanceof Ив ? DataResult.success(((Ив)var1).getAsNumber()) : DataResult.error("Not a number");
   }

   public 衣弟 createList(Stream var1) {
      PeekingIterator var2 = Iterators.peekingIterator(var1.iterator());
      if (!var2.hasNext()) {
         return new Мк();
      } else {
         衣弟 var3 = (衣弟)var2.peek();
         if (var3 instanceof фI) {
            ArrayList var8 = Lists.newArrayList(Iterators.transform(var2, var0 -> ((фI)var0).getByte()));
            return new ИЦ(var8);
         } else if (var3 instanceof Йй) {
            ArrayList var7 = Lists.newArrayList(Iterators.transform(var2, var0 -> ((Йй)var0).getInt()));
            return new йь(var7);
         } else if (var3 instanceof Ув) {
            ArrayList var6 = Lists.newArrayList(Iterators.transform(var2, var0 -> ((Ув)var0).getLong()));
            return new 7н(var6);
         } else {
            Мк var4 = new Мк();

            while (var2.hasNext()) {
               衣弟 var5 = (衣弟)var2.next();
               if (!(var5 instanceof жу)) {
                  var4.add(var5);
               }
            }

            return var4;
         }
      }
   }

   public 衣弟 createDouble(double var1) {
      return РШ.valueOf(var1);
   }

   public DataResult getStream(衣弟 var1) {
      return var1 instanceof сг ? DataResult.success(((сг)var1).stream().map(var0 -> var0)) : DataResult.error("Not a list");
   }

   public 衣弟 remove(衣弟 var1, String var2) {
      if (var1 instanceof ЛЛ) {
         ЛЛ var3 = (ЛЛ)var1;
         ЛЛ var4 = new ЛЛ();
         var3.keySet().stream().filter(var1x -> !Objects.equals(var1x, var2)).forEach(var2x -> var4.put(var2x, var3.get(var2x)));
         return var4;
      } else {
         return var1;
      }
   }

   public 衣弟 createInt(int var1) {
      return Йй.valueOf(var1);
   }

   public static void ее0() {
      INSTANCE = new аб();
   }

   public 衣弟 createByte(byte var1) {
      return фI.valueOf(var1);
   }

   public DataResult getByteBuffer(衣弟 var1) {
      return var1 instanceof ИЦ ? DataResult.success(ByteBuffer.wrap(((ИЦ)var1).getByteArray())) : super.getByteBuffer(var1);
   }

   public DataResult mergeToMap(衣弟 var1, MapLike var2) {
      if (!(var1 instanceof ЛЛ) && !(var1 instanceof жу)) {
         return DataResult.error("mergeToMap called with not a map: " + var1, var1);
      } else {
         ЛЛ var3 = new ЛЛ();
         if (var1 instanceof ЛЛ) {
            ЛЛ var4 = (ЛЛ)var1;
            var4.keySet().forEach(var2x -> var3.put(var2x, var4.get(var2x)));
         }

         ArrayList var5 = Lists.newArrayList();
         var2.entries().forEach(var2x -> {
            衣弟 var3x = (衣弟)var2x.getFirst();
            if (!(var3x instanceof яф)) {
               var5.add(var3x);
            } else {
               var3.put(var3x.getString(), (衣弟)var2x.getSecond());
            }
         });
         return !var5.isEmpty() ? DataResult.error("some keys are not strings: " + var5, var3) : DataResult.success(var3);
      }
   }

   private static сг func_240602_a_(byte var0, byte var1) {
      if (func_240603_a_(var0, var1, (byte)4)) {
         return new 7н(new long[0]);
      } else if (func_240603_a_(var0, var1, (byte)1)) {
         return new ИЦ(new byte[0]);
      } else {
         return (сг)(func_240603_a_(var0, var1, (byte)3) ? new йь(new int[0]) : new Мк());
      }
   }

   @Override
   public String toString() {
      return "NBT";
   }

   public DataResult getStringValue(衣弟 var1) {
      return var1 instanceof яф ? DataResult.success(var1.getString()) : DataResult.error("Not a string");
   }

   public DataResult mergeToMap(衣弟 var1, 衣弟 var2, 衣弟 var3) {
      if (!(var1 instanceof ЛЛ) && !(var1 instanceof жу)) {
         return DataResult.error("mergeToMap called with not a map: " + var1, var1);
      } else if (!(var2 instanceof яф)) {
         return DataResult.error("key is not a string: " + var2, var1);
      } else {
         ЛЛ var4 = new ЛЛ();
         if (var1 instanceof ЛЛ) {
            ЛЛ var5 = (ЛЛ)var1;
            var5.keySet().forEach(var2x -> var4.put(var2x, var5.get(var2x)));
         }

         var4.put(var2.getString(), var3);
         return DataResult.success(var4);
      }
   }

   public DataResult getMapEntries(衣弟 var1) {
      if (!(var1 instanceof ЛЛ)) {
         return DataResult.error("Not a map: " + var1);
      } else {
         ЛЛ var2 = (ЛЛ)var1;
         return DataResult.success((Consumer<BiConsumer>)var2x -> var2.keySet().forEach(var3 -> var2x.accept(this.createString(var3), var2.get(var3))));
      }
   }

   public DataResult getMap(衣弟 var1) {
      if (!(var1 instanceof ЛЛ)) {
         return DataResult.error("Not a map: " + var1);
      } else {
         ЛЛ var2 = (ЛЛ)var1;
         return DataResult.success(new вс(this, var2));
      }
   }

   public 衣弟 createLongList(LongStream var1) {
      return new 7н(var1.toArray());
   }

   public 衣弟 createString(String var1) {
      return яф.valueOf(var1);
   }

   private static boolean func_240603_a_(byte var0, byte var1, byte var2) {
      return var0 == var2 && (var1 == var2 || var1 == 0);
   }

   public 衣弟 empty() {
      return жу.INSTANCE;
   }

   public DataResult getList(衣弟 var1) {
      if (var1 instanceof сг) {
         сг var2 = (сг)var1;
         return DataResult.success(var2::forEach);
      } else {
         return DataResult.error("Not a list: " + var1);
      }
   }

   public DataResult mergeToList(衣弟 var1, 衣弟 var2) {
      if (!(var1 instanceof сг) && !(var1 instanceof жу)) {
         return DataResult.error("mergeToList called with not a list: " + var1, var1);
      } else {
         сг var3 = func_240602_a_(var1 instanceof сг ? ((сг)var1).getTagType() : 0, var2.getId());
         func_240609_a_(var3, var1, var2);
         return DataResult.success(var3);
      }
   }

   public DataResult mergeToList(衣弟 var1, List var2) {
      if (!(var1 instanceof сг) && !(var1 instanceof жу)) {
         return DataResult.error("mergeToList called with not a list: " + var1, var1);
      } else {
         сг var3 = func_240602_a_(var1 instanceof сг ? ((сг)var1).getTagType() : 0, var2.stream().findFirst().map(衣弟::getId).orElse((byte)0));
         func_240608_a_(var3, var1, var2);
         return DataResult.success(var3);
      }
   }

   protected аб() {
   }

   public 衣弟 createByteList(ByteBuffer var1) {
      return new ИЦ(DataFixUtils.toArray(var1));
   }

   private static void func_240609_a_(сг var0, 衣弟 var1, 衣弟 var2) {
      if (var1 instanceof сг) {
         сг var3 = (сг)var1;
         var3.forEach(var1x -> var0.add(var1x));
      }

      var0.add(var2);
   }

   public 衣弟 createBoolean(boolean var1) {
      return фI.valueOf(var1);
   }

   private static void func_240608_a_(сг var0, 衣弟 var1, List var2) {
      if (var1 instanceof сг) {
         сг var3 = (сг)var1;
         var3.forEach(var1x -> var0.add(var1x));
      }

      var2.forEach(var1x -> var0.add(var1x));
   }

   public RecordBuilder mapBuilder() {
      return new 0т(this);
   }

   public Object convertTo(DynamicOps var1, 衣弟 var2) {
      switch (var2.getId()) {
         case 0:
            return var1.empty();
         case 1:
            return var1.createByte(((Ив)var2).getByte());
         case 2:
            return var1.createShort(((Ив)var2).getShort());
         case 3:
            return var1.createInt(((Ив)var2).getInt());
         case 4:
            return var1.createLong(((Ив)var2).getLong());
         case 5:
            return var1.createFloat(((Ив)var2).getFloat());
         case 6:
            return var1.createDouble(((Ив)var2).getDouble());
         case 7:
            return var1.createByteList(ByteBuffer.wrap(((ИЦ)var2).getByteArray()));
         case 8:
            return var1.createString(var2.getString());
         case 9:
            return this.convertList(var1, var2);
         case 10:
            return this.convertMap(var1, var2);
         case 11:
            return var1.createIntList(Arrays.stream(((йь)var2).getIntArray()));
         case 12:
            return var1.createLongList(Arrays.stream(((7н)var2).getAsLongArray()));
         default:
            throw new IllegalStateException("Unknown tag type: " + var2);
      }
   }

   public 衣弟 createMap(Stream var1) {
      ЛЛ var2 = new ЛЛ();
      var1.forEach(var1x -> var2.put(((衣弟)var1x.getFirst()).getString(), (衣弟)var1x.getSecond()));
      return var2;
   }

   public 衣弟 createLong(long var1) {
      return Ув.valueOf(var1);
   }

   public DataResult getMapValues(衣弟 var1) {
      if (!(var1 instanceof ЛЛ)) {
         return DataResult.error("Not a map: " + var1);
      } else {
         ЛЛ var2 = (ЛЛ)var1;
         return DataResult.success(var2.keySet().stream().map(var2x -> Pair.of(this.createString(var2x), var2.get(var2x))));
      }
   }

   public 衣弟 createIntList(IntStream var1) {
      return new йь(var1.toArray());
   }

   public 衣弟 createNumeric(Number var1) {
      return РШ.valueOf(var1.doubleValue());
   }

   public 衣弟 createShort(short var1) {
      return Эж.valueOf(var1);
   }

   public DataResult getIntStream(衣弟 var1) {
      return var1 instanceof йь ? DataResult.success(Arrays.stream(((йь)var1).getIntArray())) : super.getIntStream(var1);
   }
}
