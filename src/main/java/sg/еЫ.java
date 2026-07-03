package sg;

import com.google.gson.JsonDeserializer;

public class еЫ implements JsonDeserializer {
   int rotation;
   float[] uvs;

   private int getVertexRotated(int var1) {
      return (var1 + this.rotation / 90) % 4;
   }

   public float getVertexV(int var1) {
      if (this.uvs == null) {
         throw new NullPointerException("uvs");
      } else {
         int var2 = this.getVertexRotated(var1);
         return this.uvs[var2 != 0 && var2 != 3 ? 3 : 1];
      }
   }

   public еЫ(float[] var1, int var2) {
      this.uvs = var1;
      this.rotation = var2;
   }

   public float getVertexU(int var1) {
      if (this.uvs == null) {
         throw new NullPointerException("uvs");
      } else {
         int var2 = this.getVertexRotated(var1);
         return this.uvs[var2 != 0 && var2 != 1 ? 2 : 0];
      }
   }

   public int getVertexRotatedRev(int var1) {
      return (var1 + 4 - this.rotation / 90) % 4;
   }

   public void setUvs(float[] var1) {
      if (this.uvs == null) {
         this.uvs = var1;
      }
   }
}
