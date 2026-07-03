package sg;

import it.unimi.dsi.fastutil.objects.Object2ObjectFunction;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.Map.Entry;
import java.util.function.Function;

public class ья
   implements Function,
   it.unimi.dsi.fastutil.Function,
   Object2ObjectFunction,
   Map,
   Object2ObjectMap,
   SequencedMap,
   SortedMap,
   Object2ObjectSortedMap {
   Map mapFaces;
   0с positionFrom;
   0с positionTo;
   бЭ partRotation;
   boolean shade;

   private void setDefaultUvs() {
      for (Entry var2 : this.mapFaces.entrySet()) {
         float[] var3 = this.getFaceUvs((弟l)var2.getKey());
         ((сл)var2.getValue()).blockFaceUV.setUvs(var3);
      }
   }

   private float[] getFaceUvs(弟l var1) {
      switch (ыЭ.$SwitchMap$net$minecraft$util$Direction[var1.ordinal()]) {
         case 1:
            return new float[]{this.positionFrom.getX(), 16.0F - this.positionTo.getZ(), this.positionTo.getX(), 16.0F - this.positionFrom.getZ()};
         case 2:
            return new float[]{this.positionFrom.getX(), this.positionFrom.getZ(), this.positionTo.getX(), this.positionTo.getZ()};
         case 3:
         default:
            return new float[]{
               16.0F - this.positionTo.getX(), 16.0F - this.positionTo.getY(), 16.0F - this.positionFrom.getX(), 16.0F - this.positionFrom.getY()
            };
         case 4:
            return new float[]{this.positionFrom.getX(), 16.0F - this.positionTo.getY(), this.positionTo.getX(), 16.0F - this.positionFrom.getY()};
         case 5:
            return new float[]{this.positionFrom.getZ(), 16.0F - this.positionTo.getY(), this.positionTo.getZ(), 16.0F - this.positionFrom.getY()};
         case 6:
            return new float[]{
               16.0F - this.positionTo.getZ(), 16.0F - this.positionTo.getY(), 16.0F - this.positionFrom.getZ(), 16.0F - this.positionFrom.getY()
            };
      }
   }

   public ья(0с var1, 0с var2, Map var3, бЭ var4, boolean var5) {
      this.positionFrom = var1;
      this.positionTo = var2;
      this.mapFaces = var3;
      this.partRotation = var4;
      this.shade = var5;
      this.setDefaultUvs();
   }
}
