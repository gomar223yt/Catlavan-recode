package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Map.Entry;

public class ЙЪ implements Comparable {
   3Х modelManager;
   Int2ObjectMap itemModels;
   Int2ObjectMap modelLocations = new Int2ObjectOpenHashMap(256);

   public 3Х getModelManager() {
      return this.modelManager;
   }

   public УI getItemModel(ф9 var1) {
      return (УI)this.itemModels.get(getIndex(var1));
   }

   public ЙЪ(3Х var1) {
      this.itemModels = new Int2ObjectOpenHashMap(256);
      this.modelManager = var1;
   }

   public УI getItemModel(мЕ var1) {
      УI var2 = this.getItemModel(var1.getItem());
      return var2 == null ? this.modelManager.getMissingModel() : var2;
   }

   public Фн getParticleIcon(мЕ var1) {
      УI var2 = this.getItemModel(var1);
      return var2 == this.modelManager.getMissingModel() && var1.getItem() instanceof 8
         ? this.modelManager.getBlockModelShapes().getTexture(((8)var1.getItem()).getBlock().getDefaultState())
         : var2.getParticleTexture();
   }

   public void register(ф9 var1, пъ var2) {
      this.modelLocations.put(getIndex(var1), var2);
   }

   public void rebuildCache() {
      this.itemModels.clear();
      ObjectIterator var1 = this.modelLocations.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         this.itemModels.put((Integer)var2.getKey(), this.modelManager.getModel((пъ)var2.getValue()));
      }
   }

   public Фн getParticleIcon(Ж弟 var1) {
      return this.getParticleIcon(new мЕ(var1));
   }

   private static int getIndex(ф9 var0) {
      return ф9.getIdFromItem(var0);
   }
}
