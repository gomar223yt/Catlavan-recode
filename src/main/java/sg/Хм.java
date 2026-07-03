package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.InflaterInputStream;

public class Хм implements Хм$西 {
   Int2ObjectMap field_227161_d_;
   int field_227162_e_;
   Хм$西 field_227163_f_;
   Хм$西 field_227164_g_;
   Хм field_227158_a_;
   Хм field_227159_b_;
   Хм field_227160_c_;

   public static Хм func_227166_a_(int var0) {
      return (Хм)field_227161_d_.get(var0);
   }

   public int func_227165_a_() {
      return this.field_227162_e_;
   }

   private static Хм func_227167_a_(Хм var0) {
      field_227161_d_.put(var0.field_227162_e_, var0);
      return var0;
   }

   public InputStream func_227168_a_(InputStream var1) {
      return (InputStream)this.field_227163_f_.wrap(var1);
   }

   private Хм(int var1, Хм$西 var2, Хм$西 var3) {
      this.field_227162_e_ = var1;
      this.field_227163_f_ = var2;
      this.field_227164_g_ = var3;
   }

   public static boolean func_227170_b_(int var0) {
      return field_227161_d_.containsKey(var0);
   }

   public static void ХЬ() {
      field_227161_d_ = new Int2ObjectOpenHashMap();
      field_227158_a_ = func_227167_a_(new Хм(1, GZIPInputStream::new, GZIPOutputStream::new));
      field_227159_b_ = func_227167_a_(new Хм(2, InflaterInputStream::new, DeflaterOutputStream::new));
      field_227160_c_ = func_227167_a_(new Хм(3, var0 -> var0, var0 -> var0));
   }

   public OutputStream func_227169_a_(OutputStream var1) {
      return (OutputStream)this.field_227164_g_.wrap(var1);
   }
}
