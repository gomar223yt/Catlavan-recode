package catlavan.render;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.lang.constant.Constable;
import sg.Же;
import sg.К衣;
import sg.лп;
import sg.уй;

public class ShaderVertexFormatExtensions implements Constable, Comparable {
   static лп SHADERS_MIDTEXCOORD_2F;
   static лп SHADERS_TANGENT_4S;
   static лп SHADERS_MC_ENTITY_4S;
   static лп SHADERS_VELOCITY_3F;
   static лп SHADERS_MIDOFFSET_3B;
   static лп PADDING_1B;

   public static К衣 addShadersElements(К衣 var0) {
      Builder var1 = ImmutableList.builder();
      var1.addAll(var0.getElements());
      var1.add(SHADERS_MIDTEXCOORD_2F);
      var1.add(SHADERS_TANGENT_4S);
      var1.add(SHADERS_MC_ENTITY_4S);
      var1.add(SHADERS_VELOCITY_3F);
      return new К衣(var1.build());
   }

   private static лп method5046(String var0, int var1, уй var2, Же var3, int var4) {
      лп var5 = new лп(var1, var2, var3, var4);
      var5.setName(var0);
      return var5;
   }

   public static К衣 method4560(К衣 var0) {
      Builder var1 = ImmutableList.builder();
      var1.addAll(var0.getElements());
      var1.add(SHADERS_MIDOFFSET_3B);
      var1.add(PADDING_1B);
      var1.add(SHADERS_MIDTEXCOORD_2F);
      var1.add(SHADERS_TANGENT_4S);
      var1.add(SHADERS_MC_ENTITY_4S);
      var1.add(SHADERS_VELOCITY_3F);
      return new К衣(var1.build());
   }

   public static void init() {
      SHADERS_MIDOFFSET_3B = method5046("SHADERS_MIDOFFSET_3B", 0, уй.BYTE, Же.PADDING, 3);
      PADDING_1B = method5046("PADDING_1B", 0, уй.BYTE, Же.PADDING, 1);
      SHADERS_MIDTEXCOORD_2F = method5046("SHADERS_MIDTEXCOORD_2F", 0, уй.FLOAT, Же.PADDING, 2);
      SHADERS_TANGENT_4S = method5046("SHADERS_TANGENT_4S", 0, уй.SHORT, Же.PADDING, 4);
      SHADERS_MC_ENTITY_4S = method5046("SHADERS_MC_ENTITY_4S", 0, уй.SHORT, Же.PADDING, 4);
      SHADERS_VELOCITY_3F = method5046("SHADERS_VELOCITY_3F", 0, уй.FLOAT, Же.PADDING, 3);
   }

   static {
      к西 = 0;
      кц = 0;
      кШ = 0;
      кЗ = 0;
      кь = 0;
      кЭ = 0;
   }
}
