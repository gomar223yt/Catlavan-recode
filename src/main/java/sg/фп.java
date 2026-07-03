package sg;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class фп implements Consumer {
   НП layersUsed = new НП();
   Set layersStarted = new ObjectArraySet();
   boolean empty = true;
   List tileEntities = Lists.newArrayList();
   С2 setVisibility = new С2();
   BitSet[] animatedSprites = new BitSet[Аж.CHUNK_RENDER_TYPES.length];
   фп DUMMY;

   public void setAnimatedSprites(Аж var1, BitSet var2) {
      this.animatedSprites[var1.ordinal()] = var2;
   }

   public void setLayerUsed(Аж var1) {
      this.layersUsed.д(var1);
   }

   public boolean isVisible(弟l var1, 弟l var2) {
      return this.setVisibility.isVisible(var1, var2);
   }

   public BitSet getAnimatedSprites(Аж var1) {
      return this.animatedSprites[var1.ordinal()];
   }

   public static void я6() {
      DUMMY = new 5Ц();
   }

   public boolean isEmpty() {
      return this.empty;
   }

   public boolean isLayerStarted(Аж var1) {
      return this.layersStarted.contains(var1);
   }

   public List getTileEntities() {
      return this.tileEntities;
   }

   public boolean isLayerEmpty(Аж var1) {
      return !this.layersUsed.а(var1);
   }

   public void setLayerStarted(Аж var1) {
      this.layersStarted.add(var1);
   }
}
