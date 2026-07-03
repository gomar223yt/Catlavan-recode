package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.ActionBinding;
import catlavan.util.OptiFineOption;
import catlavan.util.ResourcePackAccessor;
import catlavan.util.ScaledDimension;
import catlavan.util.StringUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.3ш;
import sg.IЭ;
import sg.OЗ;
import sg.Oр;
import sg.Б_;
import sg.ВO;
import sg.ВЗ;
import sg.ЕЪ;
import sg.Зб;
import sg.ИК;
import sg.РП;
import sg.Я9;
import sg.дд;
import sg.зе;
import sg.йЫ;
import sg.йю;
import sg.кщ;
import sg.пЖ;
import sg.рЯ;
import sg.сш;
import sg.ф弟;
import sg.щю;
import sg.эЯ;
import sg.эю;
import sg.ющ;
import sg.衣ы;
import sg.西l;
import sg.西Э;
import sg.诶З;

public class ShaderPackParser implements Comparator {
   Set knownShaderOptions;
   Pattern versionPattern;
   Pattern includePattern;
   Map depthFuncNames;
   Map blendFactorNames;

   public static OptiFineOption[] loadShaderOptions(ResourcePackAccessor var0, String[] var1, List var2) {
      if (var0 == null) {
         return new OptiFineOption[0];
      } else {
         HashMap var3 = new HashMap();
         loadProgramShaderFiles(var0, "/shaders", var1, var3);

         for (int var5 : var2) {
            String var6 = "/shaders/world" + var5;
            loadProgramShaderFiles(var0, var6, var1, var3);
         }

         Collection var7 = var3.values();
         OptiFineOption[] var8 = var7.toArray(new OptiFineOption[var7.size()]);
         西Э var9 = new 西Э();
         Arrays.sort(var8, var9);
         return var8;
      }
   }

   private static зе parseProfile(String var0, Properties var1, Set var2, OptiFineOption[] var3) {
      String var4 = "profile.";
      String var5 = var4 + var0;
      if (var2.contains(var5)) {
         Config.warn("[Shaders] Profile already parsed: " + var0);
         return null;
      } else {
         var2.add(var0);
         зе var6 = new зе(var0);
         String var7 = var1.getProperty(var5);
         String[] var8 = Config.tokenize(var7, " ");

         for (int var9 = 0; var9 < var8.length; var9++) {
            String var10 = var8[var9];
            if (var10.startsWith(var4)) {
               String var11 = var10.substring(var4.length());
               зе var12 = parseProfile(var11, var1, var2, var3);
               if (var6 != null) {
                  var6.О(var12);
                  var6.О(var12.弟());
               }
            } else {
               String[] var16 = Config.tokenize(var10, ":=");
               if (var16.length == 1) {
                  String var17 = var16[0];
                  boolean var13 = true;
                  if (var17.startsWith("!")) {
                     var13 = false;
                     var17 = var17.substring(1);
                  }

                  String var14 = "program.";
                  if (var17.startsWith(var14)) {
                     String var15 = var17.substring(var14.length());
                     if (!ShadersRender.isShaderPack(var15)) {
                        Config.warn("Invalid program: " + var15 + " in profile: " + var6.ЪК());
                     } else if (var13) {
                        var6.х(var15);
                     } else {
                        var6.й(var15);
                     }
                  } else {
                     OptiFineOption var21 = ЕЪ.в(var17, var3);
                     if (!(var21 instanceof ВЗ)) {
                        Config.warn("[Shaders] Invalid option: " + var17);
                     } else {
                        var6.ы(var17, String.valueOf(var13));
                        var21.setVisible(true);
                     }
                  }
               } else if (var16.length != 2) {
                  Config.warn("[Shaders] Invalid option value: " + var10);
               } else {
                  String var18 = var16[0];
                  String var19 = var16[1];
                  OptiFineOption var20 = ЕЪ.в(var18, var3);
                  if (var20 == null) {
                     Config.warn("[Shaders] Invalid option: " + var10);
                  } else if (!var20.containsValue(var19)) {
                     Config.warn("[Shaders] Invalid value: " + var10);
                  } else {
                     var20.setVisible(true);
                     var6.ы(var18, var19);
                  }
               }
            }
         }

         return var6;
      }
   }

   private static OptiFineOption findOrCreateOption(String var0, String var1) {
      OptiFineOption var2 = null;
      if (var2 == null) {
         var2 = ВЗ.I(var0, var1);
      }

      if (var2 == null) {
         var2 = дд.л(var0, var1);
      }

      if (var2 != null) {
         return var2;
      } else {
         if (var2 == null) {
            var2 = ф弟.I(var0, var1);
         }

         if (var2 == null) {
            var2 = 衣ы.л(var0, var1);
         }

         return var2 != null && knownShaderOptions.contains(var2.getName()) ? var2 : null;
      }
   }

   private static Зб wrapExpression(Зб var0) {
      if (var0 instanceof 3ш) {
         return new 诶З((3ш)var0);
      } else {
         return (Зб)(var0 instanceof РП ? new щю((РП)var0) : var0);
      }
   }

   private static boolean optionMatchesAny(OptiFineOption var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var0.isValidValue(var3)) {
            return true;
         }
      }

      return false;
   }

   public static void init() {
      versionPattern = Pattern.compile("^\\s*#version\\s+.*$");
      includePattern = Pattern.compile("^\\s*#include\\s+\"([A-Za-z0-9_/\\.]+)\".*$");
      knownShaderOptions = buildKnownShaderOptionsSet();
      depthFuncNames = buildDepthFuncNamesMap();
      blendFactorNames = buildBlendFactorNamesMap();
   }

   public static Map parseScreenLayouts(Properties var0, зе[] var1, OptiFineOption[] var2) {
      HashMap var3 = new HashMap();
      parseScreenDefinition("screen", var0, var3, var1, var2);
      return var3.isEmpty() ? null : var3;
   }

   private static Map buildDepthFuncNamesMap() {
      HashMap var0 = new HashMap();
      var0.put("NEVER", new Integer(512));
      var0.put("LESS", new Integer(513));
      var0.put("EQUAL", new Integer(514));
      var0.put("LEQUAL", new Integer(515));
      var0.put("GREATER", new Integer(516));
      var0.put("NOTEQUAL", new Integer(517));
      var0.put("GEQUAL", new Integer(518));
      var0.put("ALWAYS", new Integer(519));
      return Collections.unmodifiableMap(var0);
   }

   private static йю parseCustomUniform(String var0, String var1, String var2, String var3, Map var4) {
      Б_ var5 = Б_.Щ(var2);
      if (var5 == null) {
         ShaderLogger.warn("Unknown " + var0 + " type: " + var5);
         return null;
      } else {
         эЯ var6 = new эЯ(var4);
         рЯ var7 = new рЯ(var6);
         Зб var8 = var7.я(var3);
         ИК var9 = var8.С();
         if (!var5.Щ(var9)) {
            ShaderLogger.warn("Expression type does not match " + var0 + " type, expression: " + var9 + ", " + var0 + ": " + var5 + " " + var1);
            return null;
         } else {
            var8 = wrapExpression(var8);
            return new йю(var1, var5, var8);
         }
      }
   }

   private static ScaledDimension parseBufferSize(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = Config.tokenize(var0, " ");
         if (var1.length != 2) {
            return null;
         } else {
            int var2 = Config.parseInt(var1[0], -1);
            int var3 = Config.parseInt(var1[1], -1);
            if (var2 >= 0 && var3 >= 0) {
               return new ScaledDimension(false, (float)var2, (float)var3);
            } else {
               float var4 = Config.parseFloat(var1[0], -1.0F);
               float var5 = Config.parseFloat(var1[1], -1.0F);
               return var4 >= 0.0F && var5 >= 0.0F ? new ScaledDimension(true, var4, var5) : null;
            }
         }
      }
   }

   private static 西l[] extractDefines(эю var0, int var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (int var3 = var1; var3 < var0.1Й(); var3++) {
         String var4 = var0.С(var3);
         if (var4.contains(ВO.и())) {
            西l[] var5 = filterDefinesInString(var4, ВO._());
            var2.addAll(Arrays.asList(var5));
            西l[] var6 = filterDefinesInString(var4, ВO.э());
            var2.addAll(Arrays.asList(var6));
         }
      }

      return var2.toArray(new 西l[var2.size()]);
   }

   private static Oр parseProgramCondition(String var0, OptiFineOption[] var1) {
      йЫ var2 = new йЫ(var1);
      рЯ var3 = new рЯ(var2);
      return var3.я(var0);
   }

   public static Map parseProgramConditions(Properties var0, OptiFineOption[] var1) {
      String var2 = "program.";
      Pattern var3 = Pattern.compile("program\\.([^.]+)\\.enabled");
      HashMap var4 = new HashMap();

      for (String var6 : var0.keySet()) {
         Matcher var7 = var3.matcher(var6);
         if (var7.matches()) {
            String var8 = var7.group(1);
            String var9 = var0.getProperty(var6).trim();
            Oр var10 = parseProgramCondition(var9, var1);
            if (var10 == null) {
               ShaderLogger.error("Error parsing program condition: " + var6);
            } else {
               var4.put(var8, var10);
            }
         }
      }

      return var4;
   }

   public static void applyBlendModes(Properties var0) {
      for (String var2 : var0.keySet()) {
         String[] var3 = Config.tokenize(var2, ".");
         if (var3.length >= 2 && var3.length <= 3) {
            String var4 = var3[0];
            String var5 = var3[1];
            String var6 = var3.length == 3 ? var3[2] : null;
            if (var4.equals("blend")) {
               ModelElement var7 = ShadersRender.getProgramByName(var5);
               if (var7 == null) {
                  ShaderLogger.error("Invalid program name: " + var5);
               } else {
                  String var8 = var0.getProperty(var2).trim();
                  BlendState var9 = parseBlendMode(var8);
                  if (var9 != null) {
                     if (var6 != null) {
                        int var10 = var7.getRenderType().еб() ? IЭ.ь(var6) : ShadersRender.getColorBufferIndexByName(var6);
                        int var11 = var7.getRenderType().еб() ? 2 : 16;
                        if (var10 >= 0 && var10 < var11) {
                           var7.setTexCoord(var10, var9);
                           ShaderLogger.info("Blend " + var5 + "." + var6 + "=" + var8);
                        } else {
                           ShaderLogger.error("Invalid buffer name: " + var6);
                        }
                     } else {
                        var7.setCurrentVertex(var9);
                     }
                  }
               }
            }
         }
      }
   }

   private static void loadOptionFilesIntoMap(ResourcePackAccessor var0, String var1, Map var2) {
      String[] var3 = readShaderFileLines(var0, var1);

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var5 = var3[var4];
         OptiFineOption var6 = findOrCreateOption(var5, var1);
         if (var6 != null && !var6.getName().startsWith(ВO.и()) && (!var6.isCombinable() || optionMatchesAny(var6, var3))) {
            String var7 = var6.getName();
            OptiFineOption var8 = (OptiFineOption)var2.get(var7);
            if (var8 != null) {
               if (!Config.equals(var8.getDefaultValue(), var6.getDefaultValue())) {
                  if (var8.isEnabled()) {
                     Config.warn("Ambiguous shader option: " + var6.getName());
                     Config.warn(" - in " + Config.joinObjects(var8.getResourcePaths()) + ": " + var8.getDefaultValue());
                     Config.warn(" - in " + Config.joinObjects(var6.getResourcePaths()) + ": " + var6.getDefaultValue());
                  }

                  var8.setEnabled(false);
               }

               if (var8.getDisplayName() == null || var8.getDisplayName().length() <= 0) {
                  var8.setDisplayName(var6.getDisplayName());
               }

               var8.addResourcePaths(var6.getResourcePaths());
            } else {
               var2.put(var7, var6);
            }
         }
      }
   }

   public static BlendState parseBlendMode(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = Config.tokenize(var0, " ");
         if (var1.length == 1) {
            String var2 = var1[0];
            if (var2.equals("off") || var2.equals("false")) {
               return new BlendState(false);
            }
         } else if (var1.length == 2 || var1.length == 4) {
            String var10 = var1[0];
            String var3 = var1[1];
            String var4 = var10;
            String var5 = var3;
            if (var1.length == 4) {
               var4 = var1[2];
               var5 = var1[3];
            }

            Integer var6 = (Integer)blendFactorNames.get(var10);
            Integer var7 = (Integer)blendFactorNames.get(var3);
            Integer var8 = (Integer)blendFactorNames.get(var4);
            Integer var9 = (Integer)blendFactorNames.get(var5);
            if (var6 != null && var7 != null && var8 != null && var9 != null) {
               return new BlendState(true, var6, var7, var8, var9);
            }
         }

         ShaderLogger.error("Invalid blend mode: " + var0);
         return null;
      }
   }

   public static эю applyLegacyTexUnitFix(эю var0) {
      if (!ShadersRender.isShaderEnabled()) {
         return var0;
      } else {
         эю var1 = new эю();

         for (String var3 : var0) {
            String var4 = var3.replace("gl_TextureMatrix[1]", "gl_TextureMatrix[2]");
            var4 = var4.replace("gl_MultiTexCoord1", "gl_MultiTexCoord2");
            if (!var4.equals(var3)) {
               var4 = var4 + " // Legacy fix, replaced TU 1 with 2";
               var3 = var4;
            }

            var1.в(var3);
         }

         return var1;
      }
   }

   public static ScaledDimension[] parseBufferSizes(Properties var0, int var1) {
      ScaledDimension[] var2 = new ScaledDimension[var1];

      for (Object var4 : var0.keySet()) {
         String var5 = (String)var4;
         if (var5.startsWith("size.buffer.")) {
            String[] var6 = Config.tokenize(var5, ".");
            if (var6.length == 3) {
               String var7 = var6[2];
               int var8 = ShadersRender.getColorBufferIndexByName(var7);
               if (var8 >= 0 && var8 < var2.length) {
                  String var9 = var0.getProperty(var5).trim();
                  ScaledDimension var10 = parseBufferSize(var9);
                  if (var10 == null) {
                     ShaderLogger.error("Invalid buffer size: " + var5 + "=" + var9);
                  } else {
                     var2[var8] = var10;
                     if (var10.isRelative()) {
                        ShaderLogger.info("Relative size " + var7 + ": " + var10.getWidth() + " " + var10.getHeight());
                     } else {
                        ShaderLogger.info("Fixed size " + var7 + ": " + (int)var10.getWidth() + " " + (int)var10.getHeight());
                     }
                  }
               } else {
                  ShaderLogger.error("Invalid buffer name: " + var5);
               }
            }
         }
      }

      return var2;
   }

   public static void applyFlipSettings(Properties var0) {
      for (String var2 : var0.keySet()) {
         String[] var3 = Config.tokenize(var2, ".");
         if (var3.length == 3) {
            String var4 = var3[0];
            String var5 = var3[1];
            String var6 = var3[2];
            if (var4.equals("flip")) {
               ModelElement var7 = ShadersRender.getProgramByName(var5);
               if (var7 == null) {
                  ShaderLogger.error("Invalid program name: " + var5);
               } else {
                  Boolean[] var8 = var7.getBoolFlags();
                  int var9 = ShadersRender.getColorBufferIndexByName(var6);
                  if (var9 >= 0 && var9 < var8.length) {
                     String var10 = var0.getProperty(var2).trim();
                     Boolean var11 = Config.parseBoolean(var10, (Boolean)null);
                     if (var11 == null) {
                        ShaderLogger.error("Invalid boolean value: " + var10);
                     } else {
                        var8[var9] = var11;
                     }
                  } else {
                     ShaderLogger.error("Invalid buffer name: " + var6);
                  }
               }
            }
         }
      }
   }

   public static эю processIncludes(эю var0, String var1, ResourcePackAccessor var2, int var3, List var4, int var5) {
      String var6 = "/";
      int var7 = var1.lastIndexOf("/");
      if (var7 >= 0) {
         var6 = var1.substring(0, var7);
      }

      эю var8 = new эю();
      int var9 = -1;
      int var10 = 0;

      for (String var12 : var0) {
         var10++;
         if (var9 < 0) {
            Matcher var13 = versionPattern.matcher(var12);
            if (var13.matches()) {
               var8.в(var12);
               String[] var23 = ВO.Д();
               var8.Т(var23);
               var9 = var8.1Й();
               String var25 = "#line " + (var10 + 1) + " " + var3;
               var8.в(var25);
               continue;
            }
         }

         Matcher var21 = includePattern.matcher(var12);
         if (var21.matches()) {
            String var14 = var21.group(1);
            boolean var15 = var14.startsWith("/");
            String var16 = var15 ? "/shaders" + var14 : var6 + "/" + var14;
            if (!var4.contains(var16)) {
               var4.add(var16);
            }

            int var17 = var4.indexOf(var16) + 1;
            эю var18 = readAndProcessShaderFile(var16, var2, var17, var4, var5);
            if (var18 == null) {
               throw new IOException("Included file not found: " + var1);
            }

            if (var18.1(versionPattern) < 0) {
               var8.в("#line 1 " + var17);
            }

            var8.Т(var18.ф());
            var8.в("#line " + (var10 + 1) + " " + var3);
         } else {
            var8.в(var12);
         }
      }

      if (var9 >= 0) {
         西l[] var19 = extractDefines(var8, var9);
         if (var19.length > 0) {
            эю var20 = new эю();

            for (int var22 = 0; var22 < var19.length; var22++) {
               西l var24 = var19[var22];
               var20.в(var24.К());
            }

            var8.1(var9, var20.ф());
         }
      }

      return var8;
   }

   public static ActionBinding parseAlphaTest(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = Config.tokenize(var0, " ");
         if (var1.length == 1) {
            String var2 = var1[0];
            if (var2.equals("off") || var2.equals("false")) {
               return new ActionBinding(false);
            }
         } else if (var1.length == 2) {
            String var6 = var1[0];
            String var3 = var1[1];
            Integer var4 = (Integer)depthFuncNames.get(var6);
            float var5 = Config.parseFloat(var3, -1.0F);
            if (var4 != null && var5 >= 0.0F) {
               return new ActionBinding(true, var4, var5);
            }
         }

         ShaderLogger.error("Invalid alpha test: " + var0);
         return null;
      }
   }

   private static boolean parseScreenDefinition(String var0, Properties var1, Map var2, зе[] var3, OptiFineOption[] var4) {
      String var5 = var1.getProperty(var0);
      if (var5 == null) {
         return false;
      } else {
         String var6 = var0 + "$parent$";
         if (var2.containsKey(var6)) {
            Config.warn("[Shaders] Screen circular reference: " + var0 + " = " + var5);
            return false;
         } else {
            ArrayList var7 = new ArrayList();
            HashSet var8 = new HashSet();
            String[] var9 = Config.tokenize(var5, " ");

            for (int var10 = 0; var10 < var9.length; var10++) {
               String var11 = var9[var10];
               if (var11.equals("<empty>")) {
                  var7.add((OptiFineOption)null);
               } else if (var8.contains(var11)) {
                  Config.warn("[Shaders] Duplicate option: " + var11 + ", key: " + var0);
               } else {
                  var8.add(var11);
                  if (var11.equals("<profile>")) {
                     if (var3 == null) {
                        Config.warn("[Shaders] Option profile can not be used, no profiles defined: " + var11 + ", key: " + var0);
                     } else {
                        ющ var12 = new ющ(var3, var4);
                        var7.add(var12);
                     }
                  } else if (var11.equals("*")) {
                     сш var17 = new сш("<rest>");
                     var7.add(var17);
                  } else if (var11.startsWith("[") && var11.endsWith("]")) {
                     String var19 = StringUtil.replaceSingle(var11, "[", "]");
                     if (!var19.matches("^[a-zA-Z0-9_]+$")) {
                        Config.warn("[Shaders] Invalid screen: " + var11 + ", key: " + var0);
                     } else {
                        var2.put(var6, (пЖ)null);
                        boolean var13 = parseScreenDefinition("screen." + var19, var1, var2, var3, var4);
                        var2.remove(var6);
                        if (!var13) {
                           Config.warn("[Shaders] Invalid screen: " + var11 + ", key: " + var0);
                        } else {
                           Я9 var14 = new Я9(var19);
                           var7.add(var14);
                        }
                     }
                  } else {
                     OptiFineOption var18 = ЕЪ.в(var11, var4);
                     if (var18 == null) {
                        Config.warn("[Shaders] Invalid option: " + var11 + ", key: " + var0);
                        var7.add((OptiFineOption)null);
                     } else {
                        var18.setVisible(true);
                        var7.add(var18);
                     }
                  }
               }
            }

            OptiFineOption[] var15 = var7.toArray(new OptiFineOption[var7.size()]);
            String var16 = var1.getProperty(var0 + ".columns");
            int var20 = Config.parseInt(var16, 2);
            пЖ var21 = new пЖ(var0, var15, var20);
            var2.put(var0, var21);
            return true;
         }
      }
   }

   private static String[] readShaderFileLines(ResourcePackAccessor var0, String var1) {
      ArrayList var2 = new ArrayList();
      эю var3 = readAndProcessShaderFile(var1, var0, 0, var2, 0);
      return var3 == null ? new String[0] : var3.ф();
   }

   public static void applyAlphaTests(Properties var0) {
      for (String var2 : var0.keySet()) {
         String[] var3 = Config.tokenize(var2, ".");
         if (var3.length == 2) {
            String var4 = var3[0];
            String var5 = var3[1];
            if (var4.equals("alphaTest")) {
               ModelElement var6 = ShadersRender.getProgramByName(var5);
               if (var6 == null) {
                  ShaderLogger.error("Invalid program name: " + var5);
               } else {
                  String var7 = var0.getProperty(var2).trim();
                  ActionBinding var8 = parseAlphaTest(var7);
                  if (var8 != null) {
                     var6.setUvData(var8);
                  }
               }
            }
         }
      }
   }

   public static кщ parseCustomUniforms(Properties var0) {
      String var1 = "uniform";
      String var2 = "variable";
      String var3 = var1 + ".";
      String var4 = var2 + ".";
      HashMap var5 = new HashMap();
      ArrayList var6 = new ArrayList();

      for (String var8 : var0.keySet()) {
         String[] var9 = Config.tokenize(var8, ".");
         if (var9.length == 3) {
            String var10 = var9[0];
            String var11 = var9[1];
            String var12 = var9[2];
            String var13 = var0.getProperty(var8).trim();
            if (var5.containsKey(var12)) {
               ShaderLogger.warn("Expression already defined: " + var12);
            } else if (var10.equals(var1) || var10.equals(var2)) {
               ShaderLogger.info("Custom " + var10 + ": " + var12);
               йю var14 = parseCustomUniform(var10, var12, var11, var13, var5);
               if (var14 != null) {
                  var5.put(var12, var14.Г());
                  if (!var10.equals(var2)) {
                     var6.add(var14);
                  }
               }
            }
         }
      }

      if (var6.size() <= 0) {
         return null;
      } else {
         йю[] var15 = var6.toArray(new йю[var6.size()]);
         return new кщ(var15, var5);
      }
   }

   private static void loadProgramShaderFiles(ResourcePackAccessor var0, String var1, String[] var2, Map var3) {
      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         if (!var5.equals("")) {
            String var6 = var1 + "/" + var5 + ".csh";
            String var7 = var1 + "/" + var5 + ".vsh";
            String var8 = var1 + "/" + var5 + ".gsh";
            String var9 = var1 + "/" + var5 + ".fsh";
            loadOptionFilesIntoMap(var0, var6, var3);
            loadOptionFilesIntoMap(var0, var7, var3);
            loadOptionFilesIntoMap(var0, var8, var3);
            loadOptionFilesIntoMap(var0, var9, var3);
         }
      }
   }

   public static Set parseSlidersSet(Properties var0, OptiFineOption[] var1) {
      HashSet var2 = new HashSet();
      String var3 = var0.getProperty("sliders");
      if (var3 == null) {
         return var2;
      } else {
         String[] var4 = Config.tokenize(var3, " ");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            OptiFineOption var7 = ЕЪ.в(var6, var1);
            if (var7 == null) {
               Config.warn("Invalid shader option: " + var6);
            } else {
               var2.add(var6);
            }
         }

         return var2;
      }
   }

   private static OЗ parseRenderScale(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var1 = Config.tokenize(var0, " ");
         float var2 = Config.parseFloat(var1[0], -1.0F);
         float var3 = 0.0F;
         float var4 = 0.0F;
         if (var1.length > 1) {
            if (var1.length != 3) {
               ShaderLogger.error("Invalid render scale: " + var0);
               return null;
            }

            var3 = Config.parseFloat(var1[1], -1.0F);
            var4 = Config.parseFloat(var1[2], -1.0F);
         }

         if (Config.isInRangeFloat(var2, 0.0F, 1.0F) && Config.isInRangeFloat(var3, 0.0F, 1.0F) && Config.isInRangeFloat(var4, 0.0F, 1.0F)) {
            return new OЗ(var2, var3, var4);
         } else {
            ShaderLogger.error("Invalid render scale: " + var0);
            return null;
         }
      }
   }

   private static 西l[] filterDefinesInString(String var0, 西l[] var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.length; var3++) {
         西l var4 = var1[var3];
         if (var0.contains(var4.П())) {
            var2.add(var4);
         }
      }

      return var2.toArray(new 西l[var2.size()]);
   }

   private static Map buildBlendFactorNamesMap() {
      HashMap var0 = new HashMap();
      var0.put("ZERO", new Integer(0));
      var0.put("ONE", new Integer(1));
      var0.put("SRC_COLOR", new Integer(768));
      var0.put("ONE_MINUS_SRC_COLOR", new Integer(769));
      var0.put("DST_COLOR", new Integer(774));
      var0.put("ONE_MINUS_DST_COLOR", new Integer(775));
      var0.put("SRC_ALPHA", new Integer(770));
      var0.put("ONE_MINUS_SRC_ALPHA", new Integer(771));
      var0.put("DST_ALPHA", new Integer(772));
      var0.put("ONE_MINUS_DST_ALPHA", new Integer(773));
      var0.put("CONSTANT_COLOR", new Integer(32769));
      var0.put("ONE_MINUS_CONSTANT_COLOR", new Integer(32770));
      var0.put("CONSTANT_ALPHA", new Integer(32771));
      var0.put("ONE_MINUS_CONSTANT_ALPHA", new Integer(32772));
      var0.put("SRC_ALPHA_SATURATE", new Integer(776));
      return Collections.unmodifiableMap(var0);
   }

   private static эю readAndProcessShaderFile(String var0, ResourcePackAccessor var1, int var2, List var3, int var4) {
      if (var4 >= 10) {
         throw new IOException("#include depth exceeded: " + var4 + ", file: " + var0);
      } else {
         var4++;
         InputStream var5 = var1.openStream(var0);
         if (var5 == null) {
            return null;
         } else {
            InputStreamReader var6 = new InputStreamReader(var5, "ASCII");
            эю var7 = эю.1(var6);
            return processIncludes(var7, var0, var1, var2, var3, var4);
         }
      }
   }

   public static зе[] parseAllProfiles(Properties var0, OptiFineOption[] var1) {
      String var2 = "profile.";
      ArrayList var3 = new ArrayList();

      for (String var5 : var0.keySet()) {
         if (var5.startsWith(var2)) {
            String var6 = var5.substring(var2.length());
            var0.getProperty(var5);
            HashSet var7 = new HashSet();
            зе var8 = parseProfile(var6, var0, var7, var1);
            if (var8 != null) {
               var3.add(var8);
            }
         }
      }

      return var3.size() <= 0 ? null : var3.toArray(new зе[var3.size()]);
   }

   public static void applyScaleSettings(Properties var0) {
      for (String var2 : var0.keySet()) {
         String[] var3 = Config.tokenize(var2, ".");
         if (var3.length == 2) {
            String var4 = var3[0];
            String var5 = var3[1];
            if (var4.equals("scale")) {
               ModelElement var6 = ShadersRender.getProgramByName(var5);
               if (var6 == null) {
                  ShaderLogger.error("Invalid program name: " + var5);
               } else {
                  String var7 = var0.getProperty(var2).trim();
                  OЗ var8 = parseRenderScale(var7);
                  if (var8 != null) {
                     var6.setColorData(var8);
                  }
               }
            }
         }
      }
   }

   private static Set buildKnownShaderOptionsSet() {
      HashSet var0 = new HashSet();
      var0.add("shadowMapResolution");
      var0.add("shadowMapFov");
      var0.add("shadowDistance");
      var0.add("shadowDistanceRenderMul");
      var0.add("shadowIntervalSize");
      var0.add("generateShadowMipmap");
      var0.add("generateShadowColorMipmap");
      var0.add("shadowHardwareFiltering");
      var0.add("shadowHardwareFiltering0");
      var0.add("shadowHardwareFiltering1");
      var0.add("shadowtex0Mipmap");
      var0.add("shadowtexMipmap");
      var0.add("shadowtex1Mipmap");
      var0.add("shadowcolor0Mipmap");
      var0.add("shadowColor0Mipmap");
      var0.add("shadowcolor1Mipmap");
      var0.add("shadowColor1Mipmap");
      var0.add("shadowtex0Nearest");
      var0.add("shadowtexNearest");
      var0.add("shadow0MinMagNearest");
      var0.add("shadowtex1Nearest");
      var0.add("shadow1MinMagNearest");
      var0.add("shadowcolor0Nearest");
      var0.add("shadowColor0Nearest");
      var0.add("shadowColor0MinMagNearest");
      var0.add("shadowcolor1Nearest");
      var0.add("shadowColor1Nearest");
      var0.add("shadowColor1MinMagNearest");
      var0.add("wetnessHalflife");
      var0.add("drynessHalflife");
      var0.add("eyeBrightnessHalflife");
      var0.add("centerDepthHalflife");
      var0.add("sunPathRotation");
      var0.add("ambientOcclusionLevel");
      var0.add("superSamplingLevel");
      var0.add("noiseTextureResolution");
      return var0;
   }
}
