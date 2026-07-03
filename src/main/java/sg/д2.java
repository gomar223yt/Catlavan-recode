package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class д2 extends сБ implements Function {
   必Ч$西 heightmap;
   int offset;
   Codec field_237081_a_;

   public д2(必Ч$西 var1, int var2) {
      this.heightmap = var1;
      this.offset = var2;
   }

   @Override
   protected ИФ getType() {
      return ИФ.GRAVITY;
   }

   @Override
   public 9П$И func_230386_a_(да var1, цМ var2, цМ var3, 9П$И var4, 9П$И var5, КФ var6) {
      必Ч$西 var7;
      if (var1 instanceof Oм) {
         if (this.heightmap == 必Ч$西.WORLD_SURFACE_WG) {
            var7 = 必Ч$西.WORLD_SURFACE;
         } else if (this.heightmap == 必Ч$西.OCEAN_FLOOR_WG) {
            var7 = 必Ч$西.OCEAN_FLOOR;
         } else {
            var7 = this.heightmap;
         }
      } else {
         var7 = this.heightmap;
      }

      int var8 = var1.getHeight(var7, var5.pos.getX(), var5.pos.getZ()) + this.offset;
      int var9 = var4.pos.getY();
      return new 9П$И(new цМ(var5.pos.getX(), var8 + var9, var5.pos.getZ()), var5.state, var5.nbt);
   }

   public static void бш() {
      field_237081_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  必Ч$西.field_236078_g_.fieldOf("heightmap").orElse(必Ч$西.WORLD_SURFACE_WG).forGetter(var0x -> var0x.heightmap),
                  Codec.INT.fieldOf("offset").orElse(0).forGetter(var0x -> var0x.offset)
               )
               .apply(var0, д2::new)
      );
   }
}
