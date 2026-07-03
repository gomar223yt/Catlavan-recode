package catlavan.render;

import catlavan.util.KeyValuePair;
import catlavan.util.PrimitiveCodecInterface;
import com.google.common.collect.Queues;
import java.util.ArrayDeque;
import java.util.Deque;
import sg.2Ф;
import sg.УХ;
import sg.Ф8;
import sg.ъO;
import sg.诶У;

public class MatrixStack implements PrimitiveCodecInterface {
   Deque stack;
   Deque freeEntries = new ArrayDeque();

   public void pop() {
      KeyValuePair var1 = (KeyValuePair)this.stack.removeLast();
      if (var1 != null) {
         this.freeEntries.add(var1);
      }
   }

   public void multiply(ъO var1) {
      KeyValuePair var2 = (KeyValuePair)this.stack.getLast();
      var2.key.mul(var1);
      var2.value.mul(var1);
   }

   public MatrixStack() {
      this.stack = (Deque)诶У.make(Queues.newArrayDeque(), var0 -> {
         Ф8 var1 = new Ф8();
         var1.setIdentity();
         2Ф var2 = new 2Ф();
         var2.setIdentity();
         var0.add(new KeyValuePair(var1, var2));
      });
   }

   public KeyValuePair peek() {
      return (KeyValuePair)this.stack.getLast();
   }

   public boolean isEmpty() {
      return this.stack.size() == 1;
   }

   public void scale(float var1, float var2, float var3) {
      KeyValuePair var4 = (KeyValuePair)this.stack.getLast();
      var4.key.mulScale(var1, var2, var3);
      if (var1 == var2 && var2 == var3) {
         if (var1 > 0.0F) {
            return;
         }

         var4.value.mul(-1.0F);
      }

      float var5 = 1.0F / var1;
      float var6 = 1.0F / var2;
      float var7 = 1.0F / var3;
      float var8 = УХ.fastInvCubeRoot(var5 * var6 * var7);
      var4.value.mul(2Ф.makeScaleMatrix(var8 * var5, var8 * var6, var8 * var7));
   }

   public void push() {
      KeyValuePair var1 = (KeyValuePair)this.stack.getLast();
      KeyValuePair var2 = (KeyValuePair)this.freeEntries.pollLast();
      if (var2 == null) {
         var2 = new KeyValuePair(var1.key.copy(), var1.value.copy());
      } else {
         var2.key.set(var1.key);
         var2.value.set(var1.value);
      }

      this.stack.addLast(var2);
   }

   public void translate(double var1, double var3, double var5) {
      KeyValuePair var7 = (KeyValuePair)this.stack.getLast();
      var7.key.mulTranslate((float)var1, (float)var3, (float)var5);
   }

   public void scaleUniform(double var1) {
      this.scale((float)var1, (float)var1, (float)var1);
   }

   @Override
   public String toString() {
      return this.peek().toString();
   }
}
