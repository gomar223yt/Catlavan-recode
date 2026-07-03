package sg;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.RandomEntitiesManager;
import catlavan.render.EmissiveTextureManager;
import catlavan.util.ObjectTuple;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public abstract class Аж extends В诶 implements Comparable {
   static Аж ENTITY_GLINT;
   static Аж CUTOUT_MIPPED;
   boolean needsSorting;
   Аж TRANSLUCENT_MOVING__BLOCK;
   static 西必 TRANSLUCENT_TRANSPARENCY;
   static Ья DIFFUSE_LIGHTING_ENABLED;
   static 1Ж DEFAULT_ALPHA;
   static мй CULL_DISABLED;
   static юO LIGHTMAP_ENABLED;
   static д0 OVERLAY_ENABLED;
   static ъЮ COLOR_WRITE;
   static 西必 ADDITIVE_TRANSPARENCY;
   static Щ西 BLACK_FOG;
   int bufferSize;
   static 西必 NO_TRANSPARENCY;
   int drawMode;
   static 1Ж HALF_ALPHA;
   static ЯТ SHADE_ENABLED;
   static Аж GLINT_TRANSLUCENT;
   static Аж LIGHTNING;
   static нс field_241712_U_;
   static Аж SOLID;
   К衣 vertexFormat;
   static мй CULL_ENABLED;
   static ИO DEPTH_LEQUAL;
   static Та field_239235_M_;
   static Аж ARMOR_GLINT;
   int id = -1;
   Optional renderType;
   static Аж CUTOUT;
   static ИO DEPTH_EQUAL;
   static Аж TRANSLUCENT;
   static Аж TRIPWIRE;
   static ИO DEPTH_ALWAYS;
   static тэ OUTLINE_TEXTURING;
   static Щ西 NO_FOG;
   static нс OUTLINE_TARGET;
   static Аж GLINT;
   static Аж WATER_MASK;
   static ЯФ BLOCK_SHEET_MIPPED;
   static Аж ARMOR_ENTITY_GLINT;
   boolean useDelegate;
   static ъЮ COLOR_DEPTH_WRITE;
   static 西必 CRUMBLING_TRANSPARENCY;
   static Та POLYGON_OFFSET_LAYERING;
   static Эд LINES;
   static нс field_239236_S_;
   static Аж TRANSLUCENT_NO_CRUMBLING;
   static Map RENDER_TYPES;
   String name;
   static 1Ж CUTOUT_MIPPED_ALPHA;
   static ЯФ BLOCK_SHEET;
   static ЯФ NO_TEXTURE;
   static Аж LEASH;
   static ъЮ DEPTH_WRITE;
   static 西必 GLINT_TRANSPARENCY;
   static тэ GLINT_TEXTURING;
   static тэ ENTITY_GLINT_TEXTURING;
   static Аж GLINT_DIRECT;
   static Аж ENTITY_GLINT_DIRECT;
   static 西必 LIGHTNING_TRANSPARENCY;
   static нс field_239238_U_;
   Аж[] CHUNK_RENDER_TYPES;

   public static Аж getEntityGlint() {
      return ENTITY_GLINT;
   }

   public static Аж getCutoutMipped() {
      return CUTOUT_MIPPED;
   }

   public boolean isNeedsSorting() {
      return this.needsSorting;
   }

   public static Аж getTranslucentMovingBlock() {
      return TRANSLUCENT_MOVING__BLOCK;
   }

   public boolean isEntitySolid() {
      return this.getName().equals("entity_solid");
   }

   public static Аж getEntitySolid(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_solid",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(NO_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(true);
            return makeType("entity_solid", лМ.ENTITY, 7, 256, true, false, var1);
         }
      );
   }

   public static Аж getEntityCutoutNoCull(до var0) {
      return getEntityCutoutNoCull(var0, true);
   }

   public int getBufferSize() {
      return this.bufferSize;
   }

   public int getDrawMode() {
      return this.drawMode;
   }

   public static Аж getEntityCutoutNoCullZOffset(до var0) {
      return getEntityCutoutNoCullZOffset(var0, true);
   }

   public void finish(ЖБ var1, int var2, int var3, int var4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual sg/ЖБ.isDrawing ()Z
      // 04: ifeq 5d
      // 07: aload 0
      // 08: getfield sg/Аж.needsSorting Z
      // 0b: ifeq 19
      // 0e: aload 1
      // 0f: iload 2
      // 10: i2f
      // 11: iload 3
      // 12: i2f
      // 13: iload 4
      // 15: i2f
      // 16: invokevirtual sg/ЖБ.sortVertexData (FFF)V
      // 19: aload 1
      // 1a: getfield sg/ЖБ.animatedSprites Ljava/util/BitSet;
      // 1d: ifnull 27
      // 20: aload 1
      // 21: getfield sg/ЖБ.animatedSprites Ljava/util/BitSet;
      // 24: invokestatic catlavan/render/SmartAnimationTracker.mergeAnimated (Ljava/util/BitSet;)V
      // 27: aload 1
      // 28: invokevirtual sg/ЖБ.finishDrawing ()V
      // 2b: aload 0
      // 2c: invokevirtual sg/Аж.setupRenderState ()V
      // 2f: invokestatic catlavan/lib/optifine/Config.isShaders ()Z
      // 32: ifeq 42
      // 35: bipush 0
      // 36: invokestatic catlavan/render/RenderBufferFlusher.setFlushEnabled (Z)Z
      // 39: pop
      // 3a: invokestatic catlavan/render/ShadersRender.method5499 ()V
      // 3d: aload 0
      // 3e: aload 1
      // 3f: invokestatic sg/ъФ.О (Lsg/Аж;Lsg/ЖБ;)V
      // 42: aload 1
      // 43: invokestatic sg/Тж.draw (Lsg/ЖБ;)V
      // 46: invokestatic catlavan/lib/optifine/Config.isShaders ()Z
      // 49: ifeq 59
      // 4c: aload 0
      // 4d: aload 1
      // 4e: invokestatic sg/ъФ.я (Lsg/Аж;Lsg/ЖБ;)V
      // 51: invokestatic catlavan/render/ShadersRender.initShaders ()V
      // 54: bipush 1
      // 55: invokestatic catlavan/render/RenderBufferFlusher.setFlushEnabled (Z)Z
      // 58: pop
      // 59: aload 0
      // 5a: invokevirtual sg/Аж.clearRenderState ()V
      // 5d: return
   }

   public static Аж getEnergySwirl(до var0, float var1, float var2) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "energy_swirl",
         var0,
         var1,
         var2,
         () -> makeType(
               "energy_swirl",
               лМ.ENTITY,
               7,
               256,
               false,
               true,
               Ш.getBuilder()
                  .texture(new ЯФ(var0, false, false))
                  .texturing(new Ок(var1, var2))
                  .fog(BLACK_FOG)
                  .transparency(ADDITIVE_TRANSPARENCY)
                  .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
                  .alpha(DEFAULT_ALPHA)
                  .cull(CULL_DISABLED)
                  .lightmap(LIGHTMAP_ENABLED)
                  .overlay(OVERLAY_ENABLED)
                  .build(false)
            )
      );
   }

   public static Аж getGlintTranslucent() {
      return GLINT_TRANSLUCENT;
   }

   private static Аж getRenderType(String var0, до var1, float var2, float var3, Supplier var4) {
      ObjectTuple var5 = new ObjectTuple(var0, var1, var2, var3);
      return getRenderType(var5, var4);
   }

   public static Аж getLightning() {
      return LIGHTNING;
   }

   private static Аж getRenderType(String var0, int var1, Supplier var2) {
      ObjectTuple var3 = new ObjectTuple(var0, var1);
      return getRenderType(var3, var2);
   }

   public static Аж getSolid() {
      return SOLID;
   }

   public К衣 getVertexFormat() {
      return this.vertexFormat;
   }

   public static Аж getText(до var0) {
      return getRenderType(
         "text",
         var0,
         () -> makeType(
               "text",
               лМ.POSITION_COLOR_TEX_LIGHTMAP,
               7,
               256,
               false,
               false,
               Ш.getBuilder()
                  .texture(new ЯФ(var0, false, false))
                  .alpha(DEFAULT_ALPHA)
                  .transparency(TRANSLUCENT_TRANSPARENCY)
                  .lightmap(LIGHTMAP_ENABLED)
                  .build(false)
            )
      );
   }

   public static Аж getEntityTranslucentCull(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_translucent_cull",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(TRANSLUCENT_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(true);
            return makeType("entity_translucent_cull", лМ.ENTITY, 7, 256, true, true, var1);
         }
      );
   }

   public static Аж getArmorGlint() {
      return ARMOR_GLINT;
   }

   public static Аж getEntityNoOutline(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_no_outline",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(TRANSLUCENT_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .writeMask(COLOR_WRITE)
               .build(false);
            return makeType("entity_no_outline", лМ.ENTITY, 7, 256, false, true, var1);
         }
      );
   }

   private static Аж getRenderType(String var0, до var1, boolean var2, Supplier var3) {
      ObjectTuple var4 = new ObjectTuple(var0, var1, var2);
      return getRenderType(var4, var3);
   }

   private static Аж[] getChunkRenderTypesArray() {
      Аж[] var0 = getBlockRenderTypes().toArray(new Аж[0]);
      int var2 = 0;

      while (var2 < var0.length) {
         Аж var1 = var0[var2];
         var1.id = var2++;
      }

      return var0;
   }

   public static Аж getEntityDecal(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_decal",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .depthTest(DEPTH_EQUAL)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(false);
            return makeType("entity_decal", лМ.ENTITY, 7, 256, var1);
         }
      );
   }

   public static Эд makeType(String var0, К衣 var1, int var2, int var3, boolean var4, boolean var5, Ш var6) {
      return Эд.getOrCreate(var0, var1, var2, var3, var4, var5, var6);
   }

   public static Аж getEntitySmoothCutout(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_smooth_cutout",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .alpha(HALF_ALPHA)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .shadeModel(SHADE_ENABLED)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .build(true);
            return makeType("entity_smooth_cutout", лМ.ENTITY, 7, 256, var1);
         }
      );
   }

   public Optional getRenderType() {
      return this.renderType;
   }

   public static Аж getOutline(до var0) {
      return getOutline(var0, CULL_DISABLED);
   }

   public static Аж getEntityTranslucent(до var0, boolean var1) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_translucent",
         var0,
         var1,
         () -> {
            Ш var2 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(TRANSLUCENT_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(var1);
            return makeType("entity_translucent", лМ.ENTITY, 7, 256, true, true, var2);
         }
      );
   }

   public static Аж getCutout() {
      return CUTOUT;
   }

   public static Аж getEyes(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "eyes",
         var0,
         () -> {
            ЯФ var1 = new ЯФ(var0, false, false);
            return makeType(
               "eyes",
               лМ.ENTITY,
               7,
               256,
               false,
               true,
               Ш.getBuilder().texture(var1).transparency(ADDITIVE_TRANSPARENCY).writeMask(COLOR_WRITE).fog(BLACK_FOG).build(false)
            );
         }
      );
   }

   public static Аж getTranslucent() {
      return TRANSLUCENT;
   }

   public boolean isGlint() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.HashMap.containsKey(HashMap.java:602)
      //   at java.base/java.util.HashSet.contains(HashSet.java:213)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:313)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 0: aload 0
      // 1: invokevirtual sg/Аж.getTextureLocation ()Lsg/до;
      // 4: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 7: if_acmpne e
      // a: bipush 1
      // b: goto f
      // e: bipush 0
      // f: ireturn
   }

   public static Аж getTripwire() {
      return TRIPWIRE;
   }

   public static Аж getGlint() {
      return GLINT;
   }

   public static Аж getEntityShadow(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_shadow",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(TRANSLUCENT_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_ENABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .writeMask(COLOR_WRITE)
               .depthTest(DEPTH_LEQUAL)
               .layer(field_239235_M_)
               .build(false);
            return makeType("entity_shadow", лМ.ENTITY, 7, 256, false, false, var1);
         }
      );
   }

   private static Аж getRenderType(String var0, до var1, Supplier var2) {
      ObjectTuple var3 = new ObjectTuple(var0, var1);
      return getRenderType(var3, var2);
   }

   public static Аж getWaterMask() {
      return WATER_MASK;
   }

   public static List getBlockRenderTypes() {
      return ImmutableList.of(getSolid(), getCutoutMipped(), getCutout(), getTranslucent(), getTripwire());
   }

   private static Ш getItemEntityState() {
      return Ш.getBuilder()
         .shadeModel(SHADE_ENABLED)
         .lightmap(LIGHTMAP_ENABLED)
         .texture(BLOCK_SHEET_MIPPED)
         .transparency(TRANSLUCENT_TRANSPARENCY)
         .target(field_241712_U_)
         .build(true);
   }

   public static Аж getItemEntityTranslucentCull(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "item_entity_translucent_cull",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(TRANSLUCENT_TRANSPARENCY)
               .target(field_241712_U_)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .writeMask(В诶.COLOR_DEPTH_WRITE)
               .build(true);
            return makeType("item_entity_translucent_cull", лМ.ENTITY, 7, 256, true, true, var1);
         }
      );
   }

   public static Аж getEntityCutout(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_cutout",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(NO_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(true);
            return makeType("entity_cutout", лМ.ENTITY, 7, 256, true, false, var1);
         }
      );
   }

   public static Аж getEntityAlpha(до var0, float var1) {
      var0 = getCustomTexture(var0);
      return getRenderType("entity_alpha", var0, var1, () -> {
         Ш var2 = Ш.getBuilder().texture(new ЯФ(var0, false, false)).alpha(new 1Ж(var1)).cull(CULL_DISABLED).build(true);
         return makeType("entity_alpha", лМ.ENTITY, 7, 256, var2);
      });
   }

   public boolean isColoredOutlineBuffer() {
      return false;
   }

   public static Аж getOutline(до var0, мй var1) {
      return getRenderType(
         "outline",
         var0,
         var1 == CULL_ENABLED,
         () -> makeType(
               "outline",
               лМ.POSITION_COLOR_TEX,
               7,
               256,
               Ш.getBuilder()
                  .texture(new ЯФ(var0, false, false))
                  .cull(var1)
                  .depthTest(DEPTH_ALWAYS)
                  .alpha(DEFAULT_ALPHA)
                  .texturing(OUTLINE_TEXTURING)
                  .fog(NO_FOG)
                  .target(OUTLINE_TARGET)
                  .func_230173_a_(Би.IS_OUTLINE)
            )
      );
   }

   public static Аж getArmorEntityGlint() {
      return ARMOR_ENTITY_GLINT;
   }

   public int ordinal() {
      return this.id;
   }

   public static Аж getEntityCutoutNoCullZOffset(до var0, boolean var1) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_cutout_no_cull_z_offset",
         var0,
         var1,
         () -> {
            Ш var2 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(NO_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .layer(field_239235_M_)
               .build(var1);
            return makeType("entity_cutout_no_cull_z_offset", лМ.ENTITY, 7, 256, true, false, var2);
         }
      );
   }

   public boolean isUseDelegate() {
      return this.useDelegate;
   }

   public static Аж getLines() {
      return LINES;
   }

   public static Аж getTextSeeThrough(до var0) {
      return getRenderType(
         "text_see_through",
         var0,
         () -> makeType(
               "text_see_through",
               лМ.POSITION_COLOR_TEX_LIGHTMAP,
               7,
               256,
               false,
               false,
               Ш.getBuilder()
                  .texture(new ЯФ(var0, false, false))
                  .alpha(DEFAULT_ALPHA)
                  .transparency(TRANSLUCENT_TRANSPARENCY)
                  .lightmap(LIGHTMAP_ENABLED)
                  .depthTest(DEPTH_ALWAYS)
                  .writeMask(COLOR_WRITE)
                  .build(false)
            )
      );
   }

   private static Ш getTranslucentState() {
      return Ш.getBuilder()
         .shadeModel(SHADE_ENABLED)
         .lightmap(LIGHTMAP_ENABLED)
         .texture(BLOCK_SHEET_MIPPED)
         .transparency(TRANSLUCENT_TRANSPARENCY)
         .target(field_239236_S_)
         .build(true);
   }

   public Optional getOutline() {
      return Optional.empty();
   }

   public static Аж getTranslucentNoCrumbling() {
      return TRANSLUCENT_NO_CRUMBLING;
   }

   public Аж(String var1, К衣 var2, int var3, int var4, boolean var5, boolean var6, Runnable var7, Runnable var8) {
      super(var1, var7, var8);
      this.vertexFormat = var2;
      this.drawMode = var3;
      this.bufferSize = var4;
      this.useDelegate = var5;
      this.needsSorting = var6;
      this.renderType = Optional.of(this);
   }

   public static Аж getArmorCutoutNoCull(до var0) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "armor_cutout_no_cull",
         var0,
         () -> {
            Ш var1 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(NO_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .layer(field_239235_M_)
               .build(true);
            return makeType("armor_cutout_no_cull", лМ.ENTITY, 7, 256, true, false, var1);
         }
      );
   }

   public static Аж getEndPortal(int var0) {
      return getRenderType(
         "end_portal",
         var0,
         () -> {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.StackOverflowError
            //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
            //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
            //
            // Bytecode:
            // 00: iload 0
            // 01: bipush 1
            // 02: if_icmpgt 19
            // 05: getstatic sg/Аж.TRANSLUCENT_TRANSPARENCY Lsg/西必;
            // 08: astore 1
            // 09: new sg/ЯФ
            // 0c: dup
            // 0d: getstatic sg/хl.END_SKY_TEXTURE Lsg/до;
            // 10: bipush 0
            // 11: bipush 0
            // 12: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
            // 15: astore 2
            // 16: goto 2a
            // 19: getstatic sg/Аж.ADDITIVE_TRANSPARENCY Lsg/西必;
            // 1c: astore 1
            // 1d: new sg/ЯФ
            // 20: dup
            // 21: getstatic sg/хl.END_PORTAL_TEXTURE Lsg/до;
            // 24: bipush 0
            // 25: bipush 0
            // 26: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
            // 29: astore 2
            // 2a: ldc "end_portal"
            // 2c: getstatic sg/лМ.POSITION_COLOR Lsg/К衣;
            // 2f: bipush 7
            // 31: sipush 256
            // 34: bipush 0
            // 35: bipush 1
            // 36: invokestatic sg/Ш.getBuilder ()Lsg/зх;
            // 39: aload 1
            // 3a: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
            // 3d: aload 2
            // 3e: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
            // 41: new sg/бд
            // 44: dup
            // 45: iload 0
            // 46: invokespecial sg/бд.<init> (I)V
            // 49: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
            // 4c: getstatic sg/Аж.BLACK_FOG Lsg/Щ西;
            // 4f: invokevirtual sg/зх.fog (Lsg/Щ西;)Lsg/зх;
            // 52: bipush 0
            // 53: invokevirtual sg/зх.build (Z)Lsg/Ш;
            // 56: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
            // 59: areturn
         }
      );
   }

   private static Аж getRenderType(ObjectTuple var0, Supplier var1) {
      if (RENDER_TYPES == null) {
         RENDER_TYPES = new HashMap();
      }

      Аж var2 = (Аж)RENDER_TYPES.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         var2 = (Аж)var1.get();
         RENDER_TYPES.put(var0, var2);
         return var2;
      }
   }

   public static Аж getEntityCutoutNoCull(до var0, boolean var1) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "entity_cutout_no_cull",
         var0,
         var1,
         () -> {
            Ш var2 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(NO_TRANSPARENCY)
               .diffuseLighting(DIFFUSE_LIGHTING_ENABLED)
               .alpha(DEFAULT_ALPHA)
               .cull(CULL_DISABLED)
               .lightmap(LIGHTMAP_ENABLED)
               .overlay(OVERLAY_ENABLED)
               .build(var1);
            return makeType("entity_cutout_no_cull", лМ.ENTITY, 7, 256, true, false, var2);
         }
      );
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static void ш6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.HashMap.containsKey(HashMap.java:602)
      //   at java.base/java.util.HashSet.contains(HashSet.java:213)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:313)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 000: ldc_w "solid"
      // 003: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 006: bipush 7
      // 008: ldc_w 2097152
      // 00b: bipush 1
      // 00c: bipush 0
      // 00d: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 010: getstatic sg/Аж.SHADE_ENABLED Lsg/ЯТ;
      // 013: invokevirtual sg/зх.shadeModel (Lsg/ЯТ;)Lsg/зх;
      // 016: getstatic sg/Аж.LIGHTMAP_ENABLED Lsg/юO;
      // 019: invokevirtual sg/зх.lightmap (Lsg/юO;)Lsg/зх;
      // 01c: getstatic sg/Аж.BLOCK_SHEET_MIPPED Lsg/ЯФ;
      // 01f: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 022: bipush 1
      // 023: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 026: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 029: putstatic sg/Аж.SOLID Lsg/Аж;
      // 02c: ldc_w "cutout_mipped"
      // 02f: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 032: bipush 7
      // 034: ldc_w 131072
      // 037: bipush 1
      // 038: bipush 0
      // 039: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 03c: getstatic sg/Аж.SHADE_ENABLED Lsg/ЯТ;
      // 03f: invokevirtual sg/зх.shadeModel (Lsg/ЯТ;)Lsg/зх;
      // 042: getstatic sg/Аж.LIGHTMAP_ENABLED Lsg/юO;
      // 045: invokevirtual sg/зх.lightmap (Lsg/юO;)Lsg/зх;
      // 048: getstatic sg/Аж.BLOCK_SHEET_MIPPED Lsg/ЯФ;
      // 04b: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 04e: getstatic sg/Аж.CUTOUT_MIPPED_ALPHA Lsg/1Ж;
      // 051: invokevirtual sg/зх.alpha (Lsg/1Ж;)Lsg/зх;
      // 054: bipush 1
      // 055: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 058: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 05b: putstatic sg/Аж.CUTOUT_MIPPED Lsg/Аж;
      // 05e: ldc_w "cutout"
      // 061: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 064: bipush 7
      // 066: ldc_w 131072
      // 069: bipush 1
      // 06a: bipush 0
      // 06b: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 06e: getstatic sg/Аж.SHADE_ENABLED Lsg/ЯТ;
      // 071: invokevirtual sg/зх.shadeModel (Lsg/ЯТ;)Lsg/зх;
      // 074: getstatic sg/Аж.LIGHTMAP_ENABLED Lsg/юO;
      // 077: invokevirtual sg/зх.lightmap (Lsg/юO;)Lsg/зх;
      // 07a: getstatic sg/Аж.BLOCK_SHEET Lsg/ЯФ;
      // 07d: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 080: getstatic sg/Аж.CUTOUT_MIPPED_ALPHA Lsg/1Ж;
      // 083: invokevirtual sg/зх.alpha (Lsg/1Ж;)Lsg/зх;
      // 086: bipush 1
      // 087: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 08a: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 08d: putstatic sg/Аж.CUTOUT Lsg/Аж;
      // 090: ldc_w "translucent"
      // 093: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 096: bipush 7
      // 098: ldc_w 262144
      // 09b: bipush 1
      // 09c: bipush 1
      // 09d: invokestatic sg/Аж.getTranslucentState ()Lsg/Ш;
      // 0a0: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 0a3: putstatic sg/Аж.TRANSLUCENT Lsg/Аж;
      // 0a6: ldc_w "translucent_moving_block"
      // 0a9: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 0ac: bipush 7
      // 0ae: ldc_w 262144
      // 0b1: bipush 0
      // 0b2: bipush 1
      // 0b3: invokestatic sg/Аж.getItemEntityState ()Lsg/Ш;
      // 0b6: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 0b9: putstatic sg/Аж.TRANSLUCENT_MOVING__BLOCK Lsg/Аж;
      // 0bc: ldc_w "translucent_no_crumbling"
      // 0bf: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 0c2: bipush 7
      // 0c4: ldc_w 262144
      // 0c7: bipush 0
      // 0c8: bipush 1
      // 0c9: invokestatic sg/Аж.getTranslucentState ()Lsg/Ш;
      // 0cc: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 0cf: putstatic sg/Аж.TRANSLUCENT_NO_CRUMBLING Lsg/Аж;
      // 0d2: ldc_w "leash"
      // 0d5: getstatic sg/лМ.POSITION_COLOR_LIGHTMAP Lsg/К衣;
      // 0d8: bipush 7
      // 0da: sipush 256
      // 0dd: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 0e0: getstatic sg/Аж.NO_TEXTURE Lsg/ЯФ;
      // 0e3: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 0e6: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 0e9: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 0ec: getstatic sg/Аж.LIGHTMAP_ENABLED Lsg/юO;
      // 0ef: invokevirtual sg/зх.lightmap (Lsg/юO;)Lsg/зх;
      // 0f2: bipush 0
      // 0f3: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 0f6: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 0f9: putstatic sg/Аж.LEASH Lsg/Аж;
      // 0fc: ldc_w "water_mask"
      // 0ff: getstatic sg/лМ.POSITION Lsg/К衣;
      // 102: bipush 7
      // 104: sipush 256
      // 107: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 10a: getstatic sg/Аж.NO_TEXTURE Lsg/ЯФ;
      // 10d: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 110: getstatic sg/Аж.DEPTH_WRITE Lsg/ъЮ;
      // 113: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 116: bipush 0
      // 117: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 11a: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 11d: putstatic sg/Аж.WATER_MASK Lsg/Аж;
      // 120: ldc_w "armor_glint"
      // 123: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 126: bipush 7
      // 128: sipush 256
      // 12b: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 12e: new sg/ЯФ
      // 131: dup
      // 132: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 135: bipush 1
      // 136: bipush 0
      // 137: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 13a: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 13d: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 140: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 143: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 146: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 149: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 14c: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 14f: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 152: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 155: getstatic sg/Аж.GLINT_TEXTURING Lsg/тэ;
      // 158: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 15b: getstatic sg/Аж.field_239235_M_ Lsg/Та;
      // 15e: invokevirtual sg/зх.layer (Lsg/Та;)Lsg/зх;
      // 161: bipush 0
      // 162: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 165: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 168: putstatic sg/Аж.ARMOR_GLINT Lsg/Аж;
      // 16b: ldc_w "armor_entity_glint"
      // 16e: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 171: bipush 7
      // 173: sipush 256
      // 176: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 179: new sg/ЯФ
      // 17c: dup
      // 17d: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 180: bipush 1
      // 181: bipush 0
      // 182: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 185: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 188: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 18b: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 18e: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 191: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 194: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 197: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 19a: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 19d: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 1a0: getstatic sg/Аж.ENTITY_GLINT_TEXTURING Lsg/тэ;
      // 1a3: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 1a6: getstatic sg/Аж.field_239235_M_ Lsg/Та;
      // 1a9: invokevirtual sg/зх.layer (Lsg/Та;)Lsg/зх;
      // 1ac: bipush 0
      // 1ad: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 1b0: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 1b3: putstatic sg/Аж.ARMOR_ENTITY_GLINT Lsg/Аж;
      // 1b6: ldc_w "glint_translucent"
      // 1b9: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 1bc: bipush 7
      // 1be: sipush 256
      // 1c1: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 1c4: new sg/ЯФ
      // 1c7: dup
      // 1c8: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 1cb: bipush 1
      // 1cc: bipush 0
      // 1cd: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 1d0: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 1d3: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 1d6: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 1d9: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 1dc: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 1df: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 1e2: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 1e5: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 1e8: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 1eb: getstatic sg/Аж.GLINT_TEXTURING Lsg/тэ;
      // 1ee: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 1f1: getstatic sg/Аж.field_241712_U_ Lsg/нс;
      // 1f4: invokevirtual sg/зх.target (Lsg/нс;)Lsg/зх;
      // 1f7: bipush 0
      // 1f8: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 1fb: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 1fe: putstatic sg/Аж.GLINT_TRANSLUCENT Lsg/Аж;
      // 201: ldc_w "glint"
      // 204: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 207: bipush 7
      // 209: sipush 256
      // 20c: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 20f: new sg/ЯФ
      // 212: dup
      // 213: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 216: bipush 1
      // 217: bipush 0
      // 218: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 21b: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 21e: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 221: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 224: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 227: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 22a: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 22d: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 230: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 233: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 236: getstatic sg/Аж.GLINT_TEXTURING Lsg/тэ;
      // 239: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 23c: bipush 0
      // 23d: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 240: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 243: putstatic sg/Аж.GLINT Lsg/Аж;
      // 246: ldc_w "glint_direct"
      // 249: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 24c: bipush 7
      // 24e: sipush 256
      // 251: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 254: new sg/ЯФ
      // 257: dup
      // 258: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 25b: bipush 1
      // 25c: bipush 0
      // 25d: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 260: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 263: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 266: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 269: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 26c: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 26f: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 272: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 275: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 278: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 27b: getstatic sg/Аж.GLINT_TEXTURING Lsg/тэ;
      // 27e: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 281: bipush 0
      // 282: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 285: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 288: putstatic sg/Аж.GLINT_DIRECT Lsg/Аж;
      // 28b: ldc_w "entity_glint"
      // 28e: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 291: bipush 7
      // 293: sipush 256
      // 296: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 299: new sg/ЯФ
      // 29c: dup
      // 29d: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 2a0: bipush 1
      // 2a1: bipush 0
      // 2a2: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 2a5: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 2a8: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 2ab: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 2ae: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 2b1: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 2b4: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 2b7: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 2ba: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 2bd: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 2c0: getstatic sg/Аж.field_241712_U_ Lsg/нс;
      // 2c3: invokevirtual sg/зх.target (Lsg/нс;)Lsg/зх;
      // 2c6: getstatic sg/Аж.ENTITY_GLINT_TEXTURING Lsg/тэ;
      // 2c9: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 2cc: bipush 0
      // 2cd: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 2d0: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 2d3: putstatic sg/Аж.ENTITY_GLINT Lsg/Аж;
      // 2d6: ldc_w "entity_glint_direct"
      // 2d9: getstatic sg/лМ.POSITION_TEX Lsg/К衣;
      // 2dc: bipush 7
      // 2de: sipush 256
      // 2e1: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 2e4: new sg/ЯФ
      // 2e7: dup
      // 2e8: getstatic sg/2я.RES_ITEM_GLINT Lsg/до;
      // 2eb: bipush 1
      // 2ec: bipush 0
      // 2ed: invokespecial sg/ЯФ.<init> (Lsg/до;ZZ)V
      // 2f0: invokevirtual sg/зх.texture (Lsg/ЯФ;)Lsg/зх;
      // 2f3: getstatic sg/Аж.COLOR_WRITE Lsg/ъЮ;
      // 2f6: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 2f9: getstatic sg/Аж.CULL_DISABLED Lsg/мй;
      // 2fc: invokevirtual sg/зх.cull (Lsg/мй;)Lsg/зх;
      // 2ff: getstatic sg/Аж.DEPTH_EQUAL Lsg/ИO;
      // 302: invokevirtual sg/зх.depthTest (Lsg/ИO;)Lsg/зх;
      // 305: getstatic sg/Аж.GLINT_TRANSPARENCY Lsg/西必;
      // 308: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 30b: getstatic sg/Аж.ENTITY_GLINT_TEXTURING Lsg/тэ;
      // 30e: invokevirtual sg/зх.texturing (Lsg/тэ;)Lsg/зх;
      // 311: bipush 0
      // 312: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 315: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 318: putstatic sg/Аж.ENTITY_GLINT_DIRECT Lsg/Аж;
      // 31b: ldc_w "lightning"
      // 31e: getstatic sg/лМ.POSITION_COLOR Lsg/К衣;
      // 321: bipush 7
      // 323: sipush 256
      // 326: bipush 0
      // 327: bipush 1
      // 328: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 32b: getstatic sg/Аж.COLOR_DEPTH_WRITE Lsg/ъЮ;
      // 32e: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 331: getstatic sg/Аж.LIGHTNING_TRANSPARENCY Lsg/西必;
      // 334: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 337: getstatic sg/Аж.field_239238_U_ Lsg/нс;
      // 33a: invokevirtual sg/зх.target (Lsg/нс;)Lsg/зх;
      // 33d: getstatic sg/Аж.SHADE_ENABLED Lsg/ЯТ;
      // 340: invokevirtual sg/зх.shadeModel (Lsg/ЯТ;)Lsg/зх;
      // 343: bipush 0
      // 344: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 347: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 34a: putstatic sg/Аж.LIGHTNING Lsg/Аж;
      // 34d: ldc_w "tripwire"
      // 350: getstatic sg/лМ.BLOCK Lsg/К衣;
      // 353: bipush 7
      // 355: ldc_w 262144
      // 358: bipush 1
      // 359: bipush 1
      // 35a: invokestatic sg/Аж.getWeatherState ()Lsg/Ш;
      // 35d: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IIZZLsg/Ш;)Lsg/Эд;
      // 360: putstatic sg/Аж.TRIPWIRE Lsg/Аж;
      // 363: ldc_w "lines"
      // 366: getstatic sg/лМ.POSITION_COLOR Lsg/К衣;
      // 369: bipush 1
      // 36a: sipush 256
      // 36d: invokestatic sg/Ш.getBuilder ()Lsg/зх;
      // 370: new sg/оЮ
      // 373: dup
      // 374: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 377: invokespecial sg/оЮ.<init> (Ljava/util/OptionalDouble;)V
      // 37a: invokevirtual sg/зх.line (Lsg/оЮ;)Lsg/зх;
      // 37d: getstatic sg/Аж.field_239235_M_ Lsg/Та;
      // 380: invokevirtual sg/зх.layer (Lsg/Та;)Lsg/зх;
      // 383: getstatic sg/Аж.TRANSLUCENT_TRANSPARENCY Lsg/西必;
      // 386: invokevirtual sg/зх.transparency (Lsg/西必;)Lsg/зх;
      // 389: getstatic sg/Аж.field_241712_U_ Lsg/нс;
      // 38c: invokevirtual sg/зх.target (Lsg/нс;)Lsg/зх;
      // 38f: getstatic sg/Аж.COLOR_DEPTH_WRITE Lsg/ъЮ;
      // 392: invokevirtual sg/зх.writeMask (Lsg/ъЮ;)Lsg/зх;
      // 395: bipush 0
      // 396: invokevirtual sg/зх.build (Z)Lsg/Ш;
      // 399: invokestatic sg/Аж.makeType (Ljava/lang/String;Lsg/К衣;IILsg/Ш;)Lsg/Эд;
      // 39c: putstatic sg/Аж.LINES Lsg/Эд;
      // 39f: invokestatic sg/Аж.getChunkRenderTypesArray ()[Lsg/Аж;
      // 3a2: putstatic sg/Аж.CHUNK_RENDER_TYPES [Lsg/Аж;
      // 3a5: return
   }

   public static Аж getGlintDirect() {
      return GLINT_DIRECT;
   }

   public static Аж getEntityTranslucent(до var0) {
      return getEntityTranslucent(var0, true);
   }

   public static Эд makeType(String var0, К衣 var1, int var2, int var3, Ш var4) {
      return makeType(var0, var1, var2, var3, false, false, var4);
   }

   public static Аж getBeaconBeam(до var0, boolean var1) {
      var0 = getCustomTexture(var0);
      return getRenderType(
         "beacon_beam",
         var0,
         var1,
         () -> {
            Ш var2 = Ш.getBuilder()
               .texture(new ЯФ(var0, false, false))
               .transparency(var1 ? TRANSLUCENT_TRANSPARENCY : NO_TRANSPARENCY)
               .writeMask(var1 ? COLOR_WRITE : COLOR_DEPTH_WRITE)
               .fog(NO_FOG)
               .build(false);
            return makeType("beacon_beam", лМ.BLOCK, 7, 256, false, true, var2);
         }
      );
   }

   public static до getCustomTexture(до var0) {
      if (Config.isRandomEntities()) {
         var0 = RandomEntitiesManager.getRandomTexture(var0);
      }

      if (EmissiveTextureManager.isEmissiveEnabled()) {
         var0 = EmissiveTextureManager.resolveEmissiveLocation(var0);
      }

      return var0;
   }

   public static Аж getEntityGlintDirect() {
      return ENTITY_GLINT_DIRECT;
   }

   public static Аж getLeash() {
      return LEASH;
   }

   private static Ш getWeatherState() {
      return Ш.getBuilder()
         .shadeModel(SHADE_ENABLED)
         .lightmap(LIGHTMAP_ENABLED)
         .texture(BLOCK_SHEET_MIPPED)
         .transparency(TRANSLUCENT_TRANSPARENCY)
         .target(field_239238_U_)
         .build(true);
   }

   public static int getCountRenderStates() {
      return LINES.renderState.renderStates.size();
   }

   public static Аж getCrumbling(до var0) {
      return getRenderType(
         "crumbling",
         var0,
         () -> {
            ЯФ var1 = new ЯФ(var0, false, false);
            return makeType(
               "crumbling",
               лМ.BLOCK,
               7,
               256,
               false,
               true,
               Ш.getBuilder()
                  .texture(var1)
                  .alpha(DEFAULT_ALPHA)
                  .transparency(CRUMBLING_TRANSPARENCY)
                  .writeMask(COLOR_WRITE)
                  .layer(POLYGON_OFFSET_LAYERING)
                  .build(false)
            );
         }
      );
   }

   private static Аж getRenderType(String var0, до var1, float var2, Supplier var3) {
      ObjectTuple var4 = new ObjectTuple(var0, var1, var2);
      return getRenderType(var4, var3);
   }

   public до getTextureLocation() {
      return null;
   }
}
