package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class 32 {
   3Х modelManager;
   Map bakedModelStore = Maps.newIdentityHashMap();

   private static String getPropertyValueString(ЩФ var0, Comparable var1) {
      return var0.getName(var1);
   }

   public static пъ getModelLocation(до var0, йщ var1) {
      return new пъ(var0, getPropertyMapString(var1.getValues()));
   }

   public static String getPropertyMapString(Map var0) {
      StringBuilder var1 = new StringBuilder();

      for (Entry var3 : var0.entrySet()) {
         if (var1.length() != 0) {
            var1.append(',');
         }

         ЩФ var4 = (ЩФ)var3.getKey();
         var1.append(var4.getName());
         var1.append('=');
         var1.append(getPropertyValueString(var4, (Comparable)var3.getValue()));
      }

      return var1.toString();
   }

   public 3Х getModelManager() {
      return this.modelManager;
   }

   public _2/* $VF was: 32*/(3Х var1) {
      this.modelManager = var1;
   }

   public Фн getTexture(йщ var1) {
      return this.getModel(var1).getParticleTexture();
   }

   public void reloadModels() {
      this.bakedModelStore.clear();

      for (Лм var2 : 2У.BLOCK) {
         var2.getStateContainer().getValidStates().forEach(var1 -> {
            УI var2x = this.bakedModelStore.put(var1, this.modelManager.getModel(getModelLocation(var1)));
         });
      }
   }

   public static пъ getModelLocation(йщ var0) {
      return getModelLocation(2У.BLOCK.getKey(var0.getBlock()), var0);
   }

   public УI getModel(йщ var1) {
      УI var2 = (УI)this.bakedModelStore.get(var1);
      if (var2 == null) {
         var2 = this.modelManager.getMissingModel();
      }

      return var2;
   }
}
