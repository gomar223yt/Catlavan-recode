package catlavan.render;

import catlavan.config.GraphicsQualityOption;
import catlavan.config.PropertyValueParser;
import catlavan.config.SettingGroup;
import catlavan.config.TriStateSetting;
import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.DrawBuffersMap;
import catlavan.network.NetworkThrottleManager;
import catlavan.util.ActionBinding;
import catlavan.util.ArrayUtil;
import catlavan.util.CooldownTracker;
import catlavan.util.CustomBlockLayersManager;
import catlavan.util.DimensionUtil;
import catlavan.util.NullResourceProvider;
import catlavan.util.OptiFineLanguageManager;
import catlavan.util.OptiFineOption;
import catlavan.util.ProgramStack;
import catlavan.util.Reflector;
import catlavan.util.ResourcePackAccessor;
import catlavan.util.ScaledDimension;
import catlavan.util.ShaderEntityIdMapping;
import catlavan.util.ShaderItemIdMapping;
import catlavan.util.StringUtil;
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.constant.Constable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.ARBGeometryShader4;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.EXTGeometryShader4;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.KHRDebug;
import sg.0Ы;
import sg.0с;
import sg.2У;
import sg.2е;
import sg.3й;
import sg.8;
import sg.IЭ;
import sg.OЗ;
import sg.OМ;
import sg.Oр;
import sg._ч;
import sg.lз;
import sg.Аж;
import sg.Ац;
import sg.ГД;
import sg.Гк;
import sg.Ды;
import sg.ЕЪ;
import sg.ЖБ;
import sg.Ж西;
import sg.Зж;
import sg.Лм;
import sg.МЬ;
import sg.НУ;
import sg.П诶;
import sg.Рр;
import sg.С_;
import sg.Сй;
import sg.Т3;
import sg.Ун;
import sg.Ф8;
import sg.Х6;
import sg.ЧЙ;
import sg.ЧУ;
import sg.Чк;
import sg.Шг;
import sg.Щ1;
import sg.Ъ7;
import sg.ЪЮ;
import sg.Ыл;
import sg.Э诶;
import sg.Я3;
import sg.ЯЪ;
import sg.аЖ;
import sg.бп;
import sg.гЩ;
import sg.до;
import sg.ев;
import sg.еи;
import sg.зЫ;
import sg.зе;
import sg.йщ;
import sg.кЕ;
import sg.кщ;
import sg.лМ;
import sg.мЕ;
import sg.оI;
import sg.пЖ;
import sg.рЕ;
import sg.ск;
import sg.сш;
import sg.уР;
import sg.ф;
import sg.ф9;
import sg.фа;
import sg.цМ;
import sg.цо;
import sg.ч0;
import sg.щ6;
import sg.ъФ;
import sg.ъХ;
import sg.эю;
import sg.ющ;
import sg.衣O;
import sg.衣х;
import sg.西ж;
import sg.诶Ч;
import sg.诶ы;

public class ShadersRender implements Constable, Comparable {
   ModelElement currentProgram;
   boolean isInitialized;
   boolean field_Z;
   static boolean shadersInitialized = true;
   int framebufferWidth;
   int field_I;
   int framebufferHeight;
   int field_I2;
   int renderWidth;
   boolean field_Z2;
   boolean isShadowPass;
   boolean field_Z3;
   boolean isCompositePass;
   boolean isGbuffersPass;
   boolean isDeferredPass;
   boolean field_Z4;
   boolean isHandPass;
   boolean isEntityPass;
   float[] sunPosition;
   float[] moonPosition;
   float[] shadowLightPosition;
   float[] upPosition;
   float[] lightDirection;
   float[] shadowLightDirectionCos;
   float[] moonDirectionCos;
   float[] sunDirectionCos;
   float[] field_F;
   static ъХ clearColor;
   long worldDayTime;
   long prevDayTime;
   long dayTimeDelta;
   float rainStrength;
   float rainStrengthSmooth;
   float shadowAngle;
   int moonPhase;
   long currentTimeMs;
   long prevTimeMs;
   long frameTimeMs;
   int frameCounter;
   float frameTimeSeconds;
   float frameTimeCounterSeconds;
   int field_I3;
   Ун cameraViewMode;
   boolean viewModeChanged;
   float wetnessHalflife;
   float drynessHalflife;
   float shadowDistance;
   float shadowFov;
   float eyeBrightnessHalflife;
   boolean shadowOrtho;
   int shadowMapResolution;
   int shadowMapResolutionScaled;
   float shadowDistanceRenderMul;
   float shadowIntervalSize;
   float centerDepthHalflife;
   float ambientOcclusionLevel;
   float centerDepthSmooth;
   float centerDepthHalflifeSetting;
   boolean field_Z5;
   int superSamplingLevel;
   float nightVisionBrightness;
   float blindnessStrength;
   boolean isShadowDepth0MipmapEnabled;
   boolean isShadowDepth1MipmapEnabled;
   ЧУ currentRenderStage;
   int baseAttribLocation;
   int entityAttribLocation;
   int field_I4;
   int midTexCoordAttribLocation;
   int tangentAttribLocation;
   int velocityAttribLocation;
   boolean field_Z6;
   boolean field_Z7;
   boolean hasMcEntity;
   boolean hasMidTexCoord;
   boolean hasTangent;
   boolean hasVelocity;
   boolean field_Z8;
   boolean hasMidBlock;
   boolean hasGeometryShader;
   boolean hasExtGeometryShader;
   boolean hasCenterDepthSmooth;
   boolean useBindImageTextures;
   int geometryOutputCount;
   boolean hasGeometryOutput;
   int field_I5;
   int geometryOutputMode;
   SettingGroup shaderPackOptions;
   ShaderUniformVec4f uniformEntityColor;
   IntUniformShaderArg uniformEntityColor2;
   IntUniformShaderArg uniformBlockEntityId;
   IntUniformShaderArg uniformTexture;
   IntUniformShaderArg uniformLightmap;
   IntUniformShaderArg uniformNormals;
   IntUniformShaderArg uniformSpecular;
   IntUniformShaderArg uniformShadow;
   IntUniformShaderArg uniformWatershadow;
   IntUniformShaderArg uniformShadowtex0;
   IntUniformShaderArg uniformShadowtex1;
   IntUniformShaderArg uniformDepthtex0;
   IntUniformShaderArg uniformDepthtex1;
   IntUniformShaderArg uniformShadowcolor;
   IntUniformShaderArg uniformShadowcolor0;
   IntUniformShaderArg uniformShadowcolor1;
   IntUniformShaderArg uniformNoisetex;
   IntUniformShaderArg field_Lsg25;
   IntUniformShaderArg uniformGcolor;
   IntUniformShaderArg uniformGdepth;
   IntUniformShaderArg uniformGnormal;
   IntUniformShaderArg uniformComposite;
   IntUniformShaderArg field_Lsg252;
   IntUniformShaderArg uniformGaux1;
   IntUniformShaderArg field_Lsg253;
   IntUniformShaderArg uniformGaux2;
   IntUniformShaderArg field_Lsg254;
   IntUniformShaderArg uniformGaux3;
   IntUniformShaderArg uniformGaux4;
   IntUniformShaderArg uniformColortex0;
   IntUniformShaderArg field_Lsg255;
   IntUniformShaderArg uniformColortex6;
   IntUniformShaderArg uniformColortex7;
   IntUniformShaderArg uniformGdepthtex;
   IntUniformShaderArg uniformDepthtex2;
   IntUniformShaderArg uniformColortex8;
   IntUniformShaderArg field_Lsg256;
   IntUniformShaderArg uniformColortex9;
   IntUniformShaderArg uniformColortex10;
   IntUniformShaderArg uniformColortex11;
   IntUniformShaderArg uniformColortex12;
   IntUniformShaderArg field_Lsg257;
   IntUniformShaderArg uniformColortex13;
   IntUniformShaderArg uniformColortex14;
   IntUniformShaderArg field_Lsg258;
   IntUniformShaderArg field_Lsg259;
   IntUniformShaderArg uniformColortex15;
   IntUniformShaderArg uniformColorimg0;
   IntUniformShaderArg uniformColorimg1;
   IntUniformShaderArg uniformColorimg2;
   IntUniformShaderArg field_Lsg2510;
   IntUniformShaderArg uniformColorimg3;
   IntUniformShaderArg uniformColorimg4;
   IntUniformShaderArg uniformColorimg5;
   IntUniformShaderArg uniformShadowcolorimg0;
   IntUniformShaderArg uniformShadowcolorimg1;
   IntUniformShaderArg uniformFogMode;
   FloatShaderUniform uniformFogDensity;
   ShaderUniformVec3 uniformFogColor;
   ShaderUniformVec3 uniformSkyColor;
   IntUniformShaderArg uniformWorldTime;
   IntUniformShaderArg uniformWorldDay;
   IntUniformShaderArg uniformMoonPhase;
   IntUniformShaderArg uniformFrameCounter;
   FloatShaderUniform uniformFrameTime;
   FloatShaderUniform uniformFrameTimeCounter;
   FloatShaderUniform uniformSunAngle;
   FloatShaderUniform uniformShadowAngle;
   FloatShaderUniform uniformRainStrength;
   FloatShaderUniform uniformAspectRatio;
   FloatShaderUniform uniformViewWidth;
   FloatShaderUniform uniformViewHeight;
   FloatShaderUniform uniformNear;
   FloatShaderUniform uniformFar;
   ShaderUniformVec3 uniformSunPosition;
   ShaderUniformVec3 uniformMoonPosition;
   ShaderUniformVec3 uniformShadowLightPosition;
   ShaderUniformVec3 uniformUpPosition;
   ShaderUniformVec3 uniformPreviousCameraPosition;
   ShaderUniformVec3 uniformCameraPosition;
   UniformMatrix4fv uniformGbufferModelView;
   UniformMatrix4fv uniformGbufferModelViewInverse;
   UniformMatrix4fv uniformGbufferPreviousProjection;
   UniformMatrix4fv uniformGbufferProjection;
   UniformMatrix4fv uniformGbufferProjectionInverse;
   UniformMatrix4fv uniformGbufferPreviousModelView;
   UniformMatrix4fv uniformShadowProjection;
   UniformMatrix4fv uniformShadowProjectionInverse;
   UniformMatrix4fv uniformShadowModelView;
   UniformMatrix4fv uniformShadowModelViewInverse;
   FloatShaderUniform uniformWetness;
   FloatShaderUniform uniformEyeAltitude;
   UniformVec2i uniformEyeBrightness;
   UniformVec2i uniformEyeBrightnessSmooth;
   UniformVec2i uniformTerrainTextureSize;
   IntUniformShaderArg uniformTerrainIconSize;
   IntUniformShaderArg uniformIsEyeInWater;
   FloatShaderUniform uniformNightVision;
   FloatShaderUniform uniformBlindness;
   FloatShaderUniform uniformScreenBrightness;
   IntUniformShaderArg uniformHideGUI;
   FloatShaderUniform field_Lsg;
   UniformVec2i uniformCenterDepthSmooth;
   ShaderUniformVec4f uniformAtlasSize;
   ShaderUniformIVec4 uniformSpriteBounds;
   IntUniformShaderArg uniformBlendFunc;
   FloatShaderUniform uniformInstanceId;
   IntUniformShaderArg uniformPlayerMood;
   boolean hasShadowColorBuffers;
   boolean hasDeferred;
   int field_I6;
   int usedColorBuffers;
   int usedDepthBuffers;
   int usedShadowColorBuffers;
   float shadowMapFov;
   float shadowMapDistance;
   boolean isShadowOrtho;
   float shadowDistanceRenderMulValue;
   boolean hasShadowDepth;
   boolean isSleeping;
   int isEyeInWater;
   int packedLightCoord;
   int skyLightCoordSmooth;
   int blockLightCoordSmooth;
   int usedShadowDepthBuffers;
   int usedDrawBuffers;
   boolean usedColorAttachsFlag;
   int[] colorBufferFormats;
   boolean[] colorBufferClearFlags;
   ъХ[] colorBufferClearColors;
   ъХ defaultClearColor;
   ъХ whiteClearColor;
   int[] shadowColorBufferFormats;
   boolean[] shadowColorBufferClearFlags;
   ъХ[] shadowColorBufferClearColors;
   static ShaderPassGraph programTree;
   ModelElement programShadow;
   ModelElement programShadowSolid;
   ModelElement programShadowCutout;
   ModelElement programShadowComp;
   ModelElement[] programsDeferred;
   ModelElement[] programsComposite;
   ModelElement programGbuffersBasic;
   ModelElement programGbuffersTextured;
   ModelElement programGbuffersTexturedLit;
   ModelElement programGbuffersSkybasic;
   ModelElement programGbuffersSkytextured;
   ModelElement programGbuffersClouds;
   ModelElement programGbuffersTerrain;
   ModelElement programGbuffersTerrainSolid;
   ModelElement programGbuffersTerrainCutoutMip;
   ModelElement programGbuffersTerrainCutout;
   ModelElement programGbuffersDamagedBlock;
   ModelElement field_Lsg2;
   ModelElement programGbuffersBlock;
   ModelElement programGbuffersBeaconbeam;
   ModelElement programGbuffersItem;
   ModelElement programGbuffersEntities;
   ModelElement field_Lsg3;
   ModelElement programGbuffersEntitiesGlowing;
   ModelElement field_Lsg4;
   ModelElement programGbuffersArmorGlint;
   ModelElement[] programsAll;
   ModelElement field_Lsg5;
   ModelElement programGbuffersSpidereyes;
   ModelElement programGbuffersHand;
   ModelElement programGbuffersWeather;
   ModelElement[] programsDeferredAll;
   ModelElement field_Lsg6;
   ModelElement programGbuffersWater;
   int usedColorAttachments;
   static ModelElement[] programsPrepare;
   ModelElement programGbuffersHandWater;
   int usedShadowColorAttachments;
   ProgramStack noiseTexture;
   boolean enableNoiseTexture;
   boolean enableAntialiasing;
   boolean enableShadow;
   Properties shaderProperties;
   static Properties optionProperties;
   Т3 shadersConfigFile;
   boolean[] shadowHardwareFiltering;
   boolean[] shadowDepthMipmaps;
   boolean[] shadowDepthNearest;
   boolean[] shadowColorMipmaps;
   boolean[] shadowColorNearest;
   static boolean oldLightingEnabled = false;
   static boolean oldHandLightEnabled = false;
   static float texelSizeX = 0.125F;
   static float shadowResolutionMultiplier = 1.0F;
   static float shadowResolutionScale = 1.0F;
   static int oldLightingMode = 0;
   static int shadowTerrainMode = 0;
   static int shadowTranslucentMode = 0;
   static int shadowEntitiesMode = 0;
   int renderWidth2;
   int renderHeight2;
   static boolean oldLightingSettingEnabled = true;
   static boolean oldHandLightSettingEnabled = true;
   static boolean enableFrustumCulling = true;
   static TriStateSetting settingClouds;
   static TriStateSetting settingOldLighting;
   static int shaderPackTextureFilterMin = 0;
   String[] textureFilterMinNames;
   String[] textureFilterMagNames;
   int[] textureFilterMinValues;
   int[] textureFilterMagValues;
   static ResourcePackAccessor shaderPack;
   static boolean shadersLoaded = false;
   static File shaderPacksDir;
   static File shaderOptionsFile;
   static OptiFineOption[] shaderOptions;
   Set cachedWorldIds;
   зе[] customTextures;
   Map programConfigMap;
   Map translationMap;
   static GraphicsQualityOption cloudsSetting;
   static TriStateSetting settingOldHandLight;
   static TriStateSetting settingDynamicHandLight;
   static TriStateSetting settingShadowTerrain;
   static TriStateSetting settingShadowTranslucent;
   static TriStateSetting settingShadowEntities;
   static TriStateSetting settingShadowBlockEntities;
   static TriStateSetting settingUnderwaterOverlay;
   static TriStateSetting settingSun;
   static TriStateSetting settingMoon;
   static TriStateSetting settingVignette;
   static TriStateSetting settingBackFaceSolid;
   static TriStateSetting settingBackFaceCutout;
   static TriStateSetting settingBackFaceCutoutMipped;
   static TriStateSetting settingBackFaceTranslucent;
   static TriStateSetting field_Lsgl;
   static TriStateSetting settingRainDepth;
   static TriStateSetting settingBeaconBeamDepth;
   static TriStateSetting settingSeparateAo;
   static TriStateSetting settingFrustumCulling;
   static Map langMap;
   static Э诶 currentWorld;
   static List worldIdList;
   static С_[] gbuffersCustomTextures;
   static С_[] compositeCustomTextures;
   static С_[] deferredCustomTextures;
   static С_[] shadowcompCustomTextures;
   static С_[] prepareCustomTextures;
   String noiseTexturePath;
   static ScaledDimension[] renderTargetBuffers;
   static кщ noiseTextureObj;
   static boolean debugSave = false;
   float fogColorMultiplier;
   float colorBlue;
   float colorGreen;
   float ambientOcclusionSetting;
   float sunPathRotation;
   float shadowIntervalSetting;
   int fogMode;
   float fogDensity;
   float shadowIntervalSizeSetting;
   int noiseTextureResolution;
   int[] shadowResolutionArray;
   boolean noiseTextureEnabled;
   int noiseTextureResolutionValue;
   int[] textureUnitsSolid;
   int[] textureUnitsCutout;
   int[] textureUnitsCutoutMipped;
   int[] textureUnitsTranslucent;
   int[] textureUnitsHand;
   int[] textureUnitsWeather;
   int uniformByteBufferCapacity;
   ByteBuffer uniformByteBuffer;
   float[] matrixModelView;
   float[] matrixProjection;
   float[] matrixInverseModelView;
   float[] matrixInverseProjection;
   float[] field_F2;
   float[] matrixShadowModelView;
   float[] field_F3;
   float[] matrixShadowProjection;
   FloatBuffer floatBufGbufferProjection;
   FloatBuffer floatBufGbufferModelView;
   FloatBuffer floatBufGbufferPreviousProjection;
   FloatBuffer floatBufGbufferProjectionInverse;
   FloatBuffer floatBufGbufferPreviousModelView;
   FloatBuffer floatBufShadowProjection;
   FloatBuffer floatBufShadowProjectionInverse;
   FloatBuffer floatBufShadowModelView;
   FloatBuffer floatBufShadowModelViewInverse;
   FloatBuffer floatBufGbufferModelViewInverse;
   FloatBuffer floatBufCurrent0;
   FloatBuffer floatBufCurrent1;
   DrawBuffersMap dfbDrawBuffers;
   DrawBuffersMap sfbDrawBuffers;
   DrawBuffersMap drawBuffersNone;
   DrawBuffersMap[] singleDrawBuffers;
   String[] internalFormatNames;
   int[] field_I7;
   Pattern blockNamePattern;
   int[] internalFormatValues;
   int renderTargetStackTop;
   Ж西 mainFramebuffer;
   Map blockEntityIdMap;
   static String field_String = "";
   static boolean debugKhrPushGroup = false;
   boolean debugGroupPushed;
   static GLCapabilities glCapabilities;
   boolean mainHandEnabled;
   boolean offHandEnabled;
   Ж西 shadowFramebuffer;
   double cameraX;
   double cameraY;
   double cameraZ;
   double shadowCameraX;
   static 西ж minecraft;
   boolean renderMainHand;
   boolean renderOffHand;
   Шг gameRenderer;
   boolean field_Z9;
   float skyColorR;
   float skyColorG;
   float skyColorB;
   double prevCameraX;
   double prevCameraZ;
   static boolean bindImageTextures = false;
   float fogColorR;
   float fogColorG;
   float fogColorB;
   С_ gbuffersAlbedoTexture;
   static int usedColorAttachmentsTotal = 0;
   static int field_I8 = 0;
   static String currentShaderPackName = "4.6.14761 Compatibility Profile Context 21.30.02.19 30.0.13002.19003";
   static String gbuffersVshPath = "ATI Technologies Inc.";
   static String gbuffersFshPath = "AMD Radeon(TM) Graphics";

   public static void useComputeProgram(AnimationEntry2 var0) {
      if (shadowFramebuffer != null) {
         ARBShaderObjects.glUseProgramObjectARB(var0.getId());
         if (method4936("useComputeProgram") != 0) {
            var0.setId(0);
         } else {
            shaderPackOptions.setKeyAll(var0.getId());
            if (noiseTextureObj != null) {
               noiseTextureObj.82(var0.getId());
            }

            loadRenderPassProperties(var0.getLinkedEntry());
            beginHardEntities();
            shadowFramebuffer.тФ(true);
            3й var1 = var0.method7782();
            if (var1 == null) {
               衣х var2 = var0.getContext();
               if (var2 == null) {
                  var2 = new 衣х(1.0F, 1.0F);
               }

               int var3 = (int)Math.ceil((double)((float)field_I2 * var2.x));
               int var4 = (int)Math.ceil((double)((float)renderWidth * var2.y));
               3й var5 = var0.getNextNode();
               int var6 = (int)Math.ceil(1.0 * (double)var3 / (double)var5.getX());
               int var7 = (int)Math.ceil(1.0 * (double)var4 / (double)var5.getY());
               var1 = new 3й(var6, var7, 1);
            }

            GL43.glMemoryBarrier(40);
            GL43.glDispatchCompute(var1.getX(), var1.getY(), var1.getZ());
            GL43.glMemoryBarrier(40);
            method4936("compute");
         }
      }
   }

   private static С_ createMinecraftTexture(int var0, String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         if (var1.indexOf(58) >= 0) {
            return method2013(var0, var1);
         } else {
            return var1.indexOf(32) >= 0 ? createColorTexture(var0, var1) : createTextureSampler(var0, var1);
         }
      }
   }

   public static void glEnable(int var0) {
      GL43.glEnable(var0);
      reloadFog();
   }

   private static void renderFinal() {
      dispatchComputePrograms(shadowFramebuffer, programGbuffersWater.getNormals());
      isCompositePass = false;
      minecraft.getFramebuffer().bindFramebuffer(true);
      GlStateManager.framebufferTexture2D(еи.GL_FRAMEBUFFER, еи.GL_COLOR_ATTACHMENT0, 3553, minecraft.getFramebuffer().func_242996_f(), 0);
      GL43.glViewport(0, 0, minecraft.getMainWindow().getFramebufferWidth(), minecraft.getMainWindow().getFramebufferHeight());
      GlStateManager.depthMask(true);
      GL43.glClearColor(clearColor.getX(), clearColor.getY(), clearColor.getZ(), 1.0F);
      GL43.glClear(16640);
      GL43.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.loadTexture();
      GlStateManager.disableLogicOp();
      GlStateManager.enableBlend();
      GlStateManager.enableScissor();
      GlStateManager.depthFunc(519);
      GlStateManager.depthMask(false);
      method4936("pre-final");
      updateProgramUniforms(programGbuffersWater);
      method4936("final");
      if (programGbuffersWater.hasId()) {
         shadowFramebuffer.шс(programGbuffersWater.getId());
      }

      popRenderTargetNoOp();
      method4936("renderCompositeFinal");
   }

   public static void setFogColor(Ды var0) {
      skyColorR = (float)var0.x;
      skyColorG = (float)var0.y;
      skyColorB = (float)var0.z;
      setUniformVec3(uniformSkyColor, skyColorR, skyColorG, skyColorB);
   }

   public static void beginClouds() {
      isShadowDepth1MipmapEnabled = true;
      pushRenderTarget(-3, 0);
      updateProgramUniforms(programGbuffersSkytextured);
      setRenderStage(ЧУ.CLOUDS);
   }

   public static void setFogColorRgb(float var0, float var1, float var2) {
      fogColorR = var0;
      fogColorG = var1;
      fogColorB = var2;
      setUniformVec3(uniformFogColor, fogColorR, fogColorG, fogColorB);
   }

   public static int getRenderTargetWidth() {
      return internalFormatValues[renderTargetStackTop * 2];
   }

   public static void method8449() {
      minecraft.getProfiler().endSection();
   }

   private static int getBlockStateId(ев var0) {
      if (var0 == null) {
         return -1;
      } else {
         йщ var1 = var0.getBlockState();
         return ShaderBlockProperties.getBlockShaderId(var1);
      }
   }

   public static boolean isShadersLoaded() {
      return bindImageTextures;
   }

   public static void readDepthBuffer() {
      if (!isGbuffersPass && field_Z5) {
         ((Buffer)floatBufCurrent1).clear();
         GL43.glReadPixels(field_I2 / 2, renderWidth / 2, 1, 1, 6402, 5126, floatBufCurrent1);
         ambientOcclusionLevel = floatBufCurrent1.get(0);
         float var0 = (float)frameTimeMs * 0.01F;
         float var1 = (float)Math.exp(Math.log(0.5) * (double)var0 / (double)centerDepthHalflifeSetting);
         centerDepthSmooth = centerDepthSmooth * var1 + ambientOcclusionLevel * (1.0F - var1);
      }
   }

   public static void glDisableWithCheck(int var0) {
      GL43.glDisable(var0);
      if (var0 == 3553) {
         applyCelestialRotation();
      } else if (var0 == 2912) {
         endHandWater();
      }
   }

   private static void swapBlendState(ModelElement var0, ModelElement var1) {
      if (var0.getUvData() != null) {
         GlStateManager.popBlend();
      }

      if (var0.getCurrentVertex() != null) {
         GlStateManager.popBlendState();
      }

      if (var0.getTexCoords() != null) {
         GlStateManager.applyBlendState();
      }

      ActionBinding var2 = var1.getUvData();
      if (var2 != null) {
         GlStateManager.pushScissor(var2);
      }

      BlendState var3 = var1.getCurrentVertex();
      if (var3 != null) {
         GlStateManager.applyBlendState(var3);
      }

      if (var1.getTexCoords() != null) {
         GlStateManager.applyBlendArray(var1.getTexCoords());
      }
   }

   private static void setUniformIvec(UniformVec2i var0, int var1, int var2) {
      var0.set(var1, var2);
   }

   public static void resetShaderState() {
      RenderBufferFlusher.flushBuffers();
   }

   private static С_ createRawTexture(int var0, String var1, String var2, Ъ7 var3, 0Ы var4, int var5, int var6, int var7, ч0 var8, Щ1 var9) {
      String var10 = "shaders/" + StringUtil.removePrefix(var2, "/");
      InputStream var11 = shaderPack.openStream(var10);
      if (var11 == null) {
         ShaderLogger.warn("Raw texture not found: " + var2);
         return null;
      } else {
         byte[] var12 = Config.readInputStream(var11);
         IOUtils.closeQuietly(var11);
         ByteBuffer var13 = _ч.createDirectByteBuffer(var12.length);
         var13.put(var12);
         ((Buffer)var13).flip();
         Зж var14 = НУ._(var10, new Зж(true, true));
         return new Гк(var3, var4, var5, var6, var7, var8, var9, var13, var0, var14.getTextureBlur(), var14.getTextureClamp());
      }
   }

   public static boolean isFabulous() {
      return settingSeparateAo.isEnabled();
   }

   private static void method4125(С_[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            С_ var2 = var0[var1];
            GlStateManager.clearDepth(33984 + var2.诶Ю());
            int var3 = var2.诶В();
            int var4 = var2.诶х();
            if (var4 == 3553) {
               GlStateManager.setActiveTexture(var3);
            } else {
               GL11.glBindTexture(var4, var3);
            }
         }

         GlStateManager.clearDepth(33984);
      }
   }

   private static void bindCustomTextures(С_[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            С_ var2 = var0[var1];
            if (var2 instanceof Ац) {
               Ац var3 = (Ац)var2;
               var3.тя();
            }
         }
      }
   }

   public static boolean shouldRenderHand(ф var0) {
      return var0 == ф.MAIN_HAND && renderMainHand ? true : var0 == ф.OFF_HAND && renderOffHand;
   }

   private static void setFramebufferAndBindTextures(int var0, С_[] var1) {
      if (mainFramebuffer != null) {
         mainFramebuffer.шЪ(0);
         mainFramebuffer.ж(textureUnitsTranslucent);
      }

      shadowFramebuffer.шЪ(var0);
      shadowFramebuffer.ж(textureUnitsCutout);
      if (noiseTextureEnabled) {
         GlStateManager.clearDepth(33984 + gbuffersAlbedoTexture.诶Ю());
         GlStateManager.setActiveTexture(gbuffersAlbedoTexture.诶В());
         GlStateManager.clearDepth(33984);
      }

      method4125(var1);
   }

   public static void setFogModeInt(int var0, int var1) {
      GL11.glFogi(var0, var1);
      if (var0 == 2917) {
         fogMode = var1;
         if (isShadowDepth1MipmapEnabled) {
            setUniformInt(uniformFogMode, fogMode);
         }
      }
   }

   public static void endClouds() {
      bindImageTextures = false;
      setRenderStage(ЧУ.NONE);
   }

   public static void setFogModeIdent(int var0) {
      fogMode = var0;
      if (isShadowDepth1MipmapEnabled) {
         setUniformInt(uniformFogMode, var0);
      }
   }

   public static boolean isCompositeEnabled() {
      return !settingVignette.isDisabled();
   }

   public static void resetFog() {
      ShaderLogger.info("Load shaders configuration.");
      if (!shaderPacksDir.exists()) {
         shaderPacksDir.mkdir();
      }

      optionProperties = new 诶ы();
      optionProperties.setProperty(рЕ.SHADER_PACK.Ч8(), "");
      if (shaderOptionsFile.exists()) {
         FileReader var0 = new FileReader(shaderOptionsFile);
         optionProperties.load(var0);
         var0.close();
      }

      if (!shaderOptionsFile.exists()) {
         saveShaderConfig();
      }

      рЕ[] var6 = рЕ.values();

      for (int var1 = 0; var1 < var6.length; var1++) {
         рЕ var2 = var6[var1];
         String var3 = var2.Ч8();
         String var4 = var2.ЧЮ();
         String var5 = optionProperties.getProperty(var3, var4);
         setShaderOption(var2, var5);
      }

      applySkyColor();
   }

   public static void writeDebugFile(String var0, String var1) {
      File var2 = new File(shaderPacksDir, "debug/" + var0);
      var2.getParentFile().mkdirs();
      Config.writeFileString(var2, var1);
   }

   private static С_[] readCustomTexturesFromProperties(Properties var0, Рр var1) {
      String var2 = "texture." + var1.西в() + ".";
      Set var3 = var0.keySet();
      ArrayList var4 = new ArrayList();

      for (String var6 : var3) {
         if (var6.startsWith(var2)) {
            String var7 = StringUtil.removePrefix(var6, var2);
            var7 = StringUtil.removePrefixes(var7, new String[]{".0", ".1", ".2", ".3", ".4", ".5", ".6", ".7", ".8", ".9"});
            String var8 = var0.getProperty(var6).trim();
            int var9 = getTextureUnit(var1, var7);
            if (var9 < 0) {
               ShaderLogger.warn("Invalid texture name: " + var6);
            } else {
               С_ var10 = createMinecraftTexture(var9, var8);
               if (var10 != null) {
                  ShaderLogger.info("Custom texture: " + var6 + " = " + var8);
                  var4.add(var10);
               }
            }
         }
      }

      return var4.size() <= 0 ? null : var4.toArray(new С_[var4.size()]);
   }

   public static boolean isShaderPack(String var0) {
      if (var0 == null) {
         return false;
      } else if (var0.length() <= 0) {
         return false;
      } else {
         int var1 = var0.lastIndexOf("/");
         if (var1 >= 0) {
            var0 = var0.substring(var1 + 1);
         }

         ModelElement var2 = getProgramByName(var0);
         return var2 != null;
      }
   }

   public static void method5499() {
      noiseTexture.push(programGbuffersHandWater);
   }

   public static void saveShaderConfig() {
      ShaderLogger.info("Save shaders configuration.");
      if (optionProperties == null) {
         optionProperties = new 诶ы();
      }

      рЕ[] var0 = рЕ.values();

      for (int var1 = 0; var1 < var0.length; var1++) {
         рЕ var2 = var0[var1];
         String var3 = var2.Ч8();
         String var4 = getShaderOptionValue(var2);
         optionProperties.setProperty(var3, var4);
      }

      FileWriter var5 = new FileWriter(shaderOptionsFile);
      optionProperties.store(var5, (String)null);
      var5.close();
   }

   public static void reloadFog() {
      isShadowDepth1MipmapEnabled = true;
      setUniformInt(uniformFogMode, fogMode);
      setUniformFloat(uniformFogDensity, fogDensity);
   }

   public static OptiFineOption[] getShaderOptionsForScreen(String var0) {
      OptiFineOption[] var1 = (OptiFineOption[])shaderOptions.clone();
      if (programConfigMap == null) {
         if (customTextures != null) {
            ющ var9 = new ющ(customTextures, var1);
            var1 = (OptiFineOption[])Config.arrayInsert(var1, var9, 0);
         }

         return getEnabledOptions(var1);
      } else {
         String var2 = var0 != null ? "screen." + var0 : "screen";
         пЖ var3 = (пЖ)programConfigMap.get(var2);
         if (var3 == null) {
            return new OptiFineOption[0];
         } else {
            OptiFineOption[] var4 = var3.Х();
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < var4.length; var6++) {
               OptiFineOption var7 = var4[var6];
               if (var7 == null) {
                  var5.add((OptiFineOption)null);
               } else if (var7 instanceof сш) {
                  OptiFineOption[] var8 = filterActiveOptions(programConfigMap, var1);
                  var5.addAll(Arrays.asList(var8));
               } else {
                  var5.add(var7);
               }
            }

            return var5.toArray(new OptiFineOption[var5.size()]);
         }
      }
   }

   public static void setChunkUploadEvent(ЧЙ var0) {
      setFogModeIdent(var0.Г2);
   }

   public static void noop() {
   }

   public static void beginDeferred() {
      if (field_Z2) {
         updateProgramUniforms(field_Lsg2);
      }
   }

   private static void applyBlendState(ModelElement var0) {
      boolean[] var1 = var0.getFlags();
      Boolean[] var2 = var0.getBoolFlags();

      for (int var3 = 0; var3 < var2.length; var3++) {
         Boolean var4 = var2[var3];
         if (var4 != null) {
            var1[var3] = var4;
         }
      }
   }

   public static int getGlInternalFormat(int var0) {
      switch (var0) {
         case 33329:
         case 33335:
         case 36238:
         case 36239:
            return 36251;
         case 33330:
         case 33336:
         case 36220:
         case 36221:
            return 36251;
         case 33331:
         case 33337:
         case 36232:
         case 36233:
            return 36251;
         case 33332:
         case 33338:
         case 36214:
         case 36215:
            return 36251;
         case 33333:
         case 33339:
         case 36226:
         case 36227:
            return 36251;
         case 33334:
         case 33340:
         case 36208:
         case 36209:
            return 36251;
         default:
            return 32993;
      }
   }

   public static boolean isOpaqueBuffer() {
      return settingBeaconBeamDepth.isEnabled();
   }

   public static void clearFogMode() {
      framebufferHeight = 0;
   }

   public static boolean isDeferredAvailable() {
      return !settingSun.isDisabled();
   }

   private static void cleanupCustomTextures(С_[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            С_ var2 = var0[var1];
            var2.Уо();
         }
      }
   }

   private static void resetStates() {
      worldIdList.clear();

      for (int var0 = -128; var0 <= 128; var0++) {
         String var1 = "/shaders/world" + var0;
         if (shaderPack.contains(var1)) {
            worldIdList.add(var0);
         }
      }

      if (worldIdList.size() > 0) {
         Integer[] var2 = worldIdList.toArray(new Integer[worldIdList.size()]);
         Config.log("[Shaders] Worlds: " + Config.joinObjects(var2));
      }
   }

   public static цМ getCameraPosition() {
      return new цМ(cameraX + (double)usedColorAttachmentsTotal, prevCameraX, cameraZ + (double)field_I8);
   }

   public static void beginAlphaTest() {
      if (field_Z2 && field_Lsg3.getRefId() != programShadow.getRefId()) {
         updateProgramUniforms(field_Lsg3);
         GlStateManager.enableAlphaTestState();
         GlStateManager.alphaFunc(516, 0.0F);
         GlStateManager.blendFunc(770, 771);
      }
   }

   private static void setUniformFloat(FloatShaderUniform var0, float var1) {
      var0.set(var1);
   }

   private static void renderCompositePass(Ж西 var0, ModelElement[] var1, boolean var2, С_[] var3) {
      GL43.glPushMatrix();
      GL43.glLoadIdentity();
      GL43.glMatrixMode(5889);
      GL43.glPushMatrix();
      GL43.glLoadIdentity();
      GL43.glOrtho(0.0, 1.0, 0.0, 1.0, 0.0, 1.0);
      GL43.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.loadTexture();
      GlStateManager.disableLogicOp();
      GlStateManager.enableBlend();
      GlStateManager.enableScissor();
      GlStateManager.depthFunc(519);
      GlStateManager.depthMask(false);
      GlStateManager.enableTextures2dDefault();
      setFramebufferAndBindTextures(0, var3);
      var0.тФ(true);
      var0.ть(false);
      var0.Би();
      var0.Бы();
      method4936("pre-composite");

      for (int var4 = 0; var4 < var1.length; var4++) {
         ModelElement var5 = var1[var4];
         dispatchComputePrograms(var0, var5.getNormals());
         if (var5.getRefId() != 0) {
            updateProgramUniforms(var5);
            method4936(var5.getName());
            if (var5.hasId()) {
               var0.шс(var5.getId());
            }

            copyFbColorToProgram(var0, var5);
            popRenderTargetNoOp();
            method6202(var0, var5);
            var0.п(var5.getFlags());
         }
      }

      method4936("composite");
      if (var2) {
         renderFinal();
         field_Z3 = true;
      }

      GlStateManager.loadTexture();
      GlStateManager.enableAlphaTestState();
      GlStateManager.disableStencilTest();
      GlStateManager.depthFunc(515);
      GlStateManager.depthMask(true);
      GL43.glPopMatrix();
      GL43.glMatrixMode(5888);
      GL43.glPopMatrix();
      updateProgramUniforms(programShadow);
   }

   private static DrawBuffersMap clearDrawBuffers(DrawBuffersMap var0) {
      int var1 = var0.getLimit();

      for (int var2 = var0.getPosition(); var2 < var1; var2++) {
         var0.putAt(var2, 0);
      }

      return var0;
   }

   private static boolean printShaderInfoLog(int var0, String var1, List var2) {
      IntBuffer var3 = BufferUtils.createIntBuffer(1);
      int var4 = GL43.glGetShaderi(var0, 35716);
      if (var4 <= 1) {
         return true;
      } else {
         for (int var5 = 0; var5 < var2.size(); var5++) {
            String var6 = (String)var2.get(var5);
            ShaderLogger.info("File: " + (var5 + 1) + " = " + var6);
         }

         String var7 = GL43.glGetShaderInfoLog(var0, var4);
         var7 = StringUtil.trim(var7, " \n\r\t");
         ShaderLogger.info("Shader info log: " + var1 + "\n" + var7);
         return false;
      }
   }

   public static boolean isSeparateAoEnabled() {
      return !settingMoon.isDisabled();
   }

   private static DrawBuffersMap[] createSingleDrawBuffers(int var0) {
      DrawBuffersMap[] var1 = new DrawBuffersMap[var0];

      for (int var2 = 0; var2 < var1.length; var2++) {
         DrawBuffersMap var3 = new DrawBuffersMap("single" + var2, 16, 8);
         var3.put(36064 + var2);
         var3.position(0);
         var3.limit(1);
         var1[var2] = var3;
      }

      return var1;
   }

   public static void setWorld(Э诶 var0) {
      if (currentWorld != var0) {
         Э诶 var1 = currentWorld;
         currentWorld = var0;
         if (currentWorld == null) {
            cameraX = 0.0;
            prevCameraX = 0.0;
            cameraZ = 0.0;
            cameraY = 0.0;
            prevCameraZ = 0.0;
            shadowCameraX = 0.0;
         }

         method2032(minecraft.getRenderViewEntity());
         int var2 = DimensionUtil.getDimensionOrdinal(var1);
         int var3 = DimensionUtil.getDimensionOrdinal(var0);
         if (var3 != var2) {
            boolean var4 = worldIdList.contains(var2);
            boolean var5 = worldIdList.contains(var3);
            if (var4 || var5) {
               endGbuffersEntities();
            }
         }

         EasingManager.clearAll();
      }
   }

   public static IntBuffer allocIntBuffer(int var0) {
      ByteBuffer var1 = uniformByteBuffer;
      int var2 = var1.limit();
      ((Buffer)var1).position(var2).limit(var2 + var0 * 4);
      return var1.asIntBuffer();
   }

   public static void initShaders() {
      ModelElement var0 = noiseTexture.pop();
      updateProgramUniforms(var0);
   }

   private static AnimationEntry2[] loadComputePrograms(ModelElement var0, String var1, String var2, String var3) {
      if (var0.getRenderType() == Рр.GBUFFERS) {
         return new AnimationEntry2[0];
      } else {
         ArrayList var4 = new ArrayList();
         byte var5 = 27;

         for (int var6 = 0; var6 < var5; var6++) {
            String var7 = var6 > 0 ? "_" + (char)(97 + var6 - 1) : "";
            String var8 = var2 + var7;
            String var9 = var1 + var8 + var3;
            AnimationEntry2 var10 = new AnimationEntry2(var0.getName(), var0.getRenderType());
            loadSettingValue(var10, var9);
            if (var10.getId() > 0) {
               var4.add(var10);
               ShaderLogger.info("Compute program loaded: " + var8);
            }
         }

         return var4.toArray(new AnimationEntry2[var4.size()]);
      }
   }

   public static void dispatchComputePrograms(Ж西 var0, AnimationEntry2[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         AnimationEntry2 var3 = var1[var2];
         useComputeProgram(var3);
         if (var3.hasFlag()) {
            var0.шс(var3.getFlag());
         }
      }
   }

   private static ъХ getColorBufferClearColor(int var0) {
      ъХ var1 = colorBufferClearColors[var0];
      if (var1 != null) {
         return var1;
      } else if (var0 == 0) {
         return clearColor;
      } else {
         return var0 == 1 ? whiteClearColor : defaultClearColor;
      }
   }

   public static void method9487() {
      GlStateManager.enableTextures2dDefault();
      GlStateManager.enableBlend();
   }

   public static void method6571(мЕ var0) {
      isEntityPass = isEntityVisible(var0);
   }

   private static String getGlStatusInfo(int var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      if (var0 == 1286) {
         int var3 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
         String var4 = getGlFramebufferStatusName(var3);
         String var5 = ", fbStatus: " + var3 + " (" + var4 + ")";
         var2.append(var5);
      }

      String var6 = programGbuffersHandWater.getName();
      if (var6.isEmpty()) {
         var6 = "none";
      }

      var2.append(", program: " + var6);
      ModelElement var7 = getProgramAtIndex(usedShadowColorAttachments);
      if (var7 != programGbuffersHandWater) {
         String var8 = var7.getName();
         if (var8.isEmpty()) {
            var8 = "none";
         }

         var2.append(" (" + var8 + ")");
      }

      if (var1.equals("setDrawBuffers")) {
         var2.append(", drawBuffers: " + ArrayUtil.objectArrayToString(programGbuffersHandWater.getNames()));
      }

      return var2.toString();
   }

   public static boolean isVignette() {
      return isHandPass;
   }

   public static ResourcePackAccessor getShaderPack(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.trim();
         if (var0.isEmpty() || var0.equals("OFF")) {
            return null;
         } else if (var0.equals("(internal)")) {
            return new OМ();
         } else {
            File var1 = new File(shaderPacksDir, var0);
            if (var1.isDirectory()) {
               return new фа(var0, var1);
            } else {
               return var1.isFile() && var0.toLowerCase().endsWith(".zip") ? new 衣O(var0, var1) : null;
            }
         }
      }
   }

   private static String applyOptionAliases(String var0, OptiFineOption[] var1) {
      if (var1 != null && var1.length > 0) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            OptiFineOption var3 = var1[var2];
            if (var3.setValueFromString(var0)) {
               var0 = var3.getResourcePath();
               break;
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static void beginEntities() {
      initShaders();
   }

   public static boolean isShadowEnabled() {
      return noiseTextureObj != null;
   }

   public static boolean isWater() {
      return !settingUnderwaterOverlay.isDisabled();
   }

   public static void method7636() {
      method5499();
      updateProgramUniforms(programGbuffersBasic);
   }

   public static void setMatrixProjection(MatrixStack var0) {
      var0.multiply(0с.ZP.rotationDegrees(sunPathRotation * 1.0F));
      method4936("preCelestialRotate");
   }

   public static int method4936(String var0) {
      int var1 = GlStateManager.getGlError();
      if (var1 != 0 && NetworkThrottleManager.method9423(var1)) {
         String var2 = Config.getGlErrorString(var1);
         String var3 = getGlStatusInfo(var1, var0);
         String var4 = String.format("OpenGL error: %s (%s)%s, at: %s", var1, var2, var3, var0);
         ShaderLogger.error(var4);
         if (Config.isBetterGrass() && CooldownTracker.tryFire("ShowGlErrorShaders", 10000L)) {
            String var5 = Х6.format("of.message.openglError", var1, var2);
            sendChatMessage(var5);
         }
      }

      return var1;
   }

   private static int compileFragmentShader(ModelElement var0, String var1) {
      int var2 = 0;
      int var3 = Config.parseInt(var1, -1);
      if (var0 == programShadowSolid) {
         if (var3 >= 0 && var3 < 2) {
            var2 = 36064 + var3;
            skyLightCoordSmooth = Math.max(skyLightCoordSmooth, var3 + 1);
         }

         return var2;
      } else {
         if (var3 >= 0 && var3 < 16) {
            var0.getFlags()[var3] = true;
            var2 = 36064 + var3;
            usedShadowDepthBuffers = Math.max(usedShadowDepthBuffers, var3 + 1);
            isEyeInWater = Math.max(isEyeInWater, var3 + 1);
         }

         return var2;
      }
   }

   public static void setCameraMatrices(MatrixStack var0, П诶 var1, float var2) {
      ЪЮ var3 = var1.getRenderViewEntity();
      Ды var4 = var1.getProjectedView();
      double var5 = var4.x;
      double var7 = var4.y;
      double var9 = var4.z;
      onEntityAdded(var3);
      cameraX = var5 - (double)usedColorAttachmentsTotal;
      prevCameraX = var7;
      cameraZ = var9 - (double)field_I8;
      readCurrentModelViewMatrix();
      Ф8 var11 = var0.peek().getKey();
      Ф8 var12 = new Ф8(var11);
      var12.transpose();
      var12.write(field_F);
      ((Buffer)floatBufGbufferPreviousProjection).position(0);
      floatBufGbufferPreviousProjection.put(field_F);
      зЫ.Ъ(
         (FloatBuffer)((Buffer)floatBufGbufferProjectionInverse).position(0),
         (FloatBuffer)((Buffer)floatBufGbufferPreviousProjection).position(0),
         matrixInverseProjection,
         matrixInverseModelView
      );
      ((Buffer)floatBufGbufferPreviousProjection).position(0);
      ((Buffer)floatBufGbufferProjectionInverse).position(0);
      method4936("setCamera");
   }

   private static void beginShadow() {
      setFramebufferAndBindTextures(4, gbuffersCustomTextures);
   }

   public static void updateColor() {
      if (isGbuffersPass) {
         method4936("shadow clear pre");
         mainFramebuffer.ш(new ъХ(1.0F, 1.0F, 1.0F, 1.0F));
         method4936("shadow clear");
      } else {
         method4936("clear pre");
         ъХ[] var0 = new ъХ[isEyeInWater];

         for (int var1 = 0; var1 < var0.length; var1++) {
            var0[var1] = getColorBufferClearColor(var1);
         }

         shadowFramebuffer.ш(colorBufferClearFlags, var0);
         shadowFramebuffer.Бы();
         getOptionTextIndex("clear");
         method4936("clear");
      }
   }

   public static ResourcePackAccessor getCurrentShaderPack() {
      return shaderPack;
   }

   private static void method8153() {
      settingOldHandLight.resetToDefault();
      settingSeparateAo.resetToDefault();
      if (shaderPack != null) {
         String var0 = "/shaders/shaders.properties";
         InputStream var1 = shaderPack.openStream(var0);
         if (var1 == null) {
            return;
         }

         var1 = 诶Ч.ь(var1, var0, false);
         诶ы var2 = new 诶ы();
         var2.load(var1);
         var1.close();
         settingOldHandLight.loadFromProperties(var2);
         settingSeparateAo.loadFromProperties(var2);
         cachedWorldIds = ShaderPackParser.parseSlidersSet(var2, shaderOptions);
         customTextures = ShaderPackParser.parseAllProfiles(var2, shaderOptions);
         programConfigMap = ShaderPackParser.parseScreenLayouts(var2, customTextures, shaderOptions);
      }
   }

   public static void method5157(MatrixStack var0, П诶 var1, float var2) {
      ЪЮ var3 = var1.getRenderViewEntity();
      Ды var4 = var1.getProjectedView();
      double var5 = var4.x;
      double var7 = var4.y;
      double var9 = var4.z;
      onEntityAdded(var3);
      cameraX = var5 - (double)usedColorAttachmentsTotal;
      prevCameraX = var7;
      cameraZ = var9 - (double)field_I8;
      GL43.glViewport(0, 0, field_I6, usedColorBuffers);
      GL43.glMatrixMode(5889);
      GL43.glLoadIdentity();
      if (isShadowOrtho) {
         GL43.glOrtho((double)(-shadowMapDistance), (double)shadowMapDistance, (double)(-shadowMapDistance), (double)shadowMapDistance, 0.05F, 256.0);
      } else {
         GlStateManager.mulMatrix(Ф8.perspective((double)shadowMapFov, (float)field_I6 / (float)usedColorBuffers, 0.05F, 256.0F));
      }

      var0.translate(0.0, 0.0, -100.0);
      var0.multiply(0с.XP.rotationDegrees(90.0F));
      rainStrength = minecraft.world.func_242415_f(var2);
      rainStrengthSmooth = rainStrength < 0.75F ? rainStrength + 0.25F : rainStrength - 0.75F;
      float var11 = rainStrength * -360.0F;
      float var12 = shadowIntervalSetting > 0.0F ? var11 % shadowIntervalSetting - shadowIntervalSetting * 0.5F : 0.0F;
      if ((double)rainStrengthSmooth <= 0.5) {
         var0.multiply(0с.ZP.rotationDegrees(var11 - var12));
         var0.multiply(0с.XP.rotationDegrees(sunPathRotation));
         shadowAngle = rainStrengthSmooth;
      } else {
         var0.multiply(0с.ZP.rotationDegrees(var11 + 180.0F - var12));
         var0.multiply(0с.XP.rotationDegrees(sunPathRotation));
         shadowAngle = rainStrengthSmooth - 0.5F;
      }

      if (isShadowOrtho) {
         float var13 = shadowIntervalSizeSetting;
         float var14 = var13 / 2.0F;
         var0.translate((double)((float)var5 % var13 - var14), (double)((float)var7 % var13 - var14), (double)((float)var9 % var13 - var14));
      }

      float var21 = rainStrengthSmooth * (float) (Math.PI * 2);
      float var22 = (float)Math.cos((double)var21);
      float var15 = (float)Math.sin((double)var21);
      float var16 = sunPathRotation * (float) (Math.PI * 2);
      float var17 = var22;
      float var18 = var15 * (float)Math.cos((double)var16);
      float var19 = var15 * (float)Math.sin((double)var16);
      if ((double)rainStrengthSmooth > 0.5) {
         var17 = -var22;
         var18 = -var18;
         var19 = -var19;
      }

      lightDirection[0] = var17;
      lightDirection[1] = var18;
      lightDirection[2] = var19;
      lightDirection[3] = 0.0F;
      beginGbuffersBasic();
      Ф8 var20 = var0.peek().getKey();
      var20.write((FloatBuffer)((Buffer)floatBufShadowProjectionInverse).position(0));
      зЫ.Ъ(
         (FloatBuffer)((Buffer)floatBufShadowModelView).position(0),
         (FloatBuffer)((Buffer)floatBufShadowProjectionInverse).position(0),
         matrixShadowProjection,
         field_F3
      );
      ((Buffer)floatBufShadowProjectionInverse).position(0);
      ((Buffer)floatBufShadowModelView).position(0);
      setUniformMatrix(uniformGbufferProjection, false, floatBufGbufferProjection);
      setUniformMatrix(uniformGbufferProjectionInverse, false, floatBufGbufferModelView);
      setUniformMatrix(uniformGbufferPreviousProjection, false, floatBufShadowModelViewInverse);
      setUniformMatrix(uniformGbufferModelView, false, floatBufGbufferPreviousProjection);
      setUniformMatrix(uniformGbufferModelViewInverse, false, floatBufGbufferProjectionInverse);
      setUniformMatrix(uniformGbufferPreviousModelView, false, floatBufGbufferModelViewInverse);
      setUniformMatrix(uniformShadowProjection, false, floatBufGbufferPreviousModelView);
      setUniformMatrix(uniformShadowProjectionInverse, false, floatBufShadowProjection);
      setUniformMatrix(uniformShadowModelView, false, floatBufShadowProjectionInverse);
      setUniformMatrix(uniformShadowModelViewInverse, false, floatBufShadowModelView);
      method4936("setCamera");
   }

   private static С_ method2013(int var0, String var1) {
      String var2 = var1.trim();
      byte var3 = 0;
      if (var2.startsWith("minecraft:textures/")) {
         var2 = StringUtil.ensureEndSuffix(var2, ".png");
         if (var2.endsWith("_n.png")) {
            var2 = StringUtil.replaceIfEndsWith(var2, "_n.png", ".png");
            var3 = 1;
         } else if (var2.endsWith("_s.png")) {
            var2 = StringUtil.replaceIfEndsWith(var2, "_s.png", ".png");
            var3 = 2;
         }
      }

      if (var2.startsWith("minecraft:dynamic/lightmap_")) {
         var2 = var2.replace("lightmap", "light_map");
      }

      до var4 = new до(var2);
      return new Ац(var0, var4, var3);
   }

   private static OptiFineOption[] filterActiveOptions(Map var0, OptiFineOption[] var1) {
      HashSet var2 = new HashSet();

      for (String var4 : var0.keySet()) {
         пЖ var5 = (пЖ)var0.get(var4);
         OptiFineOption[] var6 = var5.Х();

         for (int var7 = 0; var7 < var6.length; var7++) {
            OptiFineOption var8 = var6[var7];
            if (var8 != null) {
               var2.add(var8.getName());
            }
         }
      }

      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < var1.length; var10++) {
         OptiFineOption var11 = var1[var10];
         if (var11.isVisible()) {
            String var12 = var11.getName();
            if (!var2.contains(var12)) {
               var9.add(var11);
            }
         }
      }

      return var9.toArray(new OptiFineOption[var9.size()]);
   }

   public static void setHandRendering(boolean var0, boolean var1) {
      renderMainHand = var0;
      renderOffHand = var1;
   }

   public static void resetNoFog() {
      updateProgramUniforms(currentProgram);
      setRenderStage(ЧУ.NONE);
   }

   public static void readCurrentModelViewMatrix() {
      GL43.glGetFloatv(2983, (FloatBuffer)((Buffer)floatBufGbufferProjection).position(0));
      зЫ.Ъ(
         (FloatBuffer)((Buffer)floatBufGbufferModelView).position(0),
         (FloatBuffer)((Buffer)floatBufGbufferProjection).position(0),
         matrixProjection,
         matrixModelView
      );
      ((Buffer)floatBufGbufferProjection).position(0);
      ((Buffer)floatBufGbufferModelView).position(0);
   }

   public static void applyCelestialRotation() {
      if (isShadowPass) {
         updateProgramUniforms(programGbuffersTexturedLit);
      } else if (programGbuffersHandWater == programGbuffersTextured || programGbuffersHandWater == currentProgram) {
         updateProgramUniforms(programGbuffersBasic);
      }
   }

   public static void applySkyColor() {
      minecraft = 西ж.getInstance();
      boolean var0 = shadersLoaded;
      boolean var1 = isGbuffersAvailable();
      if (minecraft.worldRenderer != null) {
         minecraft.worldRenderer.pauseChunkUpdates();
      }

      shadersLoaded = false;
      if (shaderPack != null) {
         shaderPack.close();
         shaderPack = null;
         langMap.clear();
         worldIdList.clear();
         shaderOptions = null;
         cachedWorldIds = null;
         customTextures = null;
         programConfigMap = null;
         translationMap.clear();
         cloudsSetting.resetToDefault();
         settingDynamicHandLight.resetToDefault();
         settingShadowTerrain.resetToDefault();
         settingOldHandLight.resetToDefault();
         beginUpdateChunks();
         noiseTexturePath = null;
      }

      boolean var2 = false;
      if (Config.isAntiAlias()) {
         ShaderLogger.info("Shaders can not be loaded, Antialiasing is enabled: " + Config.getAaLevel() + "x");
         var2 = true;
      }

      if (Config.isFabulous()) {
         ShaderLogger.info("Shaders can not be loaded, Fabulous Graphics is enabled.");
         var2 = true;
      }

      String var3 = optionProperties.getProperty(рЕ.SHADER_PACK.Ч8(), "(internal)");
      if (!var2) {
         shaderPack = getShaderPack(var3);
         shadersLoaded = shaderPack != null;
      }

      if (shadersLoaded) {
         ShaderLogger.info("Loaded shaderpack: " + getCurrentShaderPackName());
      } else {
         ShaderLogger.info("No shaderpack loaded.");
         shaderPack = new NullResourceProvider();
      }

      if (debugSave) {
         deleteDebugDir(new File(shaderPacksDir, "debug"));
      }

      endShadow();
      resetStates();
      shaderOptions = method7075();
      method8153();
      endHand();
      boolean var4 = shadersLoaded != var0;
      boolean var5 = isGbuffersAvailable() != var1;
      if (var4 || var5) {
         лМ.updateVertexFormats();
         if (Reflector.lightUtilClass.isResolved()) {
            Reflector.lightUtilItemConsumer.1(null);
            Reflector.lightUtilTessellator.1(null);
         }

         endBlockEntities();
      }

      if (minecraft.getResourceManager() != null) {
         CustomBlockLayersManager.init();
      }

      if (minecraft.worldRenderer != null) {
         minecraft.worldRenderer.resumeChunkUpdates();
      }

      if ((var4 || var5) && minecraft.getResourceManager() != null) {
         minecraft.scheduleResourcesRefresh();
      }
   }

   public static boolean isDepthTex1Available() {
      return !settingShadowEntities.isDisabled();
   }

   private static int compileVertexShader(ModelElement var0, String var1) {
      InputStream var2 = shaderPack.openStream(var1);
      if (var2 == null) {
         return 0;
      } else {
         int var3 = ARBShaderObjects.glCreateShaderObjectARB(35632);
         if (var3 == 0) {
            return 0;
         } else {
            OptiFineOption[] var4 = method3412(shaderOptions);
            ArrayList var5 = new ArrayList();
            эю var6 = new эю();
            if (var6 != null) {
               эю var7 = эю.1(new InputStreamReader(var2));
               var7 = ShaderPackParser.processIncludes(var7, var1, shaderPack, 0, var5, 0);
               ЯЪ var8 = new ЯЪ();

               for (String var10 : var7) {
                  var10 = applyOptionAliases(var10, var4);
                  var6.в(var10);
                  if (var8.ММ(var10)) {
                     МЬ var11 = IЭ.Р(var10);
                     if (var11 != null) {
                        if (var11.НП()) {
                           String var12 = var11.а();
                           int var13;
                           if ((var13 = IЭ.Б(var12)) >= 0) {
                              blockLightCoordSmooth = Math.max(blockLightCoordSmooth, var13 + 1);
                           } else if ((var13 = IЭ.ь(var12)) >= 0) {
                              skyLightCoordSmooth = Math.max(skyLightCoordSmooth, var13 + 1);
                           } else if ((var13 = IЭ.诶(var12)) >= 0) {
                              skyLightCoordSmooth = Math.max(skyLightCoordSmooth, var13 + 1);
                              usedColorAttachsFlag = true;
                           } else if ((var13 = IЭ.т(var12)) >= 0) {
                              packedLightCoord = Math.max(packedLightCoord, var13 + 1);
                           } else if (var12.equals("gdepth") && colorBufferFormats[1] == 6408) {
                              colorBufferFormats[1] = 34836;
                           } else if ((var13 = IЭ.l(var12)) >= 0) {
                              isEyeInWater = Math.max(isEyeInWater, var13 + 1);
                           } else if ((var13 = IЭ.5(var12)) >= 0) {
                              isEyeInWater = Math.max(isEyeInWater, var13 + 1);
                              usedColorAttachsFlag = true;
                           } else if (var12.equals("centerDepthSmooth")) {
                              field_Z5 = true;
                           }
                        } else if (var11.7("shadowMapResolution") || var11.ф("SHADOWRES")) {
                           usedDepthBuffers = usedShadowColorBuffers = var11.Не();
                           field_I6 = usedColorBuffers = Math.round((float)usedDepthBuffers * shadowResolutionScale);
                           ShaderLogger.info("Shadow map resolution: " + usedDepthBuffers);
                        } else if (var11.l("shadowMapFov") || var11.ф("SHADOWFOV")) {
                           shadowMapFov = var11.НР();
                           isShadowOrtho = false;
                           ShaderLogger.info("Shadow map field of view: " + shadowMapFov);
                        } else if (var11.l("shadowDistance") || var11.ф("SHADOWHPL")) {
                           shadowMapDistance = var11.НР();
                           isShadowOrtho = true;
                           ShaderLogger.info("Shadow map distance: " + shadowMapDistance);
                        } else if (var11.l("shadowDistanceRenderMul")) {
                           shadowDistanceRenderMulValue = var11.НР();
                           ShaderLogger.info("Shadow distance render mul: " + shadowDistanceRenderMulValue);
                        } else if (var11.l("shadowIntervalSize")) {
                           shadowIntervalSizeSetting = var11.НР();
                           ShaderLogger.info("Shadow map interval size: " + shadowIntervalSizeSetting);
                        } else if (var11.ж("generateShadowMipmap", true)) {
                           Arrays.fill(shadowDepthMipmaps, true);
                           ShaderLogger.info("Generate shadow mipmap");
                        } else if (var11.ж("generateShadowColorMipmap", true)) {
                           Arrays.fill(shadowColorMipmaps, true);
                           ShaderLogger.info("Generate shadow color mipmap");
                        } else if (var11.ж("shadowHardwareFiltering", true)) {
                           Arrays.fill(shadowHardwareFiltering, true);
                           ShaderLogger.info("Hardware shadow filtering enabled.");
                        } else if (var11.ж("shadowHardwareFiltering0", true)) {
                           shadowHardwareFiltering[0] = true;
                           ShaderLogger.info("shadowHardwareFiltering0");
                        } else if (var11.ж("shadowHardwareFiltering1", true)) {
                           shadowHardwareFiltering[1] = true;
                           ShaderLogger.info("shadowHardwareFiltering1");
                        } else if (var11.Ы("shadowtex0Mipmap", "shadowtexMipmap", true)) {
                           shadowDepthMipmaps[0] = true;
                           ShaderLogger.info("shadowtex0Mipmap");
                        } else if (var11.ж("shadowtex1Mipmap", true)) {
                           shadowDepthMipmaps[1] = true;
                           ShaderLogger.info("shadowtex1Mipmap");
                        } else if (var11.Ы("shadowcolor0Mipmap", "shadowColor0Mipmap", true)) {
                           shadowColorMipmaps[0] = true;
                           ShaderLogger.info("shadowcolor0Mipmap");
                        } else if (var11.Ы("shadowcolor1Mipmap", "shadowColor1Mipmap", true)) {
                           shadowColorMipmaps[1] = true;
                           ShaderLogger.info("shadowcolor1Mipmap");
                        } else if (var11.Ы("shadowtex0Nearest", "shadowtexNearest", "shadow0MinMagNearest", true)) {
                           shadowDepthNearest[0] = true;
                           ShaderLogger.info("shadowtex0Nearest");
                        } else if (var11.Ы("shadowtex1Nearest", "shadow1MinMagNearest", true)) {
                           shadowDepthNearest[1] = true;
                           ShaderLogger.info("shadowtex1Nearest");
                        } else if (var11.Ы("shadowcolor0Nearest", "shadowColor0Nearest", "shadowColor0MinMagNearest", true)) {
                           shadowColorNearest[0] = true;
                           ShaderLogger.info("shadowcolor0Nearest");
                        } else if (var11.Ы("shadowcolor1Nearest", "shadowColor1Nearest", "shadowColor1MinMagNearest", true)) {
                           shadowColorNearest[1] = true;
                           ShaderLogger.info("shadowcolor1Nearest");
                        } else if (var11.l("wetnessHalflife") || var11.ф("WETNESSHL")) {
                           shadowDistance = var11.НР();
                           ShaderLogger.info("Wetness halflife: " + shadowDistance);
                        } else if (var11.l("drynessHalflife") || var11.ф("DRYNESSHL")) {
                           shadowFov = var11.НР();
                           ShaderLogger.info("Dryness halflife: " + shadowFov);
                        } else if (var11.l("eyeBrightnessHalflife")) {
                           eyeBrightnessHalflife = var11.НР();
                           ShaderLogger.info("Eye brightness halflife: " + eyeBrightnessHalflife);
                        } else if (var11.l("centerDepthHalflife")) {
                           centerDepthHalflifeSetting = var11.НР();
                           ShaderLogger.info("Center depth halflife: " + centerDepthHalflifeSetting);
                        } else if (var11.l("sunPathRotation")) {
                           sunPathRotation = var11.НР();
                           ShaderLogger.info("Sun path rotation: " + sunPathRotation);
                        } else if (var11.l("ambientOcclusionLevel")) {
                           ambientOcclusionSetting = Config.clampFloat(var11.НР(), 0.0F, 1.0F);
                           ShaderLogger.info("AO Level: " + ambientOcclusionSetting);
                        } else if (var11.7("superSamplingLevel")) {
                           int var20 = var11.Не();
                           if (var20 > 1) {
                              ShaderLogger.info("Super sampling level: " + var20 + "x");
                              superSamplingLevel = var20;
                           } else {
                              superSamplingLevel = 1;
                           }
                        } else if (var11.7("noiseTextureResolution")) {
                           noiseTextureResolutionValue = var11.Не();
                           noiseTextureEnabled = true;
                           ShaderLogger.info("Noise texture enabled");
                           ShaderLogger.info("Noise texture resolution: " + noiseTextureResolutionValue);
                        } else if (var11.к("Format")) {
                           String var21 = StringUtil.removeSuffix(var11.а(), "Format");
                           String var32 = var11.7();
                           int var14 = getColorBufferIndex(var32);
                           if (var14 != 0) {
                              int var15 = getColorBufferIndexByName(var21);
                              if (var15 >= 0) {
                                 colorBufferFormats[var15] = var14;
                                 ShaderLogger.infof("%s format: %s", var21, var32);
                              }

                              int var16 = IЭ.ь(var21);
                              if (var16 >= 0) {
                                 shadowColorBufferFormats[var16] = var14;
                                 ShaderLogger.infof("%s format: %s", var21, var32);
                              }
                           }
                        } else if (var11.ъ("Clear", false)) {
                           if (var0.getRenderType().еП()) {
                              String var22 = StringUtil.removeSuffix(var11.а(), "Clear");
                              int var33 = getColorBufferIndexByName(var22);
                              if (var33 >= 0) {
                                 colorBufferClearFlags[var33] = false;
                                 ShaderLogger.infof("%s clear disabled", var22);
                              }

                              int var38 = IЭ.ь(var22);
                              if (var38 >= 0) {
                                 shadowColorBufferClearFlags[var38] = false;
                                 ShaderLogger.infof("%s clear disabled", var22);
                              }
                           }
                        } else if (var11.9("ClearColor")) {
                           if (var0.getRenderType().еП()) {
                              String var23 = StringUtil.removeSuffix(var11.а(), "ClearColor");
                              ъХ var34 = var11.Ы();
                              if (var34 != null) {
                                 int var39 = getColorBufferIndexByName(var23);
                                 if (var39 >= 0) {
                                    colorBufferClearColors[var39] = var34;
                                    ShaderLogger.infof("%s clear color: %s %s %s %s", var23, var34.getX(), var34.getY(), var34.getZ(), var34.getW());
                                 }

                                 int var42 = IЭ.ь(var23);
                                 if (var42 >= 0) {
                                    shadowColorBufferClearColors[var42] = var34;
                                    ShaderLogger.infof("%s clear color: %s %s %s %s", var23, var34.getX(), var34.getY(), var34.getZ(), var34.getW());
                                 }
                              } else {
                                 ShaderLogger.warn("Invalid color value: " + var11.7());
                              }
                           }
                        } else if (var11.А("GAUX4FORMAT", "RGBA32F")) {
                           colorBufferFormats[7] = 34836;
                           ShaderLogger.info("gaux4 format : RGB32AF");
                        } else if (var11.А("GAUX4FORMAT", "RGB32F")) {
                           colorBufferFormats[7] = 34837;
                           ShaderLogger.info("gaux4 format : RGB32F");
                        } else if (var11.А("GAUX4FORMAT", "RGB16")) {
                           colorBufferFormats[7] = 32852;
                           ShaderLogger.info("gaux4 format : RGB16");
                        } else if (var11.ъ("MipmapEnabled", true)) {
                           if (var0.getRenderType().еП()) {
                              String var24 = StringUtil.removeSuffix(var11.а(), "MipmapEnabled");
                              int var35 = getColorBufferIndexByName(var24);
                              if (var35 >= 0) {
                                 int var40 = var0.getId();
                                 var40 |= 1 << var35;
                                 var0.setId(var40);
                                 ShaderLogger.infof("%s mipmap enabled", var24);
                              }
                           }
                        } else if (var11.ф("DRAWBUFFERS")) {
                           String var25 = var11.7();
                           String[] var36 = IЭ.ю(var25);
                           if (var36 != null) {
                              var0.setNames(var36);
                           } else {
                              ShaderLogger.warn("Invalid draw buffers: " + var25);
                           }
                        } else if (var11.ф("RENDERTARGETS")) {
                           String var26 = var11.7();
                           String[] var37 = IЭ.л(var26);
                           if (var37 != null) {
                              var0.setNames(var37);
                           } else {
                              ShaderLogger.warn("Invalid render targets: " + var26);
                           }
                        }
                     }
                  }
               }
            }

            String var18 = var6.toString();
            if (debugSave) {
               writeDebugFile(var1, var18);
            }

            ARBShaderObjects.glShaderSourceARB(var3, var18);
            ARBShaderObjects.glCompileShaderARB(var3);
            if (GL43.glGetShaderi(var3, 35713) != 1) {
               ShaderLogger.error("Error compiling fragment shader: " + var1);
            }

            printShaderInfoLog(var3, var1, var5);
            return var3;
         }
      }
   }

   public static void endBlockEntities() {
      if (isGbuffersAvailable()) {
         fogColorMultiplier = 0.5F;
         colorBlue = 0.6F;
         colorGreen = 0.8F;
      } else {
         fogColorMultiplier = 1.0F;
         colorBlue = 1.0F;
         colorGreen = 1.0F;
      }
   }

   public static void renderShadow() {
      if (enableShadow) {
         setShadowModelViewMatrix();
         beginShadow();
         shadowFramebuffer.Бы();
         shadowFramebuffer.ть(true);
      }
   }

   private static OptiFineOption[] method7075() {
      String[] var0 = programTree.method3215();
      Properties var1 = loadPackProperties(shaderPack);
      OptiFineOption[] var2 = ShaderPackParser.loadShaderOptions(shaderPack, var0, worldIdList);

      for (int var3 = 0; var3 < var2.length; var3++) {
         OptiFineOption var4 = var2[var3];
         String var5 = var1.getProperty(var4.getName());
         if (var5 != null) {
            var4.resetToDefault();
            if (!var4.setValue(var5)) {
               Config.warn("[Shaders] Invalid value, option: " + var4.getName() + ", value: " + var5);
            }
         }
      }

      return var2;
   }

   private static ByteBuffer allocByteBuffer(int var0) {
      ByteBuffer var1 = uniformByteBuffer;
      int var2 = var1.limit();
      ((Buffer)var1).position(var2).limit(var2 + var0);
      return var1.slice();
   }

   public static void logIntBuffer(String var0, IntBuffer var1) {
      StringBuilder var2 = new StringBuilder(128);
      var2.append(var0).append(" [pos ").append(var1.position()).append(" lim ").append(var1.limit()).append(" cap ").append(var1.capacity()).append(" :");
      int var3 = var1.limit();

      for (int var4 = 0; var4 < var3; var4++) {
         var2.append(" ").append(var1.get(var4));
      }

      var2.append("]");
      ShaderLogger.info(var2.toString());
   }

   public static void setupShadowFramebuffer() {
      if (field_Z2) {
         updateProgramUniforms(programGbuffersBeaconbeam);
         setRenderStage(ЧУ.ENTITIES);
      }
   }

   private static void setupGlslProgram(ModelElement var0, String var1, String var2, String var3) {
      method4936("pre setupProgram");
      hasVelocity = false;
      field_Z8 = false;
      hasMidBlock = false;
      hasGeometryShader = false;
      hasExtGeometryShader = false;
      int var4 = method6920(var0, var1);
      int var5 = getUniformLocation(var0, var2);
      int var6 = compileVertexShader(var0, var3);
      method4936("create");
      if (var4 != 0 || var5 != 0 || var6 != 0) {
         int var7 = ARBShaderObjects.glCreateProgramObjectARB();
         method4936("create");
         if (var4 != 0) {
            ARBShaderObjects.glAttachObjectARB(var7, var4);
            method4936("attach");
         }

         if (var5 != 0) {
            ARBShaderObjects.glAttachObjectARB(var7, var5);
            method4936("attach");
            if (hasCenterDepthSmooth) {
               ARBGeometryShader4.glProgramParameteriARB(var7, 36315, 4);
               ARBGeometryShader4.glProgramParameteriARB(var7, 36316, 5);
               ARBGeometryShader4.glProgramParameteriARB(var7, 36314, geometryOutputCount);
               method4936("arbGeometryShader4");
            }

            if (useBindImageTextures) {
               EXTGeometryShader4.glProgramParameteriEXT(var7, 36315, 4);
               EXTGeometryShader4.glProgramParameteriEXT(var7, 36316, 5);
               EXTGeometryShader4.glProgramParameteriEXT(var7, 36314, geometryOutputCount);
               method4936("extGeometryShader4");
            }

            hasGeometryOutput = true;
         }

         if (var6 != 0) {
            ARBShaderObjects.glAttachObjectARB(var7, var6);
            method4936("attach");
         }

         if (hasVelocity) {
            ARBVertexShader.glBindAttribLocationARB(var7, entityAttribLocation, "mc_Entity");
            method4936("mc_Entity");
         }

         if (field_Z8) {
            ARBVertexShader.glBindAttribLocationARB(var7, field_I4, "mc_midTexCoord");
            method4936("mc_midTexCoord");
         }

         if (hasMidBlock) {
            ARBVertexShader.glBindAttribLocationARB(var7, midTexCoordAttribLocation, "at_tangent");
            method4936("at_tangent");
         }

         if (hasGeometryShader) {
            ARBVertexShader.glBindAttribLocationARB(var7, tangentAttribLocation, "at_velocity");
            method4936("at_velocity");
         }

         if (hasExtGeometryShader) {
            ARBVertexShader.glBindAttribLocationARB(var7, velocityAttribLocation, "at_midBlock");
            method4936("at_midBlock");
         }

         ARBShaderObjects.glLinkProgramARB(var7);
         if (GL43.glGetProgrami(var7, 35714) != 1) {
            ShaderLogger.error("Error linking program: " + var7 + " (" + var0.getName() + ")");
         }

         checkGlError(var7, var0.getName());
         if (var4 != 0) {
            ARBShaderObjects.glDetachObjectARB(var7, var4);
            ARBShaderObjects.glDeleteObjectARB(var4);
         }

         if (var5 != 0) {
            ARBShaderObjects.glDetachObjectARB(var7, var5);
            ARBShaderObjects.glDeleteObjectARB(var5);
         }

         if (var6 != 0) {
            ARBShaderObjects.glDetachObjectARB(var7, var6);
            ARBShaderObjects.glDeleteObjectARB(var6);
         }

         var0.setRefId(var7);
         var0.setRealId(var7);
         updateProgramUniforms(var0);
         ARBShaderObjects.glValidateProgramARB(var7);
         updateProgramUniforms(programShadow);
         checkGlError(var7, var0.getName());
         int var8 = GL43.glGetProgrami(var7, 35715);
         if (var8 != 1) {
            String var9 = "\"";
            printError("[Shaders] Error: Invalid program " + var9 + var0.getName() + var9);
            ARBShaderObjects.glDeleteObjectARB(var7);
            boolean var10 = false;
            var0.clearArrays();
         }
      }
   }

   public static boolean isShadowColor0Mipmap() {
      if (!settingOldLighting.isDefault()) {
         return settingOldLighting.isEnabled();
      } else {
         return !settingDynamicHandLight.isDefault() ? settingDynamicHandLight.isEnabled() : true;
      }
   }

   public static void restoreBlend() {
      if (field_Z2) {
         method4936("beginBlockEntities");
         updateProgramUniforms(programGbuffersDamagedBlock);
         setRenderStage(ЧУ.BLOCK_ENTITIES);
      }
   }

   public static void endEntities() {
      if (field_Z2) {
         method4936("endBlockEntities");
         method1235((ев)null);
         updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
         TextureDataUtil.bindMultiTexForAbstractTexture(shadersConfigFile.getMultiTexID());
      }
   }

   public static boolean isShadowActive() {
      return shadersLoaded;
   }

   public static void setRenderViewEntity(ЪЮ var0) {
      if (uniformEntityColor2.isActive()) {
         int var1 = Ыл.б(var0);
         int var2 = ShaderEntityIdMapping.getShaderIdForEntity(var1);
         uniformEntityColor2.setInt(var2);
      }
   }

   public static boolean isGbuffersAvailable() {
      if (!settingClouds.isDefault()) {
         return settingClouds.isEnabled();
      } else {
         return !settingOldHandLight.isDefault() ? settingOldHandLight.isEnabled() : true;
      }
   }

   private static void sendChatMessage(String var0) {
      minecraft.ingameGUI.getChatGUI().printChatMessage(new аЖ(var0));
   }

   public static boolean isFinalEnabled() {
      return !settingShadowBlockEntities.isDisabled();
   }

   public static void method1235(ев var0) {
      if (uniformBlockEntityId.isActive()) {
         int var1 = getBlockStateId(var0);
         uniformBlockEntityId.setInt(var1);
      }
   }

   public static void beginTranslucent() {
      updateProgramUniforms(currentProgram);
   }

   public static void initDefaults() {
      isInitialized = false;
      field_Z = false;
      shadersInitialized = false;
      framebufferWidth = 0;
      field_I = 0;
      framebufferHeight = 0;
      field_I2 = 0;
      renderWidth = 0;
      field_Z2 = false;
      isShadowPass = false;
      field_Z3 = false;
      isCompositePass = false;
      isGbuffersPass = false;
      isDeferredPass = false;
      field_Z4 = false;
      isHandPass = false;
      isEntityPass = false;
      sunPosition = new float[4];
      moonPosition = new float[4];
      shadowLightPosition = new float[4];
      upPosition = new float[4];
      lightDirection = new float[4];
      shadowLightDirectionCos = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
      moonDirectionCos = new float[]{0.0F, 100.0F, 0.0F, 0.0F};
      sunDirectionCos = new float[]{0.0F, -100.0F, 0.0F, 0.0F};
      field_F = new float[16];
      clearColor = new ъХ();
      worldDayTime = 0L;
      prevDayTime = 0L;
      dayTimeDelta = 0L;
      rainStrength = 0.0F;
      rainStrengthSmooth = 0.0F;
      shadowAngle = 0.0F;
      moonPhase = 0;
      currentTimeMs = 0L;
      prevTimeMs = 0L;
      frameTimeMs = 0L;
      frameCounter = 0;
      frameTimeSeconds = 0.0F;
      frameTimeCounterSeconds = 0.0F;
      field_I3 = 0;
      cameraViewMode = Ун.FIRST_PERSON;
      viewModeChanged = false;
      wetnessHalflife = 0.0F;
      drynessHalflife = 0.0F;
      shadowDistance = 600.0F;
      shadowFov = 200.0F;
      eyeBrightnessHalflife = 10.0F;
      shadowOrtho = false;
      shadowMapResolution = 0;
      shadowMapResolutionScaled = 0;
      shadowDistanceRenderMul = 0.0F;
      shadowIntervalSize = 0.0F;
      centerDepthHalflife = 0.0F;
      ambientOcclusionLevel = 0.0F;
      centerDepthSmooth = 0.0F;
      centerDepthHalflifeSetting = 1.0F;
      field_Z5 = false;
      superSamplingLevel = 1;
      nightVisionBrightness = 0.0F;
      blindnessStrength = 0.0F;
      isShadowDepth0MipmapEnabled = false;
      isShadowDepth1MipmapEnabled = true;
      currentRenderStage = ЧУ.NONE;
      baseAttribLocation = 11;
      entityAttribLocation = baseAttribLocation + 0;
      field_I4 = baseAttribLocation + 1;
      midTexCoordAttribLocation = baseAttribLocation + 2;
      tangentAttribLocation = baseAttribLocation + 3;
      velocityAttribLocation = baseAttribLocation + 4;
      field_Z6 = false;
      field_Z7 = false;
      hasMcEntity = false;
      hasMidTexCoord = false;
      hasTangent = false;
      hasVelocity = false;
      field_Z8 = false;
      hasMidBlock = false;
      hasGeometryShader = false;
      hasExtGeometryShader = false;
      hasCenterDepthSmooth = false;
      useBindImageTextures = false;
      geometryOutputCount = 3;
      hasGeometryOutput = false;
      field_I5 = 0;
      geometryOutputMode = 0;
      shaderPackOptions = new SettingGroup();
      uniformEntityColor = shaderPackOptions.addBooleanSetting("entityColor");
      uniformEntityColor2 = shaderPackOptions.addFloatSetting("entityId");
      uniformBlockEntityId = shaderPackOptions.addFloatSetting("blockEntityId");
      uniformTexture = shaderPackOptions.addFloatSetting("texture");
      uniformLightmap = shaderPackOptions.addFloatSetting("lightmap");
      uniformNormals = shaderPackOptions.addFloatSetting("normals");
      uniformSpecular = shaderPackOptions.addFloatSetting("specular");
      uniformShadow = shaderPackOptions.addFloatSetting("shadow");
      uniformWatershadow = shaderPackOptions.addFloatSetting("watershadow");
      uniformShadowtex0 = shaderPackOptions.addFloatSetting("shadowtex0");
      uniformShadowtex1 = shaderPackOptions.addFloatSetting("shadowtex1");
      uniformDepthtex0 = shaderPackOptions.addFloatSetting("depthtex0");
      uniformDepthtex1 = shaderPackOptions.addFloatSetting("depthtex1");
      uniformShadowcolor = shaderPackOptions.addFloatSetting("shadowcolor");
      uniformShadowcolor0 = shaderPackOptions.addFloatSetting("shadowcolor0");
      uniformShadowcolor1 = shaderPackOptions.addFloatSetting("shadowcolor1");
      uniformNoisetex = shaderPackOptions.addFloatSetting("noisetex");
      field_Lsg25 = shaderPackOptions.addFloatSetting("gcolor");
      uniformGcolor = shaderPackOptions.addFloatSetting("gdepth");
      uniformGdepth = shaderPackOptions.addFloatSetting("gnormal");
      uniformGnormal = shaderPackOptions.addFloatSetting("composite");
      uniformComposite = shaderPackOptions.addFloatSetting("gaux1");
      field_Lsg252 = shaderPackOptions.addFloatSetting("gaux2");
      uniformGaux1 = shaderPackOptions.addFloatSetting("gaux3");
      field_Lsg253 = shaderPackOptions.addFloatSetting("gaux4");
      uniformGaux2 = shaderPackOptions.addFloatSetting("colortex0");
      field_Lsg254 = shaderPackOptions.addFloatSetting("colortex1");
      uniformGaux3 = shaderPackOptions.addFloatSetting("colortex2");
      uniformGaux4 = shaderPackOptions.addFloatSetting("colortex3");
      uniformColortex0 = shaderPackOptions.addFloatSetting("colortex4");
      field_Lsg255 = shaderPackOptions.addFloatSetting("colortex5");
      uniformColortex6 = shaderPackOptions.addFloatSetting("colortex6");
      uniformColortex7 = shaderPackOptions.addFloatSetting("colortex7");
      uniformGdepthtex = shaderPackOptions.addFloatSetting("gdepthtex");
      uniformDepthtex2 = shaderPackOptions.addFloatSetting("depthtex2");
      uniformColortex8 = shaderPackOptions.addFloatSetting("colortex8");
      field_Lsg256 = shaderPackOptions.addFloatSetting("colortex9");
      uniformColortex9 = shaderPackOptions.addFloatSetting("colortex10");
      uniformColortex10 = shaderPackOptions.addFloatSetting("colortex11");
      uniformColortex11 = shaderPackOptions.addFloatSetting("colortex12");
      uniformColortex12 = shaderPackOptions.addFloatSetting("colortex13");
      field_Lsg257 = shaderPackOptions.addFloatSetting("colortex14");
      uniformColortex13 = shaderPackOptions.addFloatSetting("colortex15");
      uniformColortex14 = shaderPackOptions.addFloatSetting("colorimg0");
      field_Lsg258 = shaderPackOptions.addFloatSetting("colorimg1");
      field_Lsg259 = shaderPackOptions.addFloatSetting("colorimg2");
      uniformColortex15 = shaderPackOptions.addFloatSetting("colorimg3");
      uniformColorimg0 = shaderPackOptions.addFloatSetting("colorimg4");
      uniformColorimg1 = shaderPackOptions.addFloatSetting("colorimg5");
      uniformColorimg2 = shaderPackOptions.addFloatSetting("shadowcolorimg0");
      field_Lsg2510 = shaderPackOptions.addFloatSetting("shadowcolorimg1");
      uniformColorimg3 = shaderPackOptions.addFloatSetting("tex");
      uniformColorimg4 = shaderPackOptions.addFloatSetting("heldItemId");
      uniformColorimg5 = shaderPackOptions.addFloatSetting("heldBlockLightValue");
      uniformShadowcolorimg0 = shaderPackOptions.addFloatSetting("heldItemId2");
      uniformShadowcolorimg1 = shaderPackOptions.addFloatSetting("heldBlockLightValue2");
      uniformFogMode = shaderPackOptions.addFloatSetting("fogMode");
      uniformFogDensity = shaderPackOptions.addDoubleSetting("fogDensity");
      uniformFogColor = shaderPackOptions.addEnumSetting("fogColor");
      uniformSkyColor = shaderPackOptions.addEnumSetting("skyColor");
      uniformWorldTime = shaderPackOptions.addFloatSetting("worldTime");
      uniformWorldDay = shaderPackOptions.addFloatSetting("worldDay");
      uniformMoonPhase = shaderPackOptions.addFloatSetting("moonPhase");
      uniformFrameCounter = shaderPackOptions.addFloatSetting("frameCounter");
      uniformFrameTime = shaderPackOptions.addDoubleSetting("frameTime");
      uniformFrameTimeCounter = shaderPackOptions.addDoubleSetting("frameTimeCounter");
      uniformSunAngle = shaderPackOptions.addDoubleSetting("sunAngle");
      uniformShadowAngle = shaderPackOptions.addDoubleSetting("shadowAngle");
      uniformRainStrength = shaderPackOptions.addDoubleSetting("rainStrength");
      uniformAspectRatio = shaderPackOptions.addDoubleSetting("aspectRatio");
      uniformViewWidth = shaderPackOptions.addDoubleSetting("viewWidth");
      uniformViewHeight = shaderPackOptions.addDoubleSetting("viewHeight");
      uniformNear = shaderPackOptions.addDoubleSetting("near");
      uniformFar = shaderPackOptions.addDoubleSetting("far");
      uniformSunPosition = shaderPackOptions.addEnumSetting("sunPosition");
      uniformMoonPosition = shaderPackOptions.addEnumSetting("moonPosition");
      uniformShadowLightPosition = shaderPackOptions.addEnumSetting("shadowLightPosition");
      uniformUpPosition = shaderPackOptions.addEnumSetting("upPosition");
      uniformPreviousCameraPosition = shaderPackOptions.addEnumSetting("previousCameraPosition");
      uniformCameraPosition = shaderPackOptions.addEnumSetting("cameraPosition");
      uniformGbufferModelView = shaderPackOptions.addStringSetting("gbufferModelView");
      uniformGbufferModelViewInverse = shaderPackOptions.addStringSetting("gbufferModelViewInverse");
      uniformGbufferPreviousProjection = shaderPackOptions.addStringSetting("gbufferPreviousProjection");
      uniformGbufferProjection = shaderPackOptions.addStringSetting("gbufferProjection");
      uniformGbufferProjectionInverse = shaderPackOptions.addStringSetting("gbufferProjectionInverse");
      uniformGbufferPreviousModelView = shaderPackOptions.addStringSetting("gbufferPreviousModelView");
      uniformShadowProjection = shaderPackOptions.addStringSetting("shadowProjection");
      uniformShadowProjectionInverse = shaderPackOptions.addStringSetting("shadowProjectionInverse");
      uniformShadowModelView = shaderPackOptions.addStringSetting("shadowModelView");
      uniformShadowModelViewInverse = shaderPackOptions.addStringSetting("shadowModelViewInverse");
      uniformWetness = shaderPackOptions.addDoubleSetting("wetness");
      uniformEyeAltitude = shaderPackOptions.addDoubleSetting("eyeAltitude");
      uniformEyeBrightness = shaderPackOptions.addIntSetting("eyeBrightness");
      uniformEyeBrightnessSmooth = shaderPackOptions.addIntSetting("eyeBrightnessSmooth");
      uniformTerrainTextureSize = shaderPackOptions.addIntSetting("terrainTextureSize");
      uniformTerrainIconSize = shaderPackOptions.addFloatSetting("terrainIconSize");
      uniformIsEyeInWater = shaderPackOptions.addFloatSetting("isEyeInWater");
      uniformNightVision = shaderPackOptions.addDoubleSetting("nightVision");
      uniformBlindness = shaderPackOptions.addDoubleSetting("blindness");
      uniformScreenBrightness = shaderPackOptions.addDoubleSetting("screenBrightness");
      uniformHideGUI = shaderPackOptions.addFloatSetting("hideGUI");
      field_Lsg = shaderPackOptions.addDoubleSetting("centerDepthSmooth");
      uniformCenterDepthSmooth = shaderPackOptions.addIntSetting("atlasSize");
      uniformAtlasSize = shaderPackOptions.addBooleanSetting("spriteBounds");
      uniformSpriteBounds = shaderPackOptions.addColorSetting("blendFunc");
      uniformBlendFunc = shaderPackOptions.addFloatSetting("instanceId");
      uniformInstanceId = shaderPackOptions.addDoubleSetting("playerMood");
      uniformPlayerMood = shaderPackOptions.addFloatSetting("renderStage");
      hasShadowColorBuffers = false;
      hasDeferred = false;
      field_I6 = 1024;
      usedColorBuffers = 1024;
      usedDepthBuffers = 1024;
      usedShadowColorBuffers = 1024;
      shadowMapFov = 90.0F;
      shadowMapDistance = 160.0F;
      isShadowOrtho = true;
      shadowDistanceRenderMulValue = -1.0F;
      hasShadowDepth = false;
      isSleeping = false;
      isEyeInWater = 0;
      packedLightCoord = 0;
      skyLightCoordSmooth = 0;
      blockLightCoordSmooth = 0;
      usedShadowDepthBuffers = 0;
      usedDrawBuffers = 0;
      usedColorAttachsFlag = false;
      colorBufferFormats = new int[16];
      colorBufferClearFlags = new boolean[16];
      colorBufferClearColors = new ъХ[16];
      defaultClearColor = new ъХ(0.0F, 0.0F, 0.0F, 0.0F);
      whiteClearColor = new ъХ(1.0F, 1.0F, 1.0F, 1.0F);
      shadowColorBufferFormats = new int[2];
      shadowColorBufferClearFlags = new boolean[2];
      shadowColorBufferClearColors = new ъХ[2];
      programTree = new ShaderPassGraph();
      programShadow = programTree.getRootPass();
      programShadowSolid = programTree.addShadowPass("shadow", programShadow);
      programShadowCutout = programTree.addShadowPass("shadow_solid", programShadowSolid);
      programShadowComp = programTree.addShadowPass("shadow_cutout", programShadowSolid);
      programsDeferred = programTree.addCompositePasses("shadowcomp", 16);
      programsComposite = programTree.method2453("prepare", 16);
      programGbuffersBasic = programTree.addGbuffersPass("gbuffers_basic", programShadow);
      programGbuffersTextured = programTree.addGbuffersPass("gbuffers_textured", programGbuffersBasic);
      currentProgram = programTree.addGbuffersPass("gbuffers_textured_lit", programGbuffersTextured);
      programGbuffersTexturedLit = programTree.addGbuffersPass("gbuffers_skybasic", programGbuffersBasic);
      programGbuffersSkybasic = programTree.addGbuffersPass("gbuffers_skytextured", programGbuffersTextured);
      programGbuffersSkytextured = programTree.addGbuffersPass("gbuffers_clouds", programGbuffersTextured);
      programGbuffersClouds = programTree.addGbuffersPass("gbuffers_terrain", currentProgram);
      programGbuffersTerrain = programTree.addGbuffersPass("gbuffers_terrain_solid", programGbuffersClouds);
      programGbuffersTerrainSolid = programTree.addGbuffersPass("gbuffers_terrain_cutout_mip", programGbuffersClouds);
      programGbuffersTerrainCutoutMip = programTree.addGbuffersPass("gbuffers_terrain_cutout", programGbuffersClouds);
      programGbuffersTerrainCutout = programTree.addGbuffersPass("gbuffers_damagedblock", programGbuffersClouds);
      programGbuffersDamagedBlock = programTree.addGbuffersPass("gbuffers_block", programGbuffersClouds);
      field_Lsg2 = programTree.addGbuffersPass("gbuffers_beaconbeam", programGbuffersTextured);
      programGbuffersBlock = programTree.addGbuffersPass("gbuffers_item", currentProgram);
      programGbuffersBeaconbeam = programTree.addGbuffersPass("gbuffers_entities", currentProgram);
      programGbuffersItem = programTree.addGbuffersPass("gbuffers_entities_glowing", programGbuffersBeaconbeam);
      programGbuffersEntities = programTree.addGbuffersPass("gbuffers_armor_glint", programGbuffersTextured);
      field_Lsg3 = programTree.addGbuffersPass("gbuffers_spidereyes", programGbuffersTextured);
      programGbuffersEntitiesGlowing = programTree.addGbuffersPass("gbuffers_hand", currentProgram);
      field_Lsg4 = programTree.addGbuffersPass("gbuffers_weather", currentProgram);
      programGbuffersArmorGlint = programTree.addDeferredPass("deferred_pre");
      programsAll = programTree.addDeferredPasses("deferred", 16);
      field_Lsg5 = programsAll[0];
      programGbuffersSpidereyes = programTree.addGbuffersPass("gbuffers_water", programGbuffersClouds);
      programGbuffersHand = programTree.addGbuffersPass("gbuffers_hand_water", programGbuffersEntitiesGlowing);
      programGbuffersWeather = programTree.addDeferredPass("composite_pre");
      programsDeferredAll = programTree.addGbuffersPasses("composite", 16);
      field_Lsg6 = programsDeferredAll[0];
      programGbuffersWater = programTree.addCompositePass("final");
      usedColorAttachments = programTree.getPassCount();
      programsPrepare = programTree.getAllPasses();
      programGbuffersHandWater = programShadow;
      usedShadowColorAttachments = 0;
      noiseTexture = new ProgramStack();
      enableNoiseTexture = false;
      enableAntialiasing = false;
      enableShadow = false;
      shaderProperties = null;
      optionProperties = null;
      shadersConfigFile = null;
      shadowHardwareFiltering = new boolean[2];
      shadowDepthMipmaps = new boolean[2];
      shadowDepthNearest = new boolean[2];
      shadowColorMipmaps = new boolean[2];
      shadowColorNearest = new boolean[2];
      oldLightingEnabled = false;
      oldHandLightEnabled = false;
      texelSizeX = 0.125F;
      shadowResolutionMultiplier = 1.0F;
      shadowResolutionScale = 1.0F;
      oldLightingMode = 0;
      shadowTerrainMode = 0;
      shadowTranslucentMode = 0;
      shadowEntitiesMode = 0;
      renderWidth2 = 0;
      renderHeight2 = 0;
      oldLightingSettingEnabled = true;
      oldHandLightSettingEnabled = true;
      enableFrustumCulling = true;
      settingClouds = new TriStateSetting("oldLighting", "Classic Lighting", 0);
      settingOldLighting = new TriStateSetting("oldHandLight", "Old Hand Light", 0);
      shaderPackTextureFilterMin = 0;
      textureFilterMinNames = new String[]{"Nearest", "Nearest-Nearest", "Nearest-Linear"};
      textureFilterMagNames = new String[]{"Nearest", "Linear"};
      textureFilterMinValues = new int[]{9728, 9984, 9986};
      textureFilterMagValues = new int[]{9728, 9729};
      shaderPack = null;
      shadersLoaded = false;
      shaderPacksDir = new File(西ж.getInstance().gameDir, "shaderpacks");
      shaderOptionsFile = new File(西ж.getInstance().gameDir, "optionsshaders.txt");
      shaderOptions = null;
      cachedWorldIds = null;
      customTextures = null;
      programConfigMap = null;
      translationMap = new HashMap();
      cloudsSetting = new GraphicsQualityOption("clouds", "Clouds", 0);
      settingOldHandLight = new TriStateSetting("oldLighting", "Classic Lighting", 0);
      settingDynamicHandLight = new TriStateSetting("oldHandLight", "Old Hand Light", 0);
      settingShadowTerrain = new TriStateSetting("dynamicHandLight", "Dynamic Hand Light", 0);
      settingShadowTranslucent = new TriStateSetting("shadowTerrain", "Shadow Terrain", 0);
      settingShadowEntities = new TriStateSetting("shadowTranslucent", "Shadow Translucent", 0);
      settingShadowBlockEntities = new TriStateSetting("shadowEntities", "Shadow Entities", 0);
      settingUnderwaterOverlay = new TriStateSetting("shadowBlockEntities", "Shadow Block Entities", 0);
      settingSun = new TriStateSetting("underwaterOverlay", "Underwater Overlay", 0);
      settingMoon = new TriStateSetting("sun", "Sun", 0);
      settingVignette = new TriStateSetting("moon", "Moon", 0);
      settingBackFaceSolid = new TriStateSetting("vignette", "Vignette", 0);
      settingBackFaceCutout = new TriStateSetting("backFace.solid", "Back-face Solid", 0);
      settingBackFaceCutoutMipped = new TriStateSetting("backFace.cutout", "Back-face Cutout", 0);
      settingBackFaceTranslucent = new TriStateSetting("backFace.cutoutMipped", "Back-face Cutout Mipped", 0);
      field_Lsgl = new TriStateSetting("backFace.translucent", "Back-face Translucent", 0);
      settingRainDepth = new TriStateSetting("rain.depth", "Rain Depth", 0);
      settingBeaconBeamDepth = new TriStateSetting("beacon.beam.depth", "Rain Depth", 0);
      settingSeparateAo = new TriStateSetting("separateAo", "Separate AO", 0);
      settingFrustumCulling = new TriStateSetting("frustum.culling", "Frustum Culling", 0);
      langMap = new HashMap();
      currentWorld = null;
      worldIdList = new ArrayList();
      gbuffersCustomTextures = null;
      compositeCustomTextures = null;
      deferredCustomTextures = null;
      shadowcompCustomTextures = null;
      prepareCustomTextures = null;
      noiseTexturePath = null;
      renderTargetBuffers = new ScaledDimension[16];
      noiseTextureObj = null;
      debugSave = System.getProperty("shaders.debug.save", "false").equals("true");
      fogColorMultiplier = 0.5F;
      colorBlue = 0.6F;
      colorGreen = 0.8F;
      ambientOcclusionSetting = -1.0F;
      sunPathRotation = 0.0F;
      shadowIntervalSetting = 0.0F;
      fogMode = 0;
      fogDensity = 0.0F;
      shadowIntervalSizeSetting = 2.0F;
      noiseTextureResolution = 16;
      shadowResolutionArray = new int[2];
      noiseTextureEnabled = false;
      noiseTextureResolutionValue = 256;
      textureUnitsSolid = new int[]{0, 1, 2, 3, 7, 8, 9, 10, 16, 17, 18, 19, 20, 21, 22, 23};
      textureUnitsCutout = new int[]{6, 11, 12};
      textureUnitsCutoutMipped = new int[]{13, 14};
      textureUnitsTranslucent = new int[]{4, 5};
      textureUnitsHand = new int[]{0, 1, 2, 3, 4, 5};
      textureUnitsWeather = new int[]{6, 7};
      uniformByteBufferCapacity = (295 + 8 * usedColorAttachments) * 4;
      uniformByteBuffer = (ByteBuffer)((Buffer)BufferUtils.createByteBuffer(uniformByteBufferCapacity)).limit(0);
      matrixModelView = new float[16];
      matrixProjection = new float[16];
      matrixInverseModelView = new float[16];
      matrixInverseProjection = new float[16];
      field_F2 = new float[16];
      matrixShadowModelView = new float[16];
      field_F3 = new float[16];
      matrixShadowProjection = new float[16];
      floatBufGbufferProjection = allocFloatBuffer(16);
      floatBufGbufferModelView = allocFloatBuffer(16);
      floatBufGbufferPreviousProjection = allocFloatBuffer(16);
      floatBufGbufferProjectionInverse = allocFloatBuffer(16);
      floatBufGbufferPreviousModelView = allocFloatBuffer(16);
      floatBufShadowProjection = allocFloatBuffer(16);
      floatBufShadowProjectionInverse = allocFloatBuffer(16);
      floatBufShadowModelView = allocFloatBuffer(16);
      floatBufShadowModelViewInverse = allocFloatBuffer(16);
      floatBufGbufferModelViewInverse = allocFloatBuffer(16);
      floatBufCurrent0 = allocFloatBuffer(16);
      floatBufCurrent1 = allocFloatBuffer(16);
      dfbDrawBuffers = new DrawBuffersMap("dfbDrawBuffers", 16, 8);
      sfbDrawBuffers = new DrawBuffersMap("sfbDrawBuffers", 16, 8);
      drawBuffersNone = new DrawBuffersMap("drawBuffersNone", 16, 8).limit(0);
      singleDrawBuffers = createSingleDrawBuffers(16);
      internalFormatNames = new String[]{
         "R8",
         "RG8",
         "RGB8",
         "RGBA8",
         "R8_SNORM",
         "RG8_SNORM",
         "RGB8_SNORM",
         "RGBA8_SNORM",
         "R8I",
         "RG8I",
         "RGB8I",
         "RGBA8I",
         "R8UI",
         "RG8UI",
         "RGB8UI",
         "RGBA8UI",
         "R16",
         "RG16",
         "RGB16",
         "RGBA16",
         "R16_SNORM",
         "RG16_SNORM",
         "RGB16_SNORM",
         "RGBA16_SNORM",
         "R16F",
         "RG16F",
         "RGB16F",
         "RGBA16F",
         "R16I",
         "RG16I",
         "RGB16I",
         "RGBA16I",
         "R16UI",
         "RG16UI",
         "RGB16UI",
         "RGBA16UI",
         "R32F",
         "RG32F",
         "RGB32F",
         "RGBA32F",
         "R32I",
         "RG32I",
         "RGB32I",
         "RGBA32I",
         "R32UI",
         "RG32UI",
         "RGB32UI",
         "RGBA32UI",
         "R3_G3_B2",
         "RGB5_A1",
         "RGB10_A2",
         "R11F_G11F_B10F",
         "RGB9_E5"
      };
      field_I7 = new int[]{
         33321,
         33323,
         32849,
         32856,
         36756,
         36757,
         36758,
         36759,
         33329,
         33335,
         36239,
         36238,
         33330,
         33336,
         36221,
         36220,
         33322,
         33324,
         32852,
         32859,
         36760,
         36761,
         36762,
         36763,
         33325,
         33327,
         34843,
         34842,
         33331,
         33337,
         36233,
         36232,
         33332,
         33338,
         36215,
         36214,
         33326,
         33328,
         34837,
         34836,
         33333,
         33339,
         36227,
         36226,
         33334,
         33340,
         36209,
         36208,
         10768,
         32855,
         32857,
         35898,
         35901
      };
      blockNamePattern = Pattern.compile("\\s*([\\w:]+)\\s*=\\s*([-]?\\d+)\\s*");
      internalFormatValues = new int[32];
      renderTargetStackTop = 0;
   }

   private ShadersRender() {
   }

   public static void setRenderStage(ЧУ var0) {
      if (shadersLoaded) {
         currentRenderStage = var0;
         uniformPlayerMood.setInt(var0.ordinal());
      }
   }

   private static boolean checkGlError(int var0, String var1) {
      IntBuffer var2 = BufferUtils.createIntBuffer(1);
      ARBShaderObjects.glGetObjectParameterivARB(var0, 35716, var2);
      int var3 = var2.get();
      if (var3 > 1) {
         ByteBuffer var4 = BufferUtils.createByteBuffer(var3);
         ((Buffer)var2).flip();
         ARBShaderObjects.glGetInfoLogARB(var0, var2, var4);
         byte[] var5 = new byte[var3];
         var4.get(var5);
         if (var5[var3 - 1] == 0) {
            var5[var3 - 1] = 10;
         }

         String var6 = new String(var5, StandardCharsets.US_ASCII);
         var6 = StringUtil.trim(var6, " \n\r\t");
         ShaderLogger.info("Info log: " + var1 + "\n" + var6);
         return false;
      } else {
         return true;
      }
   }

   private static void saveShaderOptions(OptiFineOption[] var0, ResourcePackAccessor var1) {
      诶ы var2 = new 诶ы();
      if (shaderOptions != null) {
         for (int var3 = 0; var3 < var0.length; var3++) {
            OptiFineOption var4 = var0[var3];
            if (var4.isModified() && var4.isEnabled()) {
               var2.setProperty(var4.getName(), var4.getCurrentValue());
            }
         }
      }

      savePropertiesToPack(var1, var2);
   }

   private static void setUniformMatrix(UniformMatrix4fv var0, boolean var1, FloatBuffer var2) {
      var0.set(var1, var2);
   }

   public static void setShadowModelViewMatrix() {
      renderDeferredPasses(programsComposite, false, prepareCustomTextures);
   }

   public static void beginRainSnow() {
      if (!isGbuffersPass) {
         GlStateManager.enableScissor();
         GlStateManager.disableStencilTest();
         GlStateManager.blendFunc(770, 771);
         GlStateManager.enableAlphaTestState();
         updateProgramUniforms(field_Lsg4);
         setRenderStage(ЧУ.RAIN_SNOW);
      }
   }

   private static int getColorBufferIndex(String var0) {
      var0 = var0.trim();

      for (int var1 = 0; var1 < internalFormatNames.length; var1++) {
         String var2 = internalFormatNames[var1];
         if (var0.equals(var2)) {
            return field_I7[var1];
         }
      }

      return 0;
   }

   public static void endCompositePass() {
      renderCompositePass(mainFramebuffer, programsDeferred, false, shadowcompCustomTextures);
   }

   private static void copyDepthTex1() {
      blockEntityIdMap = new IdentityHashMap(300);
      if (blockEntityIdMap.isEmpty()) {
         for (до var1 : 2У.BLOCK.keySet()) {
            Лм var2 = (Лм)2У.BLOCK.getOrDefault(var1);
            int var3 = 2У.BLOCK.getId(var2);
            blockEntityIdMap.put(var2, var3);
         }
      }

      BufferedReader var8 = null;
      var8 = new BufferedReader(new InputStreamReader(shaderPack.openStream("/mc_Entity_x.txt")));
      String var10;
      if (var8 != null) {
         while ((var10 = var8.readLine()) != null) {
            Matcher var11 = blockNamePattern.matcher(var10);
            if (var11.matches()) {
               String var12 = var11.group(1);
               String var4 = var11.group(2);
               int var5 = Integer.parseInt(var4);
               до var6 = new до(var12);
               if (2У.BLOCK.containsKey(var6)) {
                  Лм var7 = (Лм)2У.BLOCK.getOrDefault(var6);
                  blockEntityIdMap.put(var7, var5);
               } else {
                  ShaderLogger.warnf("Unknown block name %s", var12);
               }
            } else {
               ShaderLogger.warnf("unmatched %s\n", var10);
            }
         }
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private static boolean setupDrawBuffers(Ж西 var0, ModelElement var1) {
      boolean var2 = false;
      Boolean[] var3 = var1.getBoolFlags();

      for (int var4 = 0; var4 < isEyeInWater; var4++) {
         if (Config.unboxBoolean(var3[var4])) {
            var0.шЫ(var4);
            var2 = true;
         }
      }

      return var2;
   }

   private static void setUniformVec3(ShaderUniformVec3 var0, float var1, float var2, float var3) {
      var0.set(var1, var2, var3);
   }

   private static void setShaderOption(рЕ var0, String var1) {
      if (var1 == null) {
         var1 = var0.ЧЮ();
      }

      switch (ShaderEnumOrdinalTable.SHADER_OPTION_ORDINALS[var0.ordinal()]) {
         case 1:
            shaderPackTextureFilterMin = Config.parseInt(var1, 0);
            break;
         case 2:
            oldHandLightSettingEnabled = Config.method2341(var1, true);
            break;
         case 3:
            enableFrustumCulling = Config.method2341(var1, true);
            break;
         case 4:
            shadowResolutionMultiplier = Config.parseFloat(var1, 1.0F);
            break;
         case 5:
            shadowResolutionScale = Config.parseFloat(var1, 1.0F);
            break;
         case 6:
            texelSizeX = Config.parseFloat(var1, 0.125F);
            break;
         case 7:
            oldHandLightEnabled = Config.method2341(var1, true);
            break;
         case 8:
            settingOldLighting.setByName(var1);
            break;
         case 9:
            settingClouds.setByName(var1);
            break;
         case 10:
            field_String = var1;
            break;
         case 11:
            oldLightingEnabled = Config.method2341(var1, true);
            break;
         case 12:
            oldLightingSettingEnabled = Config.method2341(var1, true);
            break;
         case 13:
            oldLightingMode = Config.parseInt(var1, 0);
            break;
         case 14:
            shadowTerrainMode = Config.parseInt(var1, 0);
            break;
         case 15:
            shadowTranslucentMode = Config.parseInt(var1, 0);
            break;
         case 16:
            shadowEntitiesMode = Config.parseInt(var1, 0);
            break;
         case 17:
            shadowEntitiesMode = Config.parseInt(var1, 0);
            break;
         case 18:
            shadowEntitiesMode = Config.parseInt(var1, 0);
            break;
         default:
            throw new IllegalArgumentException("Unknown option: " + var0);
      }
   }

   private static void renderDeferredPre() {
      if (!isGbuffersPass) {
         renderDeferredPasses(programsAll, false, deferredCustomTextures);
      }
   }

   public static void updateProgramUniforms(ModelElement var0) {
      method4936("pre-useProgram");
      if (isGbuffersPass) {
         var0 = programShadowSolid;
      } else if (isDeferredPass) {
         var0 = programGbuffersItem;
      }

      if (programGbuffersHandWater != var0) {
         resetShaderState();
         swapBlendState(programGbuffersHandWater, var0);
         if (debugKhrPushGroup && debugGroupPushed) {
            KHRDebug.glPopDebugGroup();
         }

         programGbuffersHandWater = var0;
         if (debugKhrPushGroup) {
            KHRDebug.glPushDebugGroup(33354, 0, programGbuffersHandWater.getRealName());
            debugGroupPushed = true;
         }

         int var1 = var0.getRefId();
         usedShadowColorAttachments = var1;
         ARBShaderObjects.glUseProgramObjectARB(var1);
         if (method4936("useProgram") != 0) {
            var0.setRefId(0);
            var1 = var0.getRefId();
            usedShadowColorAttachments = var1;
            ARBShaderObjects.glUseProgramObjectARB(var1);
         }

         shaderPackOptions.setKeyAll(var1);
         if (noiseTextureObj != null) {
            noiseTextureObj.82(var1);
         }

         if (var1 != 0) {
            DrawBuffersMap var2 = var0.getDefaultGeometry();
            if (isCompositePass) {
               уР.ц(var2);
            }

            loadRenderPassProperties(var0.getRenderType());
            beginHardEntities();
            method4936("end useProgram");
         }
      }
   }

   private static int getSettingUniformLocation(AnimationEntry2 var0, String var1) {
      InputStream var2 = shaderPack.openStream(var1);
      if (var2 == null) {
         return 0;
      } else {
         int var3 = ARBShaderObjects.glCreateShaderObjectARB(37305);
         if (var3 == 0) {
            return 0;
         } else {
            OptiFineOption[] var4 = method3412(shaderOptions);
            ArrayList var5 = new ArrayList();
            эю var6 = new эю();
            if (var6 != null) {
               эю var7 = эю.1(new InputStreamReader(var2));
               var7 = ShaderPackParser.processIncludes(var7, var1, shaderPack, 0, var5, 0);
               ЯЪ var8 = new ЯЪ();

               for (String var10 : var7) {
                  var10 = applyOptionAliases(var10, var4);
                  var6.в(var10);
                  if (var8.ММ(var10)) {
                     МЬ var11 = IЭ.Р(var10);
                     if (var11 != null) {
                        if (var11.НП()) {
                           String var12 = var11.а();
                           int var13;
                           if ((var13 = IЭ.Б(var12)) >= 0) {
                              blockLightCoordSmooth = Math.max(blockLightCoordSmooth, var13 + 1);
                           } else if ((var13 = IЭ.ь(var12)) >= 0) {
                              skyLightCoordSmooth = Math.max(skyLightCoordSmooth, var13 + 1);
                           } else if ((var13 = IЭ.诶(var12)) >= 0) {
                              skyLightCoordSmooth = Math.max(skyLightCoordSmooth, var13 + 1);
                              usedColorAttachsFlag = true;
                           } else if ((var13 = IЭ.т(var12)) >= 0) {
                              packedLightCoord = Math.max(packedLightCoord, var13 + 1);
                           } else if ((var13 = IЭ.l(var12)) >= 0) {
                              isEyeInWater = Math.max(isEyeInWater, var13 + 1);
                           } else if ((var13 = IЭ.5(var12)) >= 0) {
                              isEyeInWater = Math.max(isEyeInWater, var13 + 1);
                              usedColorAttachsFlag = true;
                           }
                        } else if (var11.К("in")) {
                           3й var18 = IЭ.Р(var11.7());
                           if (var18 != null) {
                              var0.setPrevNode(var18);
                           } else {
                              ShaderLogger.error("Invalid local size: " + var10);
                           }
                        } else if (var11.Ц("workGroups")) {
                           3й var19 = var11.Ы();
                           if (var19 != null) {
                              var0.setNextNode(var19);
                           } else {
                              ShaderLogger.error("Invalid workGroups: " + var10);
                           }
                        } else if (var11.Ф("workGroupsRender")) {
                           衣х var20 = var11.Ы();
                           if (var20 != null) {
                              var0.setContext(var20);
                           } else {
                              ShaderLogger.error("Invalid workGroupsRender: " + var10);
                           }
                        } else if (var11.ъ("MipmapEnabled", true)) {
                           String var21 = StringUtil.removeSuffix(var11.а(), "MipmapEnabled");
                           int var27 = getColorBufferIndexByName(var21);
                           if (var27 >= 0) {
                              int var14 = var0.getFlag();
                              var14 |= 1 << var27;
                              var0.setFlag(var14);
                              ShaderLogger.infof("%s mipmap enabled", var21);
                           }
                        }
                     }
                  }
               }
            }

            String var16 = var6.toString();
            if (debugSave) {
               writeDebugFile(var1, var16);
            }

            if (var0.getNextNode() == null) {
               ShaderLogger.error("Missing local size: " + var1);
               GL43.glDeleteShader(var3);
               return 0;
            } else {
               ARBShaderObjects.glShaderSourceARB(var3, var16);
               ARBShaderObjects.glCompileShaderARB(var3);
               if (GL43.glGetShaderi(var3, 35713) != 1) {
                  ShaderLogger.error("Error compiling compute shader: " + var1);
               }

               printShaderInfoLog(var3, var1, var5);
               return var3;
            }
         }
      }
   }

   private static FloatBuffer allocFloatBuffer(int var0) {
      ByteBuffer var1 = uniformByteBuffer;
      int var2 = var1.limit();
      ((Buffer)var1).position(var2).limit(var2 + var0 * 4);
      return var1.asFloatBuffer();
   }

   public static void endShadowPass() {
      if (field_Z2 && field_Lsg3.getRefId() != programShadow.getRefId()) {
         updateProgramUniforms(programGbuffersBeaconbeam);
         GlStateManager.disableLogicOp();
      }
   }

   public static boolean isGeometryShaderSupported() {
      return hasGeometryOutput ? glCapabilities.GL_NV_geometry_shader4 : true;
   }

   public static void method1813(boolean var0, boolean var1) {
      mainHandEnabled = var0;
      offHandEnabled = var1;
   }

   public static String getShaderOptionValue(рЕ var0) {
      switch (ShaderEnumOrdinalTable.SHADER_OPTION_ORDINALS[var0.ordinal()]) {
         case 1:
            return Integer.toString(shaderPackTextureFilterMin);
         case 2:
            return Boolean.toString(oldHandLightSettingEnabled);
         case 3:
            return Boolean.toString(enableFrustumCulling);
         case 4:
            return Float.toString(shadowResolutionMultiplier);
         case 5:
            return Float.toString(shadowResolutionScale);
         case 6:
            return Float.toString(texelSizeX);
         case 7:
            return Boolean.toString(oldHandLightEnabled);
         case 8:
            return settingOldLighting.getCurrentInternalValue();
         case 9:
            return settingClouds.getCurrentInternalValue();
         case 10:
            return field_String;
         case 11:
            return Boolean.toString(oldLightingEnabled);
         case 12:
            return Boolean.toString(oldLightingSettingEnabled);
         case 13:
            return Integer.toString(oldLightingMode);
         case 14:
            return Integer.toString(shadowTerrainMode);
         case 15:
            return Integer.toString(shadowTranslucentMode);
         case 16:
            return Integer.toString(shadowEntitiesMode);
         case 17:
            return Integer.toString(shadowEntitiesMode);
         case 18:
            return Integer.toString(shadowEntitiesMode);
         default:
            throw new IllegalArgumentException("Unknown option: " + var0);
      }
   }

   private static void renderDeferredPasses(ModelElement[] var0, boolean var1, С_[] var2) {
      renderCompositePass(shadowFramebuffer, var0, var1, var2);
   }

   public static void method2494() {
      hasDeferred = true;
   }

   public static void method934() {
      if (isShadowPass) {
         updateProgramUniforms(programGbuffersSkybasic);
      } else if (programGbuffersHandWater == programGbuffersBasic) {
         updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
      }
   }

   private static void onEntityAdded(ЪЮ var0) {
      double var1 = Math.abs(cameraX - cameraY);
      double var3 = Math.abs(cameraZ - shadowCameraX);
      double var5 = Math.abs(cameraX);
      double var7 = Math.abs(cameraZ);
      if (var1 > 1000.0 || var3 > 1000.0 || var5 > 1000000.0 || var7 > 1000000.0) {
         method2032(var0);
      }
   }

   public static void endRainSnow() {
      if (field_Z2) {
         updateProgramUniforms(programGbuffersDamagedBlock);
      }
   }

   public static void setupNoiseTexture() {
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
      // 00: getstatic catlavan/render/ShadersRender.isGbuffersPass Z
      // 03: ifne 5f
      // 06: getstatic catlavan/render/ShadersRender.shadowFramebuffer Lsg/Ж西;
      // 09: getstatic catlavan/render/ShadersRender.programGbuffersArmorGlint Lcatlavan/render/ModelElement;
      // 0c: invokestatic catlavan/render/ShadersRender.setupDrawBuffers (Lsg/Ж西;Lcatlavan/render/ModelElement;)Z
      // 0f: istore 0
      // 10: getstatic catlavan/render/ShadersRender.enableNoiseTexture Z
      // 13: ifeq 22
      // 16: ldc_w "pre-render Deferred"
      // 19: invokestatic catlavan/render/ShadersRender.method4936 (Ljava/lang/String;)I
      // 1c: pop
      // 1d: invokestatic catlavan/render/ShadersRender.renderDeferredPre ()V
      // 20: bipush 1
      // 21: istore 0
      // 22: iload 0
      // 23: ifeq 5f
      // 26: invokestatic catlavan/render/ShadersRender.beginShadow ()V
      // 29: getstatic catlavan/render/ShadersRender.shadowFramebuffer Lsg/Ж西;
      // 2c: bipush 1
      // 2d: invokevirtual sg/Ж西.ть (Z)V
      // 30: getstatic catlavan/render/ShadersRender.programGbuffersSpidereyes Lcatlavan/render/ModelElement;
      // 33: invokevirtual catlavan/render/ModelElement.getDefaultGeometry ()Lcatlavan/lib/optifine/DrawBuffersMap;
      // 36: ifnull 42
      // 39: getstatic catlavan/render/ShadersRender.programGbuffersSpidereyes Lcatlavan/render/ModelElement;
      // 3c: invokevirtual catlavan/render/ModelElement.getDefaultGeometry ()Lcatlavan/lib/optifine/DrawBuffersMap;
      // 3f: goto 48
      // 42: getstatic catlavan/render/ShadersRender.shadowFramebuffer Lsg/Ж西;
      // 45: invokevirtual sg/Ж西.п ()Lcatlavan/lib/optifine/DrawBuffersMap;
      // 48: astore 1
      // 49: aload 1
      // 4a: invokestatic sg/уР.ц (Lcatlavan/lib/optifine/DrawBuffersMap;)V
      // 4d: ldc_w 33984
      // 50: invokestatic catlavan/render/GlStateManager.clearDepth (I)V
      // 53: getstatic catlavan/render/ShadersRender.minecraft Lsg/西ж;
      // 56: invokevirtual sg/西ж.getTextureManager ()Lsg/цЩ;
      // 59: getstatic sg/ХЕ.LOCATION_BLOCKS_TEXTURE Lsg/до;
      // 5c: invokevirtual sg/цЩ.bindTexture (Lsg/до;)V
      // 5f: return
   }

   private static void beginUpdateChunks() {
      cleanupCustomTextures(gbuffersCustomTextures);
      cleanupCustomTextures(compositeCustomTextures);
      cleanupCustomTextures(deferredCustomTextures);
      cleanupCustomTextures(shadowcompCustomTextures);
      cleanupCustomTextures(prepareCustomTextures);
      gbuffersCustomTextures = null;
      compositeCustomTextures = null;
      deferredCustomTextures = null;
      shadowcompCustomTextures = null;
      prepareCustomTextures = null;
   }

   public static int getRenderTargetHeight() {
      return internalFormatValues[renderTargetStackTop * 2 + 1];
   }

   public static String getCurrentShaderPackName() {
      if (shaderPack == null) {
         return null;
      } else {
         return shaderPack instanceof NullResourceProvider ? null : shaderPack.getName();
      }
   }

   public static boolean isMoonEnabled() {
      return !settingShadowTerrain.isDefault() ? settingShadowTerrain.isEnabled() : true;
   }

   public static void method7944(MatrixStack var0) {
      Ф8 var1 = var0.peek().getKey();
      Ф8 var2 = new Ф8(var1);
      var2.transpose();
      var2.write(field_F);
      зЫ.п(sunPosition, field_F, moonDirectionCos);
      зЫ.п(moonPosition, field_F, sunDirectionCos);
      System.arraycopy(shadowAngle == rainStrengthSmooth ? sunPosition : moonPosition, 0, shadowLightPosition, 0, 3);
      setUniformVec3(uniformSunPosition, sunPosition[0], sunPosition[1], sunPosition[2]);
      setUniformVec3(uniformMoonPosition, moonPosition[0], moonPosition[1], moonPosition[2]);
      setUniformVec3(uniformShadowLightPosition, shadowLightPosition[0], shadowLightPosition[1], shadowLightPosition[2]);
      if (noiseTextureObj != null) {
         noiseTextureObj.а7();
      }

      method4936("postCelestialRotate");
   }

   private static С_ createColorTexture(int var0, String var1) {
      PropertyValueParser var2 = new PropertyValueParser("Shaders");
      String[] var3 = Config.tokenize(var1, " ");
      ArrayDeque var4 = new ArrayDeque<>(Arrays.asList(var3));
      String var5 = (String)var4.poll();
      Ъ7 var6 = (Ъ7)var2.parseEnum((String)var4.poll(), Ъ7.values(), "texture type");
      if (var6 == null) {
         ShaderLogger.warn("Invalid raw texture type: " + var1);
         return null;
      } else {
         0Ы var7 = (0Ы)var2.parseEnum((String)var4.poll(), 0Ы.values(), "internal format");
         if (var7 == null) {
            ShaderLogger.warn("Invalid raw texture internal format: " + var1);
            return null;
         } else {
            int var8 = 0;
            int var9 = 0;
            int var10 = 0;
            switch (ShaderEnumOrdinalTable.TEXTURE_TYPE_ORDINALS[var6.ordinal()]) {
               case 1:
                  var8 = var2.parseIntDefault((String)var4.poll(), -1);
                  break;
               case 2:
                  var8 = var2.parseIntDefault((String)var4.poll(), -1);
                  var9 = var2.parseIntDefault((String)var4.poll(), -1);
                  break;
               case 3:
                  var8 = var2.parseIntDefault((String)var4.poll(), -1);
                  var9 = var2.parseIntDefault((String)var4.poll(), -1);
                  var10 = var2.parseIntDefault((String)var4.poll(), -1);
                  break;
               case 4:
                  var8 = var2.parseIntDefault((String)var4.poll(), -1);
                  var9 = var2.parseIntDefault((String)var4.poll(), -1);
                  break;
               default:
                  ShaderLogger.warn("Invalid raw texture type: " + var6);
                  return null;
            }

            if (var8 >= 0 && var9 >= 0 && var10 >= 0) {
               ч0 var11 = (ч0)var2.parseEnum((String)var4.poll(), ч0.values(), "pixel format");
               if (var11 == null) {
                  ShaderLogger.warn("Invalid raw texture pixel format: " + var1);
                  return null;
               } else {
                  Щ1 var12 = (Щ1)var2.parseEnum((String)var4.poll(), Щ1.values(), "pixel type");
                  if (var12 == null) {
                     ShaderLogger.warn("Invalid raw texture pixel type: " + var1);
                     return null;
                  } else if (!var4.isEmpty()) {
                     ShaderLogger.warn("Invalid raw texture, too many parameters: " + var1);
                     return null;
                  } else {
                     return createRawTexture(var0, var1, var5, var6, var7, var8, var9, var10, var11, var12);
                  }
               }
            } else {
               ShaderLogger.warn("Invalid raw texture size: " + var1);
               return null;
            }
         }
      }
   }

   private static void applyProgram(ModelElement var0) {
      if (var0.getRenderType().ею()) {
         ScaledDimension var1 = null;
         int var2 = 0;
         int var3 = 0;
         DrawBuffersMap var4 = var0.getDefaultGeometry();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.getLimit(); var5++) {
               int var6 = var4.get(var5);
               int var7 = var6 - 36064;
               if (var7 >= 0 && var7 < renderTargetBuffers.length) {
                  ScaledDimension var8 = renderTargetBuffers[var7];
                  if (var8 != null) {
                     var2++;
                     if (var1 == null) {
                        var1 = var8;
                     }

                     if (var8.equals(var1)) {
                        var3++;
                     }
                  }
               }
            }

            if (var2 != 0) {
               if (var3 != var4.getLimit()) {
                  ShaderLogger.error("Program " + var0.getName() + " draws to buffers with different sizes");
               } else {
                  var0.setTextureId(var1);
               }
            }
         }
      }
   }

   private static int getTextureUnit(Рр var0, String var1) {
      if (var0 == Рр.GBUFFERS) {
         int var2 = IЭ.Р(var1, "colortex", 4, 15);
         if (var2 >= 0) {
            return textureUnitsSolid[var2];
         }

         if (var1.equals("texture")) {
            return 0;
         }

         if (var1.equals("lightmap")) {
            return 1;
         }

         if (var1.equals("normals")) {
            return 2;
         }

         if (var1.equals("specular")) {
            return 3;
         }

         if (var1.equals("shadowtex0") || var1.equals("watershadow")) {
            return 4;
         }

         if (var1.equals("shadow")) {
            return isSleeping ? 5 : 4;
         }

         if (var1.equals("shadowtex1")) {
            return 5;
         }

         if (var1.equals("depthtex0")) {
            return 6;
         }

         if (var1.equals("gaux1")) {
            return 7;
         }

         if (var1.equals("gaux2")) {
            return 8;
         }

         if (var1.equals("gaux3")) {
            return 9;
         }

         if (var1.equals("gaux4")) {
            return 10;
         }

         if (var1.equals("depthtex1")) {
            return 12;
         }

         if (var1.equals("shadowcolor0") || var1.equals("shadowcolor")) {
            return 13;
         }

         if (var1.equals("shadowcolor1")) {
            return 14;
         }

         if (var1.equals("noisetex")) {
            return 15;
         }
      }

      if (var0.еП()) {
         int var3 = IЭ.Р(var1, "colortex", 0, 15);
         if (var3 >= 0) {
            return textureUnitsSolid[var3];
         }

         if (var1.equals("colortex0")) {
            return 0;
         }

         if (var1.equals("gdepth")) {
            return 1;
         }

         if (var1.equals("gnormal")) {
            return 2;
         }

         if (var1.equals("composite")) {
            return 3;
         }

         if (var1.equals("shadowtex0") || var1.equals("watershadow")) {
            return 4;
         }

         if (var1.equals("shadow")) {
            return isSleeping ? 5 : 4;
         }

         if (var1.equals("shadowtex1")) {
            return 5;
         }

         if (var1.equals("depthtex0") || var1.equals("gdepthtex")) {
            return 6;
         }

         if (var1.equals("gaux1")) {
            return 7;
         }

         if (var1.equals("gaux2")) {
            return 8;
         }

         if (var1.equals("gaux3")) {
            return 9;
         }

         if (var1.equals("gaux4")) {
            return 10;
         }

         if (var1.equals("depthtex1")) {
            return 11;
         }

         if (var1.equals("depthtex2")) {
            return 12;
         }

         if (var1.equals("shadowcolor0") || var1.equals("shadowcolor")) {
            return 13;
         }

         if (var1.equals("shadowcolor1")) {
            return 14;
         }

         if (var1.equals("noisetex")) {
            return 15;
         }
      }

      return -1;
   }

   public static void endTranslucent() {
      isShadowDepth0MipmapEnabled = false;
      if (programGbuffersHandWater == currentProgram) {
         updateProgramUniforms(programGbuffersTextured);
      }
   }

   public static boolean shouldRenderClouds(Аж var0) {
      if (var0 == RenderLayerCache.solid) {
         return settingBackFaceCutout.isEnabled();
      } else if (var0 == RenderLayerCache.cutout) {
         return settingBackFaceCutoutMipped.isEnabled();
      } else if (var0 == RenderLayerCache.cutoutMipped) {
         return settingBackFaceTranslucent.isEnabled();
      } else {
         return var0 == RenderLayerCache.translucent ? field_Lsgl.isEnabled() : false;
      }
   }

   public static void pushRenderTarget(int var0, int var1) {
      renderTargetStackTop++;
      internalFormatValues[renderTargetStackTop * 2] = var0 & 65535 | var1 << 16;
      internalFormatValues[renderTargetStackTop * 2 + 1] = 0;
   }

   public static boolean isNoHands() {
      return !renderMainHand && !renderOffHand;
   }

   public static void setShaderPack(String var0) {
      field_String = var0;
      optionProperties.setProperty(рЕ.SHADER_PACK.Ч8(), var0);
      applySkyColor();
   }

   public static boolean isBackFaceEnabled(щ6 var0) {
      if (!shadersLoaded) {
         return true;
      } else {
         method4936("shouldRenderClouds");
         return isGbuffersPass ? oldHandLightEnabled : var0.cloudOption != lз.OFF;
      }
   }

   public static void setMatrixAndColor(MatrixStack var0) {
      method4936("pre endHand");
      getOptionTextIndex("pre endHand");
      var0.pop();
      GL43.glMatrixMode(5889);
      GL43.glPopMatrix();
      GL43.glMatrixMode(5888);
      GL43.glPopMatrix();
      GlStateManager.blendFunc(770, 771);
      method4936("endHand");
   }

   public static void method887(float var0, float var1, float var2, float var3) {
      clearColor.set(var0, var1, var2, 1.0F);
   }

   public static void beginRender(西ж var0, П诶 var1, float var2, long var3) {
      method4936("pre beginRender");
      setWorld(minecraft.world);
      minecraft = var0;
      minecraft.getProfiler().startSection("init");
      gameRenderer = minecraft.gameRenderer;
      if (!field_Z) {
         initGlCapabilities();
      }

      if (minecraft.getMainWindow().getFramebufferWidth() != field_I || minecraft.getMainWindow().getFramebufferHeight() != framebufferHeight) {
         endUpdateChunks();
      }

      if (hasDeferred) {
         method4243();
      }

      frameCounter++;
      if (frameCounter >= 720720) {
         frameCounter = 0;
      }

      currentTimeMs = System.currentTimeMillis();
      if (prevTimeMs == 0L) {
         prevTimeMs = currentTimeMs;
      }

      frameTimeMs = currentTimeMs - prevTimeMs;
      prevTimeMs = currentTimeMs;
      frameTimeSeconds = (float)frameTimeMs / 1000.0F;
      frameTimeCounterSeconds = frameTimeCounterSeconds + frameTimeSeconds;
      frameTimeCounterSeconds %= 3600.0F;
      viewModeChanged = cameraViewMode != minecraft.gameSettings.getPointOfView();
      cameraViewMode = minecraft.gameSettings.getPointOfView();
      GlStateManager.pushMatrix();
      ъФ.О(var1, var0, var2);
      GlStateManager.popMatrix();
      Э诶 var5 = minecraft.world;
      if (var5 != null) {
         worldDayTime = var5.getDayTime();
         dayTimeDelta = (worldDayTime - prevDayTime) % 24000L;
         if (dayTimeDelta < 0L) {
            dayTimeDelta += 24000L;
         }

         prevDayTime = worldDayTime;
         moonPhase = var5.getMoonPhase();
         wetnessHalflife = var5.getRainStrength(var2);
         float var6 = (float)frameTimeMs * 0.01F;
         float var7 = (float)Math.exp(Math.log(0.5) * (double)var6 / (double)(drynessHalflife < wetnessHalflife ? shadowFov : shadowDistance));
         drynessHalflife = drynessHalflife * var7 + wetnessHalflife * (1.0F - var7);
         ЪЮ var8 = var1.getRenderViewEntity();
         if (var8 != null) {
            field_Z9 = var8 instanceof ск && ((ск)var8).isSleeping();
            centerDepthHalflife = (float)var1.getProjectedView().getY();
            shadowMapResolutionScaled = minecraft.getRenderManager().getPackedLight(var8, var2);
            float var9 = (float)frameTimeMs * 0.01F;
            float var10 = (float)Math.exp(Math.log(0.5) * (double)var9 / (double)eyeBrightnessHalflife);
            shadowDistanceRenderMul = shadowDistanceRenderMul * var10 + (float)(shadowMapResolutionScaled & 65535) * (1.0F - var10);
            shadowIntervalSize = shadowIntervalSize * var10 + (float)(shadowMapResolutionScaled >> 16) * (1.0F - var10);
            Сй var11 = var1.getFluidState();
            if (var11.isTagged(оI.WATER)) {
               shadowMapResolution = 1;
            } else if (var11.isTagged(оI.LAVA)) {
               shadowMapResolution = 2;
            } else {
               shadowMapResolution = 0;
            }

            if (var8 instanceof ск) {
               ск var12 = (ск)var8;
               nightVisionBrightness = 0.0F;
               if (var12.isPotionActive(кЕ.NIGHT_VISION)) {
                  Шг var13 = gameRenderer;
                  nightVisionBrightness = Шг.getNightVisionBrightness(var12, var2);
               }

               blindnessStrength = 0.0F;
               if (var12.isPotionActive(кЕ.BLINDNESS)) {
                  int var16 = var12.getActivePotionEffect(кЕ.BLINDNESS).getDuration();
                  blindnessStrength = Config.clampFloat((float)var16 / 20.0F, 0.0F, 1.0F);
               }
            }

            Ды var14 = var5.getSkyColor(var8.getPosition(), var2);
            var14 = CustomColors.getSkyColorNether(var14, var5, var8, var2);
            skyColorR = (float)var14.x;
            skyColorG = (float)var14.y;
            skyColorB = (float)var14.z;
         }
      }

      field_Z2 = true;
      field_Z3 = false;
      isGbuffersPass = false;
      mainHandEnabled = false;
      offHandEnabled = false;
      renderMainHand = false;
      renderOffHand = false;
      shadowFramebuffer.з(9729, 9729);
      beginShadow();
      shadowFramebuffer.тФ(true);
      if (mainFramebuffer != null) {
         mainFramebuffer.тФ(true);
      }

      cameraY = cameraX;
      prevCameraZ = prevCameraX;
      shadowCameraX = cameraZ;
      ((Buffer)floatBufShadowModelViewInverse).position(0);
      ((Buffer)floatBufGbufferProjection).position(0);
      floatBufShadowModelViewInverse.put(floatBufGbufferProjection);
      ((Buffer)floatBufShadowModelViewInverse).position(0);
      ((Buffer)floatBufGbufferProjection).position(0);
      ((Buffer)floatBufGbufferModelViewInverse).position(0);
      ((Buffer)floatBufGbufferPreviousProjection).position(0);
      floatBufGbufferModelViewInverse.put(floatBufGbufferPreviousProjection);
      ((Buffer)floatBufGbufferModelViewInverse).position(0);
      ((Buffer)floatBufGbufferPreviousProjection).position(0);
      method4936("beginRender");
      ъФ.О(gameRenderer, var1, 0, var2, var3);
      minecraft.getProfiler().endSection();
      shadowFramebuffer.ть(true);
      setRenderStage(ЧУ.NONE);
      method4936("end beginRender");
   }

   public static void bindGbuffersTextures() {
      if (field_Z2) {
         TextureDataUtil.releaseMultiTex(shadersConfigFile);
         if (!isGbuffersPass) {
            уР.ц(singleDrawBuffers[0]);
         }
      }
   }

   private static void loadSettingValue(AnimationEntry2 var0, String var1) {
      method4936("pre setupProgram");
      int var2 = getSettingUniformLocation(var0, var1);
      method4936("create");
      if (var2 != 0) {
         int var3 = ARBShaderObjects.glCreateProgramObjectARB();
         method4936("create");
         if (var2 != 0) {
            ARBShaderObjects.glAttachObjectARB(var3, var2);
            method4936("attach");
         }

         ARBShaderObjects.glLinkProgramARB(var3);
         if (GL43.glGetProgrami(var3, 35714) != 1) {
            ShaderLogger.error("Error linking program: " + var3 + " (" + var0.getName() + ")");
         }

         checkGlError(var3, var0.getName());
         if (var2 != 0) {
            ARBShaderObjects.glDetachObjectARB(var3, var2);
            ARBShaderObjects.glDeleteObjectARB(var2);
         }

         var0.setId(var3);
         var0.setFrameCount(var3);
         ARBShaderObjects.glUseProgramObjectARB(var3);
         ARBShaderObjects.glValidateProgramARB(var3);
         ARBShaderObjects.glUseProgramObjectARB(0);
         checkGlError(var3, var0.getName());
         int var4 = GL43.glGetProgrami(var3, 35715);
         if (var4 != 1) {
            String var5 = "\"";
            printError("[Shaders] Error: Invalid program " + var5 + var0.getName() + var5);
            ARBShaderObjects.glDeleteObjectARB(var3);
            boolean var6 = false;
            var0.resetCounters();
         }
      }
   }

   public static void setHandTranslucent(boolean var0) {
      bindImageTextures = true;
      if (var0) {
         setRenderStage(ЧУ.HAND_TRANSLUCENT);
      } else {
         setRenderStage(ЧУ.HAND_SOLID);
      }
   }

   public static void beginWater() {
      isShadowDepth0MipmapEnabled = true;
      if (programGbuffersHandWater == programGbuffersTextured) {
         updateProgramUniforms(currentProgram);
      }
   }

   public static int updateRenderTargetHeight(int var0) {
      internalFormatValues[renderTargetStackTop * 2 + 1] = internalFormatValues[renderTargetStackTop * 2 + 1] & -65536 | var0 & 65535;
      return var0;
   }

   private static void setupMainFramebuffer() {
      if (shadowFramebuffer != null) {
         shadowFramebuffer.Бз();
      }

      boolean[] var0 = ArrayUtil.fillBoolArray(packedLightCoord, true);
      boolean[] var1 = new boolean[packedLightCoord];
      boolean[] var2 = new boolean[isEyeInWater];
      int[] var3 = usedColorAttachsFlag ? textureUnitsHand : null;
      shadowFramebuffer = new Ж西(
         "dfb",
         field_I2,
         renderWidth,
         isEyeInWater,
         packedLightCoord,
         8,
         var0,
         var1,
         var2,
         renderTargetBuffers,
         colorBufferFormats,
         textureUnitsSolid,
         textureUnitsCutout,
         var3,
         dfbDrawBuffers
      );
      shadowFramebuffer.Б西();
   }

   public static int getColorBufferIndexByName(String var0) {
      int var1 = IЭ.Р(var0, "colortex", 0, 15);
      if (var1 >= 0) {
         return var1;
      } else {
         int var2 = IЭ.Р(var0, "colorimg", 0, 15);
         if (var2 >= 0) {
            return var2;
         } else if (var0.equals("gcolor")) {
            return 0;
         } else if (var0.equals("gdepth")) {
            return 1;
         } else if (var0.equals("gnormal")) {
            return 2;
         } else if (var0.equals("composite")) {
            return 3;
         } else if (var0.equals("gaux1")) {
            return 4;
         } else if (var0.equals("gaux2")) {
            return 5;
         } else if (var0.equals("gaux3")) {
            return 6;
         } else {
            return var0.equals("gaux4") ? 7 : -1;
         }
      }
   }

   public static void beginRenderPass(float var0, long var1) {
      if (!isGbuffersPass) {
         shadowFramebuffer.БI();
         GL11.glViewport(0, 0, field_I2, renderWidth);
         уР.ц((DrawBuffersMap)null);
         TextureDataUtil.bindMultiTexForAbstractTexture(shadersConfigFile.getMultiTexID());
         updateProgramUniforms(programGbuffersTextured);
         method4936("end beginRenderPass");
      }
   }

   public static boolean isShaderEnabled() {
      return shadersLoaded;
   }

   public static void loadShaderProperties() {
      if (packedLightCoord >= 2) {
         GlStateManager.clearDepth(33995);
         method4936("pre copy depth");
         GL43.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, field_I2, renderWidth);
         method4936("copy depth");
         GlStateManager.clearDepth(33984);
      }

      TextureDataUtil.bindMultiTexForAbstractTexture(shadersConfigFile.getMultiTexID());
   }

   public static OptiFineOption[] method3412(OptiFineOption[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         OptiFineOption var3 = var0[var2];
         if (var3.isEnabled() && var3.isModified()) {
            var1.add(var3);
         }
      }

      return var1.toArray(new OptiFineOption[var1.size()]);
   }

   private static void endWater() {
      if (!isGeometryShaderSupported()) {
         GL43.glBegin(5);
         GL43.glTexCoord2f(0.0F, 0.0F);
         GL43.glVertex3f(0.0F, 0.0F, 0.0F);
         GL43.glTexCoord2f(1.0F, 0.0F);
         GL43.glVertex3f(1.0F, 0.0F, 0.0F);
         GL43.glTexCoord2f(0.0F, 1.0F);
         GL43.glVertex3f(0.0F, 1.0F, 0.0F);
         GL43.glTexCoord2f(1.0F, 1.0F);
         GL43.glVertex3f(1.0F, 1.0F, 0.0F);
         GL43.glEnd();
      } else {
         GL43.glBegin(7);
         GL43.glTexCoord2f(0.0F, 0.0F);
         GL43.glVertex3f(0.0F, 0.0F, 0.0F);
         GL43.glTexCoord2f(1.0F, 0.0F);
         GL43.glVertex3f(1.0F, 0.0F, 0.0F);
         GL43.glTexCoord2f(1.0F, 1.0F);
         GL43.glVertex3f(1.0F, 1.0F, 0.0F);
         GL43.glTexCoord2f(0.0F, 1.0F);
         GL43.glVertex3f(0.0F, 1.0F, 0.0F);
         GL43.glEnd();
      }
   }

   private static void endUpdateChunks() {
      field_I = minecraft.getMainWindow().getFramebufferWidth();
      framebufferHeight = minecraft.getMainWindow().getFramebufferHeight();
      field_I2 = Math.round((float)field_I * shadowResolutionMultiplier);
      renderWidth = Math.round((float)framebufferHeight * shadowResolutionMultiplier);
      setupMainFramebuffer();
   }

   public static void setFogInt(int var0) {
      GL43.glEnable(var0);
      if (var0 == 3553) {
         method934();
      } else if (var0 == 2912) {
         reloadFog();
      }
   }

   public static boolean isShaderActive() {
      return shadersLoaded;
   }

   public static float getShadowDistanceRender() {
      return shadowDistanceRenderMulValue < 0.0F ? -1.0F : shadowMapDistance * shadowDistanceRenderMulValue;
   }

   public static void popRenderTarget(int var0) {
      renderTargetStackTop++;
      internalFormatValues[renderTargetStackTop * 2] = var0 & 65535;
      internalFormatValues[renderTargetStackTop * 2 + 1] = 0;
   }

   public static void beginGbuffersWater() {
      method4936("beginUpdateChunks1");
      getOptionTextIndex("beginUpdateChunks1");
      if (!isGbuffersPass) {
         updateProgramUniforms(programGbuffersClouds);
      }

      method4936("beginUpdateChunks2");
      getOptionTextIndex("beginUpdateChunks2");
   }

   public static OptiFineOption[] getShaderOptions() {
      return shaderOptions;
   }

   private static void useProgram() {
      if (hasShadowColorBuffers) {
         isGbuffersPass = true;
         if (mainFramebuffer != null) {
            mainFramebuffer.Бз();
         }

         ScaledDimension[] var0 = new ScaledDimension[2];
         int[] var1 = usedColorAttachsFlag ? textureUnitsWeather : null;
         mainFramebuffer = new Ж西(
            "sfb",
            field_I6,
            usedColorBuffers,
            skyLightCoordSmooth,
            blockLightCoordSmooth,
            8,
            shadowDepthNearest,
            shadowHardwareFiltering,
            shadowColorNearest,
            var0,
            shadowColorBufferFormats,
            textureUnitsCutoutMipped,
            textureUnitsTranslucent,
            var1,
            sfbDrawBuffers
         );
         mainFramebuffer.Б西();
         isGbuffersPass = false;
      }
   }

   private static void endHand() {
      cloudsSetting.resetToDefault();
      settingDynamicHandLight.resetToDefault();
      settingShadowTerrain.resetToDefault();
      settingShadowTranslucent.resetToDefault();
      settingShadowEntities.resetToDefault();
      settingShadowBlockEntities.resetToDefault();
      settingUnderwaterOverlay.resetToDefault();
      settingSun.resetToDefault();
      settingMoon.resetToDefault();
      settingVignette.resetToDefault();
      settingBackFaceSolid.resetToDefault();
      settingBackFaceCutout.resetToDefault();
      settingBackFaceCutoutMipped.resetToDefault();
      settingBackFaceTranslucent.resetToDefault();
      field_Lsgl.resetToDefault();
      settingRainDepth.resetToDefault();
      settingBeaconBeamDepth.resetToDefault();
      settingFrustumCulling.resetToDefault();
      ShaderBlockProperties.reset();
      ShaderItemIdMapping.resetMap();
      ShaderEntityIdMapping.resetMap();
      noiseTextureObj = null;

      for (int var0 = 0; var0 < programsPrepare.length; var0++) {
         ModelElement var1 = programsPrepare[var0];
         var1.clearPositionData();
      }

      Arrays.fill(renderTargetBuffers, null);
      if (shaderPack != null) {
         ShaderBlockProperties.loadBlockMappings(shaderPack);
         ShaderItemIdMapping.loadFromShaderProgram(shaderPack);
         ShaderEntityIdMapping.loadFromShaderProgram(shaderPack);
         String var3 = "/shaders/shaders.properties";
         InputStream var4 = shaderPack.openStream(var3);
         if (var4 == null) {
            return;
         }

         var4 = 诶Ч.ь(var4, var3, true);
         诶ы var2 = new 诶ы();
         var2.load(var4);
         var4.close();
         cloudsSetting.loadFromProperties(var2);
         settingDynamicHandLight.loadFromProperties(var2);
         settingShadowTerrain.loadFromProperties(var2);
         settingShadowTranslucent.loadFromProperties(var2);
         settingShadowEntities.loadFromProperties(var2);
         settingShadowBlockEntities.loadFromProperties(var2);
         settingUnderwaterOverlay.loadFromProperties(var2);
         settingSun.loadFromProperties(var2);
         settingMoon.loadFromProperties(var2);
         settingBackFaceSolid.loadFromProperties(var2);
         settingVignette.loadFromProperties(var2);
         settingBackFaceCutout.loadFromProperties(var2);
         settingBackFaceCutoutMipped.loadFromProperties(var2);
         settingBackFaceTranslucent.loadFromProperties(var2);
         field_Lsgl.loadFromProperties(var2);
         settingRainDepth.loadFromProperties(var2);
         settingBeaconBeamDepth.loadFromProperties(var2);
         settingFrustumCulling.loadFromProperties(var2);
         translationMap = ShaderPackParser.parseProgramConditions(var2, shaderOptions);
         gbuffersCustomTextures = readCustomTexturesFromProperties(var2, Рр.GBUFFERS);
         compositeCustomTextures = readCustomTexturesFromProperties(var2, Рр.COMPOSITE);
         deferredCustomTextures = readCustomTexturesFromProperties(var2, Рр.DEFERRED);
         shadowcompCustomTextures = readCustomTexturesFromProperties(var2, Рр.SHADOWCOMP);
         prepareCustomTextures = readCustomTexturesFromProperties(var2, Рр.PREPARE);
         noiseTexturePath = var2.getProperty("texture.noise");
         if (noiseTexturePath != null) {
            noiseTextureEnabled = true;
         }

         noiseTextureObj = ShaderPackParser.parseCustomUniforms(var2);
         ShaderPackParser.applyAlphaTests(var2);
         ShaderPackParser.applyBlendModes(var2);
         ShaderPackParser.applyScaleSettings(var2);
         ShaderPackParser.applyFlipSettings(var2);
         renderTargetBuffers = ShaderPackParser.parseBufferSizes(var2, 16);
      }
   }

   public static void beginGbuffersBlockEntities() {
      method4936("endUpdateChunks1");
      getOptionTextIndex("endUpdateChunks1");
      if (!isGbuffersPass) {
         updateProgramUniforms(programGbuffersClouds);
      }

      method4936("endUpdateChunks2");
      getOptionTextIndex("endUpdateChunks2");
   }

   public static void copyDepthTex2() {
      if (!isGbuffersPass && packedLightCoord >= 3) {
         GlStateManager.clearDepth(33996);
         GL43.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, field_I2, renderWidth);
         GlStateManager.clearDepth(33984);
      }
   }

   public static void endComposite() {
      if (!isGbuffersPass) {
         setupDrawBuffers(shadowFramebuffer, programGbuffersWeather);
         method4936("pre-render CompositeFinal");
         beginComposite();
      }
   }

   public static boolean isFrustumCullingEnabled() {
      return !settingFrustumCulling.isDisabled();
   }

   public static void initGlCapabilities() {
      boolean var0;
      if (!isInitialized) {
         isInitialized = true;
         var0 = true;
      } else {
         var0 = false;
      }

      if (!field_Z) {
         method4936("Shaders.init pre");
         if (getCurrentShaderPackName() != null) {
         }

         if (!glCapabilities.OpenGL20) {
            printError("No OpenGL 2.0");
         }

         if (!glCapabilities.GL_EXT_framebuffer_object) {
            printError("No EXT_framebuffer_object");
         }

         dfbDrawBuffers.position(0).limit(8);
         sfbDrawBuffers.position(0).limit(8);
         isEyeInWater = 4;
         packedLightCoord = 1;
         skyLightCoordSmooth = 0;
         blockLightCoordSmooth = 0;
         usedShadowDepthBuffers = 1;
         usedDrawBuffers = 1;
         usedColorAttachsFlag = false;
         Arrays.fill(colorBufferFormats, 6408);
         Arrays.fill(colorBufferClearFlags, true);
         Arrays.fill(colorBufferClearColors, null);
         Arrays.fill(shadowColorBufferFormats, 6408);
         Arrays.fill(shadowColorBufferClearFlags, true);
         Arrays.fill(shadowColorBufferClearColors, null);
         Arrays.fill(shadowHardwareFiltering, false);
         Arrays.fill(shadowDepthMipmaps, false);
         Arrays.fill(shadowDepthNearest, false);
         Arrays.fill(shadowColorMipmaps, false);
         Arrays.fill(shadowColorNearest, false);
         field_Z5 = false;
         noiseTextureEnabled = false;
         sunPathRotation = 0.0F;
         shadowIntervalSizeSetting = 2.0F;
         field_I6 = 1024;
         usedColorBuffers = 1024;
         usedDepthBuffers = 1024;
         usedShadowColorBuffers = 1024;
         shadowMapFov = 90.0F;
         shadowMapDistance = 160.0F;
         isShadowOrtho = true;
         shadowDistanceRenderMulValue = -1.0F;
         ambientOcclusionSetting = -1.0F;
         field_Z6 = false;
         field_Z7 = false;
         hasMcEntity = false;
         hasMidTexCoord = false;
         isSleeping = false;
         hasGeometryOutput = false;
         endBlockEntities();
         EasingManager.clearAll();
         shaderPackOptions.initAll();
         if (noiseTextureObj != null) {
            noiseTextureObj.ан();
         }

         зе var1 = ЕЪ.в(customTextures, shaderOptions, false);
         String var2 = "";
         if (currentWorld != null) {
            int var3 = DimensionUtil.getDimensionKeyOrdinal(currentWorld.getDimensionKey());
            if (worldIdList.contains(var3)) {
               var2 = "world" + var3 + "/";
            }
         }

         endHand();

         for (int var14 = 0; var14 < programsPrepare.length; var14++) {
            ModelElement var4 = programsPrepare[var14];
            var4.clearArrays();
            var4.reset();
            if (var4.getRenderType() != Рр.NONE) {
               String var5 = var4.getName();
               String var6 = var2 + var5;
               boolean var7 = true;
               if (translationMap.containsKey(var6)) {
                  var7 = var7 && ((Oр)translationMap.get(var6)).ем();
               }

               if (var1 != null) {
                  var7 = var7 && !var1.С(var6);
               }

               if (!var7) {
                  ShaderLogger.info("Program disabled: " + var6);
                  var5 = "<disabled>";
                  var6 = var2 + var5;
               }

               String var8 = "/shaders/" + var6;
               String var9 = var8 + ".vsh";
               String var10 = var8 + ".gsh";
               String var11 = var8 + ".fsh";
               AnimationEntry2[] var12 = loadComputePrograms(var4, "/shaders/", var6, ".csh");
               var4.setNormals(var12);
               Config.method4716(10L);
               setupGlslProgram(var4, var9, var10, var11);
               int var13 = var4.getRefId();
               if (var13 > 0) {
                  ShaderLogger.info("Program loaded: " + var6);
               }

               bindProgram(var4);
               method5991(var4);
               applyBlendState(var4);
               applyProgram(var4);
            }
         }

         enableNoiseTexture = цо.н(programsAll);
         enableAntialiasing = цо.н(programsDeferred);
         enableShadow = цо.н(programsComposite);
         usedShadowDepthBuffers = isEyeInWater;
         if (blockLightCoordSmooth > 0 || skyLightCoordSmooth > 0) {
            hasShadowColorBuffers = true;
            blockLightCoordSmooth = Math.max(blockLightCoordSmooth, 1);
         }

         hasShadowDepth = hasShadowColorBuffers;
         ShaderLogger.info("usedColorBuffers: " + isEyeInWater);
         ShaderLogger.info("usedDepthBuffers: " + packedLightCoord);
         ShaderLogger.info("usedShadowColorBuffers: " + skyLightCoordSmooth);
         ShaderLogger.info("usedShadowDepthBuffers: " + blockLightCoordSmooth);
         ShaderLogger.info("usedColorAttachs: " + usedShadowDepthBuffers);
         ShaderLogger.info("usedDrawBuffers: " + usedDrawBuffers);
         ShaderLogger.info("bindImageTextures: " + usedColorAttachsFlag);
         int var15 = GL43.glGetInteger(34852);
         if (usedDrawBuffers > var15) {
            printError("[Shaders] Error: Not enough draw buffers, needed: " + usedDrawBuffers + ", available: " + var15);
            usedDrawBuffers = var15;
         }

         dfbDrawBuffers.position(0).limit(usedDrawBuffers);

         for (int var16 = 0; var16 < usedDrawBuffers; var16++) {
            dfbDrawBuffers.putAt(var16, 36064 + var16);
         }

         sfbDrawBuffers.position(0).limit(skyLightCoordSmooth);

         for (int var17 = 0; var17 < skyLightCoordSmooth; var17++) {
            sfbDrawBuffers.putAt(var17, 36064 + var17);
         }

         for (int var18 = 0; var18 < programsPrepare.length; var18++) {
            ModelElement var21 = programsPrepare[var18];
            ModelElement var22 = var21;

            while (var22.getRefId() == 0 && var22.getParent() != var22) {
               var22 = var22.getParent();
            }

            if (var22 != var21 && var21 != programShadowSolid) {
               var21.copyFrom(var22);
            }
         }

         endUpdateChunks();
         method4243();
         if (noiseTextureEnabled) {
            cleanupPrograms();
         }

         if (shadersConfigFile == null) {
            shadersConfigFile = TextureDataUtil.createSingleWhitePixelTexture();
         }

         MatrixStack var19 = new MatrixStack();
         var19.multiply(0с.YP.rotationDegrees(-90.0F));
         setMatrixProjection(var19);
         method7944(var19);
         field_Z = true;
         copyDepthTex1();
         beginGbuffersHand();
         if (!var0) {
         }

         method4936("Shaders.init");
      }
   }

   public static void beginHand(MatrixStack var0, boolean var1) {
      GL43.glMatrixMode(5888);
      GL43.glPushMatrix();
      GL43.glMatrixMode(5889);
      GL43.glPushMatrix();
      GL43.glMatrixMode(5888);
      var0.push();
      if (var1) {
         updateProgramUniforms(programGbuffersHand);
      } else {
         updateProgramUniforms(programGbuffersEntitiesGlowing);
      }

      method4936("beginHand");
      getOptionTextIndex("beginHand");
   }

   public static ModelElement getProgramByName(String var0) {
      return programTree.findPass(var0);
   }

   public static void reloadShaderConfig() {
      if (field_Z2) {
         isDeferredPass = false;
      }
   }

   private static void deleteDebugDir(File var0) {
      if (var0.exists() && var0.isDirectory()) {
         File[] var1 = var0.listFiles();
         if (var1 != null) {
            for (int var2 = 0; var2 < var1.length; var2++) {
               File var3 = var1[var2];
               if (var3.isDirectory()) {
                  deleteDebugDir(var3);
               }

               var3.delete();
            }
         }
      }
   }

   public static void method2612(int var0) {
      GL43.glDisable(var0);
      endHandWater();
   }

   public static void printError(String var0) {
      ShaderLogger.error(var0);
      minecraft.ingameGUI.getChatGUI().printChatMessage(new аЖ(var0));
   }

   public static void postCelestialRotate(MatrixStack var0) {
      Ф8 var1 = var0.peek().getKey();
      Ф8 var2 = new Ф8(var1);
      var2.transpose();
      var2.write(field_F);
      зЫ.п(upPosition, field_F, shadowLightDirectionCos);
      setUniformVec3(uniformUpPosition, upPosition[0], upPosition[1], upPosition[2]);
      if (noiseTextureObj != null) {
         noiseTextureObj.а7();
      }
   }

   public static void setCelestialRotation(MatrixStack var0) {
      postCelestialRotate(var0);
      GL11.glColor3f(fogColorR, fogColorG, fogColorB);
      setShadowCamera(var0);
      GL11.glColor3f(skyColorR, skyColorG, skyColorB);
   }

   public static boolean isBothHandsDisabled() {
      return mainHandEnabled && offHandEnabled;
   }

   private static void endShadow() {
      langMap = new HashMap();
      if (shadersLoaded) {
         ArrayList var0 = new ArrayList();
         String var1 = "/shaders/lang/";
         String var2 = "en_us";
         String var3 = ".lang";
         var0.add(var1 + var2 + var3);
         var0.add(var1 + localizeShaderPack(var2) + var3);
         if (!Config.getGameSettings().language.equals(var2)) {
            String var4 = Config.getGameSettings().language;
            var0.add(var1 + var4 + var3);
            var0.add(var1 + localizeShaderPack(var4) + var3);
         }

         for (String var5 : var0) {
            InputStream var6 = shaderPack.openStream(var5);
            if (var6 != null) {
               诶ы var7 = new 诶ы();
               OptiFineLanguageManager.loadFromInputStream(var6, var7);
               var6.close();

               for (String var9 : var7.keySet()) {
                  String var10 = var7.getProperty(var9);
                  langMap.put(var9, var10);
               }
            }
         }
      }
   }

   public static boolean isSunEnabled() {
      return settingRainDepth.isEnabled();
   }

   private static void setUniformInt(IntUniformShaderArg var0, int var1) {
      var0.setInt(var1);
   }

   public static void beginBlockEntities() {
      internalFormatValues[renderTargetStackTop * 2] = 0;
      internalFormatValues[renderTargetStackTop * 2 + 1] = 0;
      renderTargetStackTop--;
   }

   private static void cleanupPrograms() {
      if (gbuffersAlbedoTexture == null && noiseTexturePath != null) {
         gbuffersAlbedoTexture = createMinecraftTexture(15, noiseTexturePath);
      }

      if (gbuffersAlbedoTexture == null) {
         gbuffersAlbedoTexture = new гЩ(noiseTextureResolutionValue, noiseTextureResolutionValue);
      }
   }

   private static void method5991(ModelElement var0) {
      BlendState[] var1 = var0.getVertices();
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length; var2++) {
            BlendState var3 = var1[var2];
            if (var3 != null) {
               String var4 = Integer.toHexString(var2).toUpperCase();
               int var5 = 36064 + var2;
               int var6 = var0.getDefaultGeometry().indexOf(var5);
               if (var6 < 0) {
                  ShaderLogger.warn("Blend buffer not used in draw buffers: " + var4);
               } else {
                  var0.setVertex(var6, var3);
                  ShaderLogger.info("Blend buffer: " + var4);
               }
            }
         }
      }
   }

   public static boolean isAoEnabled() {
      return !settingShadowTranslucent.isDisabled();
   }

   private static void loadRenderPassProperties(Рр var0) {
      switch (ShaderEnumOrdinalTable.SHADER_PASS_ORDINALS[var0.ordinal()]) {
         case 1:
            setUniformInt(uniformTexture, 0);
            setUniformInt(uniformLightmap, 2);
            setUniformInt(uniformNormals, 1);
            setUniformInt(uniformSpecular, 3);
            setUniformInt(uniformShadow, isSleeping ? 5 : 4);
            setUniformInt(uniformWatershadow, 4);
            setUniformInt(uniformShadowtex0, 4);
            setUniformInt(uniformShadowtex1, 5);
            setUniformInt(uniformDepthtex0, 6);
            if (gbuffersCustomTextures != null || enableNoiseTexture) {
               setUniformInt(uniformComposite, 7);
               setUniformInt(field_Lsg252, 8);
               setUniformInt(uniformGaux1, 9);
               setUniformInt(field_Lsg253, 10);
               setUniformInt(uniformColortex0, 7);
               setUniformInt(field_Lsg255, 8);
               setUniformInt(uniformColortex6, 9);
               setUniformInt(uniformColortex7, 10);
               if (isEyeInWater > 8) {
                  setUniformInt(uniformColortex8, 16);
                  setUniformInt(field_Lsg256, 17);
                  setUniformInt(uniformColortex9, 18);
                  setUniformInt(uniformColortex10, 19);
                  setUniformInt(uniformColortex11, 20);
                  setUniformInt(uniformColortex12, 21);
                  setUniformInt(field_Lsg257, 22);
                  setUniformInt(uniformColortex13, 23);
               }
            }

            setUniformInt(uniformDepthtex1, 11);
            setUniformInt(uniformShadowcolor, 13);
            setUniformInt(uniformShadowcolor0, 13);
            setUniformInt(uniformShadowcolor1, 14);
            setUniformInt(uniformNoisetex, 15);
            break;
         case 2:
         case 3:
         case 4:
         case 5:
            setUniformInt(field_Lsg25, 0);
            setUniformInt(uniformGcolor, 1);
            setUniformInt(uniformGdepth, 2);
            setUniformInt(uniformGnormal, 3);
            setUniformInt(uniformComposite, 7);
            setUniformInt(field_Lsg252, 8);
            setUniformInt(uniformGaux1, 9);
            setUniformInt(field_Lsg253, 10);
            setUniformInt(uniformGaux2, 0);
            setUniformInt(field_Lsg254, 1);
            setUniformInt(uniformGaux3, 2);
            setUniformInt(uniformGaux4, 3);
            setUniformInt(uniformColortex0, 7);
            setUniformInt(field_Lsg255, 8);
            setUniformInt(uniformColortex6, 9);
            setUniformInt(uniformColortex7, 10);
            if (isEyeInWater > 8) {
               setUniformInt(uniformColortex8, 16);
               setUniformInt(field_Lsg256, 17);
               setUniformInt(uniformColortex9, 18);
               setUniformInt(uniformColortex10, 19);
               setUniformInt(uniformColortex11, 20);
               setUniformInt(uniformColortex12, 21);
               setUniformInt(field_Lsg257, 22);
               setUniformInt(uniformColortex13, 23);
            }

            setUniformInt(uniformShadow, isSleeping ? 5 : 4);
            setUniformInt(uniformWatershadow, 4);
            setUniformInt(uniformShadowtex0, 4);
            setUniformInt(uniformShadowtex1, 5);
            setUniformInt(uniformGdepthtex, 6);
            setUniformInt(uniformDepthtex0, 6);
            setUniformInt(uniformDepthtex1, 11);
            setUniformInt(uniformDepthtex2, 12);
            setUniformInt(uniformShadowcolor, 13);
            setUniformInt(uniformShadowcolor0, 13);
            setUniformInt(uniformShadowcolor1, 14);
            setUniformInt(uniformNoisetex, 15);
            break;
         case 6:
            setUniformInt(uniformColorimg3, 0);
            setUniformInt(uniformTexture, 0);
            setUniformInt(uniformLightmap, 2);
            setUniformInt(uniformNormals, 1);
            setUniformInt(uniformSpecular, 3);
            setUniformInt(uniformShadow, isSleeping ? 5 : 4);
            setUniformInt(uniformWatershadow, 4);
            setUniformInt(uniformShadowtex0, 4);
            setUniformInt(uniformShadowtex1, 5);
            if (gbuffersCustomTextures != null) {
               setUniformInt(uniformComposite, 7);
               setUniformInt(field_Lsg252, 8);
               setUniformInt(uniformGaux1, 9);
               setUniformInt(field_Lsg253, 10);
               setUniformInt(uniformColortex0, 7);
               setUniformInt(field_Lsg255, 8);
               setUniformInt(uniformColortex6, 9);
               setUniformInt(uniformColortex7, 10);
               if (isEyeInWater > 8) {
                  setUniformInt(uniformColortex8, 16);
                  setUniformInt(field_Lsg256, 17);
                  setUniformInt(uniformColortex9, 18);
                  setUniformInt(uniformColortex10, 19);
                  setUniformInt(uniformColortex11, 20);
                  setUniformInt(uniformColortex12, 21);
                  setUniformInt(field_Lsg257, 22);
                  setUniformInt(uniformColortex13, 23);
               }
            }

            setUniformInt(uniformShadowcolor, 13);
            setUniformInt(uniformShadowcolor0, 13);
            setUniformInt(uniformShadowcolor1, 14);
            setUniformInt(uniformNoisetex, 15);
      }

      мЕ var1 = minecraft.player != null ? minecraft.player.getHeldItemMainhand() : null;
      ф9 var2 = var1 != null ? var1.getItem() : null;
      int var3 = -1;
      Лм var4 = null;
      if (var2 != null) {
         var3 = 2У.ITEM.getId(var2);
         if (var2 instanceof 8) {
            var4 = ((8)var2).getBlock();
         }

         var3 = ShaderItemIdMapping.getShaderIdForItem(var3);
      }

      int var5 = var4 != null ? var4.getDefaultState().getLightValue() : 0;
      мЕ var6 = minecraft.player != null ? minecraft.player.getHeldItemOffhand() : null;
      ф9 var7 = var6 != null ? var6.getItem() : null;
      int var8 = -1;
      Лм var9 = null;
      if (var7 != null) {
         var8 = 2У.ITEM.getId(var7);
         if (var7 instanceof 8) {
            var9 = ((8)var7).getBlock();
         }

         var8 = ShaderItemIdMapping.getShaderIdForItem(var8);
      }

      int var10 = var9 != null ? var9.getDefaultState().getLightValue() : 0;
      if (isShadowColor0Mipmap() && var10 > var5) {
         var3 = var8;
         var5 = var10;
      }

      float var11 = minecraft.player != null ? minecraft.player.getDarknessAmbience() : 0.0F;
      setUniformInt(uniformColorimg4, var3);
      setUniformInt(uniformColorimg5, var5);
      setUniformInt(uniformShadowcolorimg0, var8);
      setUniformInt(uniformShadowcolorimg1, var10);
      setUniformInt(uniformFogMode, isShadowDepth1MipmapEnabled ? fogMode : 0);
      setUniformFloat(uniformFogDensity, isShadowDepth1MipmapEnabled ? fogDensity : 0.0F);
      setUniformVec3(uniformFogColor, fogColorR, fogColorG, fogColorB);
      setUniformVec3(uniformSkyColor, skyColorR, skyColorG, skyColorB);
      setUniformInt(uniformWorldTime, (int)(worldDayTime % 24000L));
      setUniformInt(uniformWorldDay, (int)(worldDayTime / 24000L));
      setUniformInt(uniformMoonPhase, moonPhase);
      setUniformInt(uniformFrameCounter, frameCounter);
      setUniformFloat(uniformFrameTime, frameTimeSeconds);
      setUniformFloat(uniformFrameTimeCounter, frameTimeCounterSeconds);
      setUniformFloat(uniformSunAngle, rainStrengthSmooth);
      setUniformFloat(uniformShadowAngle, shadowAngle);
      setUniformFloat(uniformRainStrength, wetnessHalflife);
      setUniformFloat(uniformAspectRatio, (float)field_I2 / (float)renderWidth);
      setUniformFloat(uniformViewWidth, (float)field_I2);
      setUniformFloat(uniformViewHeight, (float)renderWidth);
      setUniformFloat(uniformNear, 0.05F);
      setUniformFloat(uniformFar, (float)(minecraft.gameSettings.renderDistanceChunks * 16));
      setUniformVec3(uniformSunPosition, sunPosition[0], sunPosition[1], sunPosition[2]);
      setUniformVec3(uniformMoonPosition, moonPosition[0], moonPosition[1], moonPosition[2]);
      setUniformVec3(uniformShadowLightPosition, shadowLightPosition[0], shadowLightPosition[1], shadowLightPosition[2]);
      setUniformVec3(uniformUpPosition, upPosition[0], upPosition[1], upPosition[2]);
      setUniformVec3(uniformPreviousCameraPosition, (float)cameraY, (float)prevCameraZ, (float)shadowCameraX);
      setUniformVec3(uniformCameraPosition, (float)cameraX, (float)prevCameraX, (float)cameraZ);
      setUniformMatrix(uniformGbufferModelView, false, floatBufGbufferPreviousProjection);
      setUniformMatrix(uniformGbufferModelViewInverse, false, floatBufGbufferProjectionInverse);
      setUniformMatrix(uniformGbufferPreviousProjection, false, floatBufShadowModelViewInverse);
      setUniformMatrix(uniformGbufferProjection, false, floatBufGbufferProjection);
      setUniformMatrix(uniformGbufferProjectionInverse, false, floatBufGbufferModelView);
      setUniformMatrix(uniformGbufferPreviousModelView, false, floatBufGbufferModelViewInverse);
      if (hasShadowColorBuffers) {
         setUniformMatrix(uniformShadowProjection, false, floatBufGbufferPreviousModelView);
         setUniformMatrix(uniformShadowProjectionInverse, false, floatBufShadowProjection);
         setUniformMatrix(uniformShadowModelView, false, floatBufShadowProjectionInverse);
         setUniformMatrix(uniformShadowModelViewInverse, false, floatBufShadowModelView);
      }

      setUniformFloat(uniformWetness, drynessHalflife);
      setUniformFloat(uniformEyeAltitude, centerDepthHalflife);
      setUniformIvec(uniformEyeBrightness, shadowMapResolutionScaled & 65535, shadowMapResolutionScaled >> 16);
      setUniformIvec(uniformEyeBrightnessSmooth, Math.round(shadowDistanceRenderMul), Math.round(shadowIntervalSize));
      setUniformIvec(uniformTerrainTextureSize, shadowResolutionArray[0], shadowResolutionArray[1]);
      setUniformInt(uniformTerrainIconSize, noiseTextureResolution);
      setUniformInt(uniformIsEyeInWater, shadowMapResolution);
      setUniformFloat(uniformNightVision, nightVisionBrightness);
      setUniformFloat(uniformBlindness, blindnessStrength);
      setUniformFloat(uniformScreenBrightness, (float)minecraft.gameSettings.gamma);
      setUniformInt(uniformHideGUI, minecraft.gameSettings.hideGUI ? 1 : 0);
      setUniformFloat(field_Lsg, centerDepthSmooth);
      setUniformIvec(uniformCenterDepthSmooth, field_I5, geometryOutputMode);
      setUniformFloat(uniformInstanceId, var11);
      setUniformInt(uniformPlayerMood, currentRenderStage.ordinal());
      if (noiseTextureObj != null) {
         noiseTextureObj.а7();
      }
   }

   public static int parseIntSetting(String var0, int var1) {
      String var2 = var0 != null ? "screen." + var0 : "screen";
      if (programConfigMap == null) {
         return var1;
      } else {
         пЖ var3 = (пЖ)programConfigMap.get(var2);
         return var3 == null ? var1 : var3.кШ();
      }
   }

   public static void beginArmorGlint() {
      Class var0 = Class.forName("shadersmod.transform.SMCClassTransformer");
      throw new RuntimeException("Shaders Mod detected. Please remove it, OptiFine has built-in support for shaders.");
   }

   private static void beginHardEntities() {
      if (usedColorAttachsFlag) {
         uniformColortex14.setInt(textureUnitsHand[0]);
         field_Lsg258.setInt(textureUnitsHand[1]);
         field_Lsg259.setInt(textureUnitsHand[2]);
         uniformColortex15.setInt(textureUnitsHand[3]);
         uniformColorimg0.setInt(textureUnitsHand[4]);
         uniformColorimg1.setInt(textureUnitsHand[5]);
         uniformColorimg2.setInt(textureUnitsWeather[0]);
         field_Lsg2510.setInt(textureUnitsWeather[1]);
      }
   }

   public static void endRender() {
      if (field_Z2 && !isGbuffersPass) {
         уР.ц(programGbuffersBeaconbeam.getDefaultGeometry());
      }
   }

   private static int method6920(ModelElement var0, String var1) {
      InputStream var2 = shaderPack.openStream(var1);
      if (var2 == null) {
         return 0;
      } else {
         int var3 = ARBShaderObjects.glCreateShaderObjectARB(35633);
         if (var3 == 0) {
            return 0;
         } else {
            OptiFineOption[] var4 = method3412(shaderOptions);
            ArrayList var5 = new ArrayList();
            эю var6 = new эю();
            if (var6 != null) {
               эю var7 = эю.1(new InputStreamReader(var2));
               var7 = ShaderPackParser.processIncludes(var7, var1, shaderPack, 0, var5, 0);
               var7 = ShaderPackParser.applyLegacyTexUnitFix(var7);
               ЯЪ var8 = new ЯЪ();

               for (String var10 : var7) {
                  var10 = applyOptionAliases(var10, var4);
                  var6.в(var10);
                  if (var8.ММ(var10)) {
                     МЬ var11 = IЭ.Р(var10);
                     if (var11 != null) {
                        if (var11.ю("mc_Entity")) {
                           field_Z6 = true;
                           hasVelocity = true;
                        } else if (var11.ю("mc_midTexCoord")) {
                           field_Z7 = true;
                           field_Z8 = true;
                        } else if (var11.ю("at_tangent")) {
                           hasMcEntity = true;
                           hasMidBlock = true;
                        } else if (var11.ю("at_velocity")) {
                           hasMidTexCoord = true;
                           hasGeometryShader = true;
                        } else if (var11.ю("at_midBlock")) {
                           hasTangent = true;
                           hasExtGeometryShader = true;
                        }

                        if (var11.7("countInstances")) {
                           var0.setType(var11.Не());
                           ShaderLogger.info("countInstances: " + var0.getType());
                        }
                     }
                  }
               }
            }

            String var14 = var6.toString();
            if (debugSave) {
               writeDebugFile(var1, var14);
            }

            ARBShaderObjects.glShaderSourceARB(var3, var14);
            ARBShaderObjects.glCompileShaderARB(var3);
            if (GL43.glGetShaderi(var3, 35713) != 1) {
               ShaderLogger.error("Error compiling vertex shader: " + var1);
            }

            printShaderInfoLog(var3, var1, var5);
            return var3;
         }
      }
   }

   public static OptiFineOption findOptionByName(String var0) {
      return ЕЪ.в(var0, shaderOptions);
   }

   private static void savePropertiesToPack(ResourcePackAccessor var0, Properties var1) {
      String var2 = "shaderpacks/" + var0.getName() + ".txt";
      File var3 = new File(西ж.getInstance().gameDir, var2);
      if (var1.isEmpty()) {
         var3.delete();
      } else {
         FileOutputStream var4 = new FileOutputStream(var3);
         var1.store(var4, (String)null);
         var4.flush();
         var4.close();
      }
   }

   private static IntBuffer wrapIntBuffer(IntBuffer var0) {
      int var1 = var0.limit();

      for (int var2 = var0.position(); var2 < var1; var2++) {
         var0.put(var2, 0);
      }

      return var0;
   }

   private static IntBuffer[] createIntBufferArray(int var0, int var1) {
      IntBuffer[] var2 = new IntBuffer[var0];

      for (int var3 = 0; var3 < var0; var3++) {
         var2[var3] = allocIntBuffer(var1);
      }

      return var2;
   }

   public static void beginSkyEntities() {
      isShadowPass = true;
      isShadowDepth1MipmapEnabled = true;
      updateProgramUniforms(programGbuffersSkybasic);
      pushRenderTarget(-2, 0);
      setRenderStage(ЧУ.SKY);
   }

   private static int getUniformLocation(ModelElement var0, String var1) {
      InputStream var2 = shaderPack.openStream(var1);
      if (var2 == null) {
         return 0;
      } else {
         int var3 = ARBShaderObjects.glCreateShaderObjectARB(36313);
         if (var3 == 0) {
            return 0;
         } else {
            OptiFineOption[] var4 = method3412(shaderOptions);
            ArrayList var5 = new ArrayList();
            hasCenterDepthSmooth = false;
            useBindImageTextures = false;
            geometryOutputCount = 3;
            эю var6 = new эю();
            if (var6 != null) {
               эю var7 = эю.1(new InputStreamReader(var2));
               var7 = ShaderPackParser.processIncludes(var7, var1, shaderPack, 0, var5, 0);
               ЯЪ var8 = new ЯЪ();

               for (String var10 : var7) {
                  var10 = applyOptionAliases(var10, var4);
                  var6.в(var10);
                  if (var8.ММ(var10)) {
                     МЬ var11 = IЭ.Р(var10);
                     if (var11 != null) {
                        if (var11.1("GL_ARB_geometry_shader4")) {
                           String var12 = Config.defaultIfNull(var11.7());
                           if (var12.equals("enable") || var12.equals("require") || var12.equals("warn")) {
                              hasCenterDepthSmooth = true;
                           }
                        }

                        if (var11.1("GL_EXT_geometry_shader4")) {
                           String var16 = Config.defaultIfNull(var11.7());
                           if (var16.equals("enable") || var16.equals("require") || var16.equals("warn")) {
                              useBindImageTextures = true;
                           }
                        }

                        if (var11.7("maxVerticesOut")) {
                           geometryOutputCount = var11.Не();
                        }
                     }
                  }
               }
            }

            String var14 = var6.toString();
            if (debugSave) {
               writeDebugFile(var1, var14);
            }

            ARBShaderObjects.glShaderSourceARB(var3, var14);
            ARBShaderObjects.glCompileShaderARB(var3);
            if (GL43.glGetShaderi(var3, 35713) != 1) {
               ShaderLogger.error("Error compiling geometry shader: " + var1);
            }

            printShaderInfoLog(var3, var1, var5);
            return var3;
         }
      }
   }

   private static void method4243() {
      hasDeferred = false;
      field_I6 = Math.round((float)usedDepthBuffers * shadowResolutionScale);
      usedColorBuffers = Math.round((float)usedShadowColorBuffers * shadowResolutionScale);
      useProgram();
   }

   public static boolean isOldLightingEnabled() {
      return offHandEnabled;
   }

   public static void method7666() {
      if (field_Z2) {
         if (!isGbuffersPass) {
            setupNoiseTexture();
            updateProgramUniforms(programGbuffersSpidereyes);
            GlStateManager.disableStencilTest();
            GlStateManager.depthMask(true);
         } else {
            GlStateManager.depthMask(true);
         }
      }
   }

   public static boolean isDynamicHandLightEnabled() {
      return isEntityPass;
   }

   public static void updateAmbientColor() {
      saveShaderOptions(shaderOptions, shaderPack);
   }

   public static void setChunkOffset(Лм var0) {
      renderTargetStackTop++;
      int var1 = var0.getRenderType(var0.getDefaultState()).ordinal();
      internalFormatValues[renderTargetStackTop * 2] = 2У.BLOCK.getId(var0) & 65535 | var1 << 16;
      internalFormatValues[renderTargetStackTop * 2 + 1] = 0;
   }

   public static boolean isUnderwaterOverlayEnabled() {
      return !settingBackFaceSolid.isDisabled();
   }

   public static void beginBeaconBeam() {
      if (field_Z2) {
         setRenderViewEntity((ЪЮ)null);
         updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
      }
   }

   private static С_ createTextureSampler(int var0, String var1) {
      var1 = var1.trim();
      if (var1.indexOf(46) < 0) {
         var1 = var1 + ".png";
      }

      String var2 = "shaders/" + StringUtil.removePrefix(var1, "/");
      InputStream var3 = shaderPack.openStream(var2);
      if (var3 == null) {
         ShaderLogger.warn("Texture not found: " + var1);
         return null;
      } else {
         IOUtils.closeQuietly(var3);
         НУ var4 = new НУ(var2);
         var4.loadTexture(minecraft.getResourceManager());
         return new Чк(var0, var2, var4);
      }
   }

   public static Э诶 getCurrentWorld() {
      return currentWorld;
   }

   public static void setClearColor(float var0, float var1, float var2, float var3) {
      if (field_Z2 && !isGbuffersPass) {
         uniformEntityColor.set(var0, var1, var2, var3);
      }
   }

   private static void beginGbuffersBasic() {
      GL43.glGetFloatv(2983, (FloatBuffer)((Buffer)floatBufGbufferPreviousModelView).position(0));
      зЫ.Ъ(
         (FloatBuffer)((Buffer)floatBufShadowProjection).position(0),
         (FloatBuffer)((Buffer)floatBufGbufferPreviousModelView).position(0),
         matrixShadowModelView,
         field_F2
      );
      ((Buffer)floatBufGbufferPreviousModelView).position(0);
      ((Buffer)floatBufShadowProjection).position(0);
   }

   private static Properties loadPackProperties(ResourcePackAccessor var0) {
      诶ы var1 = new 诶ы();
      String var2 = "shaderpacks/" + var0.getName() + ".txt";
      File var3 = new File(西ж.getInstance().gameDir, var2);
      if (var3.exists() && var3.isFile() && var3.canRead()) {
         FileInputStream var4 = new FileInputStream(var3);
         var1.load(var4);
         var4.close();
         return var1;
      } else {
         return var1;
      }
   }

   public static void pushRenderTargetSingle(int var0) {
      GL43.glDisable(var0);
      applyCelestialRotation();
   }

   private static ModelElement getProgramAtIndex(int var0) {
      for (int var1 = 0; var1 < programsPrepare.length; var1++) {
         ModelElement var2 = programsPrepare[var1];
         if (var2.getRefId() == var0) {
            return var2;
         }
      }

      return programShadow;
   }

   public static boolean isRainDepthEnabled() {
      return mainHandEnabled;
   }

   private static String getGlFramebufferStatusName(int var0) {
      switch (var0) {
         case 33305:
            return "Undefined";
         case 36053:
            return "Complete";
         case 36054:
            return "Incomplete attachment";
         case 36055:
            return "Incomplete missing attachment";
         case 36059:
            return "Incomplete draw buffer";
         case 36060:
            return "Incomplete read buffer";
         case 36061:
            return "Unsupported";
         case 36182:
            return "Incomplete multisample";
         case 36264:
            return "Incomplete layer targets";
         default:
            return "Unknown";
      }
   }

   public static void loadShaderConfig() {
      isShadowPass = false;
      updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
      beginBlockEntities();
      setRenderStage(ЧУ.NONE);
   }

   private static boolean isEntityVisible(мЕ var0) {
      if (var0 == null) {
         return false;
      } else {
         ф9 var1 = var0.getItem();
         if (var1 == null) {
            return false;
         } else if (!(var1 instanceof 8)) {
            return false;
         } else {
            8 var2 = (8)var1;
            Лм var3 = var2.getBlock();
            if (var3 == null) {
               return false;
            } else {
               Аж var4 = 2е.getChunkRenderType(var3.getDefaultState());
               return var4 == RenderLayerCache.translucent;
            }
         }
      }
   }

   public static void popRenderTargetNoOp() {
      GL43.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      endWater();
      int var0 = programGbuffersHandWater.getType();
      if (var0 > 1) {
         for (int var1 = 1; var1 < var0; var1++) {
            uniformBlendFunc.setInt(var1);
            endWater();
         }

         uniformBlendFunc.setInt(0);
      }
   }

   public static void endArmorGlint() {
      endShadow();
      bindCustomTextures(gbuffersCustomTextures);
      bindCustomTextures(compositeCustomTextures);
      bindCustomTextures(deferredCustomTextures);
      bindCustomTextures(shadowcompCustomTextures);
      bindCustomTextures(prepareCustomTextures);
      if (shadersLoaded) {
         ShaderBlockProperties.reloadIfPending();
         ShaderItemIdMapping.loadIfPending();
         ShaderEntityIdMapping.loadIfPending();
      }
   }

   public static void beginHandWater() {
      updateProgramUniforms(programGbuffersTextured);
      setRenderStage(ЧУ.PARTICLES);
   }

   public static void setCurrentEntity(мЕ var0) {
      isHandPass = isEntityVisible(var0);
   }

   public static int updateRenderTargetWidth(int var0) {
      internalFormatValues[renderTargetStackTop * 2] = internalFormatValues[renderTargetStackTop * 2] & 65535 | var0 << 16;
      return var0;
   }

   public static boolean hasLocale(String var0) {
      return cachedWorldIds == null ? false : cachedWorldIds.contains(var0);
   }

   public static void setViewport(int var0, int var1, int var2, int var3) {
      GlStateManager.colorMask(true, true, true, true);
      if (isGbuffersPass) {
         GL11.glViewport(0, 0, field_I6, usedColorBuffers);
      } else {
         GL11.glViewport(0, 0, field_I2, renderWidth);
         shadowFramebuffer.БI();
         isCompositePass = true;
         GlStateManager.disableTexGenAll();
         GlStateManager.enableScissor();
         уР.ц(drawBuffersNone);
         updateProgramUniforms(programGbuffersTextured);
         method4936("beginRenderPass");
      }
   }

   public static void setCurrentBlockEntity(ев var0) {
      if (field_Z2) {
         method4936("nextBlockEntity");
         updateProgramUniforms(programGbuffersDamagedBlock);
         method1235(var0);
      }
   }

   public static void setFogModeGl(int var0) {
      GL43.glEnable(var0);
      method934();
   }

   public static void setMinecraft(西ж var0) {
      beginArmorGlint();
      minecraft = var0;
      var0 = 西ж.getInstance();
      glCapabilities = GL.getCapabilities();
      currentShaderPackName = GL11.glGetString(7938);
      gbuffersVshPath = GL11.glGetString(7936);
      gbuffersFshPath = GL11.glGetString(7937);
      ShaderLogger.info("OpenGL Version: " + currentShaderPackName);
      ShaderLogger.info("Vendor:  " + gbuffersVshPath);
      ShaderLogger.info("Renderer: " + gbuffersFshPath);
      ShaderLogger.info(
         "Capabilities: "
            + (glCapabilities.OpenGL20 ? " 2.0 " : " - ")
            + (glCapabilities.OpenGL21 ? " 2.1 " : " - ")
            + (glCapabilities.OpenGL30 ? " 3.0 " : " - ")
            + (glCapabilities.OpenGL32 ? " 3.2 " : " - ")
            + (glCapabilities.OpenGL40 ? " 4.0 " : " - ")
      );
      ShaderLogger.info("GL_MAX_DRAW_BUFFERS: " + GL43.glGetInteger(34852));
      ShaderLogger.info("GL_MAX_COLOR_ATTACHMENTS_EXT: " + GL43.glGetInteger(36063));
      ShaderLogger.info("GL_MAX_TEXTURE_IMAGE_UNITS: " + GL43.glGetInteger(34930));
      shadersInitialized = glCapabilities.OpenGL30;
      debugKhrPushGroup = Boolean.getBoolean("gl.debug.groups") && glCapabilities.GL_KHR_debug;
      if (debugKhrPushGroup) {
         ShaderLogger.info("glDebugGroups: true");
      }

      resetFog();
   }

   private static void beginComposite() {
      if (!isGbuffersPass) {
         renderDeferredPasses(programsDeferredAll, true, compositeCustomTextures);
      }
   }

   public static ArrayList getShaderWorldList() {
      ArrayList var0 = new ArrayList();
      ArrayList var1 = new ArrayList();
      if (!shaderPacksDir.exists()) {
         shaderPacksDir.mkdir();
      }

      File[] var2 = shaderPacksDir.listFiles();

      for (int var3 = 0; var3 < var2.length; var3++) {
         File var4 = var2[var3];
         String var5 = var4.getName();
         if (var4.isDirectory()) {
            if (!var5.equals("debug")) {
               File var6 = new File(var4, "shaders");
               if (var6.exists() && var6.isDirectory()) {
                  var0.add(var5);
               }
            }
         } else if (var4.isFile() && var5.toLowerCase().endsWith(".zip")) {
            var1.add(var5);
         }
      }

      Collections.sort(var0, String.CASE_INSENSITIVE_ORDER);
      Collections.sort(var1, String.CASE_INSENSITIVE_ORDER);
      ArrayList var7 = new ArrayList();
      var7.add("OFF");
      var7.add("(internal)");
      var7.addAll(var0);
      var7.addAll(var1);
      return var7;
   }

   public static String method2604(String var0, String var1) {
      String var2 = (String)langMap.get(var0);
      return var2 == null ? var1 : var2;
   }

   public static void beginGbuffersWeather() {
      GlStateManager.enableBlend();
      updateProgramUniforms(currentProgram);
      setRenderStage(ЧУ.NONE);
   }

   public static void onEntityRemoved(ЪЮ var0) {
      if (field_Z2) {
         if (var0.isGlowing()) {
            updateProgramUniforms(programGbuffersItem);
         } else {
            updateProgramUniforms(programGbuffersBeaconbeam);
         }

         setRenderViewEntity(var0);
      }
   }

   private static void method2032(ЪЮ var0) {
      if (var0 == null) {
         usedColorAttachmentsTotal = 0;
         field_I8 = 0;
      } else {
         usedColorAttachmentsTotal = (int)var0.getPosX() / 1000 * 1000;
         field_I8 = (int)var0.getPosZ() / 1000 * 1000;
      }
   }

   public static void beginGbuffersSpidereyes() {
      if (field_Z2) {
         if (isGbuffersPass) {
         }

         updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
      }
   }

   public static int getOptionTextIndex(String var0) {
      int var1 = EXTFramebufferObject.glCheckFramebufferStatusEXT(36160);
      if (var1 != 36053) {
         ShaderLogger.errorf("FramebufferStatus 0x%04X at '%s'", var1, var0);
      }

      return var1;
   }

   private static void bindProgram(ModelElement var0) {
      int var1 = GL43.glGetInteger(34852);
      Arrays.fill(var0.getFlags(), false);
      if (var0 == programGbuffersWater) {
         var0.setDefaultGeometry((DrawBuffersMap)null);
      } else if (var0.getRefId() == 0) {
         if (var0 == programShadowSolid) {
            var0.setDefaultGeometry(drawBuffersNone);
         } else {
            var0.setDefaultGeometry(singleDrawBuffers[0]);
         }
      } else {
         String[] var2 = var0.getNames();
         if (var2 == null) {
            if (var0 != programShadowSolid && var0 != programShadowCutout && var0 != programShadowComp) {
               var0.setDefaultGeometry(dfbDrawBuffers);
               usedDrawBuffers = Math.min(isEyeInWater, var1);
               Arrays.fill(var0.getFlags(), 0, isEyeInWater, true);
            } else {
               var0.setDefaultGeometry(sfbDrawBuffers);
            }
         } else {
            DrawBuffersMap var3 = var0.getGeometry();
            int var4 = var2.length;
            usedDrawBuffers = Math.max(usedDrawBuffers, var4);
            var4 = Math.min(var4, var1);
            var0.setDefaultGeometry(var3);
            var3.limit(var4);

            for (int var5 = 0; var5 < var4; var5++) {
               int var6 = compileFragmentShader(var0, var2[var5]);
               var3.putAt(var5, var6);
            }

            String var8 = var3.toMappedString(false);
            String var9 = var3.toMappedString(true);
            if (!Config.equals(var8, var9)) {
               ShaderLogger.info("Draw buffers: " + var8 + " -> " + var9);
            }
         }
      }
   }

   private static void copyFbColorToProgram(Ж西 var0, ModelElement var1) {
      int var2 = var0.пШ();
      int var3 = var0.п5();
      if (var1.getTextureId() != null) {
         Dimension var4 = var1.getTextureId().toDimension(var2, var3);
         var2 = var4.width;
         var3 = var4.height;
         ГД var5 = var0.ш(var2, var3, var1.getDefaultGeometry(), false);
         var5.Iу();
         GL43.glViewport(0, 0, var2, var3);
      }

      OЗ var9 = var1.getColorData();
      if (var9 != null) {
         int var10 = (int)((float)var2 * var9.дЦ());
         int var6 = (int)((float)var3 * var9.д5());
         int var7 = (int)((float)var2 * var9.дС());
         int var8 = (int)((float)var3 * var9.дС());
         GL43.glViewport(var10, var6, var7, var8);
      }
   }

   public static int convertBlendMode(int var0) {
      switch (var0) {
         case 6407:
            return 32849;
         case 6408:
            return 32856;
         case 8194:
            return 33321;
         case 10768:
            return 32849;
         case 32855:
            return 32856;
         case 33319:
            return 33323;
         case 35901:
            return 32852;
         default:
            return var0;
      }
   }

   private static void method6202(Ж西 var0, ModelElement var1) {
      if (var1.getTextureId() != null) {
         var0.БI();
         GL43.glViewport(0, 0, var0.пШ(), var0.п5());
      }

      OЗ var2 = programGbuffersHandWater.getColorData();
      if (var2 != null) {
         GL43.glViewport(0, 0, var0.пШ(), var0.п5());
      }
   }

   public static void endGbuffersWater() {
      endHandWater();
      beginBlockEntities();
      updateProgramUniforms(isShadowDepth0MipmapEnabled ? currentProgram : programGbuffersTextured);
      setRenderStage(ЧУ.NONE);
   }

   private static String localizeShaderPack(String var0) {
      int var1 = var0.indexOf(95);
      return var1 < 0 ? var0 : var0.substring(0, var1) + var0.substring(var1).toUpperCase(Locale.ROOT);
   }

   public static void endGbuffersEntities() {
      if (field_Z) {
         method4936("Shaders.uninit pre");

         for (int var0 = 0; var0 < programsPrepare.length; var0++) {
            ModelElement var1 = programsPrepare[var0];
            if (var1.getRealId() != 0) {
               ARBShaderObjects.glDeleteObjectARB(var1.getRealId());
               method4936("del programRef");
            }

            var1.setRealId(0);
            var1.setRefId(0);
            var1.setNames((String[])null);
            var1.setDefaultGeometry((DrawBuffersMap)null);
            var1.setId(0);
            AnimationEntry2[] var2 = var1.getNormals();

            for (int var3 = 0; var3 < var2.length; var3++) {
               AnimationEntry2 var4 = var2[var3];
               if (var4.getFrameCount() != 0) {
                  ARBShaderObjects.glDeleteObjectARB(var4.getFrameCount());
                  method4936("del programRef");
               }

               var4.setFrameCount(0);
               var4.setId(0);
            }

            var1.setNormals(new AnimationEntry2[0]);
         }

         enableNoiseTexture = false;
         enableAntialiasing = false;
         enableShadow = false;
         if (shadowFramebuffer != null) {
            shadowFramebuffer.Бз();
            shadowFramebuffer = null;
            method4936("del dfb");
         }

         if (mainFramebuffer != null) {
            mainFramebuffer.Бз();
            mainFramebuffer = null;
            method4936("del sfb");
         }

         if (dfbDrawBuffers != null) {
            clearDrawBuffers(dfbDrawBuffers);
         }

         if (sfbDrawBuffers != null) {
            clearDrawBuffers(sfbDrawBuffers);
         }

         if (gbuffersAlbedoTexture != null) {
            gbuffersAlbedoTexture.Уо();
            gbuffersAlbedoTexture = null;
         }

         for (int var5 = 0; var5 < textureUnitsHand.length; var5++) {
            GlStateManager.bindImageTexture(textureUnitsHand[var5], 0, 0, false, 0, 35000, 32856);
         }

         ShaderLogger.info("Uninit");
         hasShadowColorBuffers = false;
         hasShadowDepth = false;
         field_Z = false;
         method4936("Shaders.uninit");
      }
   }

   public static void endHandWater() {
      isShadowDepth1MipmapEnabled = false;
      setUniformInt(uniformFogMode, 0);
   }

   private static OptiFineOption[] getEnabledOptions(OptiFineOption[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         OptiFineOption var3 = var0[var2];
         if (var3.isVisible()) {
            var1.add(var3);
         }
      }

      return var1.toArray(new OptiFineOption[var1.size()]);
   }

   public static void reloadShaders() {
      if (isGbuffersPass) {
         method4936("shadow endRender");
      } else {
         if (!field_Z3) {
            endComposite();
         }

         field_Z2 = false;
         GlStateManager.colorMask(true, true, true, true);
         updateProgramUniforms(programShadow);
         setRenderStage(ЧУ.NONE);
         бп.disableStandardItemLighting();
         method4936("endRender end");
      }
   }

   public static void method9611() {
      if (field_Z2) {
         isDeferredPass = true;
      }
   }

   public static InputStream getResourceStream(String var0) {
      return shaderPack == null ? null : shaderPack.openStream(var0);
   }

   public static void beginGbuffersHand() {
      ShaderLogger.info("Reset model renderers");
      framebufferWidth++;
      ShaderLogger.info("Reset world renderers");
      minecraft.worldRenderer.loadRenderers();
   }

   public static void setFogFloat(float var0) {
      fogDensity = var0;
      if (isShadowDepth1MipmapEnabled) {
         setUniformFloat(uniformFogDensity, var0);
      }
   }

   public static void setShadowCamera(MatrixStack var0) {
      ЖБ var1 = Я3.getInstance().getBuffer();
      float var2 = (float)(minecraft.gameSettings.renderDistanceChunks * 16);
      double var3 = (double)var2 * 0.9238;
      double var5 = (double)var2 * 0.3826;
      double var7 = -var5;
      double var9 = -var3;
      double var11 = 16.0;
      double var13 = -prevCameraX + currentWorld.getWorldInfo().getVoidFogHeight() + 12.0 - 16.0;
      if (prevCameraX < currentWorld.getWorldInfo().getVoidFogHeight()) {
         var13 = -4.0;
      }

      GlStateManager.pushMatrix();
      GlStateManager.mulMatrix(var0.peek().getKey());
      var1.begin(7, лМ.POSITION);
      var1.pos(var7, var13, var9).endVertex();
      var1.pos(var7, var11, var9).endVertex();
      var1.pos(var9, var11, var7).endVertex();
      var1.pos(var9, var13, var7).endVertex();
      var1.pos(var9, var13, var7).endVertex();
      var1.pos(var9, var11, var7).endVertex();
      var1.pos(var9, var11, var5).endVertex();
      var1.pos(var9, var13, var5).endVertex();
      var1.pos(var9, var13, var5).endVertex();
      var1.pos(var9, var11, var5).endVertex();
      var1.pos(var7, var11, var3).endVertex();
      var1.pos(var7, var13, var3).endVertex();
      var1.pos(var7, var13, var3).endVertex();
      var1.pos(var7, var11, var3).endVertex();
      var1.pos(var5, var11, var3).endVertex();
      var1.pos(var5, var13, var3).endVertex();
      var1.pos(var5, var13, var3).endVertex();
      var1.pos(var5, var11, var3).endVertex();
      var1.pos(var3, var11, var5).endVertex();
      var1.pos(var3, var13, var5).endVertex();
      var1.pos(var3, var13, var5).endVertex();
      var1.pos(var3, var11, var5).endVertex();
      var1.pos(var3, var11, var7).endVertex();
      var1.pos(var3, var13, var7).endVertex();
      var1.pos(var3, var13, var7).endVertex();
      var1.pos(var3, var11, var7).endVertex();
      var1.pos(var5, var11, var9).endVertex();
      var1.pos(var5, var13, var9).endVertex();
      var1.pos(var5, var13, var9).endVertex();
      var1.pos(var5, var11, var9).endVertex();
      var1.pos(var7, var11, var9).endVertex();
      var1.pos(var7, var13, var9).endVertex();
      var1.pos(var9, var13, var9).endVertex();
      var1.pos(var9, var13, var3).endVertex();
      var1.pos(var3, var13, var3).endVertex();
      var1.pos(var3, var13, var9).endVertex();
      Я3.getInstance().draw();
      GlStateManager.popMatrix();
   }

   public static void enableHand(boolean var0) {
      if (var0) {
         shaderPackTextureFilterMin += 2;
         if (shaderPackTextureFilterMin > 4) {
            shaderPackTextureFilterMin = 0;
         }
      } else {
         shaderPackTextureFilterMin -= 2;
         if (shaderPackTextureFilterMin < 0) {
            shaderPackTextureFilterMin = 4;
         }
      }

      shaderPackTextureFilterMin = shaderPackTextureFilterMin / 2 * 2;
      shaderPackTextureFilterMin = Config.clampInt(shaderPackTextureFilterMin, 0, 4);
   }

   public static void preCelestialRotate(MatrixStack var0) {
      if ((double)texelSizeX != 1.0) {
         var0.scale(1.0F, 1.0F, texelSizeX);
      }
   }

   static {
      l = 0;
      1 = 0;
      И = 0;
      щ = 0;
      Й = 0;
      З = 0;
      ь = 0;
   }
}
