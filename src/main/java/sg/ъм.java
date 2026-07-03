package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import java.util.Map.Entry;

public class ъм implements Шь {
   西ж minecraft;

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      Э诶 var9 = this.minecraft.world;
      RenderSystem.disableDepthMask();
      RenderSystem.enableCull();
      RenderSystem.enableTexture();
      RenderSystem.enableScissor();
      цМ var10 = new цМ(var3, 0.0, var7);
      Я3 var11 = Я3.getInstance();
      ЖБ var12 = var11.getBuffer();
      var12.begin(5, лМ.POSITION_COLOR);

      for (byte var13 = -32; var13 <= 32; var13 += 16) {
         for (byte var14 = -32; var14 <= 32; var14 += 16) {
            чы var15 = var9.getChunk(var10.add(var13, 0, var14));

            for (Entry var17 : var15.getHeightmaps()) {
               必Ч$西 var18 = (必Ч$西)var17.getKey();
               ъС var19 = var15.getPos();
               0с var20 = this.func_239373_a_(var18);

               for (int var21 = 0; var21 < 16; var21++) {
                  for (int var22 = 0; var22 < 16; var22++) {
                     int var23 = var19.x * 16 + var21;
                     int var24 = var19.z * 16 + var22;
                     float var25 = (float)((double)((float)var9.getHeight(var18, var23, var24) + (float)var18.ordinal() * 0.09375F) - var5);
                     Б弟.addChainedFilledBoxVertices(
                        var12,
                        (double)((float)var23 + 0.25F) - var3,
                        (double)var25,
                        (double)((float)var24 + 0.25F) - var7,
                        (double)((float)var23 + 0.75F) - var3,
                        (double)(var25 + 0.09375F),
                        (double)((float)var24 + 0.75F) - var7,
                        var20.getX(),
                        var20.getY(),
                        var20.getZ(),
                        1.0F
                     );
                  }
               }
            }
         }
      }

      var11.draw();
      RenderSystem.disableScissorTest();
      RenderSystem.disablePolygonOffset();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private 0с func_239373_a_(必Ч$西 var1) {
      switch (ИМ.$SwitchMap$net$minecraft$world$gen$Heightmap$Type[var1.ordinal()]) {
         case 1:
            return new 0с(1.0F, 1.0F, 0.0F);
         case 2:
            return new 0с(1.0F, 0.0F, 1.0F);
         case 3:
            return new 0с(0.0F, 0.7F, 0.0F);
         case 4:
            return new 0с(0.0F, 0.0F, 0.5F);
         case 5:
            return new 0с(0.0F, 0.3F, 0.3F);
         case 6:
            return new 0с(0.0F, 0.5F, 0.5F);
         default:
            return new 0с(0.0F, 0.0F, 0.0F);
      }
   }

   public ъм(西ж var1) {
      this.minecraft = var1;
   }
}
