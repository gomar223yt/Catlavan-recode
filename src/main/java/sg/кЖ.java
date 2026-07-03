package sg;

import it.unimi.dsi.fastutil.ints.IntArrayFIFOQueue;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Consumer;

public class кЖ implements Consumer {
   BitSet bitSet = new BitSet(4096);
   int empty = 4096;
   static int DX = 1;
   static int DZ = 16;
   static int DY = 256;
   static 弟l[] DIRECTIONS;
   static int[] INDEX_OF_EDGES;

   private static int getIndex(int var0, int var1, int var2) {
      return var0 << 0 | var1 << 8 | var2 << 4;
   }

   private void addEdges(int var1, Set var2) {
      int var3 = var1 >> 0 & 15;
      if (var3 == 0) {
         var2.add(弟l.WEST);
      } else if (var3 == 15) {
         var2.add(弟l.EAST);
      }

      int var4 = var1 >> 8 & 15;
      if (var4 == 0) {
         var2.add(弟l.DOWN);
      } else if (var4 == 15) {
         var2.add(弟l.UP);
      }

      int var5 = var1 >> 4 & 15;
      if (var5 == 0) {
         var2.add(弟l.NORTH);
      } else if (var5 == 15) {
         var2.add(弟l.SOUTH);
      }
   }

   public void setOpaqueCube(цМ var1) {
      this.bitSet.set(getIndex(var1), true);
      this.empty--;
   }

   public static void _Щ/* $VF was: 0Щ*/() {
      DX = (int)Math.pow(16.0, 0.0);
      DZ = (int)Math.pow(16.0, 1.0);
      DY = (int)Math.pow(16.0, 2.0);
      DIRECTIONS = 弟l.values();
      INDEX_OF_EDGES = (int[])诶У.make(new int[1352], var0 -> {
         boolean var1 = false;
         byte var2 = 15;
         int var3 = 0;

         for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
               for (int var6 = 0; var6 < 16; var6++) {
                  if (var4 == 0 || var4 == 15 || var5 == 0 || var5 == 15 || var6 == 0 || var6 == 15) {
                     var0[var3++] = getIndex(var4, var5, var6);
                  }
               }
            }
         }
      });
   }

   public С2 computeVisibility() {
      С2 var1 = new С2();
      if (4096 - this.empty < 256) {
         var1.setAllVisible(true);
      } else if (this.empty == 0) {
         var1.setAllVisible(false);
      } else {
         for (int var5 : INDEX_OF_EDGES) {
            if (!this.bitSet.get(var5)) {
               var1.setManyVisible(this.floodFill(var5));
            }
         }
      }

      return var1;
   }

   private Set floodFill(int var1) {
      EnumSet var2 = EnumSet.noneOf(弟l.class);
      IntArrayFIFOQueue var3 = new IntArrayFIFOQueue(384);
      var3.enqueue(var1);
      this.bitSet.set(var1, true);

      while (!var3.isEmpty()) {
         int var4 = var3.dequeueInt();
         this.addEdges(var4, var2);

         for (弟l var8 : DIRECTIONS) {
            int var9 = this.getNeighborIndexAtFace(var4, var8);
            if (var9 >= 0 && !this.bitSet.get(var9)) {
               this.bitSet.set(var9, true);
               var3.enqueue(var9);
            }
         }
      }

      return var2;
   }

   private static int getIndex(цМ var0) {
      return getIndex(var0.getX() & 15, var0.getY() & 15, var0.getZ() & 15);
   }

   private int getNeighborIndexAtFace(int var1, 弟l var2) {
      switch (лт.$SwitchMap$net$minecraft$util$Direction[var2.ordinal()]) {
         case 1:
            if ((var1 >> 8 & 15) == 0) {
               return -1;
            }

            return var1 - DY;
         case 2:
            if ((var1 >> 8 & 15) == 15) {
               return -1;
            }

            return var1 + DY;
         case 3:
            if ((var1 >> 4 & 15) == 0) {
               return -1;
            }

            return var1 - DZ;
         case 4:
            if ((var1 >> 4 & 15) == 15) {
               return -1;
            }

            return var1 + DZ;
         case 5:
            if ((var1 >> 0 & 15) == 0) {
               return -1;
            }

            return var1 - DX;
         case 6:
            if ((var1 >> 0 & 15) == 15) {
               return -1;
            }

            return var1 + DX;
         default:
            return -1;
      }
   }
}
