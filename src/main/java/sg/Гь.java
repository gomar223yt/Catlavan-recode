package sg;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class Гь implements Supplier {
   Logger LOGGER;
   Map field_242784_x;
   Codec field_236386_w_;
   static Map field_236385_u_;
   static BiMap field_236365_a_;
   Гь field_236366_b_;
   Гь field_236367_c_;
   Гь field_236368_d_;
   Гь field_236369_e_;
   Гь field_236370_f_;
   Гь field_236371_g_;
   Гь field_236372_h_;
   Гь field_236373_i_;
   ъ2 field_236374_j_;
   Гь field_236375_k_;
   Гь field_236376_l_;
   Гь field_236377_m_;
   Гь field_236378_n_;
   Гь field_236379_o_;
   Гь field_236380_p_;
   Гь field_236381_q_;
   Гь field_236382_r_;
   Гь field_236383_s_;
   List field_236384_t_;
   до field_242783_w;

   protected boolean func_230365_b_() {
      return true;
   }

   public static 衣д func_236393_a_(ЗД var0, ЛЛ var1, long var2) {
      String var4 = var1.getString("id");
      if ("INVALID".equals(var4)) {
         return 衣д.DUMMY;
      } else {
         Гь var5 = (Гь)2У.STRUCTURE_FEATURE.getOrDefault(new до(var4.toLowerCase(Locale.ROOT)));
         if (var5 == null) {
            LOGGER.error("Unknown feature id: {}", var4);
            return null;
         } else {
            int var6 = var1.getInt("ChunkX");
            int var7 = var1.getInt("ChunkZ");
            int var8 = var1.getInt("references");
            сЮ var9 = var1.contains("BB") ? new сЮ(var1.getIntArray("BB")) : сЮ.getNewBoundingBox();
            Мк var10 = var1.getList("Children", 10);
            衣д var11 = var5.func_236387_a_(var6, var7, var9, var8, var2);

            for (int var12 = 0; var12 < var10.size(); var12++) {
               ЛЛ var13 = var10.getCompound(var12);
               String var14 = var13.getString("id").toLowerCase(Locale.ROOT);
               до var15 = new до(var14);
               до var16 = field_242784_x.getOrDefault(var15, var15);
               1р var17 = (1р)2У.STRUCTURE_PIECE.getOrDefault(var16);
               if (var17 == null) {
                  LOGGER.error("Unknown structure piece id: {}", var16);
               } else {
                  ыц var18 = var17.load(var0, var13);
                  var11.getComponents().add(var18);
               }
            }

            return var11;
         }
      }
   }

   public List getSpawnList() {
      return ImmutableList.of();
   }

   public Гь(Codec var1) {
      this.field_236386_w_ = var1.fieldOf("config").xmap(var1x -> new сI(this, var1x), var0 -> var0.field_236269_c_).codec();
   }

   public 衣д func_242785_a(п1 var1, Га var2, Чщ var3, ЗД var4, long var5, ъС var7, 1У var8, int var9, Ъ9 var10, у7 var11, МЖ var12) {
      ъС var13 = this.func_236392_a_(var11, var5, var10, var7.x, var7.z);
      if (var7.x == var13.x && var7.z == var13.z && this.func_230363_a_(var2, var3, var5, var10, var7.x, var7.z, var8, var13, var12)) {
         衣д var14 = this.func_236387_a_(var7.x, var7.z, сЮ.getNewBoundingBox(), var9, var5);
         var14.func_230364_a_(var1, var2, var4, var7.x, var7.z, var8, var12);
         if (var14.isValid()) {
            return var14;
         }
      }

      return 衣д.DUMMY;
   }

   protected boolean func_230363_a_(Га var1, Чщ var2, long var3, Ъ9 var5, int var6, int var7, 1У var8, ъС var9, МЖ var10) {
      return true;
   }

   public Codec func_236398_h_() {
      return this.field_236386_w_;
   }

   public ДO func_236396_f_() {
      return (ДO)field_236385_u_.get(this);
   }

   public final ъС func_236392_a_(у7 var1, long var2, Ъ9 var4, int var5, int var6) {
      int var7 = var1.func_236668_a_();
      int var8 = var1.func_236671_b_();
      int var9 = Math.floorDiv(var5, var7);
      int var10 = Math.floorDiv(var6, var7);
      var4.setLargeFeatureSeedWithSalt(var2, var9, var10, var1.func_236673_c_());
      int var11;
      int var12;
      if (this.func_230365_b_()) {
         var11 = var4.nextInt(var7 - var8);
         var12 = var4.nextInt(var7 - var8);
      } else {
         var11 = (var4.nextInt(var7 - var8) + var4.nextInt(var7 - var8)) / 2;
         var12 = (var4.nextInt(var7 - var8) + var4.nextInt(var7 - var8)) / 2;
      }

      return new ъС(var9 * var7 + var11, var10 * var7 + var12);
   }

   public String getStructureName() {
      return (String)field_236365_a_.inverse().get(this);
   }

   public abstract Гь$西 getStartFactory();

   public static void Ию() {
      field_236365_a_ = HashBiMap.create();
      field_236385_u_ = Maps.newHashMap();
      LOGGER = LogManager.getLogger();
      field_236366_b_ = func_236394_a_("Pillager_Outpost", new з2(кА.field_236533_a_), ДO.SURFACE_STRUCTURES);
      field_236367_c_ = func_236394_a_("Mineshaft", new й必(2.field_236541_a_), ДO.UNDERGROUND_STRUCTURES);
      field_236368_d_ = func_236394_a_("Mansion", new 9В(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236369_e_ = func_236394_a_("Jungle_Pyramid", new 5н(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236370_f_ = func_236394_a_("Desert_Pyramid", new ШО(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236371_g_ = func_236394_a_("Igloo", new Р6(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236372_h_ = func_236394_a_("Ruined_Portal", new тЩ(Ю西.field_236627_a_), ДO.SURFACE_STRUCTURES);
      field_236373_i_ = func_236394_a_("Shipwreck", new ТЫ(яI.field_236634_a_), ДO.SURFACE_STRUCTURES);
      field_236374_j_ = (ъ2)func_236394_a_("Swamp_Hut", new ъ2(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236375_k_ = func_236394_a_("Stronghold", new ча(ЧП.field_236558_a_), ДO.STRONGHOLDS);
      field_236376_l_ = func_236394_a_("Monument", new л6(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236377_m_ = func_236394_a_("Ocean_Ruin", new Iй(Щп.field_236561_a_), ДO.SURFACE_STRUCTURES);
      field_236378_n_ = func_236394_a_("Fortress", new й9(ЧП.field_236558_a_), ДO.UNDERGROUND_DECORATION);
      field_236379_o_ = func_236394_a_("EndCity", new Зр(ЧП.field_236558_a_), ДO.SURFACE_STRUCTURES);
      field_236380_p_ = func_236394_a_("Buried_Treasure", new ФЖ(фО.field_236576_b_), ДO.UNDERGROUND_STRUCTURES);
      field_236381_q_ = func_236394_a_("Village", new Шэ(кА.field_236533_a_), ДO.SURFACE_STRUCTURES);
      field_236382_r_ = func_236394_a_("Nether_Fossil", new ОЕ(ЧП.field_236558_a_), ДO.UNDERGROUND_DECORATION);
      field_236383_s_ = func_236394_a_("Bastion_Remnant", new чГ(кА.field_236533_a_), ДO.SURFACE_STRUCTURES);
      field_236384_t_ = ImmutableList.of(field_236366_b_, field_236381_q_, field_236382_r_);
      field_242783_w = new до("jigsaw");
      field_242784_x = ImmutableMap.builder()
         .put(new до("nvi"), field_242783_w)
         .put(new до("pcp"), field_242783_w)
         .put(new до("bastionremnant"), field_242783_w)
         .put(new до("runtime"), field_242783_w)
         .build();
   }

   public List getCreatureSpawnList() {
      return ImmutableList.of();
   }

   public цМ func_236388_a_(да var1, 0Т var2, цМ var3, int var4, boolean var5, long var6, у7 var8) {
      int var9 = var8.func_236668_a_();
      int var10 = var3.getX() >> 4;
      int var11 = var3.getZ() >> 4;
      int var12 = 0;

      for (Ъ9 var13 = new Ъ9(); var12 <= var4; var12++) {
         for (int var14 = -var12; var14 <= var12; var14++) {
            boolean var15 = var14 == -var12 || var14 == var12;

            for (int var16 = -var12; var16 <= var12; var16++) {
               boolean var17 = var16 == -var12 || var16 == var12;
               if (var15 || var17) {
                  int var18 = var10 + var9 * var14;
                  int var19 = var11 + var9 * var16;
                  ъС var20 = this.func_236392_a_(var8, var6, var13, var18, var19);
                  чы var21 = var1.getChunk(var20.x, var20.z, РМ.STRUCTURE_STARTS);
                  衣д var22 = var2.func_235013_a_(Гд.from(var21.getPos(), 0), this, var21);
                  if (var22 != null && var22.isValid()) {
                     if (var5 && var22.isRefCountBelowMax()) {
                        var22.incrementRefCount();
                        return var22.getPos();
                     }

                     if (!var5) {
                        return var22.getPos();
                     }
                  }

                  if (var12 == 0) {
                     break;
                  }
               }
            }

            if (var12 == 0) {
               break;
            }
         }
      }

      return null;
   }

   public сI func_236391_a_(МЖ var1) {
      return new сI(this, var1);
   }

   private static Гь func_236394_a_(String var0, Гь var1, ДO var2) {
      field_236365_a_.put(var0.toLowerCase(Locale.ROOT), var1);
      field_236385_u_.put(var1, var2);
      return (Гь)2У.register(2У.STRUCTURE_FEATURE, var0.toLowerCase(Locale.ROOT), var1);
   }

   public static void func_236397_g_() {
   }

   private 衣д func_236387_a_(int var1, int var2, сЮ var3, int var4, long var5) {
      return this.getStartFactory().create(this, var1, var2, var3, var4, var5);
   }
}
