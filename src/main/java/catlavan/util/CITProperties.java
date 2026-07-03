package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.render.GlStateManager;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import org.lwjgl.opengl.GL11;
import sg.0Е;
import sg.2У;
import sg.3Х;
import sg.4Ф;
import sg._Ь;
import sg.Гп;
import sg.Жч;
import sg.Ит;
import sg.Т3;
import sg.УI;
import sg.Уд;
import sg.Фн;
import sg.ХЕ;
import sg.Ю3;
import sg.бм;
import sg.вЬ;
import sg.до;
import sg.зЦ;
import sg.йБ;
import sg.лС;
import sg.м2;
import sg.оТ;
import sg.о必;
import sg.пъ;
import sg.сл;
import sg.у6;
import sg.ф9;
import sg.цЩ;
import sg.щн;
import sg.ья;
import sg.弟l;
import sg.必Т;
import sg.衣必;
import sg.西ж;

public class CITProperties implements Constable, Comparable {
   private static Map getModelProperties(Properties var0, String var1) {
      String var2 = "model.";
      Map var3 = filterPropertiesByPrefix(var0, var2);
      if (var3.size() <= 0) {
         return null;
      } else {
         Set var4 = var3.keySet();
         LinkedHashMap var5 = new LinkedHashMap();

         for (String var7 : var4) {
            String var8 = (String)var3.get(var7);
            var8 = normalizeModelPath(var8, var1);
            var5.put(var7, var8);
         }

         return var5;
      }
   }

   public void loadModels(必Т var1) {
      if (this.ыщ != null) {
         loadModel(var1, this.ыщ);
      }

      if (this.ЖГ == 1 && this.У != null) {
         for (String var3 : this.У.keySet()) {
            String var4 = (String)this.У.get(var3);
            String var5 = StringUtil.removePrefix(var3, "model.");
            if (this.isMultiTextureItem(var5)) {
               loadModel(var1, var4);
            }
         }
      }
   }

   private String getMapValue(Map var1, String var2, String var3) {
      if (var1 == null) {
         return var3;
      } else {
         String var4 = (String)var1.get(var2);
         return var4 == null ? var3 : var4;
      }
   }

   private static Map getTextureProperties(Properties var0, String var1) {
      String var2 = "texture.";
      Map var3 = filterPropertiesByPrefix(var0, var2);
      if (var3.size() <= 0) {
         return null;
      } else {
         Set var4 = var3.keySet();
         LinkedHashMap var5 = new LinkedHashMap();

         for (String var7 : var4) {
            String var8 = (String)var3.get(var7);
            var8 = normalizeTexturePath(var8, var1);
            var5.put(var7, var8);
         }

         return var5;
      }
   }

   private static до createResourceLocation(String var0) {
      return new до(var0);
   }

   public float getTextureHeight(цЩ var1) {
      if (this.ЖO <= 0) {
         if (this.М != null) {
            Т3 var2 = var1.getTexture(this.М);
            int var3 = var2.getGlTextureId();
            int var4 = GlStateManager.getFramebufferDepthTexture();
            GlStateManager.setActiveTexture(var3);
            this.ЖO = GL11.glGetTexLevelParameteri(3553, 0, 4097);
            GlStateManager.setActiveTexture(var4);
         }

         if (this.ЖO <= 0) {
            this.ЖO = 16;
         }
      }

      return (float)this.ЖO;
   }

   private static УI bakeItemModel(ХЕ var0, вЬ var1, boolean var2) {
      Уд var3 = Уд.X0_Y0;
      Жч var4 = var1.resolveTextureName("particle");
      Фн var5 = var4.getSprite();
      Ит var6 = new Ит(var1, бм.EMPTY, false).setTexture(var5);

      for (ья var8 : var1.getElements()) {
         for (弟l var10 : var8.mapFaces.keySet()) {
            сл var11 = (сл)var8.mapFaces.get(var10);
            if (!var2) {
               var11 = new сл(var11.cullFace, -1, var11.texture, var11.blockFaceUV);
            }

            Жч var12 = var1.resolveTextureName(var11.texture);
            Фн var13 = var12.getSprite();
            зЦ var14 = bakeFaceQuad(var8, var11, var13, var10, var3);
            if (var11.cullFace == null) {
               var6.addGeneralQuad(var14);
            } else {
               var6.addFaceQuad(弟l.rotateFace(var3.getRotation().getMatrix(), var11.cullFace), var14);
            }
         }
      }

      return var6.build();
   }

   private int[] parseIntValues(String var1, о必 var2) {
      if (var1 == null) {
         return null;
      } else {
         String[] var3 = Config.tokenize(var1, " ");
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var3.length; var5++) {
            String var6 = var3[var5];
            int var7 = var2.щ(var6, Integer.MIN_VALUE);
            if (var7 == Integer.MIN_VALUE) {
               Config.warn("Invalid value: " + var6);
            } else {
               var4.add(var7);
            }
         }

         Integer[] var8 = var4.toArray(new Integer[var4.size()]);
         return Config.integerArrayToIntArray(var8);
      }
   }

   private static зЦ bakeFaceQuad(ья var0, сл var1, Фн var2, 弟l var3, Уд var4) {
      лС var5 = new лС();
      return var5.bakeQuad(var0.positionFrom, var0.positionTo, var1, var2, var3, var4, var0.partRotation, var0.shade, var2.getName());
   }

   private до stripTexturePath(до var1) {
      String var2 = var1.getPath();
      var2 = StringUtil.removePrefix(var2, "textures/");
      var2 = StringUtil.removeSuffix(var2, ".png");
      return new до(var1.getNamespace(), var2);
   }

   private static void loadModel(必Т var0, String var1) {
      до var2 = createResourceLocation(var1);
      пъ var3 = new пъ(var2, "inventory");
      var0.loadTopModel(var3);
   }

   private String[] getTextureNames() {
      if (this.ЖГ == 1 && this.юх.length == 1) {
         ф9 var1 = ф9.getItemById(this.юх[0]);
         boolean var2 = var1 == оТ.POTION || var1 == оТ.SPLASH_POTION || var1 == оТ.LINGERING_POTION;
         if (var2 && this.Г != null && this.Г.ЗТ() > 0) {
            Гп var10 = this.Г.5(0);
            int var11 = var10.必Д();
            boolean var12 = (var11 & 16384) != 0;
            String var13 = this.getMapValue(this.р, "texture.potion_overlay", "item/potion_overlay");
            Object var14 = null;
            if (var12) {
               var14 = this.getMapValue(this.р, "texture.potion_bottle_splash", "item/potion_bottle_splash");
            } else {
               var14 = this.getMapValue(this.р, "texture.potion_bottle_drinkable", "item/potion_bottle_drinkable");
            }

            return new String[]{var13, (String)var14};
         }

         if (var1 instanceof _Ь) {
            _Ь var3 = (_Ь)var1;
            if (var3.getArmorMaterial() == 0Е.LEATHER) {
               String var4 = "leather";
               String var5 = "helmet";
               м2 var6 = var3.getEquipmentSlot();
               if (var6 == м2.HEAD) {
                  var5 = "helmet";
               }

               if (var6 == м2.CHEST) {
                  var5 = "chestplate";
               }

               if (var6 == м2.LEGS) {
                  var5 = "leggings";
               }

               if (var6 == м2.FEET) {
                  var5 = "boots";
               }

               String var7 = var4 + "_" + var5;
               String var8 = this.getMapValue(this.р, "texture." + var7, "item/" + var7);
               String var9 = this.getMapValue(this.р, "texture." + var7 + "_overlay", "item/" + var7 + "_overlay");
               return new String[]{var8, var9};
            }
         }
      }

      return new String[]{this.ыИ};
   }

   private float parseFloat(String var1, float var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         float var3 = Config.parseFloat(var1, Float.MIN_VALUE);
         if (var3 == Float.MIN_VALUE) {
            Config.warn("Invalid float: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   private int parseHand(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1 = var1.toLowerCase();
         if (var1.equals("any")) {
            return 0;
         } else if (var1.equals("main")) {
            return 1;
         } else if (var1.equals("off")) {
            return 2;
         } else {
            Config.warn("Invalid hand: " + var1);
            return 0;
         }
      }
   }

   public boolean validate(String var1) {
      if (this.ыl == null || this.ыl.length() <= 0) {
         Config.warn("No name found: " + var1);
         return false;
      } else if (this.ы1 == null) {
         Config.warn("No base path found: " + var1);
         return false;
      } else if (this.ЖГ == 0) {
         Config.warn("No type defined: " + var1);
         return false;
      } else {
         if (this.ЖГ == 4 && this.юх == null) {
            this.юх = new int[]{ф9.getIdFromItem(оТ.ELYTRA)};
         }

         if (this.ЖГ == 1 || this.ЖГ == 3 || this.ЖГ == 4) {
            if (this.юх == null) {
               this.юх = this.getItemIdsByName();
            }

            if (this.юх == null) {
               Config.warn("No items defined: " + var1);
               return false;
            }
         }

         if (this.ыИ == null && this.р == null && this.ыщ == null && this.У == null) {
            Config.warn("No texture or model specified: " + var1);
            return false;
         } else if (this.ЖГ == 2 && this.ю2 == null) {
            Config.warn("No enchantmentIDs specified: " + var1);
            return false;
         } else {
            return true;
         }
      }
   }

   private int[] parseItemIds(String var1, String var2) {
      if (var1 == null) {
         var1 = var2;
      }

      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         TreeSet var3 = new TreeSet();
         String[] var4 = Config.tokenize(var1, " ");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            ф9 var7 = this.lookupItem(var6);
            if (var7 == null) {
               Config.warn("Item not found: " + var6);
            } else {
               int var8 = ф9.getIdFromItem(var7);
               if (var8 < 0) {
                  Config.warn("Item ID not found: " + var6);
               } else {
                  var3.add(new Integer(var8));
               }
            }
         }

         Integer[] var10 = var3.toArray(new Integer[var3.size()]);
         int[] var11 = new int[var10.length];

         for (int var12 = 0; var12 < var11.length; var12++) {
            var11[var12] = var10[var12];
         }

         return var11;
      }
   }

   public static Фн getSpriteFromLocation(Жч var0) {
      ХЕ var1 = 西ж.getInstance().getModelManager().getAtlasTexture(var0.getAtlasLocation());
      return var1.getSprite(var0.getTextureLocation());
   }

   private int[] getItemIdsByName() {
      ф9 var1 = this.lookupItem(this.ыl);
      if (var1 == null) {
         return null;
      } else {
         int var2 = ф9.getIdFromItem(var1);
         return var2 < 0 ? null : new int[]{var2};
      }
   }

   @Override
   public String toString() {
      return this.ы1 + "/" + this.ыl + ", type: " + this.ЖГ + ", items: [" + Config.joinIntArray(this.юх) + "], textture: " + this.ыИ;
   }

   public void bakeModels(ХЕ var1, Ю3 var2) {
      if (this.ыИ != null || this.р != null) {
         String[] var3 = this.getTextureNames();
         boolean var4 = this.isTransparent();
         this.ч = buildBakedModel(var1, var2, var3, var4);
         if (this.ЖГ == 1 && this.р != null) {
            for (String var6 : this.р.keySet()) {
               String var7 = (String)this.р.get(var6);
               String var8 = StringUtil.removePrefix(var6, "texture.");
               if (this.isMultiTextureItem(var8)) {
                  String[] var9 = new String[]{var7};
                  УI var10 = buildBakedModel(var1, var2, var9, var4);
                  if (this.Л == null) {
                     this.Л = new HashMap();
                  }

                  String var11 = "item/" + var8;
                  this.Л.put(var11, var10);
               }
            }
         }
      }
   }

   private 衣必[] parseNbtConditions(Properties var1) {
      String var2 = "nbt.";
      Map var3 = filterPropertiesByPrefix(var1, var2);
      if (var3.size() <= 0) {
         return null;
      } else {
         ArrayList var4 = new ArrayList();

         for (String var6 : var3.keySet()) {
            String var7 = (String)var3.get(var6);
            String var8 = var6.substring(var2.length());
            衣必 var9 = new 衣必(var8, var7);
            var4.add(var9);
         }

         return var4.toArray(new 衣必[var4.size()]);
      }
   }

   private static String normalizeTexturePath(String var0, String var1) {
      var0 = TextureUtils.resolveRelativePath(var0, var1);
      if (!var0.startsWith(var1) && !var0.startsWith("textures/") && !var0.startsWith("optifine/")) {
         var0 = var1 + "/" + var0;
      }

      if (var0.endsWith(".png")) {
         var0 = var0.substring(0, var0.length() - 4);
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   private int parseInt(String var1, int var2) {
      if (var1 == null) {
         return var2;
      } else {
         var1 = var1.trim();
         int var3 = Config.parseInt(var1, Integer.MIN_VALUE);
         if (var3 == Integer.MIN_VALUE) {
            Config.warn("Invalid integer: " + var1);
            return var2;
         } else {
            return var3;
         }
      }
   }

   public void initModels() {
      3Х var1 = Config.getModelManager();
      УI var2 = var1.getMissingModel();
      if (this.ыщ != null) {
         до var3 = createResourceLocation(this.ыщ);
         пъ var4 = new пъ(var3, "inventory");
         this.о = var1.getModel(var4);
         if (this.о == var2) {
            Config.warn("Custom Items: Model not found " + var4.getPath());
            this.о = null;
         }
      }

      if (this.ЖГ == 1 && this.У != null) {
         for (String var12 : this.У.keySet()) {
            String var5 = (String)this.У.get(var12);
            String var6 = StringUtil.removePrefix(var12, "model.");
            if (this.isMultiTextureItem(var6)) {
               до var7 = createResourceLocation(var5);
               пъ var8 = new пъ(var7, "inventory");
               УI var9 = var1.getModel(var8);
               if (var9 == var2) {
                  Config.warn("Custom Items: Model not found " + var8.getPath());
               } else {
                  if (this.юю == null) {
                     this.юю = new HashMap();
                  }

                  String var10 = "item/" + var6;
                  this.юю.put(var10, var9);
               }
            }
         }
      }
   }

   private static УI buildBakedModel(ХЕ var0, Ю3 var1, String[] var2, boolean var3) {
      String[] var4 = new String[var2.length];

      for (int var5 = 0; var5 < var4.length; var5++) {
         String var6 = var2[var5];
         var4[var5] = StringUtil.removePrefix(var6, "textures/");
      }

      вЬ var7 = buildGeneratedItemModel(var4);
      вЬ var8 = var1.makeItemModel(CITProperties::getSpriteFromLocation, var7);
      return bakeItemModel(var0, var8, var3);
   }

   public CITProperties(Properties var1, String var2) {
      this.ыl = null;
      this.ы1 = null;
      this.ЖГ = 1;
      this.юх = null;
      this.ыИ = null;
      this.р = null;
      this.ыщ = null;
      this.У = null;
      this.Г = null;
      this.ыш = false;
      this.Жа = 0;
      this.а = null;
      this.ю2 = null;
      this.А = null;
      this.й = null;
      this.ЖА = 0;
      this.Же = 1;
      this.еЪ = 0.0F;
      this.ея = 0.0F;
      this.ЖЖ = 0;
      this.еы = 1.0F;
      this.ЖК = 0;
      this.М = null;
      this.Н = null;
      this.б = null;
      this._ = null;
      this.ч = null;
      this.Л = null;
      this.о = null;
      this.юю = null;
      this.Жт = 0;
      this.ЖO = 0;
      this.ыl = extractFileName(var2);
      this.ы1 = extractBasePath(var2);
      this.ЖГ = this.parseType(var1.getProperty("type"));
      this.юх = this.parseItemIds(var1.getProperty("items"), var1.getProperty("matchItems"));
      this.У = getModelProperties(var1, this.ы1);
      this.ыщ = resolveModelName(var1.getProperty("model"), var2, this.ы1, this.ЖГ, this.У);
      this.р = getTextureProperties(var1, this.ы1);
      boolean var3 = this.У == null && this.ыщ == null;
      this.ыИ = resolveTextureName(var1.getProperty("texture"), var1.getProperty("tile"), var1.getProperty("source"), var2, this.ы1, this.ЖГ, this.р, var3);
      String var4 = var1.getProperty("damage");
      if (var4 != null) {
         this.ыш = var4.contains("%");
         var4 = var4.replace("%", "");
         this.Г = this.parseRangeList(var4);
         this.Жа = this.parseInt(var1.getProperty("damageMask"), 0);
      }

      this.а = this.parseRangeList(var1.getProperty("stackSize"));
      this.ю2 = this.parseIntValues(getProperty(var1, "enchantmentIDs", "enchantments"), new щн());
      this.А = this.parseRangeList(var1.getProperty("enchantmentLevels"));
      this.й = this.parseNbtConditions(var1);
      this.ЖА = this.parseHand(var1.getProperty("hand"));
      this.Же = у6.Ю(var1.getProperty("blend"));
      this.еЪ = this.parseFloat(var1.getProperty("speed"), 0.0F);
      this.ея = this.parseFloat(var1.getProperty("rotation"), 0.0F);
      this.ЖЖ = this.parseInt(var1.getProperty("layer"), 0);
      this.ЖК = this.parseInt(var1.getProperty("weight"), 0);
      this.еы = this.parseFloat(var1.getProperty("duration"), 1.0F);
   }

   private static вЬ buildGeneratedItemModel(String[] var0) {
      StringBuffer var1 = new StringBuffer();
      var1.append("{\"parent\": \"builtin/generated\",\"textures\": {");

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (var2 > 0) {
            var1.append(", ");
         }

         var1.append("\"layer" + var2 + "\": \"" + var3 + "\"");
      }

      var1.append("}}");
      String var4 = var1.toString();
      return вЬ.deserialize(var4);
   }

   private 4Ф parseRangeList(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String[] var2 = Config.tokenize(var1, " ");
         4Ф var3 = new 4Ф();

         for (int var4 = 0; var4 < var2.length; var4++) {
            String var5 = var2[var4];
            Гп var6 = this.parseRange(var5);
            if (var6 == null) {
               Config.warn("Invalid range list: " + var1);
               return null;
            }

            var3.5(var6);
         }

         return var3;
      }
   }

   public void method1699(ХЕ var1) {
      if (this.ыИ != null) {
         this.М = this.createTextureLocation(this.ыИ);
         if (this.ЖГ == 1) {
            до var2 = this.stripTexturePath(this.М);
            this.б = var1.registerSprite(var2);
         }
      }

      if (this.р != null) {
         this.Н = new HashMap();
         this._ = new HashMap();

         for (String var3 : this.р.keySet()) {
            String var4 = (String)this.р.get(var3);
            до var5 = this.createTextureLocation(var4);
            this.Н.put(var3, var5);
            if (this.ЖГ == 1) {
               до var6 = this.stripTexturePath(var5);
               Фн var7 = var1.registerSprite(var6);
               this._.put(var3, var7);
            }
         }
      }
   }

   private static String resolveTextureName(String var0, String var1, String var2, String var3, String var4, int var5, Map var6, boolean var7) {
      if (var0 == null) {
         var0 = var1;
      }

      if (var0 == null) {
         var0 = var2;
      }

      if (var0 != null) {
         String var12 = ".png";
         if (var0.endsWith(var12)) {
            var0 = var0.substring(0, var0.length() - var12.length());
         }

         return normalizeTexturePath(var0, var4);
      } else if (var5 == 3) {
         return null;
      } else {
         if (var6 != null) {
            String var8 = (String)var6.get("texture.bow_standby");
            if (var8 != null) {
               return var8;
            }
         }

         if (!var7) {
            return null;
         } else {
            String var11 = var3;
            int var9 = var3.lastIndexOf(47);
            if (var9 >= 0) {
               var11 = var3.substring(var9 + 1);
            }

            int var10 = var11.lastIndexOf(46);
            if (var10 >= 0) {
               var11 = var11.substring(0, var10);
            }

            return normalizeTexturePath(var11, var4);
         }
      }
   }

   private ф9 lookupItem(String var1) {
      до var2 = new до(var1);
      return !2У.ITEM.containsKey(var2) ? null : (ф9)2У.ITEM.getOrDefault(var2);
   }

   public float getTextureWidth(цЩ var1) {
      if (this.Жт <= 0) {
         if (this.М != null) {
            Т3 var2 = var1.getTexture(this.М);
            int var3 = var2.getGlTextureId();
            int var4 = GlStateManager.getFramebufferDepthTexture();
            GlStateManager.setActiveTexture(var3);
            this.Жт = GL11.glGetTexLevelParameteri(3553, 0, 4096);
            GlStateManager.setActiveTexture(var4);
         }

         if (this.Жт <= 0) {
            this.Жт = 16;
         }
      }

      return (float)this.Жт;
   }

   private int parseType(String var1) {
      if (var1 == null) {
         return 1;
      } else if (var1.equals("item")) {
         return 1;
      } else if (var1.equals("enchantment")) {
         return 2;
      } else if (var1.equals("armor")) {
         return 3;
      } else if (var1.equals("elytra")) {
         return 4;
      } else {
         Config.warn("Unknown method: " + var1);
         return 0;
      }
   }

   private static String extractFileName(String var0) {
      String var1 = var0;
      int var2 = var0.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var0.substring(var2 + 1);
      }

      int var3 = var1.lastIndexOf(46);
      if (var3 >= 0) {
         var1 = var1.substring(0, var3);
      }

      return var1;
   }

   private Гп parseRange(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         int var2 = var1.length() - var1.replace("-", "").length();
         if (var2 > 1) {
            Config.warn("Invalid range: " + var1);
            return null;
         } else {
            String[] var3 = Config.tokenize(var1, "- ");
            int[] var4 = new int[var3.length];

            for (int var5 = 0; var5 < var3.length; var5++) {
               String var6 = var3[var5];
               int var7 = Config.parseInt(var6, -1);
               if (var7 < 0) {
                  Config.warn("Invalid range: " + var1);
                  return null;
               }

               var4[var5] = var7;
            }

            if (var4.length == 1) {
               int var10 = var4[0];
               if (var1.startsWith("-")) {
                  return new Гп(0, var10);
               } else {
                  return var1.endsWith("-") ? new Гп(var10, 65535) : new Гп(var10, var10);
               }
            } else if (var4.length == 2) {
               int var9 = Math.min(var4[0], var4[1]);
               int var11 = Math.max(var4[0], var4[1]);
               return new Гп(var9, var11);
            } else {
               Config.warn("Invalid range: " + var1);
               return null;
            }
         }
      }
   }

   public void refreshSprites(ХЕ var1) {
      if (this.б != null) {
         this.б = var1.getSprite(this.б.getName());
      }

      if (this._ != null) {
         for (String var3 : this._.keySet()) {
            Фн var4 = (Фн)this._.get(var3);
            if (var4 != null) {
               до var5 = var4.getName();
               Фн var6 = var1.getSprite(var5);
               if (var6 == null || var6 instanceof йБ) {
                  Config.warn("Missing CIT sprite: " + var5 + ", properties: " + this.ы1);
               }

               this._.put(var3, var6);
            }
         }
      }
   }

   private boolean isTransparent() {
      return true;
   }

   public УI getBakedModel(до var1, boolean var2) {
      УI var3;
      Map var4;
      if (var2) {
         var3 = this.о;
         var4 = this.юю;
      } else {
         var3 = this.ч;
         var4 = this.Л;
      }

      if (var1 != null && var4 != null) {
         String var5 = var1.getPath();
         УI var6 = (УI)var4.get(var5);
         if (var6 != null) {
            return var6;
         }
      }

      return var3;
   }

   private boolean isMultiTextureItem(String var1) {
      return var1.startsWith("bow") || var1.startsWith("crossbow") || var1.startsWith("fishing_rod") || var1.startsWith("shield");
   }

   private static String getProperty(Properties var0, String... var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         String var4 = var0.getProperty(var3);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   private static Map filterPropertiesByPrefix(Properties var0, String var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (String var4 : var0.keySet()) {
         String var5 = var0.getProperty(var4);
         if (var4.startsWith(var1)) {
            var2.put(var4, var5);
         }
      }

      return var2;
   }

   private static String normalizeModelPath(String var0, String var1) {
      var0 = TextureUtils.resolveRelativePath(var0, var1);
      boolean var2 = var0.startsWith("block/") || var0.startsWith("item/");
      if (!var0.startsWith(var1) && !var2 && !var0.startsWith("optifine/")) {
         var0 = var1 + "/" + var0;
      }

      String var3 = ".json";
      if (var0.endsWith(var3)) {
         var0 = var0.substring(0, var0.length() - var3.length());
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   private static String resolveModelName(String var0, String var1, String var2, int var3, Map var4) {
      if (var0 != null) {
         String var6 = ".json";
         if (var0.endsWith(var6)) {
            var0 = var0.substring(0, var0.length() - var6.length());
         }

         return normalizeModelPath(var0, var2);
      } else if (var3 == 3) {
         return null;
      } else {
         if (var4 != null) {
            String var5 = (String)var4.get("model.bow_standby");
            if (var5 != null) {
               return var5;
            }
         }

         return var0;
      }
   }

   private до createTextureLocation(String var1) {
      if (var1 == null) {
         return null;
      } else {
         до var2 = new до(var1);
         String var3 = var2.getNamespace();
         String var4 = var2.getPath();
         if (!var4.contains("/")) {
            var4 = "textures/item/" + var4;
         }

         String var5 = var4 + ".png";
         до var6 = new до(var3, var5);
         boolean var7 = Config.hasResource(var6);
         if (!var7) {
            Config.warn("File not found: " + var5);
         }

         return var6;
      }
   }

   private static String extractBasePath(String var0) {
      int var1 = var0.lastIndexOf(47);
      return var1 < 0 ? "" : var0.substring(0, var1);
   }

   static {
      Ж3 = 0;
      Ж衣 = 0;
      ЖС = 0;
      Жч = 0;
      Жо = 0;
      Ж9 = 0;
      Жш = 0;
      Ж0 = 0;
   }
}
