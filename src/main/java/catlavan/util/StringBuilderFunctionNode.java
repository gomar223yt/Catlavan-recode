package catlavan.util;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.function.Function;
import sg.до;

class StringBuilderFunctionNode extends GraphNode implements Function {
   до formatDescriptor;
   Object[] args;

   @Override
   protected String getName() {
      return this.formatDescriptor.toString();
   }

   void addArg(Object var1) {
      int var2 = this.args.length;
      this.args = Arrays.copyOf(this.args, var2 + 1);
      this.args[var2] = var1;
   }

   StringBuilderFunctionNode(до var1, Class var2) {
      this.formatDescriptor = var1;
      this.args = (Object[])Array.newInstance(var2, 0);
   }
}
