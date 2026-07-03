package catlavan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public abstract class GraphNode implements Function {
   List outputEdges = new ArrayList();
   List inputEdges = new ArrayList();
   boolean visited = false;

   protected abstract String getName();

   public static void linkNodes(GraphNode var0, GraphNode var1) {
      if (var0 == var1) {
         throw new IllegalArgumentException("Cannot link a node to itself!");
      } else {
         var0.outputEdges.add(var1);
         var1.inputEdges.add(var0);
      }
   }
}
