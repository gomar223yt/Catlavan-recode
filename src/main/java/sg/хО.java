package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Dynamic;
import java.util.ArrayList;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class хО extends гл implements 1р {
   пж field_237007_h_;
   Logger field_237003_d_;
   цМ templatePosition;
   до field_237004_e_;
   Х9 field_237005_f_;
   СЮ field_237006_g_;
   Ос field_237008_i_;
   сЮ boundingBox;
   9П template;
   КФ placeSettings;

   private void func_237016_a_(Random var1, 西Б var2, цМ var3) {
      йщ var4 = var2.getBlockState(var3);
      if (!var4.isAir() && !var4.isIn(Рщ.VINE)) {
         弟l var5 = 弟l$Б.HORIZONTAL.random(var1);
         цМ var6 = var3.offset(var5);
         йщ var7 = var2.getBlockState(var6);
         if (var7.isAir() && Лм.doesSideFillSquare(var4.getCollisionShape(var2, var3), var5)) {
            ъо var8 = Щ5.getPropertyFor(var5.getOpposite());
            var2.setBlockState(var6, (йщ)Рщ.VINE.getDefaultState().with(var8, Boolean.valueOf(true)), 3);
         }
      }
   }

   private boolean func_237010_a_(西Б var1, цМ var2) {
      йщ var3 = var1.getBlockState(var2);
      return !var3.isIn(Рщ.AIR) && !var3.isIn(Рщ.OBSIDIAN) && !var3.isIn(Рщ.CHEST) && (this.field_237007_h_ == пж.IN_NETHER || !var3.isIn(Рщ.LAVA));
   }

   private void func_237022_c_(Random var1, 西Б var2, цМ var3) {
      цМ$Л var4 = var3.toMutable();
      this.func_237023_d_(var1, var2, var4);
      int var5 = 8;

      while (var5 > 0 && var1.nextFloat() < 0.5F) {
         var4.move(弟l.DOWN);
         var5--;
         this.func_237023_d_(var1, var2, var4);
      }
   }

   public static void _ф/* $VF was: 4ф*/() {
      field_237003_d_ = LogManager.getLogger();
   }

   public static 必Ч$西 func_237013_a_(пж var0) {
      return var0 == пж.ON_OCEAN_FLOOR ? 必Ч$西.OCEAN_FLOOR_WG : 必Ч$西.WORLD_SURFACE_WG;
   }

   public хО(цМ var1, пж var2, Ос var3, до var4, 9П var5, Х9 var6, СЮ var7, цМ var8) {
      super(1р.RUINED_PORTAL, 0);
      this.templatePosition = var1;
      this.field_237004_e_ = var4;
      this.field_237005_f_ = var6;
      this.field_237006_g_ = var7;
      this.field_237007_h_ = var2;
      this.field_237008_i_ = var3;
      this.func_237014_a_(var5, var8);
   }

   private void func_237019_b_(Random var1, 西Б var2) {
      boolean var3 = this.field_237007_h_ == пж.ON_LAND_SURFACE || this.field_237007_h_ == пж.ON_OCEAN_FLOOR;
      3й var4 = this.boundingBox.func_215126_f();
      int var5 = var4.getX();
      int var6 = var4.getZ();
      float[] var7 = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.9F, 0.9F, 0.8F, 0.7F, 0.6F, 0.4F, 0.2F};
      int var8 = var7.length;
      int var9 = (this.boundingBox.getXSize() + this.boundingBox.getZSize()) / 2;
      int var10 = var1.nextInt(Math.max(1, 8 - var9 / 2));
      byte var11 = 3;
      цМ$Л var12 = цМ.ZERO.toMutable();

      for (int var13 = var5 - var8; var13 <= var5 + var8; var13++) {
         for (int var14 = var6 - var8; var14 <= var6 + var8; var14++) {
            int var15 = Math.abs(var13 - var5) + Math.abs(var14 - var6);
            int var16 = Math.max(0, var15 + var10);
            if (var16 < var8) {
               float var17 = var7[var16];
               if (var1.nextDouble() < (double)var17) {
                  int var18 = func_237009_a_(var2, var13, var14, this.field_237007_h_);
                  int var19 = var3 ? var18 : Math.min(this.boundingBox.minY, var18);
                  var12.setPos(var13, var19, var14);
                  if (Math.abs(var19 - this.boundingBox.minY) <= 3 && this.func_237010_a_(var2, var12)) {
                     this.func_237023_d_(var1, var2, var12);
                     if (this.field_237008_i_.field_237028_e_) {
                        this.func_237020_b_(var1, var2, var12);
                     }

                     this.func_237022_c_(var1, var2, var12.down());
                  }
               }
            }
         }
      }
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putString("Template", this.field_237004_e_.toString());
      var1.putString("Rotation", this.field_237005_f_.name());
      var1.putString("Mirror", this.field_237006_g_.name());
      var1.putString("VerticalPlacement", this.field_237007_h_.func_237040_a_());
      Ос.field_237024_a_
         .encodeStart(аб.INSTANCE, this.field_237008_i_)
         .resultOrPartial(field_237003_d_::error)
         .ifPresent(var1x -> var1.put("Properties", var1x));
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (!var5.isVecInside(this.templatePosition)) {
         return true;
      } else {
         var5.expandTo(this.template.getMutableBoundingBox(this.placeSettings, this.templatePosition));
         boolean var8 = super.func_230383_a_(var1, var2, var3, var4, var5, var6, var7);
         this.func_237019_b_(var4, var1);
         this.func_237015_a_(var4, var1);
         if (this.field_237008_i_.field_237029_f_ || this.field_237008_i_.field_237028_e_) {
            цМ.getAllInBox(this.getBoundingBox()).forEach(var3x -> {
               if (this.field_237008_i_.field_237029_f_) {
                  this.func_237016_a_(var4, var1, var3x);
               }

               if (this.field_237008_i_.field_237028_e_) {
                  this.func_237020_b_(var4, var1, var3x);
               }
            });
         }

         return var8;
      }
   }

   private static int func_237009_a_(西Б var0, int var1, int var2, пж var3) {
      return var0.getHeight(func_237013_a_(var3), var1, var2) - 1;
   }

   private static ЩА func_237011_a_(Лм var0, float var1, Лм var2) {
      return new ЩА(new 6у(var0, var1), 6Щ.INSTANCE, var2.getDefaultState());
   }

   private void func_237014_a_(9П var1, цМ var2) {
      яр var3 = this.field_237008_i_.field_237027_d_ ? яр.STRUCTURE_BLOCK : яр.AIR_AND_STRUCTURE_BLOCK;
      ArrayList var4 = Lists.newArrayList();
      var4.add(func_237011_a_(Рщ.GOLD_BLOCK, 0.3F, Рщ.AIR));
      var4.add(this.func_237021_c_());
      if (!this.field_237008_i_.field_237025_b_) {
         var4.add(func_237011_a_(Рщ.NETHERRACK, 0.07F, Рщ.MAGMA_BLOCK));
      }

      КФ var5 = new КФ()
         .setRotation(this.field_237005_f_)
         .setMirror(this.field_237006_g_)
         .setCenterOffset(var2)
         .addProcessor(var3)
         .addProcessor(new лк(var4))
         .addProcessor(new 西д(this.field_237008_i_.field_237026_c_))
         .addProcessor(new цп());
      if (this.field_237008_i_.field_237030_g_) {
         var5.addProcessor(Со.field_237058_b_);
      }

      this.setup(var1, this.templatePosition, var5);
   }

   private void func_237023_d_(Random var1, 西Б var2, цМ var3) {
      if (!this.field_237008_i_.field_237025_b_ && var1.nextFloat() < 0.07F) {
         var2.setBlockState(var3, Рщ.MAGMA_BLOCK.getDefaultState(), 3);
      } else {
         var2.setBlockState(var3, Рщ.NETHERRACK.getDefaultState(), 3);
      }
   }

   private void func_237015_a_(Random var1, 西Б var2) {
      for (int var3 = this.boundingBox.minX + 1; var3 < this.boundingBox.maxX; var3++) {
         for (int var4 = this.boundingBox.minZ + 1; var4 < this.boundingBox.maxZ; var4++) {
            цМ var5 = new цМ(var3, this.boundingBox.minY, var4);
            if (var2.getBlockState(var5).isIn(Рщ.NETHERRACK)) {
               this.func_237022_c_(var1, var2, var5.down());
            }
         }
      }
   }

   private static ЩА func_237012_a_(Лм var0, Лм var1) {
      return new ЩА(new 6ж(var0), 6Щ.INSTANCE, var1.getDefaultState());
   }

   @Override
   protected void handleDataMarker(String var1, цМ var2, э必 var3, Random var4, сЮ var5) {
   }

   private ЩА func_237021_c_() {
      if (this.field_237007_h_ == пж.ON_OCEAN_FLOOR) {
         return func_237012_a_(Рщ.LAVA, Рщ.MAGMA_BLOCK);
      } else {
         return this.field_237008_i_.field_237025_b_ ? func_237012_a_(Рщ.LAVA, Рщ.NETHERRACK) : func_237011_a_(Рщ.LAVA, 0.2F, Рщ.MAGMA_BLOCK);
      }
   }

   public хО(ЗД var1, ЛЛ var2) {
      super(1р.RUINED_PORTAL, var2);
      this.field_237004_e_ = new до(var2.getString("Template"));
      this.field_237005_f_ = Х9.valueOf(var2.getString("Rotation"));
      this.field_237006_g_ = СЮ.valueOf(var2.getString("Mirror"));
      this.field_237007_h_ = пж.func_237042_a_(var2.getString("VerticalPlacement"));
      this.field_237008_i_ = (Ос)Ос.field_237024_a_.parse(new Dynamic(аб.INSTANCE, var2.get("Properties"))).getOrThrow(true, field_237003_d_::error);
      9П var3 = var1.getTemplateDefaulted(this.field_237004_e_);
      this.func_237014_a_(var3, new цМ(var3.getSize().getX() / 2, 0, var3.getSize().getZ() / 2));
   }

   private void func_237020_b_(Random var1, 西Б var2, цМ var3) {
      if (var1.nextFloat() < 0.5F && var2.getBlockState(var3).isIn(Рщ.NETHERRACK) && var2.getBlockState(var3.up()).isAir()) {
         var2.setBlockState(var3.up(), (йщ)Рщ.JUNGLE_LEAVES.getDefaultState().with(ац.PERSISTENT, Boolean.valueOf(true)), 3);
      }
   }
}
