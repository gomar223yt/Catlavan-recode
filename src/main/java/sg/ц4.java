package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableObject;

final class ц4 implements Function {
   ЗД templateManager;
   Deque availablePieces = Queues.newArrayDeque();
   2У field_242839_a;
   int maxDepth;
   lы pieceFactory;
   Га chunkGenerator;
   List structurePieces;
   Random rand;

   private ц4(2У var1, int var2, lы var3, Га var4, ЗД var5, List var6, Random var7) {
      this.field_242839_a = var1;
      this.maxDepth = var2;
      this.pieceFactory = var3;
      this.chunkGenerator = var4;
      this.templateManager = var5;
      this.structurePieces = var6;
      this.rand = var7;
   }

   private void func_236831_a_(Фд var1, MutableObject var2, int var3, int var4, boolean var5) {
      уО var6 = var1.getJigsawPiece();
      цМ var7 = var1.getPos();
      Х9 var8 = var1.getRotation();
      _诶 var9 = var6.getPlacementBehaviour();
      boolean var10 = var9 == _诶.RIGID;
      MutableObject var11 = new MutableObject();
      сЮ var12 = var1.getBoundingBox();
      int var13 = var12.minY;

      label138:
      for (9П$И var15 : var6.getJigsawBlocks(this.templateManager, var7, var8, this.rand)) {
         弟l var16 = т衣.getConnectingDirection(var15.state);
         цМ var17 = var15.pos;
         цМ var18 = var17.offset(var16);
         int var19 = var17.getY() - var13;
         int var20 = -1;
         до var21 = new до(var15.nbt.getString("pool"));
         Optional var22 = this.field_242839_a.getOptional(var21);
         if (var22.isPresent() && (((8Й)var22.get()).getNumberOfPieces() != 0 || Objects.equals(var21, ЪЩ.field_244091_a.getLocation()))) {
            до var23 = ((8Й)var22.get()).getFallback();
            Optional var24 = this.field_242839_a.getOptional(var23);
            if (var24.isPresent() && (((8Й)var24.get()).getNumberOfPieces() != 0 || Objects.equals(var23, ЪЩ.field_244091_a.getLocation()))) {
               boolean var25 = var12.isVecInside(var18);
               MutableObject var26;
               int var27;
               if (var25) {
                  var26 = var11;
                  var27 = var13;
                  if (var11.getValue() == null) {
                     var11.setValue(OЯ.create(эл.toImmutable(var12)));
                  }
               } else {
                  var26 = var2;
                  var27 = var3;
               }

               ArrayList var28 = Lists.newArrayList();
               if (var4 != this.maxDepth) {
                  var28.addAll(((8Й)var22.get()).getShuffledPieces(this.rand));
               }

               var28.addAll(((8Й)var24.get()).getShuffledPieces(this.rand));

               for (уО var30 : var28) {
                  if (var30 == РЧ.INSTANCE) {
                     break;
                  }

                  for (Х9 var32 : Х9.shuffledRotations(this.rand)) {
                     List var33 = var30.getJigsawBlocks(this.templateManager, цМ.ZERO, var32, this.rand);
                     сЮ var34 = var30.getBoundingBox(this.templateManager, цМ.ZERO, var32);
                     int var35;
                     if (var5 && var34.getYSize() <= 16) {
                        var35 = var33.stream().mapToInt(var2x -> {
                           if (!var34.isVecInside(var2x.pos.offset(т衣.getConnectingDirection(var2x.state)))) {
                              return 0;
                           } else {
                              до var3x = new до(var2x.nbt.getString("pool"));
                              Optional var4x = this.field_242839_a.getOptional(var3x);
                              Optional var5x = var4x.flatMap(var1xx -> this.field_242839_a.getOptional(var1xx.getFallback()));
                              int var6x = var4x.<Integer>map(var1xx -> var1xx.getMaxSize(this.templateManager)).orElse(0);
                              int var7x = var5x.<Integer>map(var1xx -> var1xx.getMaxSize(this.templateManager)).orElse(0);
                              return Math.max(var6x, var7x);
                           }
                        }).max().orElse(0);
                     } else {
                        var35 = 0;
                     }

                     for (9П$И var37 : var33) {
                        if (т衣.hasJigsawMatch(var15, var37)) {
                           цМ var38 = var37.pos;
                           цМ var39 = new цМ(var18.getX() - var38.getX(), var18.getY() - var38.getY(), var18.getZ() - var38.getZ());
                           сЮ var40 = var30.getBoundingBox(this.templateManager, var39, var32);
                           int var41 = var40.minY;
                           _诶 var42 = var30.getPlacementBehaviour();
                           boolean var43 = var42 == _诶.RIGID;
                           int var44 = var38.getY();
                           int var45 = var19 - var44 + т衣.getConnectingDirection(var15.state).getYOffset();
                           int var46;
                           if (var10 && var43) {
                              var46 = var13 + var45;
                           } else {
                              if (var20 == -1) {
                                 var20 = this.chunkGenerator.getNoiseHeight(var17.getX(), var17.getZ(), 必Ч$西.WORLD_SURFACE_WG);
                              }

                              var46 = var20 - var44;
                           }

                           int var47 = var46 - var41;
                           сЮ var48 = var40.func_215127_b(0, var47, 0);
                           цМ var49 = var39.add(0, var47, 0);
                           if (var35 > 0) {
                              int var50 = Math.max(var35 + 1, var48.maxY - var48.minY);
                              var48.maxY = var48.minY + var50;
                           }

                           if (!OЯ.compare((9Ы)var26.getValue(), OЯ.create(эл.toImmutable(var48).shrink(0.25)), 弟3.ONLY_SECOND)) {
                              var26.setValue(OЯ.combine((9Ы)var26.getValue(), OЯ.create(эл.toImmutable(var48)), 弟3.ONLY_FIRST));
                              int var54 = var1.getGroundLevelDelta();
                              int var51;
                              if (var43) {
                                 var51 = var54 - var45;
                              } else {
                                 var51 = var30.getGroundLevelDelta();
                              }

                              Фд var52 = this.pieceFactory.create(this.templateManager, var30, var49, var51, var32, var48);
                              int var53;
                              if (var10) {
                                 var53 = var13 + var19;
                              } else if (var43) {
                                 var53 = var46 + var44;
                              } else {
                                 if (var20 == -1) {
                                    var20 = this.chunkGenerator.getNoiseHeight(var17.getX(), var17.getZ(), 必Ч$西.WORLD_SURFACE_WG);
                                 }

                                 var53 = var20 + var45 / 2;
                              }

                              var1.addJunction(new Рх(var18.getX(), var53 - var19 + var54, var18.getZ(), var45, var42));
                              var52.addJunction(new Рх(var17.getX(), var53 - var44 + var51, var17.getZ(), -var45, var9));
                              this.structurePieces.add(var52);
                              if (var4 + 1 <= this.maxDepth) {
                                 this.availablePieces.addLast(new Ь3(var52, var26, var27, var4 + 1));
                              }
                              continue label138;
                           }
                        }
                     }
                  }
               }
            } else {
               _У.LOGGER.warn("Empty or none existent fallback pool: {}", var23);
            }
         } else {
            _У.LOGGER.warn("Empty or none existent pool: {}", var21);
         }
      }
   }
}
