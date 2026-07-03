package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;

public class 1Ф implements Шь {
   西ж minecraft;

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      Вг var9 = this.minecraft.player.world;
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.shaderFogDensity(2.0F);
      RenderSystem.enableTexture();
      RenderSystem.setLineSmooth(false);
      цМ var10 = new цМ(var3, var5, var7);

      for (цМ var12 : цМ.getAllInBoxMutable(var10.add(-6, -6, -6), var10.add(6, 6, 6))) {
         йщ var13 = var9.getBlockState(var12);
         if (!var13.isIn(Рщ.AIR)) {
            9Ы var14 = var13.getShape(var9, var12);

            for (эл var16 : var14.toBoundingBoxList()) {
               эл var17 = var16.offset(var12).grow(0.002).offset(-var3, -var5, -var7);
               double var18 = var17.minX;
               double var20 = var17.minY;
               double var22 = var17.minZ;
               double var24 = var17.maxX;
               double var26 = var17.maxY;
               double var28 = var17.maxZ;
               float var30 = 1.0F;
               float var31 = 0.0F;
               float var32 = 0.0F;
               float var33 = 0.5F;
               if (var13.isSolidSide(var9, var12, 弟l.WEST)) {
                  Я3 var34 = Я3.getInstance();
                  ЖБ var35 = var34.getBuffer();
                  var35.begin(5, лМ.POSITION_COLOR);
                  var35.pos(var18, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var35.pos(var18, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var35.pos(var18, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var35.pos(var18, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var34.draw();
               }

               if (var13.isSolidSide(var9, var12, 弟l.SOUTH)) {
                  Я3 var36 = Я3.getInstance();
                  ЖБ var41 = var36.getBuffer();
                  var41.begin(5, лМ.POSITION_COLOR);
                  var41.pos(var18, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var41.pos(var18, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var41.pos(var24, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var41.pos(var24, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var36.draw();
               }

               if (var13.isSolidSide(var9, var12, 弟l.EAST)) {
                  Я3 var37 = Я3.getInstance();
                  ЖБ var42 = var37.getBuffer();
                  var42.begin(5, лМ.POSITION_COLOR);
                  var42.pos(var24, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var42.pos(var24, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var42.pos(var24, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var42.pos(var24, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var37.draw();
               }

               if (var13.isSolidSide(var9, var12, 弟l.NORTH)) {
                  Я3 var38 = Я3.getInstance();
                  ЖБ var43 = var38.getBuffer();
                  var43.begin(5, лМ.POSITION_COLOR);
                  var43.pos(var24, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var43.pos(var24, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var43.pos(var18, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var43.pos(var18, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var38.draw();
               }

               if (var13.isSolidSide(var9, var12, 弟l.DOWN)) {
                  Я3 var39 = Я3.getInstance();
                  ЖБ var44 = var39.getBuffer();
                  var44.begin(5, лМ.POSITION_COLOR);
                  var44.pos(var18, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var44.pos(var24, var20, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var44.pos(var18, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var44.pos(var24, var20, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var39.draw();
               }

               if (var13.isSolidSide(var9, var12, 弟l.UP)) {
                  Я3 var40 = Я3.getInstance();
                  ЖБ var45 = var40.getBuffer();
                  var45.begin(5, лМ.POSITION_COLOR);
                  var45.pos(var18, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var45.pos(var18, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var45.pos(var24, var26, var22).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var45.pos(var24, var26, var28).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
                  var40.draw();
               }
            }
         }
      }

      RenderSystem.setLineSmooth(true);
      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
   }

   public _Ф/* $VF was: 1Ф*/(西ж var1) {
      this.minecraft = var1;
   }
}
