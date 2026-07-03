package catlavan.util;

import catlavan.render.ModelElement;
import java.util.ArrayDeque;
import java.util.Deque;

public class ProgramStack {
   Deque stack = new ArrayDeque();

   public ModelElement pop() {
      if (this.stack.isEmpty()) {
         throw new RuntimeException("Program stack empty");
      } else {
         return (ModelElement)this.stack.pollLast();
      }
   }

   public void push(ModelElement var1) {
      this.stack.addLast(var1);
      if (this.stack.size() > 100) {
         throw new RuntimeException("Program stack overflow: " + this.stack.size());
      }
   }
}
