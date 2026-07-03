package sg;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.booleans.BooleanList;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum лм implements Constable, Comparable, НO {
   лм[] $VALUES;
   String field_235518_X_;
   boolean field_235520_Z_;
   boolean field_235521_aa_;
   boolean field_235522_ab_;
   ЧД field_235523_ac_;
   2Ф field_235517_W_;
   лм[][] field_235524_ad_;
   Map field_235519_Y_;
   лм IDENTITY;
   лм ROT_180_FACE_XY;
   лм ROT_180_FACE_XZ;
   лм ROT_180_FACE_YZ;
   лм ROT_120_NNN;
   лм ROT_120_NNP;
   лм ROT_120_NPN;
   лм ROT_120_NPP;
   лм ROT_120_PNN;
   лм ROT_120_PNP;
   лм ROT_120_PPN;
   лм ROT_120_PPP;
   лм ROT_180_EDGE_XY_NEG;
   лм ROT_180_EDGE_XY_POS;
   лм ROT_180_EDGE_XZ_NEG;
   лм ROT_180_EDGE_XZ_POS;
   лм ROT_180_EDGE_YZ_NEG;
   лм ROT_180_EDGE_YZ_POS;
   лм ROT_90_X_NEG;
   лм ROT_90_X_POS;
   лм ROT_90_Y_NEG;
   лм ROT_90_Y_POS;
   лм ROT_90_Z_NEG;
   лм ROT_90_Z_POS;
   лм INVERSION;
   лм INVERT_X;
   лм INVERT_Y;
   лм INVERT_Z;
   лм ROT_60_REF_NNN;
   лм ROT_60_REF_NNP;
   лм ROT_60_REF_NPN;
   лм ROT_60_REF_NPP;
   лм ROT_60_REF_PNN;
   лм ROT_60_REF_PNP;
   лм ROT_60_REF_PPN;
   лм ROT_60_REF_PPP;
   лм SWAP_XY;
   лм SWAP_YZ;
   лм SWAP_XZ;
   лм SWAP_NEG_XY;
   лм SWAP_NEG_YZ;
   лм SWAP_NEG_XZ;
   лм ROT_90_REF_X_NEG;
   лм ROT_90_REF_X_POS;
   лм ROT_90_REF_Y_NEG;
   лм ROT_90_REF_Y_POS;
   лм ROT_90_REF_Z_NEG;
   лм ROT_90_REF_Z_POS;
   лм[] field_235525_ae_;

   private лм(String var3, ЧД var4, boolean var5, boolean var6, boolean var7) {
      this.field_235518_X_ = var3;
      this.field_235520_Z_ = var5;
      this.field_235521_aa_ = var6;
      this.field_235522_ab_ = var7;
      this.field_235523_ac_ = var4;
      this.field_235517_W_ = new 2Ф();
      this.field_235517_W_.m00 = var5 ? -1.0F : 1.0F;
      this.field_235517_W_.m11 = var6 ? -1.0F : 1.0F;
      this.field_235517_W_.m22 = var7 ? -1.0F : 1.0F;
      this.field_235517_W_.mul(var4.func_239186_a_());
   }

   private BooleanList func_235533_b_() {
      return new BooleanArrayList(new boolean[]{this.field_235520_Z_, this.field_235521_aa_, this.field_235522_ab_});
   }

   public лм func_235527_a_(лм var1) {
      return field_235524_ad_[this.ordinal()][var1.ordinal()];
   }

   @Override
   public String toString() {
      return this.field_235518_X_;
   }

   @Override
   public String getString() {
      return this.field_235518_X_;
   }

   public 弟l func_235530_a_(弟l var1) {
      if (this.field_235519_Y_ == null) {
         this.field_235519_Y_ = Maps.newEnumMap(弟l.class);

         for (弟l var5 : 弟l.values()) {
            弟l$ы var6 = var5.getAxis();
            弟l$ж var7 = var5.getAxisDirection();
            弟l$ы var8 = 弟l$ы.values()[this.field_235523_ac_.func_239187_a_(var6.ordinal())];
            弟l$ж var9 = this.isOnAxis(var8) ? var7.inverted() : var7;
            弟l var10 = 弟l.getFacingFromAxisDirection(var8, var9);
            this.field_235519_Y_.put(var5, var10);
         }
      }

      return (弟l)this.field_235519_Y_.get(var1);
   }

   public boolean isOnAxis(弟l$ы var1) {
      switch (лм$西.$SwitchMap$net$minecraft$util$Direction$Axis[var1.ordinal()]) {
         case 1:
            return this.field_235520_Z_;
         case 2:
            return this.field_235521_aa_;
         case 3:
         default:
            return this.field_235522_ab_;
      }
   }

   public Еъ func_235531_a_(Еъ var1) {
      return Еъ.func_239641_a_(this.func_235530_a_(var1.func_239642_b_()), this.func_235530_a_(var1.func_239644_c_()));
   }

   public static void _衣/* $VF was: 2衣*/() {
      IDENTITY = new лм("identity", ЧД.P123, false, false, false);
      ROT_180_FACE_XY = new лм("rot_180_face_xy", ЧД.P123, true, true, false);
      ROT_180_FACE_XZ = new лм("rot_180_face_xz", ЧД.P123, true, false, true);
      ROT_180_FACE_YZ = new лм("rot_180_face_yz", ЧД.P123, false, true, true);
      ROT_120_NNN = new лм("rot_120_nnn", ЧД.P231, false, false, false);
      ROT_120_NNP = new лм("rot_120_nnp", ЧД.P312, true, false, true);
      ROT_120_NPN = new лм("rot_120_npn", ЧД.P312, false, true, true);
      ROT_120_NPP = new лм("rot_120_npp", ЧД.P231, true, false, true);
      ROT_120_PNN = new лм("rot_120_pnn", ЧД.P312, true, true, false);
      ROT_120_PNP = new лм("rot_120_pnp", ЧД.P231, true, true, false);
      ROT_120_PPN = new лм("rot_120_ppn", ЧД.P231, false, true, true);
      ROT_120_PPP = new лм("rot_120_ppp", ЧД.P312, false, false, false);
      ROT_180_EDGE_XY_NEG = new лм("rot_180_edge_xy_neg", ЧД.P213, true, true, true);
      ROT_180_EDGE_XY_POS = new лм("rot_180_edge_xy_pos", ЧД.P213, false, false, true);
      ROT_180_EDGE_XZ_NEG = new лм("rot_180_edge_xz_neg", ЧД.P321, true, true, true);
      ROT_180_EDGE_XZ_POS = new лм("rot_180_edge_xz_pos", ЧД.P321, false, true, false);
      ROT_180_EDGE_YZ_NEG = new лм("rot_180_edge_yz_neg", ЧД.P132, true, true, true);
      ROT_180_EDGE_YZ_POS = new лм("rot_180_edge_yz_pos", ЧД.P132, true, false, false);
      ROT_90_X_NEG = new лм("rot_90_x_neg", ЧД.P132, false, false, true);
      ROT_90_X_POS = new лм("rot_90_x_pos", ЧД.P132, false, true, false);
      ROT_90_Y_NEG = new лм("rot_90_y_neg", ЧД.P321, true, false, false);
      ROT_90_Y_POS = new лм("rot_90_y_pos", ЧД.P321, false, false, true);
      ROT_90_Z_NEG = new лм("rot_90_z_neg", ЧД.P213, false, true, false);
      ROT_90_Z_POS = new лм("rot_90_z_pos", ЧД.P213, true, false, false);
      INVERSION = new лм("inversion", ЧД.P123, true, true, true);
      INVERT_X = new лм("invert_x", ЧД.P123, true, false, false);
      INVERT_Y = new лм("invert_y", ЧД.P123, false, true, false);
      INVERT_Z = new лм("invert_z", ЧД.P123, false, false, true);
      ROT_60_REF_NNN = new лм("rot_60_ref_nnn", ЧД.P312, true, true, true);
      ROT_60_REF_NNP = new лм("rot_60_ref_nnp", ЧД.P231, true, false, false);
      ROT_60_REF_NPN = new лм("rot_60_ref_npn", ЧД.P231, false, false, true);
      ROT_60_REF_NPP = new лм("rot_60_ref_npp", ЧД.P312, false, false, true);
      ROT_60_REF_PNN = new лм("rot_60_ref_pnn", ЧД.P231, false, true, false);
      ROT_60_REF_PNP = new лм("rot_60_ref_pnp", ЧД.P312, true, false, false);
      ROT_60_REF_PPN = new лм("rot_60_ref_ppn", ЧД.P312, false, true, false);
      ROT_60_REF_PPP = new лм("rot_60_ref_ppp", ЧД.P231, true, true, true);
      SWAP_XY = new лм("swap_xy", ЧД.P213, false, false, false);
      SWAP_YZ = new лм("swap_yz", ЧД.P132, false, false, false);
      SWAP_XZ = new лм("swap_xz", ЧД.P321, false, false, false);
      SWAP_NEG_XY = new лм("swap_neg_xy", ЧД.P213, true, true, false);
      SWAP_NEG_YZ = new лм("swap_neg_yz", ЧД.P132, false, true, true);
      SWAP_NEG_XZ = new лм("swap_neg_xz", ЧД.P321, true, false, true);
      ROT_90_REF_X_NEG = new лм("rot_90_ref_x_neg", ЧД.P132, true, false, true);
      ROT_90_REF_X_POS = new лм("rot_90_ref_x_pos", ЧД.P132, true, true, false);
      ROT_90_REF_Y_NEG = new лм("rot_90_ref_y_neg", ЧД.P321, true, true, false);
      ROT_90_REF_Y_POS = new лм("rot_90_ref_y_pos", ЧД.P321, false, true, true);
      ROT_90_REF_Z_NEG = new лм("rot_90_ref_z_neg", ЧД.P213, false, true, true);
      ROT_90_REF_Z_POS = new лм("rot_90_ref_z_pos", ЧД.P213, true, false, true);
      $VALUES = $values();
      field_235524_ad_ = (лм[][])诶У.make(new лм[values().length][values().length], var0 -> {
         Map var1 = Arrays.stream(values()).collect(Collectors.toMap(var0x -> Pair.of(var0x.field_235523_ac_, var0x.func_235533_b_()), var0x -> (лм)var0x));

         for (лм var5 : values()) {
            for (лм var9 : values()) {
               BooleanList var10 = var5.func_235533_b_();
               BooleanList var11 = var9.func_235533_b_();
               ЧД var12 = var9.field_235523_ac_.func_239188_a_(var5.field_235523_ac_);
               BooleanArrayList var13 = new BooleanArrayList(3);

               for (int var14 = 0; var14 < 3; var14++) {
                  var13.add(var10.getBoolean(var14) ^ var11.getBoolean(var5.field_235523_ac_.func_239187_a_(var14)));
               }

               var0[var5.ordinal()][var9.ordinal()] = (лм)var1.get(Pair.of(var12, var13));
            }
         }
      });
      field_235525_ae_ = Arrays.stream(values())
         .map(var0 -> Arrays.stream(values()).filter(var1 -> var0.func_235527_a_(var1) == IDENTITY).findAny().get())
         .toArray(лм[]::new);
   }
}
