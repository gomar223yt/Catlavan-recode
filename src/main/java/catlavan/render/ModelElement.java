package catlavan.render;

import catlavan.lib.optifine.DrawBuffersMap;
import catlavan.util.ActionBinding;
import catlavan.util.ScaledDimension;
import java.util.Arrays;
import sg.OЗ;
import sg.Рр;

public class ModelElement {
   int id;
   boolean[] flags;
   int glslVersion;
   int refId;
   int type;
   String[] names;
   ScaledDimension textureId;
   BlendState[] vertices;
   DrawBuffersMap geometry;
   String name;
   int realId;
   ActionBinding uvData;
   DrawBuffersMap defaultGeometry;
   AnimationEntry2[] normals;
   Boolean[] boolFlags = new Boolean[16];
   Рр renderType;
   ModelElement parentElement;
   BlendState[] texCoords;
   OЗ colorData;
   BlendState currentVertex;

   public int getId() {
      return this.id;
   }

   public boolean[] getFlags() {
      return this.flags;
   }

   public int getGlslVersion() {
      return this.glslVersion;
   }

   public int getRefId() {
      return this.refId;
   }

   public int getType() {
      return this.type;
   }

   public void reset() {
      this.names = null;
      this.id = 0;
      this.type = 0;
      Arrays.fill(this.flags, false);
      this.textureId = null;
      this.vertices = null;
      if (this.geometry == null) {
         this.geometry = new DrawBuffersMap(this.name, 16, 8);
      }
   }

   public int getRealId() {
      return this.realId;
   }

   public void setVertex(int var1, BlendState var2) {
      if (this.vertices == null) {
         this.vertices = new BlendState[var1 + 1];
      }

      if (this.vertices.length < var1 + 1) {
         BlendState[] var3 = new BlendState[var1 + 1];
         System.arraycopy(this.vertices, 0, var3, 0, this.vertices.length);
         this.vertices = var3;
      }

      this.vertices[var1] = var2;
   }

   public ActionBinding getUvData() {
      return this.uvData;
   }

   public DrawBuffersMap getDefaultGeometry() {
      return this.defaultGeometry;
   }

   public void setRealId(int var1) {
      this.realId = var1;
   }

   public void setNormals(AnimationEntry2[] var1) {
      this.normals = var1;
   }

   public void clearArrays() {
      this.refId = 0;
      this.realId = 0;
   }

   public void setRefId(int var1) {
      this.refId = var1;
   }

   public ModelElement(int var1, String var2, Рр var3, boolean var4) {
      this.flags = new boolean[16];
      this.glslVersion = var1;
      this.name = var2;
      this.renderType = var3;
      this.parentElement = var4 ? this : null;
      this.normals = new AnimationEntry2[0];
   }

   public BlendState[] getVertices() {
      return this.texCoords;
   }

   public void setTexCoord(int var1, BlendState var2) {
      if (this.texCoords == null) {
         this.texCoords = new BlendState[var1 + 1];
      }

      if (this.texCoords.length < var1 + 1) {
         BlendState[] var3 = new BlendState[var1 + 1];
         System.arraycopy(this.texCoords, 0, var3, 0, this.texCoords.length);
         this.texCoords = var3;
      }

      this.texCoords[var1] = var2;
   }

   public AnimationEntry2[] getNormals() {
      return this.normals;
   }

   public void setTextureId(ScaledDimension var1) {
      this.textureId = var1;
   }

   public OЗ getColorData() {
      return this.colorData;
   }

   public void clearPositionData() {
      this.uvData = null;
      this.currentVertex = null;
      this.texCoords = null;
      this.colorData = null;
      Arrays.fill(this.boolFlags, null);
   }

   public DrawBuffersMap getGeometry() {
      return this.geometry;
   }

   public Рр getRenderType() {
      return this.renderType;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setNames(String[] var1) {
      this.names = var1;
   }

   public Boolean[] getBoolFlags() {
      return this.boolFlags;
   }

   public BlendState[] getTexCoords() {
      return this.vertices;
   }

   public boolean hasId() {
      return this.id != 0;
   }

   public ModelElement getParent() {
      return this.parentElement;
   }

   public void copyFrom(ModelElement var1) {
      this.refId = var1.getRefId();
      this.uvData = var1.getUvData();
      this.currentVertex = var1.getCurrentVertex();
      this.texCoords = var1.texCoords;
      this.colorData = var1.getColorData();
      System.arraycopy(var1.getBoolFlags(), 0, this.boolFlags, 0, this.boolFlags.length);
      this.names = var1.getNames();
      this.defaultGeometry = var1.getDefaultGeometry();
      this.id = var1.getId();
      this.type = var1.getType();
      System.arraycopy(var1.getFlags(), 0, this.flags, 0, this.flags.length);
      this.vertices = var1.vertices;
   }

   @Override
   public String toString() {
      return "name: " + this.name + ", id: " + this.refId + ", ref: " + this.realId + ", real: " + this.getRealName();
   }

   public void setUvData(ActionBinding var1) {
      this.uvData = var1;
   }

   public ScaledDimension getTextureId() {
      return this.textureId;
   }

   public ModelElement(int var1, String var2, Рр var3, ModelElement var4) {
      this.flags = new boolean[16];
      this.glslVersion = var1;
      this.name = var2;
      this.renderType = var3;
      this.parentElement = var4;
      this.normals = new AnimationEntry2[0];
   }

   public String getName() {
      return this.name;
   }

   public BlendState getCurrentVertex() {
      return this.currentVertex;
   }

   public void setCurrentVertex(BlendState var1) {
      this.currentVertex = var1;
   }

   public String[] getNames() {
      return this.names;
   }

   public void setDefaultGeometry(DrawBuffersMap var1) {
      this.defaultGeometry = var1;
   }

   public void setColorData(OЗ var1) {
      this.colorData = var1;
   }

   public void setType(int var1) {
      this.type = var1;
   }

   public String getRealName() {
      if (this.refId == 0) {
         return "none";
      } else {
         ModelElement var1;
         for (var1 = this; var1.getRealId() != this.refId; var1 = var1.getParent()) {
            if (var1.getParent() == null || var1.getParent() == var1) {
               return "unknown";
            }
         }

         return var1.getName();
      }
   }
}
