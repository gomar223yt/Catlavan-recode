package sg;

import catlavan.util.GraphNode;
import catlavan.util.ListAccumulatorFunction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ъЖ implements Function {
   Logger й;

   private static void _/* $VF was: 4*/(GraphNode var0, List var1) {
      if (!var0.visited) {
         var0.visited = true;
         var1.add(var0);

         for (GraphNode var3 : var0.inputEdges) {
            4(var3, var1);
         }
      }
   }

   private static void _/* $VF was: 4*/(GraphNode var0, GraphNode var1, List var2) {
      if (!var0.visited) {
         var0.visited = true;

         for (GraphNode var4 : var0.outputEdges) {
            4(var4, var0, var2);
         }

         var2.add(var0);
      }
   }

   public static boolean _/* $VF was: 4*/(List var0, String var1, Comparator var2) {
      ArrayList var3 = new ArrayList(var0.size());

      for (GraphNode var5 : var0) {
         4(var5, null, var3);
      }

      Г(var3);
      Collections.reverse(var3);
      IdentityHashMap var12 = new IdentityHashMap();

      for (GraphNode var6 : var3) {
         if (!var6.visited) {
            ArrayList var7 = new ArrayList();
            4(var6, var7);
            var7.sort(var2);
            ListAccumulatorFunction var8 = new ListAccumulatorFunction(var7);

            for (GraphNode var10 : var7) {
               var12.put(var10, var8);
            }
         }
      }

      Г(var3);

      for (ListAccumulatorFunction var16 : var12.values()) {
         for (GraphNode var22 : var16.field_ilList) {
            for (GraphNode var28 : var22.outputEdges) {
               ListAccumulatorFunction var11 = (ListAccumulatorFunction)var12.get(var28);
               if (var11 != var16) {
                  var16.accumulated.add(var11);
                  var11.index++;
               }
            }
         }
      }

      PriorityQueue var15 = new PriorityQueue<>(Comparator.comparing(var0x -> (GraphNode)var0x.field_ilList.get(0), var2));
      var0.clear();

      for (ListAccumulatorFunction var20 : var12.values()) {
         if (var20.index == 0) {
            var15.add(var20);
            var20.index = -1;
         }
      }

      boolean var18 = true;

      while (!var15.isEmpty()) {
         ListAccumulatorFunction var21 = (ListAccumulatorFunction)var15.poll();
         var0.addAll(var21.field_ilList);
         if (var21.field_ilList.size() > 1) {
            var18 = false;
            StringBuilder var23 = new StringBuilder();
            var23.append("Found cycle while sorting ").append(var1).append(":\n");

            for (GraphNode var29 : var21.field_ilList) {
               var23.append("\t").append(var29.getName()).append("\n");
            }

            й.warn(var23.toString());
         }

         for (ListAccumulatorFunction var27 : var21.accumulated) {
            var27.index--;
            if (var27.index == 0) {
               var15.add(var27);
            }
         }
      }

      return var18;
   }

   private static void Г(List var0) {
      for (GraphNode var2 : var0) {
         var2.visited = false;
      }
   }

   public static void о2l() {
      й = LoggerFactory.getLogger("fabric-api-base");
   }

   static {
      яВ = false;
   }
}
