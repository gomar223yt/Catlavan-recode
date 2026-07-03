package sg;

import java.util.function.Function;

public interface ца extends Function {
   ца TAG_COLLECTION_SUPPLIER;

   Яе getItemTags();

   Яе getFluidTags();

   static ца getTagCollectionSupplier(Яе var0, Яе var1, Яе var2, Яе var3) {
      return new ца$西(var0, var1, var2, var3);
   }

   default void writeTagCollectionSupplierToBuffer(6д var1) {
      this.getBlockTags().writeTagCollectionToBuffer(var1, 2У.BLOCK);
      this.getItemTags().writeTagCollectionToBuffer(var1, 2У.ITEM);
      this.getFluidTags().writeTagCollectionToBuffer(var1, 2У.FLUID);
      this.getEntityTypeTags().writeTagCollectionToBuffer(var1, 2У.ENTITY_TYPE);
   }

   Яе getEntityTypeTags();

   static ца readTagCollectionSupplierFromBuffer(6д var0) {
      Яе var1 = Яе.readTagCollectionFromBuffer(var0, 2У.BLOCK);
      Яе var2 = Яе.readTagCollectionFromBuffer(var0, 2У.ITEM);
      Яе var3 = Яе.readTagCollectionFromBuffer(var0, 2У.FLUID);
      Яе var4 = Яе.readTagCollectionFromBuffer(var0, 2У.ENTITY_TYPE);
      return getTagCollectionSupplier(var1, var2, var3, var4);
   }

   Яе getBlockTags();

   default void updateTags() {
      Щу.fetchTags(this);
      Рщ.cacheBlockStates();
   }

   static void _м/* $VF was: 3м*/() {
      TAG_COLLECTION_SUPPLIER = getTagCollectionSupplier(
         Яе.getEmptyTagCollection(), Яе.getEmptyTagCollection(), Яе.getEmptyTagCollection(), Яе.getEmptyTagCollection()
      );
   }
}
