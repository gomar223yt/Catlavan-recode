package sg;

import catlavan.render.BlockRenderContext;
import com.google.common.collect.ImmutableList;
import de.maxhenkel.configbuilder.Config;
import it.unimi.dsi.fastutil.longs.Long2ByteLinkedOpenHashMap;
import java.util.Collection;
import java.util.List;

public class ки implements Config {
   ThreadLocal й;
   ThreadLocal Ъ;

   public static Collection _/* $VF was: 1*/(йщ var0) {
      return var0.getProperties();
   }

   public static int _/* $VF was: 3*/(Лм var0) {
      4ч var1 = var0.getStateContainer();
      ImmutableList var2 = var1.getValidStates();
      return var2.size();
   }

   public static йщ _/* $VF was: 1*/(Лм var0, int var1) {
      4ч var2 = var0.getStateContainer();
      ImmutableList var3 = var2.getValidStates();
      return var1 >= 0 && var1 < var3.size() ? (йщ)var3.get(var1) : null;
   }

   public static boolean С(йщ var0, O0 var1, цМ var2) {
      return var0.isCacheOpaqueCollisionShape();
   }

   public static Лм _/* $VF was: 1*/(до var0) {
      return !2У.BLOCK.containsKey(var0) ? null : (Лм)2У.BLOCK.getOrDefault(var0);
   }

   public static boolean _/* $VF was: 1*/(йщ var0, O0 var1, цМ var2, 弟l var3, BlockRenderContext var4) {
      цМ var5 = var2.offset(var3);
      йщ var6 = var1.getBlockState(var5);
      if (var6.isCacheOpaqueCube()) {
         return false;
      } else if (var0.isSideInvisible(var6, var3)) {
         return false;
      } else {
         return var6.isSolid() ? 1(var0, var1, var2, var3, var4, var6, var5) : true;
      }
   }

   public static boolean _/* $VF was: 1*/(йщ var0, O0 var1, цМ var2, 弟l var3, BlockRenderContext var4, йщ var5, цМ var6) {
      long var7 = (long)var0.getBlockStateId() << 36 | (long)var5.getBlockStateId() << 4 | (long)var3.ordinal();
      Long2ByteLinkedOpenHashMap var9 = var4.getFaceCacheMap();
      byte var10 = var9.getAndMoveToFirst(var7);
      if (var10 != 0) {
         return var10 > 0;
      } else {
         9Ы var11 = var0.getFaceOcclusionShape(var1, var2, var3);
         9Ы var12 = var5.getFaceOcclusionShape(var1, var6, var3.getOpposite());
         boolean var13 = OЯ.compare(var11, var12, 弟3.ONLY_FIRST);
         if (var9.size() > 400) {
            var9.removeLastByte();
         }

         var9.putAndMoveToFirst(var7, (byte)(var13 ? 1 : -1));
         return var13;
      }
   }

   public static void И0() {
      й = ThreadLocal.withInitial(() -> new лЯ((йщ)null, (йщ)null, (弟l)null));
      Ъ = ThreadLocal.withInitial(() -> {
         пч var0 = new пч(200);
         var0.defaultReturnValue((byte)127);
         return var0;
      });
   }

   public static int _/* $VF was: 3*/(йщ var0) {
      Лм var1 = var0.getBlock();
      4ч var2 = var1.getStateContainer();
      ImmutableList var3 = var2.getValidStates();
      return var3.indexOf(var0);
   }

   public static int _/* $VF was: 1*/(Лм var0) {
      return 2У.BLOCK.getId(var0);
   }

   public static List _/* $VF was: 1*/(Лм var0) {
      4ч var1 = var0.getStateContainer();
      return var1.getValidStates();
   }
}
