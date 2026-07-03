package sg;

import java.util.function.Predicate;
import sg.сЦ.西;

public class хЧ extends рЬ implements Ж弟, Ъ0 {
   4ч stateContainer;
   static ОП FACING;
   сЦ snowmanPattern;
   Predicate IS_PUMPKIN;
   сЦ golemPattern;
   сЦ snowmanBasePattern;
   сЦ golemBasePattern;

   protected хЧ(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH));
   }

   private сЦ getSnowmanPattern() {
      if (this.snowmanPattern == null) {
         this.snowmanPattern = БА.start().aisle("^", "#", "#").where('^', ъМ.hasState(IS_PUMPKIN)).where('#', ъМ.hasState(西х.forBlock(Рщ.SNOW_BLOCK))).build();
      }

      return this.snowmanPattern;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING);
   }

   private сЦ getGolemPattern() {
      if (this.golemPattern == null) {
         this.golemPattern = БА.start()
            .aisle("~^~", "###", "~#~")
            .where('^', ъМ.hasState(IS_PUMPKIN))
            .where('#', ъМ.hasState(西х.forBlock(Рщ.IRON_BLOCK)))
            .where('~', ъМ.hasState(_ж.forMaterial(щЩ.AIR)))
            .build();
      }

      return this.golemPattern;
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing().getOpposite());
   }

   public boolean canDispenserPlace(да var1, цМ var2) {
      return this.getSnowmanBasePattern().match(var1, var2) != null || this.getGolemBasePattern().match(var1, var2) != null;
   }

   private сЦ getSnowmanBasePattern() {
      if (this.snowmanBasePattern == null) {
         this.snowmanBasePattern = БА.start().aisle(" ", "#", "#").where('#', ъМ.hasState(西х.forBlock(Рщ.SNOW_BLOCK))).build();
      }

      return this.snowmanBasePattern;
   }

   private void trySpawnGolem(Вг var1, цМ var2) {
      西 var3 = this.getSnowmanPattern().match(var1, var2);
      if (var3 != null) {
         for (int var4 = 0; var4 < this.getSnowmanPattern().getThumbLength(); var4++) {
            ъМ var5 = var3.translateOffset(0, var4, 0);
            var1.setBlockState(var5.getPos(), Рщ.AIR.getDefaultState(), 2);
            var1.playEvent(2001, var5.getPos(), Лм.getStateId(var5.getBlockState()));
         }

         Сф var10 = (Сф)1Х.SNOW_GOLEM.create(var1);
         цМ var13 = var3.translateOffset(0, 2, 0).getPos();
         var10.setLocationAndAngles((double)var13.getX() + 0.5, (double)var13.getY() + 0.05, (double)var13.getZ() + 0.5, 0.0F, 0.0F);
         var1.addEntity(var10);

         for (ГЕ var7 : var1.getEntitiesWithinAABB(ГЕ.class, var10.getBoundingBox().grow(5.0))) {
            Сl.SUMMONED_ENTITY.trigger(var7, var10);
         }

         for (int var16 = 0; var16 < this.getSnowmanPattern().getThumbLength(); var16++) {
            ъМ var20 = var3.translateOffset(0, var16, 0);
            var1.func_230547_a_(var20.getPos(), Рщ.AIR);
         }
      } else {
         var3 = this.getGolemPattern().match(var1, var2);
         if (var3 != null) {
            for (int var11 = 0; var11 < this.getGolemPattern().getPalmLength(); var11++) {
               for (int var14 = 0; var14 < this.getGolemPattern().getThumbLength(); var14++) {
                  ъМ var17 = var3.translateOffset(var11, var14, 0);
                  var1.setBlockState(var17.getPos(), Рщ.AIR.getDefaultState(), 2);
                  var1.playEvent(2001, var17.getPos(), Лм.getStateId(var17.getBlockState()));
               }
            }

            цМ var12 = var3.translateOffset(1, 2, 0).getPos();
            ПП var15 = (ПП)1Х.IRON_GOLEM.create(var1);
            var15.setPlayerCreated(true);
            var15.setLocationAndAngles((double)var12.getX() + 0.5, (double)var12.getY() + 0.05, (double)var12.getZ() + 0.5, 0.0F, 0.0F);
            var1.addEntity(var15);

            for (ГЕ var21 : var1.getEntitiesWithinAABB(ГЕ.class, var15.getBoundingBox().grow(5.0))) {
               Сl.SUMMONED_ENTITY.trigger(var21, var15);
            }

            for (int var19 = 0; var19 < this.getGolemPattern().getPalmLength(); var19++) {
               for (int var22 = 0; var22 < this.getGolemPattern().getThumbLength(); var22++) {
                  ъМ var8 = var3.translateOffset(var19, var22, 0);
                  var1.func_230547_a_(var8.getPos(), Рщ.AIR);
               }
            }
         }
      }
   }

   private сЦ getGolemBasePattern() {
      if (this.golemBasePattern == null) {
         this.golemBasePattern = БА.start()
            .aisle("~ ~", "###", "~#~")
            .where('#', ъМ.hasState(西х.forBlock(Рщ.IRON_BLOCK)))
            .where('~', ъМ.hasState(_ж.forMaterial(щЩ.AIR)))
            .build();
      }

      return this.golemBasePattern;
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock())) {
         this.trySpawnGolem(var2, var3);
      }
   }

   public static void тл() {
      FACING = рЬ.HORIZONTAL_FACING;
      IS_PUMPKIN = var0 -> var0 != null && (var0.isIn(Рщ.CARVED_PUMPKIN) || var0.isIn(Рщ.JACK_O_LANTERN));
   }
}
