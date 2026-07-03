package catlavan.render;

import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.List;
import sg.Рр;

public class ShaderPassGraph implements Constable, Comparable {
   ModelElement rootPass;
   List passes = new ArrayList();

   public ModelElement getRootPass() {
      return this.rootPass;
   }

   public ModelElement[] method2453(String var1, int var2) {
      return this.addNamedPasses(var1, var2, Рр.PREPARE, this.rootPass);
   }

   public ModelElement addCompositePass(String var1) {
      return this.addPass(var1, Рр.COMPOSITE, this.rootPass);
   }

   public int getPassCount() {
      return this.passes.size();
   }

   public ModelElement addDeferredPass(String var1) {
      return this.addRootPass(var1, Рр.NONE, true);
   }

   public ModelElement method3180(String var1) {
      return this.addPass(var1, Рр.DEFERRED, this.rootPass);
   }

   public ModelElement addShadowPass(String var1, ModelElement var2) {
      return this.addPass(var1, Рр.SHADOW, var2);
   }

   public String[] method3215() {
      String[] var1 = new String[this.passes.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = ((ModelElement)this.passes.get(var2)).getName();
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.passes.toString();
   }

   public ShaderPassGraph() {
      this.rootPass = this.addRootPass("", Рр.NONE, true);
   }

   public ModelElement[] addDeferredPasses(String var1, int var2) {
      return this.addNamedPasses(var1, var2, Рр.DEFERRED, this.rootPass);
   }

   public ModelElement[] addGbuffersPasses(String var1, int var2) {
      return this.addNamedPasses(var1, var2, Рр.COMPOSITE, this.rootPass);
   }

   public ModelElement findPass(String var1) {
      if (var1 == null) {
         return null;
      } else {
         for (int var2 = 0; var2 < this.passes.size(); var2++) {
            ModelElement var3 = (ModelElement)this.passes.get(var2);
            String var4 = var3.getName();
            if (var4.equals(var1)) {
               return var3;
            }
         }

         return null;
      }
   }

   public ModelElement[] addCompositePasses(String var1, int var2) {
      return this.addNamedPasses(var1, var2, Рр.SHADOWCOMP, this.rootPass);
   }

   public ModelElement[] addNamedPasses(String var1, int var2, Рр var3, ModelElement var4) {
      ModelElement[] var5 = new ModelElement[var2];

      for (int var6 = 0; var6 < var2; var6++) {
         String var7 = var6 == 0 ? var1 : var1 + var6;
         var5[var6] = this.addPass(var7, var3, this.rootPass);
      }

      return var5;
   }

   public ModelElement[] getPassRange(ModelElement var1, ModelElement var2) {
      int var3 = var1.getGlslVersion();
      int var4 = var2.getGlslVersion();
      if (var3 > var4) {
         int var5 = var3;
         var3 = var4;
         var4 = var5;
      }

      ModelElement[] var7 = new ModelElement[var4 - var3 + 1];

      for (int var6 = 0; var6 < var7.length; var6++) {
         var7[var6] = (ModelElement)this.passes.get(var3 + var6);
      }

      return var7;
   }

   public ModelElement addPass(String var1, Рр var2, ModelElement var3) {
      int var4 = this.passes.size();
      ModelElement var5 = new ModelElement(var4, var1, var2, var3);
      this.passes.add(var5);
      return var5;
   }

   public ModelElement addGbuffersPass(String var1, ModelElement var2) {
      return this.addPass(var1, Рр.GBUFFERS, var2);
   }

   private ModelElement addRootPass(String var1, Рр var2, boolean var3) {
      int var4 = this.passes.size();
      ModelElement var5 = new ModelElement(var4, var1, var2, var3);
      this.passes.add(var5);
      return var5;
   }

   public ModelElement[] getAllPasses() {
      return this.passes.toArray(new ModelElement[this.passes.size()]);
   }
}
