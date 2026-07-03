package sg;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.CustomGuiManager;
import catlavan.lib.optifine.CustomSkyManager;
import catlavan.lib.optifine.NaturalTexturesManager;
import catlavan.lib.optifine.RandomEntitiesManager;
import catlavan.render.CustomColors;
import catlavan.render.ShadersRender;
import catlavan.util.OfOptionsMessageProvider;
import catlavan.util.OptiFineLanguageManager;
import catlavan.util.OptiFinePropertiesUtil;
import catlavan.util.Reflector;
import com.google.common.base.Charsets;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import de.maxhenkel.voicechat.KeyBindingRegistryImpl;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class щ6 {
   double ofCloudsHeight;
   double ofAoLevel;
   int ofAaLevel;
   int ofAfLevel;
   int ofMipmapType;
   int framerateLimit;
   boolean vsync;
   int ofClouds;
   lз cloudOption;
   ЫЛ graphicFanciness;
   File optionsFileOF;
   int ofFogType;
   float ofFogStart;
   boolean ofOcclusionFancy;
   boolean ofSmoothFps;
   boolean ofSmoothWorld;
   int ofTrees;
   int ofDroppedItems;
   int ofRain;
   int ofAnimatedWater;
   int ofAnimatedLava;
   boolean ofAnimatedFire;
   boolean ofAnimatedPortal;
   boolean ofAnimatedRedstone;
   boolean ofAnimatedExplosion;
   boolean ofAnimatedFlame;
   boolean ofAnimatedSmoke;
   boolean ofVoidParticles;
   boolean ofWaterParticles;
   boolean ofPortalParticles;
   boolean ofPotionParticles;
   boolean ofFireworkParticles;
   boolean ofDrippingWaterLava;
   boolean ofAnimatedTerrain;
   boolean ofAnimatedTextures;
   boolean ofRainSplash;
   boolean ofLagometer;
   boolean ofShowFps;
   int ofAutoSaveTicks;
   int ofBetterGrass;
   int ofConnectedTextures;
   boolean ofWeather;
   boolean ofSky;
   boolean ofStars;
   boolean ofSunMoon;
   int ofVignette;
   int ofChunkUpdates;
   boolean ofChunkUpdatesDynamic;
   int ofTime;
   boolean ofProfiler;
   boolean ofBetterSnow;
   boolean ofSwampColors;
   boolean ofRandomEntities;
   boolean ofCustomFonts;
   boolean ofCustomColors;
   boolean ofCustomItems;
   boolean ofCustomSky;
   boolean ofShowCapes;
   boolean ofNaturalTextures;
   boolean ofEmissiveTextures;
   boolean ofLazyChunkLoading;
   boolean ofRenderRegions;
   boolean ofSmartAnimations;
   boolean ofDynamicFov;
   boolean ofAlternateBlocks;
   int ofDynamicLights;
   int ofScreenshotSize;
   boolean ofCustomEntityModels;
   boolean ofCustomGuis;
   boolean ofShowGlErrors;
   boolean ofFastMath;
   boolean ofFastRender;
   int ofTranslucentBlocks;
   int ofChatBackground;
   boolean ofChatShadow;
   иЖ ofKeyBindZoom;
   Set setModelParts;
   西ж mc;
   int mipmapLevels;
   Logger LOGGER;
   static Gson GSON;
   TypeToken TYPE_LIST_STRING;
   Splitter KEY_VALUE_SPLITTER;
   int[] OF_TREES_VALUES;
   int[] OF_DYNAMIC_LIGHTS;
   String[] KEYS_DYNAMIC_LIGHTS;
   иЖ keyBindForward;
   иЖ keyBindLeft;
   иЖ keyBindBack;
   иЖ keyBindRight;
   иЖ keyBindJump;
   иЖ keyBindSneak;
   иЖ keyBindSprint;
   иЖ keyBindAttack;
   иЖ keyBindChat;
   иЖ keyBindPlayerList;
   иЖ keyBindCommand;
   иЖ keyBindTogglePerspective;
   иЖ keyBindSmoothCamera;
   boolean toggleSprint;
   boolean toggleCrouch;
   String language;
   int renderDistanceChunks;
   дэ chatVisibility;
   boolean chatColor;
   аь mainHand;
   Ун pointOfView;
   boolean heldItemTooltips;
   boolean advancedItemTooltips;
   boolean accessibilityTextBackground;
   double accessibilityTextBackgroundOpacity;
   double mouseSensitivity = 0.5;
   float entityDistanceScaling;
   С7 ambientOcclusionStatus;
   List resourcePacks;
   List incompatibleResourcePacks;
   double chatOpacity;
   double chatLineSpacing;
   boolean pauseOnLostFocus;
   double chatScale;
   double chatWidth;
   double chatHeightUnfocused;
   double chatHeightFocused;
   double chatDelay;
   Map soundLevels;
   boolean useNativeTransport;
   Кн attackIndicator;
   СI tutorialStep;
   boolean field_244601_E;
   int biomeBlendRadius;
   double mouseWheelSensitivity;
   boolean rawMouseInput;
   int glDebugVerbosity;
   boolean autoJump;
   boolean autoSuggestCommands;
   boolean chatLinks;
   boolean chatLinksPrompt;
   boolean entityShadows;
   boolean realmsNotifications;
   boolean snooper;
   boolean viewBobbing;
   boolean field_244794_ae;
   иЖ keyBindInventory;
   иЖ keyBindSwapHands;
   иЖ keyBindDrop;
   иЖ keyBindUseItem;
   иЖ keyBindPickBlock;
   иЖ field_244602_au;
   иЖ keyBindScreenshot;
   иЖ keyBindFullscreen;
   иЖ keyBindSpectatorOutlines;
   иЖ keyBindAdvancements;
   иЖ[] keyBindsHotbar;
   иЖ keyBindSaveToolbar;
   иЖ keyBindLoadToolbar;
   иЖ[] keyBindings;
   яl difficulty;
   String lastServer;
   double fov;
   float screenEffectScale;
   float fovScaleEffect;
   3Л particles;
   Oщ narrator;
   File optionsFile;
   boolean syncChunkWrites;
   double gamma;
   int guiScale;
   boolean hideServerAddress;
   int overrideWidth;
   int overrideHeight;
   boolean skipMultiplayerWarning;
   boolean forceUnicodeFont;
   String fullscreenResolution;

   public int getChatBackgroundColor(int var1) {
      return this.accessibilityTextBackground ? var1 : (int)(this.accessibilityTextBackgroundOpacity * 255.0) << 24 & 0xFF000000;
   }

   public щ6(西ж var1, File var2) {
      this.renderDistanceChunks = -1;
      this.entityDistanceScaling = 1.0F;
      this.framerateLimit = 120;
      this.cloudOption = lз.FANCY;
      this.graphicFanciness = ЫЛ.FANCY;
      this.ambientOcclusionStatus = С7.MAX;
      this.resourcePacks = Lists.newArrayList();
      this.incompatibleResourcePacks = Lists.newArrayList();
      this.chatVisibility = дэ.FULL;
      this.chatOpacity = 1.0;
      this.chatLineSpacing = 0.0;
      this.accessibilityTextBackgroundOpacity = 0.5;
      this.pauseOnLostFocus = true;
      this.setModelParts = Sets.newHashSet(54.values());
      this.mainHand = аь.RIGHT;
      this.heldItemTooltips = true;
      this.chatScale = 1.0;
      this.chatWidth = 1.0;
      this.chatHeightUnfocused = 0.44366196F;
      this.chatHeightFocused = 1.0;
      this.chatDelay = 0.0;
      this.mipmapLevels = 4;
      this.soundLevels = Maps.newEnumMap(А衣.class);
      this.useNativeTransport = true;
      this.attackIndicator = Кн.CROSSHAIR;
      this.tutorialStep = СI.MOVEMENT;
      this.field_244601_E = false;
      this.biomeBlendRadius = 2;
      this.mouseWheelSensitivity = 1.0;
      this.rawMouseInput = true;
      this.glDebugVerbosity = 1;
      this.autoJump = true;
      this.autoSuggestCommands = true;
      this.chatColor = true;
      this.chatLinks = true;
      this.chatLinksPrompt = true;
      this.vsync = true;
      this.entityShadows = true;
      this.realmsNotifications = true;
      this.snooper = true;
      this.accessibilityTextBackground = true;
      this.viewBobbing = true;
      this.field_244794_ae = true;
      this.keyBindForward = new иЖ("key.forward", 87, "key.categories.movement");
      this.keyBindLeft = new иЖ("key.left", 65, "key.categories.movement");
      this.keyBindBack = new иЖ("key.back", 83, "key.categories.movement");
      this.keyBindRight = new иЖ("key.right", 68, "key.categories.movement");
      this.keyBindJump = new иЖ("key.jump", 32, "key.categories.movement");
      this.keyBindSneak = new 诶("key.sneak", 340, "key.categories.movement", () -> this.toggleCrouch);
      this.keyBindSprint = new 诶("key.sprint", 341, "key.categories.movement", () -> this.toggleSprint);
      this.keyBindInventory = new иЖ("key.inventory", 69, "key.categories.inventory");
      this.keyBindSwapHands = new иЖ("key.swapOffhand", 70, "key.categories.inventory");
      this.keyBindDrop = new иЖ("key.drop", 81, "key.categories.inventory");
      this.keyBindUseItem = new иЖ("key.use", 必я.MOUSE, 1, "key.categories.gameplay");
      this.keyBindAttack = new иЖ("key.attack", 必я.MOUSE, 0, "key.categories.gameplay");
      this.keyBindPickBlock = new иЖ("key.pickItem", 必я.MOUSE, 2, "key.categories.gameplay");
      this.keyBindChat = new иЖ("key.chat", 84, "key.categories.multiplayer");
      this.keyBindPlayerList = new иЖ("key.playerlist", 258, "key.categories.multiplayer");
      this.keyBindCommand = new иЖ("key.command", 47, "key.categories.multiplayer");
      this.field_244602_au = new иЖ("key.socialInteractions", 80, "key.categories.multiplayer");
      this.keyBindScreenshot = new иЖ("key.screenshot", 291, "key.categories.misc");
      this.keyBindTogglePerspective = new иЖ("key.togglePerspective", 294, "key.categories.misc");
      this.keyBindSmoothCamera = new иЖ("key.smoothCamera", Я4.INPUT_INVALID.getKeyCode(), "key.categories.misc");
      this.keyBindFullscreen = new иЖ("key.fullscreen", 300, "key.categories.misc");
      this.keyBindSpectatorOutlines = new иЖ("key.spectatorOutlines", Я4.INPUT_INVALID.getKeyCode(), "key.categories.misc");
      this.keyBindAdvancements = new иЖ("key.advancements", 76, "key.categories.misc");
      this.keyBindsHotbar = new иЖ[]{
         new иЖ("key.hotbar.1", 49, "key.categories.inventory"),
         new иЖ("key.hotbar.2", 50, "key.categories.inventory"),
         new иЖ("key.hotbar.3", 51, "key.categories.inventory"),
         new иЖ("key.hotbar.4", 52, "key.categories.inventory"),
         new иЖ("key.hotbar.5", 53, "key.categories.inventory"),
         new иЖ("key.hotbar.6", 54, "key.categories.inventory"),
         new иЖ("key.hotbar.7", 55, "key.categories.inventory"),
         new иЖ("key.hotbar.8", 56, "key.categories.inventory"),
         new иЖ("key.hotbar.9", 57, "key.categories.inventory")
      };
      this.keyBindSaveToolbar = new иЖ("key.saveToolbarActivator", 67, "key.categories.creative");
      this.keyBindLoadToolbar = new иЖ("key.loadToolbarActivator", 88, "key.categories.creative");
      this.keyBindings = (иЖ[])ArrayUtils.addAll(
         new иЖ[]{
            this.keyBindAttack,
            this.keyBindUseItem,
            this.keyBindForward,
            this.keyBindLeft,
            this.keyBindBack,
            this.keyBindRight,
            this.keyBindJump,
            this.keyBindSneak,
            this.keyBindSprint,
            this.keyBindDrop,
            this.keyBindInventory,
            this.keyBindChat,
            this.keyBindPlayerList,
            this.keyBindPickBlock,
            this.keyBindCommand,
            this.field_244602_au,
            this.keyBindScreenshot,
            this.keyBindTogglePerspective,
            this.keyBindSmoothCamera,
            this.keyBindFullscreen,
            this.keyBindSpectatorOutlines,
            this.keyBindSwapHands,
            this.keyBindSaveToolbar,
            this.keyBindLoadToolbar,
            this.keyBindAdvancements
         },
         this.keyBindsHotbar
      );
      this.difficulty = яl.NORMAL;
      this.pointOfView = Ун.FIRST_PERSON;
      this.lastServer = "";
      this.fov = 70.0;
      this.screenEffectScale = 1.0F;
      this.fovScaleEffect = 1.0F;
      this.particles = 3Л.ALL;
      this.narrator = Oщ.OFF;
      this.language = "en_us";
      this.ofFogType = 1;
      this.ofFogStart = 0.8F;
      this.ofMipmapType = 0;
      this.ofOcclusionFancy = false;
      this.ofSmoothFps = false;
      this.ofSmoothWorld = Config.isCustomItems();
      this.ofLazyChunkLoading = Config.isCustomItems();
      this.ofRenderRegions = false;
      this.ofSmartAnimations = false;
      this.ofAoLevel = 1.0;
      this.ofAaLevel = 0;
      this.ofAfLevel = 1;
      this.ofClouds = 0;
      this.ofCloudsHeight = 0.0;
      this.ofTrees = 0;
      this.ofRain = 0;
      this.ofDroppedItems = 0;
      this.ofBetterGrass = 3;
      this.ofAutoSaveTicks = 4000;
      this.ofLagometer = false;
      this.ofProfiler = false;
      this.ofShowFps = false;
      this.ofWeather = true;
      this.ofSky = true;
      this.ofStars = true;
      this.ofSunMoon = true;
      this.ofVignette = 0;
      this.ofChunkUpdates = 1;
      this.ofChunkUpdatesDynamic = false;
      this.ofTime = 0;
      this.ofBetterSnow = false;
      this.ofSwampColors = true;
      this.ofRandomEntities = true;
      this.ofCustomFonts = true;
      this.ofCustomColors = true;
      this.ofCustomSky = true;
      this.ofShowCapes = true;
      this.ofConnectedTextures = 2;
      this.ofCustomItems = true;
      this.ofNaturalTextures = false;
      this.ofEmissiveTextures = true;
      this.ofFastMath = false;
      this.ofFastRender = false;
      this.ofTranslucentBlocks = 0;
      this.ofDynamicFov = true;
      this.ofAlternateBlocks = true;
      this.ofDynamicLights = 3;
      this.ofCustomEntityModels = true;
      this.ofCustomGuis = true;
      this.ofShowGlErrors = true;
      this.ofScreenshotSize = 1;
      this.ofChatBackground = 0;
      this.ofChatShadow = true;
      this.ofAnimatedWater = 0;
      this.ofAnimatedLava = 0;
      this.ofAnimatedFire = true;
      this.ofAnimatedPortal = true;
      this.ofAnimatedRedstone = true;
      this.ofAnimatedExplosion = true;
      this.ofAnimatedFlame = true;
      this.ofAnimatedSmoke = true;
      this.ofVoidParticles = true;
      this.ofWaterParticles = true;
      this.ofRainSplash = true;
      this.ofPortalParticles = true;
      this.ofPotionParticles = true;
      this.ofFireworkParticles = true;
      this.ofDrippingWaterLava = true;
      this.ofAnimatedTerrain = true;
      this.ofAnimatedTextures = true;
      this.setForgeKeybindProperties();
      this.mc = var1;
      this.optionsFile = new File(var2, "options.txt");
      if (var1.isJava64bit() && Runtime.getRuntime().maxMemory() >= 1000000000L) {
         Оь.RENDER_DISTANCE.setMaxValue(32.0F);
         long var3 = 1000000L;
         if (Runtime.getRuntime().maxMemory() >= 1500L * var3) {
            Оь.RENDER_DISTANCE.setMaxValue(48.0F);
         }

         if (Runtime.getRuntime().maxMemory() >= 2500L * var3) {
            Оь.RENDER_DISTANCE.setMaxValue(64.0F);
         }
      } else {
         Оь.RENDER_DISTANCE.setMaxValue(16.0F);
      }

      this.renderDistanceChunks = var1.isJava64bit() ? 12 : 8;
      this.syncChunkWrites = 诶У.getOSType() == эЙ.WINDOWS;
      this.optionsFileOF = new File(var2, "optionsof.txt");
      this.framerateLimit = (int)Оь.FRAMERATE_LIMIT.getMaxValue();
      this.ofKeyBindZoom = new иЖ("of.key.zoom", 67, "key.categories.misc");
      this.keyBindings = (иЖ[])ArrayUtils.add(this.keyBindings, this.ofKeyBindZoom);
      this.keyBindings = KeyBindingRegistryImpl.process(this.keyBindings);
      _и.4(this.keyBindings, new иЖ[]{this.ofKeyBindZoom});
      this.renderDistanceChunks = 8;
      this.loadOptions();
      Config.setGameSettings(this);
   }

   public float getSoundLevel(А衣 var1) {
      return this.soundLevels.containsKey(var1) ? (Float)this.soundLevels.get(var1) : 1.0F;
   }

   public lз getCloudOption() {
      return this.renderDistanceChunks >= 4 ? this.cloudOption : lз.OFF;
   }

   private static int nextValue(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      if (var2 < 0) {
         return var1[0];
      } else {
         if (++var2 >= var1.length) {
            var2 = 0;
         }

         return var1[var2];
      }
   }

   public void saveOptions() {
      if (!Reflector.clientModLoaderIsLoading.3ч() || !Reflector.invokeStaticBoolean(Reflector.clientModLoaderIsLoading)) {
         this.keyBindings = KeyBindingRegistryImpl.process(this.keyBindings);
         PrintWriter var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.optionsFile), StandardCharsets.UTF_8));
         var1.println("version:" + Тщ.getVersion().getWorldVersion());
         var1.println("autoJump:" + Оь.AUTO_JUMP.get(this));
         var1.println("autoSuggestions:" + Оь.AUTO_SUGGEST_COMMANDS.get(this));
         var1.println("chatColors:" + Оь.CHAT_COLOR.get(this));
         var1.println("chatLinks:" + Оь.CHAT_LINKS.get(this));
         var1.println("chatLinksPrompt:" + Оь.CHAT_LINKS_PROMPT.get(this));
         var1.println("enableVsync:" + Оь.VSYNC.get(this));
         var1.println("entityShadows:" + Оь.ENTITY_SHADOWS.get(this));
         var1.println("forceUnicodeFont:" + Оь.FORCE_UNICODE_FONT.get(this));
         var1.println("discrete_mouse_scroll:" + Оь.DISCRETE_MOUSE_SCROLL.get(this));
         var1.println("invertYMouse:" + Оь.INVERT_MOUSE.get(this));
         var1.println("realmsNotifications:" + Оь.REALMS_NOTIFICATIONS.get(this));
         var1.println("reducedDebugInfo:" + Оь.REDUCED_DEBUG_INFO.get(this));
         var1.println("snooperEnabled:" + Оь.SNOOPER.get(this));
         var1.println("showSubtitles:" + Оь.SHOW_SUBTITLES.get(this));
         var1.println("touchscreen:" + Оь.TOUCHSCREEN.get(this));
         var1.println("fullscreen:" + Оь.FULLSCREEN.get(this));
         var1.println("bobView:" + Оь.VIEW_BOBBING.get(this));
         var1.println("toggleCrouch:" + this.toggleCrouch);
         var1.println("toggleSprint:" + this.toggleSprint);
         var1.println("mouseSensitivity:" + this.mouseSensitivity);
         var1.println("fov:" + (this.fov - 70.0) / 40.0);
         var1.println("screenEffectScale:" + this.screenEffectScale);
         var1.println("fovEffectScale:" + this.fovScaleEffect);
         var1.println("gamma:" + this.gamma);
         var1.println("renderDistance:" + this.renderDistanceChunks);
         var1.println("entityDistanceScaling:" + this.entityDistanceScaling);
         var1.println("guiScale:" + this.guiScale);
         var1.println("particles:" + this.particles.getId());
         var1.println("maxFps:" + this.framerateLimit);
         var1.println("difficulty:" + this.difficulty.getId());
         var1.println("graphicsMode:" + this.graphicFanciness.func_238162_a_());
         var1.println("ao:" + this.ambientOcclusionStatus.getId());
         var1.println("biomeBlendRadius:" + this.biomeBlendRadius);
         switch (кЮ.$SwitchMap$net$minecraft$client$settings$CloudOption[this.cloudOption.ordinal()]) {
            case 1:
               var1.println("renderClouds:true");
               break;
            case 2:
               var1.println("renderClouds:fast");
               break;
            case 3:
               var1.println("renderClouds:false");
         }

         var1.println("resourcePacks:" + GSON.toJson(this.resourcePacks));
         var1.println("incompatibleResourcePacks:" + GSON.toJson(this.incompatibleResourcePacks));
         var1.println("lastServer:" + this.lastServer);
         var1.println("lang:" + this.language);
         var1.println("chatVisibility:" + this.chatVisibility.getId());
         var1.println("chatOpacity:" + this.chatOpacity);
         var1.println("chatLineSpacing:" + this.chatLineSpacing);
         var1.println("textBackgroundOpacity:" + this.accessibilityTextBackgroundOpacity);
         var1.println("backgroundForChatOnly:" + this.accessibilityTextBackground);
         if (this.mc.getMainWindow().getVideoMode().isPresent()) {
            var1.println("fullscreenResolution:" + ((кК)this.mc.getMainWindow().getVideoMode().get()).getSettingsString());
         }

         var1.println("hideServerAddress:" + this.hideServerAddress);
         var1.println("advancedItemTooltips:" + this.advancedItemTooltips);
         var1.println("pauseOnLostFocus:" + this.pauseOnLostFocus);
         var1.println("overrideWidth:" + this.overrideWidth);
         var1.println("overrideHeight:" + this.overrideHeight);
         var1.println("heldItemTooltips:" + this.heldItemTooltips);
         var1.println("chatHeightFocused:" + this.chatHeightFocused);
         var1.println("chatDelay: " + this.chatDelay);
         var1.println("chatHeightUnfocused:" + this.chatHeightUnfocused);
         var1.println("chatScale:" + this.chatScale);
         var1.println("chatWidth:" + (float)this.chatWidth);
         var1.println("mipmapLevels:" + this.mipmapLevels);
         var1.println("useNativeTransport:" + this.useNativeTransport);
         var1.println("mainHand:" + (this.mainHand == аь.LEFT ? "left" : "right"));
         var1.println("attackIndicator:" + this.attackIndicator.getId());
         var1.println("narrator:" + this.narrator.getId());
         var1.println("tutorialStep:" + this.tutorialStep.getName());
         var1.println("mouseWheelSensitivity:" + this.mouseWheelSensitivity);
         var1.println("rawMouseInput:" + Оь.RAW_MOUSE_INPUT.get(this));
         var1.println("glDebugVerbosity:" + this.glDebugVerbosity);
         var1.println("skipMultiplayerWarning:" + this.skipMultiplayerWarning);
         var1.println("hideMatchedNames:" + this.field_244794_ae);
         var1.println("joinedFirstServer:" + this.field_244601_E);
         var1.println("syncChunkWrites:" + this.syncChunkWrites);

         for (иЖ var5 : this.keyBindings) {
            if (Reflector.keyBindingGetKeyModifier.3ч()) {
               String var6 = "key_" + var5.getKeyDescription() + ":" + var5.getTranslationKey();
               Object var7 = Reflector.invokeObject(var5, Reflector.keyBindingGetKeyModifier);
               Object var8 = Reflector.getStaticField(Reflector.keyModifierNoneField);
               var1.println(var7 != var8 ? var6 + ":" + var7 : var6);
            } else {
               var1.println("key_" + var5.getKeyDescription() + ":" + var5.getTranslationKey());
            }
         }

         for (А衣 var15 : А衣.values()) {
            var1.println("soundCategory_" + var15.getName() + ":" + this.getSoundLevel(var15));
         }

         for (54 var16 : 54.values()) {
            var1.println("modelPart_" + var16.getPartName() + ":" + this.setModelParts.contains(var16));
         }

         var1.close();
         this.saveOfOptions();
         this.sendSettingsToServer();
      }
   }

   public Set getModelParts() {
      return ImmutableSet.copyOf(this.setModelParts);
   }

   public int getTextBackgroundColor(float var1) {
      return (int)(this.getTextBackgroundOpacity(var1) * 255.0F) << 24 & 0xFF000000;
   }

   public щЖ getKeyComponentOF(Оь var1) {
      String var2 = this.getKeyBindingOF(var1);
      return new аЖ(var2);
   }

   public void resetSettings() {
      this.renderDistanceChunks = 8;
      this.entityDistanceScaling = 1.0F;
      this.viewBobbing = true;
      this.framerateLimit = (int)Оь.FRAMERATE_LIMIT.getMaxValue();
      this.vsync = false;
      this.updateVSync();
      this.mipmapLevels = 4;
      this.graphicFanciness = ЫЛ.FANCY;
      this.ambientOcclusionStatus = С7.MAX;
      this.cloudOption = lз.FANCY;
      this.fov = 70.0;
      this.gamma = 0.0;
      this.guiScale = 0;
      this.particles = 3Л.ALL;
      this.heldItemTooltips = true;
      this.forceUnicodeFont = false;
      this.ofFogType = 1;
      this.ofFogStart = 0.8F;
      this.ofMipmapType = 0;
      this.ofOcclusionFancy = false;
      this.ofSmartAnimations = false;
      this.ofSmoothFps = false;
      Config.updateCpuCount();
      this.ofSmoothWorld = Config.isCustomItems();
      this.ofLazyChunkLoading = false;
      this.ofRenderRegions = false;
      this.ofFastMath = false;
      this.ofFastRender = false;
      this.ofTranslucentBlocks = 0;
      this.ofDynamicFov = true;
      this.ofAlternateBlocks = true;
      this.ofDynamicLights = 3;
      this.ofScreenshotSize = 1;
      this.ofCustomEntityModels = true;
      this.ofCustomGuis = true;
      this.ofShowGlErrors = true;
      this.ofChatBackground = 0;
      this.ofChatShadow = true;
      this.ofAoLevel = 1.0;
      this.ofAaLevel = 0;
      this.ofAfLevel = 1;
      this.ofClouds = 0;
      this.ofCloudsHeight = 0.0;
      this.ofTrees = 0;
      this.ofRain = 0;
      this.ofBetterGrass = 3;
      this.ofAutoSaveTicks = 4000;
      this.ofLagometer = false;
      this.ofShowFps = false;
      this.ofProfiler = false;
      this.ofWeather = true;
      this.ofSky = true;
      this.ofStars = true;
      this.ofSunMoon = true;
      this.ofVignette = 0;
      this.ofChunkUpdates = 1;
      this.ofChunkUpdatesDynamic = false;
      this.ofTime = 0;
      this.ofBetterSnow = false;
      this.ofSwampColors = true;
      this.ofRandomEntities = true;
      this.biomeBlendRadius = 2;
      this.ofCustomFonts = true;
      this.ofCustomColors = true;
      this.ofCustomItems = true;
      this.ofCustomSky = true;
      this.ofShowCapes = true;
      this.ofConnectedTextures = 2;
      this.ofNaturalTextures = false;
      this.ofEmissiveTextures = true;
      this.ofAnimatedWater = 0;
      this.ofAnimatedLava = 0;
      this.ofAnimatedFire = true;
      this.ofAnimatedPortal = true;
      this.ofAnimatedRedstone = true;
      this.ofAnimatedExplosion = true;
      this.ofAnimatedFlame = true;
      this.ofAnimatedSmoke = true;
      this.ofVoidParticles = true;
      this.ofWaterParticles = true;
      this.ofRainSplash = true;
      this.ofPortalParticles = true;
      this.ofPotionParticles = true;
      this.ofFireworkParticles = true;
      this.ofDrippingWaterLava = true;
      this.ofAnimatedTerrain = true;
      this.ofAnimatedTextures = true;
      ShadersRender.setShaderPack("OFF");
      ShadersRender.shaderPackTextureFilterMin = 0;
      ShadersRender.endGbuffersEntities();
      ShadersRender.saveShaderConfig();
      this.mc.scheduleResourcesRefresh();
      this.saveOptions();
   }

   public void loadOfOptions() {
      File var1 = this.optionsFileOF;
      if (!var1.exists()) {
         var1 = this.optionsFile;
      }

      if (var1.exists()) {
         BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8));
         String var3 = "";

         while ((var3 = var2.readLine()) != null) {
            String[] var4 = var3.split(":");
            if (var4[0].equals("ofRenderDistanceChunks") && var4.length >= 2) {
               this.renderDistanceChunks = Integer.valueOf(var4[1]);
               this.renderDistanceChunks = Config.clampInt(this.renderDistanceChunks, 2, 1024);
            }

            if (var4[0].equals("ofFogType") && var4.length >= 2) {
               this.ofFogType = Integer.valueOf(var4[1]);
               this.ofFogType = Config.clampInt(this.ofFogType, 1, 3);
            }

            if (var4[0].equals("ofFogStart") && var4.length >= 2) {
               this.ofFogStart = Float.valueOf(var4[1]);
               if (this.ofFogStart < 0.2F) {
                  this.ofFogStart = 0.2F;
               }

               if (this.ofFogStart > 0.81F) {
                  this.ofFogStart = 0.8F;
               }
            }

            if (var4[0].equals("ofMipmapType") && var4.length >= 2) {
               this.ofMipmapType = Integer.valueOf(var4[1]);
               this.ofMipmapType = Config.clampInt(this.ofMipmapType, 0, 3);
            }

            if (var4[0].equals("ofOcclusionFancy") && var4.length >= 2) {
               this.ofOcclusionFancy = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSmoothFps") && var4.length >= 2) {
               this.ofSmoothFps = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSmoothWorld") && var4.length >= 2) {
               this.ofSmoothWorld = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAoLevel") && var4.length >= 2) {
               this.ofAoLevel = (double)Float.valueOf(var4[1]).floatValue();
               this.ofAoLevel = Config.clampDouble(this.ofAoLevel, 0.0, 1.0);
            }

            if (var4[0].equals("ofClouds") && var4.length >= 2) {
               this.ofClouds = Integer.valueOf(var4[1]);
               this.ofClouds = Config.clampInt(this.ofClouds, 0, 3);
               this.updateRenderClouds();
            }

            if (var4[0].equals("ofCloudsHeight") && var4.length >= 2) {
               this.ofCloudsHeight = (double)Float.valueOf(var4[1]).floatValue();
               this.ofCloudsHeight = Config.clampDouble(this.ofCloudsHeight, 0.0, 1.0);
            }

            if (var4[0].equals("ofTrees") && var4.length >= 2) {
               this.ofTrees = Integer.valueOf(var4[1]);
               this.ofTrees = limit(this.ofTrees, OF_TREES_VALUES);
            }

            if (var4[0].equals("ofDroppedItems") && var4.length >= 2) {
               this.ofDroppedItems = Integer.valueOf(var4[1]);
               this.ofDroppedItems = Config.clampInt(this.ofDroppedItems, 0, 2);
            }

            if (var4[0].equals("ofRain") && var4.length >= 2) {
               this.ofRain = Integer.valueOf(var4[1]);
               this.ofRain = Config.clampInt(this.ofRain, 0, 3);
            }

            if (var4[0].equals("ofAnimatedWater") && var4.length >= 2) {
               this.ofAnimatedWater = Integer.valueOf(var4[1]);
               this.ofAnimatedWater = Config.clampInt(this.ofAnimatedWater, 0, 2);
            }

            if (var4[0].equals("ofAnimatedLava") && var4.length >= 2) {
               this.ofAnimatedLava = Integer.valueOf(var4[1]);
               this.ofAnimatedLava = Config.clampInt(this.ofAnimatedLava, 0, 2);
            }

            if (var4[0].equals("ofAnimatedFire") && var4.length >= 2) {
               this.ofAnimatedFire = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedPortal") && var4.length >= 2) {
               this.ofAnimatedPortal = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedRedstone") && var4.length >= 2) {
               this.ofAnimatedRedstone = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedExplosion") && var4.length >= 2) {
               this.ofAnimatedExplosion = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedFlame") && var4.length >= 2) {
               this.ofAnimatedFlame = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedSmoke") && var4.length >= 2) {
               this.ofAnimatedSmoke = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofVoidParticles") && var4.length >= 2) {
               this.ofVoidParticles = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofWaterParticles") && var4.length >= 2) {
               this.ofWaterParticles = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofPortalParticles") && var4.length >= 2) {
               this.ofPortalParticles = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofPotionParticles") && var4.length >= 2) {
               this.ofPotionParticles = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofFireworkParticles") && var4.length >= 2) {
               this.ofFireworkParticles = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofDrippingWaterLava") && var4.length >= 2) {
               this.ofDrippingWaterLava = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedTerrain") && var4.length >= 2) {
               this.ofAnimatedTerrain = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAnimatedTextures") && var4.length >= 2) {
               this.ofAnimatedTextures = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofRainSplash") && var4.length >= 2) {
               this.ofRainSplash = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofLagometer") && var4.length >= 2) {
               this.ofLagometer = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofShowFps") && var4.length >= 2) {
               this.ofShowFps = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAutoSaveTicks") && var4.length >= 2) {
               this.ofAutoSaveTicks = Integer.valueOf(var4[1]);
               this.ofAutoSaveTicks = Config.clampInt(this.ofAutoSaveTicks, 40, 40000);
            }

            if (var4[0].equals("ofBetterGrass") && var4.length >= 2) {
               this.ofBetterGrass = Integer.valueOf(var4[1]);
               this.ofBetterGrass = Config.clampInt(this.ofBetterGrass, 1, 3);
            }

            if (var4[0].equals("ofConnectedTextures") && var4.length >= 2) {
               this.ofConnectedTextures = Integer.valueOf(var4[1]);
               this.ofConnectedTextures = Config.clampInt(this.ofConnectedTextures, 1, 3);
            }

            if (var4[0].equals("ofWeather") && var4.length >= 2) {
               this.ofWeather = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSky") && var4.length >= 2) {
               this.ofSky = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofStars") && var4.length >= 2) {
               this.ofStars = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSunMoon") && var4.length >= 2) {
               this.ofSunMoon = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofVignette") && var4.length >= 2) {
               this.ofVignette = Integer.valueOf(var4[1]);
               this.ofVignette = Config.clampInt(this.ofVignette, 0, 2);
            }

            if (var4[0].equals("ofChunkUpdates") && var4.length >= 2) {
               this.ofChunkUpdates = Integer.valueOf(var4[1]);
               this.ofChunkUpdates = Config.clampInt(this.ofChunkUpdates, 1, 5);
            }

            if (var4[0].equals("ofChunkUpdatesDynamic") && var4.length >= 2) {
               this.ofChunkUpdatesDynamic = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofTime") && var4.length >= 2) {
               this.ofTime = Integer.valueOf(var4[1]);
               this.ofTime = Config.clampInt(this.ofTime, 0, 2);
            }

            if (var4[0].equals("ofAaLevel") && var4.length >= 2) {
               this.ofAaLevel = Integer.valueOf(var4[1]);
               this.ofAaLevel = Config.clampInt(this.ofAaLevel, 0, 16);
            }

            if (var4[0].equals("ofAfLevel") && var4.length >= 2) {
               this.ofAfLevel = Integer.valueOf(var4[1]);
               this.ofAfLevel = Config.clampInt(this.ofAfLevel, 1, 16);
            }

            if (var4[0].equals("ofProfiler") && var4.length >= 2) {
               this.ofProfiler = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofBetterSnow") && var4.length >= 2) {
               this.ofBetterSnow = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSwampColors") && var4.length >= 2) {
               this.ofSwampColors = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofRandomEntities") && var4.length >= 2) {
               this.ofRandomEntities = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofCustomFonts") && var4.length >= 2) {
               this.ofCustomFonts = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofCustomColors") && var4.length >= 2) {
               this.ofCustomColors = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofCustomItems") && var4.length >= 2) {
               this.ofCustomItems = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofCustomSky") && var4.length >= 2) {
               this.ofCustomSky = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofShowCapes") && var4.length >= 2) {
               this.ofShowCapes = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofNaturalTextures") && var4.length >= 2) {
               this.ofNaturalTextures = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofEmissiveTextures") && var4.length >= 2) {
               this.ofEmissiveTextures = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofLazyChunkLoading") && var4.length >= 2) {
               this.ofLazyChunkLoading = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofRenderRegions") && var4.length >= 2) {
               this.ofRenderRegions = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofSmartAnimations") && var4.length >= 2) {
               this.ofSmartAnimations = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofDynamicFov") && var4.length >= 2) {
               this.ofDynamicFov = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofAlternateBlocks") && var4.length >= 2) {
               this.ofAlternateBlocks = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofDynamicLights") && var4.length >= 2) {
               this.ofDynamicLights = Integer.valueOf(var4[1]);
               this.ofDynamicLights = limit(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
            }

            if (var4[0].equals("ofScreenshotSize") && var4.length >= 2) {
               this.ofScreenshotSize = Integer.valueOf(var4[1]);
               this.ofScreenshotSize = Config.clampInt(this.ofScreenshotSize, 1, 4);
            }

            if (var4[0].equals("ofCustomEntityModels") && var4.length >= 2) {
               this.ofCustomEntityModels = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofCustomGuis") && var4.length >= 2) {
               this.ofCustomGuis = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofShowGlErrors") && var4.length >= 2) {
               this.ofShowGlErrors = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofFastMath") && var4.length >= 2) {
               this.ofFastMath = Boolean.valueOf(var4[1]);
               УХ.fastMath = this.ofFastMath;
            }

            if (var4[0].equals("ofFastRender") && var4.length >= 2) {
               this.ofFastRender = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("ofTranslucentBlocks") && var4.length >= 2) {
               this.ofTranslucentBlocks = Integer.valueOf(var4[1]);
               this.ofTranslucentBlocks = Config.clampInt(this.ofTranslucentBlocks, 0, 2);
            }

            if (var4[0].equals("ofChatBackground") && var4.length >= 2) {
               this.ofChatBackground = Integer.valueOf(var4[1]);
            }

            if (var4[0].equals("ofChatShadow") && var4.length >= 2) {
               this.ofChatShadow = Boolean.valueOf(var4[1]);
            }

            if (var4[0].equals("key_" + this.ofKeyBindZoom.getKeyDescription())) {
               this.ofKeyBindZoom.bind(Я4.getInputByName(var4[1]));
            }
         }

         _и.4(this.keyBindings, new иЖ[]{this.ofKeyBindZoom});
         иЖ.resetKeyBindingArrayAndHash();
         var2.close();
      }
   }

   private static int limit(int var0, int[] var1) {
      int var2 = indexOf(var0, var1);
      return var2 < 0 ? var1[0] : var0;
   }

   public void updateVSync() {
      if (this.mc.getMainWindow() != null) {
         this.mc.getMainWindow().setVsync(this.vsync);
      }
   }

   public Ун getPointOfView() {
      return this.pointOfView;
   }

   public void setOptionFloatValueOF(Оь var1, double var2) {
      if (var1 == Оь.CLOUD_HEIGHT) {
         this.ofCloudsHeight = var2;
      }

      if (var1 == Оь.AO_LEVEL) {
         this.ofAoLevel = var2;
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.AA_LEVEL) {
         int var4 = (int)var2;
         if (var4 > 0 && Config.isShaders()) {
            Config.method6839(OptiFineLanguageManager.translate("of.message.aa.shaders1"), OptiFineLanguageManager.translate("of.message.aa.shaders2"));
            return;
         }

         if (var4 > 0 && Config.isFabulous()) {
            Config.method6839(OptiFineLanguageManager.translate("of.message.aa.gf1"), OptiFineLanguageManager.translate("of.message.aa.gf2"));
            return;
         }

         this.ofAaLevel = var4;
         this.ofAaLevel = Config.clampInt(this.ofAaLevel, 0, 16);
      }

      if (var1 == Оь.AF_LEVEL) {
         int var5 = (int)var2;
         this.ofAfLevel = var5;
         this.ofAfLevel = Config.clampInt(this.ofAfLevel, 1, 16);
         this.mc.scheduleResourcesRefresh();
         ShadersRender.endGbuffersEntities();
      }

      if (var1 == Оь.MIPMAP_TYPE) {
         int var6 = (int)var2;
         this.ofMipmapType = Config.clampInt(var6, 0, 3);
         this.updateMipmaps();
      }
   }

   public void setKeyBindingCode(иЖ var1, ЭП var2) {
      this.keyBindings = KeyBindingRegistryImpl.process(this.keyBindings);
      var1.bind(var2);
      this.saveOptions();
   }

   public boolean isUsingNativeTransport() {
      return this.useNativeTransport;
   }

   public void setAllAnimations(boolean var1) {
      int var2 = var1 ? 0 : 2;
      this.ofAnimatedWater = var2;
      this.ofAnimatedLava = var2;
      this.ofAnimatedFire = var1;
      this.ofAnimatedPortal = var1;
      this.ofAnimatedRedstone = var1;
      this.ofAnimatedExplosion = var1;
      this.ofAnimatedFlame = var1;
      this.ofAnimatedSmoke = var1;
      this.ofVoidParticles = var1;
      this.ofWaterParticles = var1;
      this.ofRainSplash = var1;
      this.ofPortalParticles = var1;
      this.ofPotionParticles = var1;
      this.ofFireworkParticles = var1;
      this.particles = var1 ? 3Л.ALL : 3Л.MINIMAL;
      this.ofDrippingWaterLava = var1;
      this.ofAnimatedTerrain = var1;
      this.ofAnimatedTextures = var1;
   }

   public void loadOptions() {
      this.keyBindings = KeyBindingRegistryImpl.process(this.keyBindings);
      if (this.optionsFile.exists()) {
         this.soundLevels.clear();
         ЛЛ var1 = new ЛЛ();
         BufferedReader var2 = Files.newReader(this.optionsFile, Charsets.UTF_8);
         var2.lines().forEach(var1x -> {
            Iterator var2x = KEY_VALUE_SPLITTER.split(var1x).iterator();
            var1.putString((String)var2x.next(), (String)var2x.next());
         });
         if (var2 != null) {
            var2.close();
         }

         ЛЛ var12 = this.dataFix(var1);
         if (!var12.contains("graphicsMode") && var12.contains("fancyGraphics")) {
            if ("true".equals(var12.getString("fancyGraphics"))) {
               this.graphicFanciness = ЫЛ.FANCY;
            } else {
               this.graphicFanciness = ЫЛ.FAST;
            }
         }

         for (String var4 : var12.keySet()) {
            String var5 = var12.getString(var4);
            if ("autoJump".equals(var4)) {
               Оь.AUTO_JUMP.set(this, var5);
            }

            if ("autoSuggestions".equals(var4)) {
               Оь.AUTO_SUGGEST_COMMANDS.set(this, var5);
            }

            if ("chatColors".equals(var4)) {
               Оь.CHAT_COLOR.set(this, var5);
            }

            if ("chatLinks".equals(var4)) {
               Оь.CHAT_LINKS.set(this, var5);
            }

            if ("chatLinksPrompt".equals(var4)) {
               Оь.CHAT_LINKS_PROMPT.set(this, var5);
            }

            if ("enableVsync".equals(var4)) {
               Оь.VSYNC.set(this, var5);
               if (this.vsync) {
                  this.framerateLimit = (int)Оь.FRAMERATE_LIMIT.getMaxValue();
               }

               this.updateVSync();
            }

            if ("entityShadows".equals(var4)) {
               Оь.ENTITY_SHADOWS.set(this, var5);
            }

            if ("forceUnicodeFont".equals(var4)) {
               Оь.FORCE_UNICODE_FONT.set(this, var5);
            }

            if ("discrete_mouse_scroll".equals(var4)) {
               Оь.DISCRETE_MOUSE_SCROLL.set(this, var5);
            }

            if ("invertYMouse".equals(var4)) {
               Оь.INVERT_MOUSE.set(this, var5);
            }

            if ("realmsNotifications".equals(var4)) {
               Оь.REALMS_NOTIFICATIONS.set(this, var5);
            }

            if ("reducedDebugInfo".equals(var4)) {
               Оь.REDUCED_DEBUG_INFO.set(this, var5);
            }

            if ("showSubtitles".equals(var4)) {
               Оь.SHOW_SUBTITLES.set(this, var5);
            }

            if ("snooperEnabled".equals(var4)) {
               Оь.SNOOPER.set(this, var5);
            }

            if ("touchscreen".equals(var4)) {
               Оь.TOUCHSCREEN.set(this, var5);
            }

            if ("fullscreen".equals(var4)) {
               Оь.FULLSCREEN.set(this, var5);
            }

            if ("bobView".equals(var4)) {
               Оь.VIEW_BOBBING.set(this, var5);
            }

            if ("toggleCrouch".equals(var4)) {
               this.toggleCrouch = "true".equals(var5);
            }

            if ("toggleSprint".equals(var4)) {
               this.toggleSprint = "true".equals(var5);
            }

            if ("mouseSensitivity".equals(var4)) {
               this.mouseSensitivity = (double)parseFloat(var5);
            }

            if ("fov".equals(var4)) {
               this.fov = (double)(parseFloat(var5) * 40.0F + 70.0F);
            }

            if ("screenEffectScale".equals(var4)) {
               this.screenEffectScale = parseFloat(var5);
            }

            if ("fovEffectScale".equals(var4)) {
               this.fovScaleEffect = parseFloat(var5);
            }

            if ("gamma".equals(var4)) {
               this.gamma = (double)parseFloat(var5);
            }

            if ("renderDistance".equals(var4)) {
               this.renderDistanceChunks = Integer.parseInt(var5);
            }

            if ("entityDistanceScaling".equals(var4)) {
               this.entityDistanceScaling = Float.parseFloat(var5);
            }

            if ("guiScale".equals(var4)) {
               this.guiScale = Integer.parseInt(var5);
            }

            if ("particles".equals(var4)) {
               this.particles = 3Л.byId(Integer.parseInt(var5));
            }

            if ("maxFps".equals(var4)) {
               this.framerateLimit = Integer.parseInt(var5);
               if (this.vsync) {
                  this.framerateLimit = (int)Оь.FRAMERATE_LIMIT.getMaxValue();
               }

               if (this.framerateLimit <= 0) {
                  this.framerateLimit = (int)Оь.FRAMERATE_LIMIT.getMaxValue();
               }

               if (this.mc.getMainWindow() != null) {
                  this.mc.getMainWindow().setFramerateLimit(this.framerateLimit);
               }
            }

            if ("difficulty".equals(var4)) {
               this.difficulty = яl.byId(Integer.parseInt(var5));
            }

            if ("graphicsMode".equals(var4)) {
               this.graphicFanciness = ЫЛ.func_238163_a_(Integer.parseInt(var5));
               this.updateRenderClouds();
            }

            if ("tutorialStep".equals(var4)) {
               this.tutorialStep = СI.byName(var5);
            }

            if ("ao".equals(var4)) {
               if ("true".equals(var5)) {
                  this.ambientOcclusionStatus = С7.MAX;
               } else if ("false".equals(var5)) {
                  this.ambientOcclusionStatus = С7.OFF;
               } else {
                  this.ambientOcclusionStatus = С7.getValue(Integer.parseInt(var5));
               }
            }

            if ("renderClouds".equals(var4)) {
               if ("true".equals(var5)) {
                  this.cloudOption = lз.FANCY;
               } else if ("false".equals(var5)) {
                  this.cloudOption = lз.OFF;
               } else if ("fast".equals(var5)) {
                  this.cloudOption = lз.FAST;
               }
            }

            if ("attackIndicator".equals(var4)) {
               this.attackIndicator = Кн.byId(Integer.parseInt(var5));
            }

            if ("resourcePacks".equals(var4)) {
               this.resourcePacks = (List)必Ь.fromJSONUnlenient(GSON, var5, TYPE_LIST_STRING);
               if (this.resourcePacks == null) {
                  this.resourcePacks = Lists.newArrayList();
               }
            }

            if ("incompatibleResourcePacks".equals(var4)) {
               this.incompatibleResourcePacks = (List)必Ь.fromJSONUnlenient(GSON, var5, TYPE_LIST_STRING);
               if (this.incompatibleResourcePacks == null) {
                  this.incompatibleResourcePacks = Lists.newArrayList();
               }
            }

            if ("lastServer".equals(var4)) {
               this.lastServer = var5;
            }

            if ("lang".equals(var4)) {
               this.language = var5;
            }

            if ("chatVisibility".equals(var4)) {
               this.chatVisibility = дэ.getValue(Integer.parseInt(var5));
            }

            if ("chatOpacity".equals(var4)) {
               this.chatOpacity = (double)parseFloat(var5);
            }

            if ("chatLineSpacing".equals(var4)) {
               this.chatLineSpacing = (double)parseFloat(var5);
            }

            if ("textBackgroundOpacity".equals(var4)) {
               this.accessibilityTextBackgroundOpacity = (double)parseFloat(var5);
            }

            if ("backgroundForChatOnly".equals(var4)) {
               this.accessibilityTextBackground = "true".equals(var5);
            }

            if ("fullscreenResolution".equals(var4)) {
               this.fullscreenResolution = var5;
            }

            if ("hideServerAddress".equals(var4)) {
               this.hideServerAddress = "true".equals(var5);
            }

            if ("advancedItemTooltips".equals(var4)) {
               this.advancedItemTooltips = "true".equals(var5);
            }

            if ("pauseOnLostFocus".equals(var4)) {
               this.pauseOnLostFocus = "true".equals(var5);
            }

            if ("overrideHeight".equals(var4)) {
               this.overrideHeight = Integer.parseInt(var5);
            }

            if ("overrideWidth".equals(var4)) {
               this.overrideWidth = Integer.parseInt(var5);
            }

            if ("heldItemTooltips".equals(var4)) {
               this.heldItemTooltips = "true".equals(var5);
            }

            if ("chatHeightFocused".equals(var4)) {
               this.chatHeightFocused = (double)parseFloat(var5);
            }

            if ("chatDelay".equals(var4)) {
               this.chatDelay = (double)parseFloat(var5);
            }

            if ("chatHeightUnfocused".equals(var4)) {
               this.chatHeightUnfocused = (double)parseFloat(var5);
            }

            if ("chatScale".equals(var4)) {
               this.chatScale = (double)parseFloat(var5);
            }

            if ("chatWidth".equals(var4)) {
               this.chatWidth = (double)parseFloat(var5);
            }

            if ("mipmapLevels".equals(var4)) {
               this.mipmapLevels = Integer.parseInt(var5);
            }

            if ("useNativeTransport".equals(var4)) {
               this.useNativeTransport = "true".equals(var5);
            }

            if ("mainHand".equals(var4)) {
               this.mainHand = "left".equals(var5) ? аь.LEFT : аь.RIGHT;
            }

            if ("narrator".equals(var4)) {
               this.narrator = Oщ.byId(Integer.parseInt(var5));
            }

            if ("biomeBlendRadius".equals(var4)) {
               this.biomeBlendRadius = Integer.parseInt(var5);
            }

            if ("mouseWheelSensitivity".equals(var4)) {
               this.mouseWheelSensitivity = (double)parseFloat(var5);
            }

            if ("rawMouseInput".equals(var4)) {
               this.rawMouseInput = "true".equals(var5);
            }

            if ("glDebugVerbosity".equals(var4)) {
               this.glDebugVerbosity = Integer.parseInt(var5);
            }

            if ("skipMultiplayerWarning".equals(var4)) {
               this.skipMultiplayerWarning = "true".equals(var5);
            }

            if ("hideMatchedNames".equals(var4)) {
               this.field_244794_ae = "true".equals(var5);
            }

            if ("joinedFirstServer".equals(var4)) {
               this.field_244601_E = "true".equals(var5);
            }

            if ("syncChunkWrites".equals(var4)) {
               this.syncChunkWrites = "true".equals(var5);
            }

            for (иЖ var9 : this.keyBindings) {
               if (var4.equals("key_" + var9.getKeyDescription())) {
                  if (Reflector.keyModifierValueFromString2.3ч()) {
                     if (var5.indexOf(58) != -1) {
                        String[] var10 = var5.split(":");
                        Object var11 = Reflector.invokeStaticObject(Reflector.keyModifierValueFromString2, var10[1]);
                        Reflector.invokeObject(var9, Reflector.keyBindingSetKeyModifierAndCode, var11, Я4.getInputByName(var10[0]));
                     } else {
                        Object var21 = Reflector.getStaticField(Reflector.keyModifierNoneField);
                        Reflector.invokeObject(var9, Reflector.keyBindingSetKeyModifierAndCode, var21, Я4.getInputByName(var5));
                     }
                  } else {
                     var9.bind(Я4.getInputByName(var5));
                  }
               }
            }

            for (А衣 var19 : А衣.values()) {
               if (var4.equals("soundCategory_" + var19.getName())) {
                  this.soundLevels.put(var19, parseFloat(var5));
               }
            }

            for (54 var20 : 54.values()) {
               if (var4.equals("modelPart_" + var20.getPartName())) {
                  this.setModelPartEnabled(var20, "true".equals(var5));
               }
            }
         }

         иЖ.resetKeyBindingArrayAndHash();
         this.loadOfOptions();
      }
   }

   public void setSoundLevel(А衣 var1, float var2) {
      this.soundLevels.put(var1, var2);
      this.mc.getSoundHandler().setSoundLevel(var1, var2);
   }

   public float getTextBackgroundOpacity(float var1) {
      return this.accessibilityTextBackground ? var1 : (float)this.accessibilityTextBackgroundOpacity;
   }

   private ЛЛ dataFix(ЛЛ var1) {
      int var2 = 0;
      var2 = Integer.parseInt(var1.getString("version"));
      return ЦР.update(this.mc.getDataFixer(), пС.OPTIONS, var1, var2);
   }

   public void fillResourcePackList(9Э var1) {
      LinkedHashSet var2 = Sets.newLinkedHashSet();
      Iterator var3 = this.resourcePacks.iterator();

      while (var3.hasNext()) {
         String var4 = (String)var3.next();
         эд var5 = var1.getPackInfo(var4);
         if (var5 == null && !var4.startsWith("file/")) {
            var5 = var1.getPackInfo("file/" + var4);
         }

         if (var5 == null) {
            LOGGER.warn("Removed resource pack {} from options because it doesn't seem to exist anymore", var4);
            var3.remove();
         } else if (!var5.getCompatibility().isCompatible() && !this.incompatibleResourcePacks.contains(var4)) {
            LOGGER.warn("Removed resource pack {} from options because it is no longer compatible", var4);
            var3.remove();
         } else if (var5.getCompatibility().isCompatible() && this.incompatibleResourcePacks.contains(var4)) {
            LOGGER.info("Removed resource pack {} from incompatibility list because it's now compatible", var4);
            this.incompatibleResourcePacks.remove(var4);
         } else {
            var2.add(var5.getName());
         }
      }

      var1.setEnabledPacks(var2);
   }

   public double getOptionFloatValueOF(Оь var1) {
      if (var1 == Оь.CLOUD_HEIGHT) {
         return this.ofCloudsHeight;
      } else if (var1 == Оь.AO_LEVEL) {
         return this.ofAoLevel;
      } else if (var1 == Оь.AA_LEVEL) {
         return (double)this.ofAaLevel;
      } else if (var1 == Оь.AF_LEVEL) {
         return (double)this.ofAfLevel;
      } else if (var1 == Оь.MIPMAP_TYPE) {
         return (double)this.ofMipmapType;
      } else if (var1 != Оь.FRAMERATE_LIMIT) {
         return Float.MAX_VALUE;
      } else {
         return (double)this.framerateLimit == Оь.FRAMERATE_LIMIT.getMaxValue() && this.vsync ? 0.0 : (double)this.framerateLimit;
      }
   }

   public void updateRenderClouds() {
      switch (this.ofClouds) {
         case 1:
            this.cloudOption = lз.FAST;
            break;
         case 2:
            this.cloudOption = lз.FANCY;
            break;
         case 3:
            this.cloudOption = lз.OFF;
            break;
         default:
            if (this.graphicFanciness != ЫЛ.FAST) {
               this.cloudOption = lз.FANCY;
            } else {
               this.cloudOption = lз.FAST;
            }
      }

      if (this.graphicFanciness == ЫЛ.FABULOUS) {
         Б弟 var1 = 西ж.getInstance().worldRenderer;
         if (var1 != null) {
            жд var2 = var1.func_239232_u_();
            if (var2 != null) {
               var2.framebufferClear(西ж.IS_RUNNING_ON_MAC);
            }
         }
      }
   }

   public void saveOfOptions() {
      PrintWriter var1 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(this.optionsFileOF), StandardCharsets.UTF_8));
      var1.println("ofFogType:" + this.ofFogType);
      var1.println("ofFogStart:" + this.ofFogStart);
      var1.println("ofMipmapType:" + this.ofMipmapType);
      var1.println("ofOcclusionFancy:" + this.ofOcclusionFancy);
      var1.println("ofSmoothFps:" + this.ofSmoothFps);
      var1.println("ofSmoothWorld:" + this.ofSmoothWorld);
      var1.println("ofAoLevel:" + this.ofAoLevel);
      var1.println("ofClouds:" + this.ofClouds);
      var1.println("ofCloudsHeight:" + this.ofCloudsHeight);
      var1.println("ofTrees:" + this.ofTrees);
      var1.println("ofDroppedItems:" + this.ofDroppedItems);
      var1.println("ofRain:" + this.ofRain);
      var1.println("ofAnimatedWater:" + this.ofAnimatedWater);
      var1.println("ofAnimatedLava:" + this.ofAnimatedLava);
      var1.println("ofAnimatedFire:" + this.ofAnimatedFire);
      var1.println("ofAnimatedPortal:" + this.ofAnimatedPortal);
      var1.println("ofAnimatedRedstone:" + this.ofAnimatedRedstone);
      var1.println("ofAnimatedExplosion:" + this.ofAnimatedExplosion);
      var1.println("ofAnimatedFlame:" + this.ofAnimatedFlame);
      var1.println("ofAnimatedSmoke:" + this.ofAnimatedSmoke);
      var1.println("ofVoidParticles:" + this.ofVoidParticles);
      var1.println("ofWaterParticles:" + this.ofWaterParticles);
      var1.println("ofPortalParticles:" + this.ofPortalParticles);
      var1.println("ofPotionParticles:" + this.ofPotionParticles);
      var1.println("ofFireworkParticles:" + this.ofFireworkParticles);
      var1.println("ofDrippingWaterLava:" + this.ofDrippingWaterLava);
      var1.println("ofAnimatedTerrain:" + this.ofAnimatedTerrain);
      var1.println("ofAnimatedTextures:" + this.ofAnimatedTextures);
      var1.println("ofRainSplash:" + this.ofRainSplash);
      var1.println("ofLagometer:" + this.ofLagometer);
      var1.println("ofShowFps:" + this.ofShowFps);
      var1.println("ofAutoSaveTicks:" + this.ofAutoSaveTicks);
      var1.println("ofBetterGrass:" + this.ofBetterGrass);
      var1.println("ofConnectedTextures:" + this.ofConnectedTextures);
      var1.println("ofWeather:" + this.ofWeather);
      var1.println("ofSky:" + this.ofSky);
      var1.println("ofStars:" + this.ofStars);
      var1.println("ofSunMoon:" + this.ofSunMoon);
      var1.println("ofVignette:" + this.ofVignette);
      var1.println("ofChunkUpdates:" + this.ofChunkUpdates);
      var1.println("ofChunkUpdatesDynamic:" + this.ofChunkUpdatesDynamic);
      var1.println("ofTime:" + this.ofTime);
      var1.println("ofAaLevel:" + this.ofAaLevel);
      var1.println("ofAfLevel:" + this.ofAfLevel);
      var1.println("ofProfiler:" + this.ofProfiler);
      var1.println("ofBetterSnow:" + this.ofBetterSnow);
      var1.println("ofSwampColors:" + this.ofSwampColors);
      var1.println("ofRandomEntities:" + this.ofRandomEntities);
      var1.println("ofCustomFonts:" + this.ofCustomFonts);
      var1.println("ofCustomColors:" + this.ofCustomColors);
      var1.println("ofCustomItems:" + this.ofCustomItems);
      var1.println("ofCustomSky:" + this.ofCustomSky);
      var1.println("ofShowCapes:" + this.ofShowCapes);
      var1.println("ofNaturalTextures:" + this.ofNaturalTextures);
      var1.println("ofEmissiveTextures:" + this.ofEmissiveTextures);
      var1.println("ofLazyChunkLoading:" + this.ofLazyChunkLoading);
      var1.println("ofRenderRegions:" + this.ofRenderRegions);
      var1.println("ofSmartAnimations:" + this.ofSmartAnimations);
      var1.println("ofDynamicFov:" + this.ofDynamicFov);
      var1.println("ofAlternateBlocks:" + this.ofAlternateBlocks);
      var1.println("ofDynamicLights:" + this.ofDynamicLights);
      var1.println("ofScreenshotSize:" + this.ofScreenshotSize);
      var1.println("ofCustomEntityModels:" + this.ofCustomEntityModels);
      var1.println("ofCustomGuis:" + this.ofCustomGuis);
      var1.println("ofShowGlErrors:" + this.ofShowGlErrors);
      var1.println("ofFastMath:" + this.ofFastMath);
      var1.println("ofFastRender:" + this.ofFastRender);
      var1.println("ofTranslucentBlocks:" + this.ofTranslucentBlocks);
      var1.println("ofChatBackground:" + this.ofChatBackground);
      var1.println("ofChatShadow:" + this.ofChatShadow);
      var1.println("key_" + this.ofKeyBindZoom.getKeyDescription() + ":" + this.ofKeyBindZoom.getTranslationKey());
      var1.close();
   }

   private static String getTranslation(String[] var0, int var1) {
      if (var1 < 0 || var1 >= var0.length) {
         var1 = 0;
      }

      return Х6.format(var0[var1]);
   }

   public void setModelPartEnabled(54 var1, boolean var2) {
      if (var2) {
         this.setModelParts.add(var1);
      } else {
         this.setModelParts.remove(var1);
      }

      this.sendSettingsToServer();
   }

   public void updateMipmaps() {
      this.mc.setMipmapLevels(this.mipmapLevels);
      this.mc.scheduleResourcesRefresh();
   }

   public static void А3() {
      LOGGER = LogManager.getLogger();
      GSON = new Gson();
      TYPE_LIST_STRING = new у();
      KEY_VALUE_SPLITTER = Splitter.on(':').limit(2);
      OF_TREES_VALUES = new int[]{0, 1, 4, 2};
      OF_DYNAMIC_LIGHTS = new int[]{3, 1, 2};
      KEYS_DYNAMIC_LIGHTS = new String[]{"options.off", "options.graphics.fast", "options.graphics.fancy"};
   }

   private void setForgeKeybindProperties() {
      if (Reflector.keyConflictContextInGameValue.ь必() && Reflector.keyBindingSetKeyConflictContext.3ч()) {
         Object var1 = Reflector.getStaticField(Reflector.keyConflictContextInGameValue);
         Reflector.invokeObject(this.keyBindForward, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindLeft, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindBack, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindRight, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindJump, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindSneak, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindSprint, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindAttack, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindChat, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindPlayerList, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindCommand, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindTogglePerspective, Reflector.keyBindingSetKeyConflictContext, var1);
         Reflector.invokeObject(this.keyBindSmoothCamera, Reflector.keyBindingSetKeyConflictContext, var1);
      }
   }

   public void sendSettingsToServer() {
      if (this.mc.player != null) {
         int var1 = 0;

         for (54 var3 : this.setModelParts) {
            var1 |= var3.getPartMask();
         }

         this.mc.player.connection.sendPacket(new с6(this.language, this.renderDistanceChunks, this.chatVisibility, this.chatColor, var1, this.mainHand));
      }
   }

   public void setPointOfView(Ун var1) {
      this.pointOfView = var1;
   }

   public void switchModelPartEnabled(54 var1) {
      if (this.getModelParts().contains(var1)) {
         this.setModelParts.remove(var1);
      } else {
         this.setModelParts.add(var1);
      }

      this.sendSettingsToServer();
   }

   public void setOptionValueOF(Оь var1, int var2) {
      if (var1 == Оь.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               this.ofFogType = 2;
               if (!Config.isVoidParticles()) {
                  this.ofFogType = 3;
               }
               break;
            case 2:
               this.ofFogType = 3;
               break;
            case 3:
               this.ofFogType = 1;
               break;
            default:
               this.ofFogType = 1;
         }
      }

      if (var1 == Оь.FOG_START) {
         this.ofFogStart += 0.2F;
         if (this.ofFogStart > 0.81F) {
            this.ofFogStart = 0.2F;
         }
      }

      if (var1 == Оь.SMOOTH_FPS) {
         this.ofSmoothFps = !this.ofSmoothFps;
      }

      if (var1 == Оь.SMOOTH_WORLD) {
         this.ofSmoothWorld = !this.ofSmoothWorld;
         Config.updateThreadPriorities();
      }

      if (var1 == Оь.CLOUDS) {
         this.ofClouds++;
         if (this.ofClouds > 3) {
            this.ofClouds = 0;
         }

         this.updateRenderClouds();
      }

      if (var1 == Оь.TREES) {
         this.ofTrees = nextValue(this.ofTrees, OF_TREES_VALUES);
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.DROPPED_ITEMS) {
         this.ofDroppedItems++;
         if (this.ofDroppedItems > 2) {
            this.ofDroppedItems = 0;
         }
      }

      if (var1 == Оь.RAIN) {
         this.ofRain++;
         if (this.ofRain > 3) {
            this.ofRain = 0;
         }
      }

      if (var1 == Оь.ANIMATED_WATER) {
         this.ofAnimatedWater++;
         if (this.ofAnimatedWater == 1) {
            this.ofAnimatedWater++;
         }

         if (this.ofAnimatedWater > 2) {
            this.ofAnimatedWater = 0;
         }
      }

      if (var1 == Оь.ANIMATED_LAVA) {
         this.ofAnimatedLava++;
         if (this.ofAnimatedLava == 1) {
            this.ofAnimatedLava++;
         }

         if (this.ofAnimatedLava > 2) {
            this.ofAnimatedLava = 0;
         }
      }

      if (var1 == Оь.ANIMATED_FIRE) {
         this.ofAnimatedFire = !this.ofAnimatedFire;
      }

      if (var1 == Оь.ANIMATED_PORTAL) {
         this.ofAnimatedPortal = !this.ofAnimatedPortal;
      }

      if (var1 == Оь.ANIMATED_REDSTONE) {
         this.ofAnimatedRedstone = !this.ofAnimatedRedstone;
      }

      if (var1 == Оь.ANIMATED_EXPLOSION) {
         this.ofAnimatedExplosion = !this.ofAnimatedExplosion;
      }

      if (var1 == Оь.ANIMATED_FLAME) {
         this.ofAnimatedFlame = !this.ofAnimatedFlame;
      }

      if (var1 == Оь.ANIMATED_SMOKE) {
         this.ofAnimatedSmoke = !this.ofAnimatedSmoke;
      }

      if (var1 == Оь.VOID_PARTICLES) {
         this.ofVoidParticles = !this.ofVoidParticles;
      }

      if (var1 == Оь.WATER_PARTICLES) {
         this.ofWaterParticles = !this.ofWaterParticles;
      }

      if (var1 == Оь.PORTAL_PARTICLES) {
         this.ofPortalParticles = !this.ofPortalParticles;
      }

      if (var1 == Оь.POTION_PARTICLES) {
         this.ofPotionParticles = !this.ofPotionParticles;
      }

      if (var1 == Оь.FIREWORK_PARTICLES) {
         this.ofFireworkParticles = !this.ofFireworkParticles;
      }

      if (var1 == Оь.DRIPPING_WATER_LAVA) {
         this.ofDrippingWaterLava = !this.ofDrippingWaterLava;
      }

      if (var1 == Оь.ANIMATED_TERRAIN) {
         this.ofAnimatedTerrain = !this.ofAnimatedTerrain;
      }

      if (var1 == Оь.ANIMATED_TEXTURES) {
         this.ofAnimatedTextures = !this.ofAnimatedTextures;
      }

      if (var1 == Оь.RAIN_SPLASH) {
         this.ofRainSplash = !this.ofRainSplash;
      }

      if (var1 == Оь.LAGOMETER) {
         this.ofLagometer = !this.ofLagometer;
      }

      if (var1 == Оь.SHOW_FPS) {
         this.ofShowFps = !this.ofShowFps;
      }

      if (var1 == Оь.AUTOSAVE_TICKS) {
         short var3 = 900;
         this.ofAutoSaveTicks = Math.max(this.ofAutoSaveTicks / var3 * var3, var3);
         this.ofAutoSaveTicks *= 2;
         if (this.ofAutoSaveTicks > 32 * var3) {
            this.ofAutoSaveTicks = var3;
         }
      }

      if (var1 == Оь.BETTER_GRASS) {
         this.ofBetterGrass++;
         if (this.ofBetterGrass > 3) {
            this.ofBetterGrass = 1;
         }

         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.CONNECTED_TEXTURES) {
         this.ofConnectedTextures++;
         if (this.ofConnectedTextures > 3) {
            this.ofConnectedTextures = 1;
         }

         if (this.ofConnectedTextures == 2) {
            this.mc.worldRenderer.loadRenderers();
         } else {
            this.mc.scheduleResourcesRefresh();
         }
      }

      if (var1 == Оь.WEATHER) {
         this.ofWeather = !this.ofWeather;
      }

      if (var1 == Оь.SKY) {
         this.ofSky = !this.ofSky;
      }

      if (var1 == Оь.STARS) {
         this.ofStars = !this.ofStars;
      }

      if (var1 == Оь.SUN_MOON) {
         this.ofSunMoon = !this.ofSunMoon;
      }

      if (var1 == Оь.VIGNETTE) {
         this.ofVignette++;
         if (this.ofVignette > 2) {
            this.ofVignette = 0;
         }
      }

      if (var1 == Оь.CHUNK_UPDATES) {
         this.ofChunkUpdates++;
         if (this.ofChunkUpdates > 5) {
            this.ofChunkUpdates = 1;
         }
      }

      if (var1 == Оь.CHUNK_UPDATES_DYNAMIC) {
         this.ofChunkUpdatesDynamic = !this.ofChunkUpdatesDynamic;
      }

      if (var1 == Оь.TIME) {
         this.ofTime++;
         if (this.ofTime > 2) {
            this.ofTime = 0;
         }
      }

      if (var1 == Оь.PROFILER) {
         this.ofProfiler = !this.ofProfiler;
      }

      if (var1 == Оь.BETTER_SNOW) {
         this.ofBetterSnow = !this.ofBetterSnow;
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.SWAMP_COLORS) {
         this.ofSwampColors = !this.ofSwampColors;
         CustomColors.updateVanillaGrassFlag();
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.RANDOM_ENTITIES) {
         this.ofRandomEntities = !this.ofRandomEntities;
         RandomEntitiesManager.clearVariants();
      }

      if (var1 == Оь.CUSTOM_FONTS) {
         this.ofCustomFonts = !this.ofCustomFonts;
         OptiFinePropertiesUtil.reloadResources();
      }

      if (var1 == Оь.CUSTOM_COLORS) {
         this.ofCustomColors = !this.ofCustomColors;
         CustomColors.reset();
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.CUSTOM_ITEMS) {
         this.ofCustomItems = !this.ofCustomItems;
         this.mc.scheduleResourcesRefresh();
      }

      if (var1 == Оь.CUSTOM_SKY) {
         this.ofCustomSky = !this.ofCustomSky;
         CustomSkyManager.reloadSkyLayers();
      }

      if (var1 == Оь.SHOW_CAPES) {
         this.ofShowCapes = !this.ofShowCapes;
      }

      if (var1 == Оь.NATURAL_TEXTURES) {
         this.ofNaturalTextures = !this.ofNaturalTextures;
         NaturalTexturesManager.loadNaturalProperties();
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.EMISSIVE_TEXTURES) {
         this.ofEmissiveTextures = !this.ofEmissiveTextures;
         this.mc.scheduleResourcesRefresh();
      }

      if (var1 == Оь.FAST_MATH) {
         this.ofFastMath = !this.ofFastMath;
         УХ.fastMath = this.ofFastMath;
      }

      if (var1 == Оь.FAST_RENDER) {
         this.ofFastRender = !this.ofFastRender;
      }

      if (var1 == Оь.TRANSLUCENT_BLOCKS) {
         if (this.ofTranslucentBlocks == 0) {
            this.ofTranslucentBlocks = 1;
         } else if (this.ofTranslucentBlocks == 1) {
            this.ofTranslucentBlocks = 2;
         } else if (this.ofTranslucentBlocks == 2) {
            this.ofTranslucentBlocks = 0;
         } else {
            this.ofTranslucentBlocks = 0;
         }

         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.LAZY_CHUNK_LOADING) {
         this.ofLazyChunkLoading = !this.ofLazyChunkLoading;
      }

      if (var1 == Оь.RENDER_REGIONS) {
         this.ofRenderRegions = !this.ofRenderRegions;
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.SMART_ANIMATIONS) {
         this.ofSmartAnimations = !this.ofSmartAnimations;
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.DYNAMIC_FOV) {
         this.ofDynamicFov = !this.ofDynamicFov;
      }

      if (var1 == Оь.ALTERNATE_BLOCKS) {
         this.ofAlternateBlocks = !this.ofAlternateBlocks;
         this.mc.worldRenderer.loadRenderers();
      }

      if (var1 == Оь.DYNAMIC_LIGHTS) {
         this.ofDynamicLights = nextValue(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         фц.З(this.mc.worldRenderer);
      }

      if (var1 == Оь.SCREENSHOT_SIZE) {
         this.ofScreenshotSize++;
         if (this.ofScreenshotSize > 4) {
            this.ofScreenshotSize = 1;
         }
      }

      if (var1 == Оь.CUSTOM_ENTITY_MODELS) {
         this.ofCustomEntityModels = !this.ofCustomEntityModels;
         this.mc.scheduleResourcesRefresh();
      }

      if (var1 == Оь.CUSTOM_GUIS) {
         this.ofCustomGuis = !this.ofCustomGuis;
         CustomGuiManager.reload();
      }

      if (var1 == Оь.SHOW_GL_ERRORS) {
         this.ofShowGlErrors = !this.ofShowGlErrors;
      }

      if (var1 == Оь.HELD_ITEM_TOOLTIPS) {
         this.heldItemTooltips = !this.heldItemTooltips;
      }

      if (var1 == Оь.ADVANCED_TOOLTIPS) {
         this.advancedItemTooltips = !this.advancedItemTooltips;
      }

      if (var1 == Оь.CHAT_BACKGROUND) {
         if (this.ofChatBackground == 0) {
            this.ofChatBackground = 5;
         } else if (this.ofChatBackground == 5) {
            this.ofChatBackground = 3;
         } else {
            this.ofChatBackground = 0;
         }
      }

      if (var1 == Оь.CHAT_SHADOW) {
         this.ofChatShadow = !this.ofChatShadow;
      }
   }

   private static int indexOf(int var0, int[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] == var0) {
            return var2;
         }
      }

      return -1;
   }

   private static float parseFloat(String var0) {
      if ("true".equals(var0)) {
         return 1.0F;
      } else {
         return "false".equals(var0) ? 0.0F : Float.parseFloat(var0);
      }
   }

   public String getKeyBindingOF(Оь var1) {
      String var2 = Х6.format(var1.getResourceKey()) + ": ";
      if (var2 == null) {
         var2 = var1.getResourceKey();
      }

      if (var1 == Оь.RENDER_DISTANCE) {
         int var11 = (int)Оь.RENDER_DISTANCE.get(this);
         String var12 = Х6.format("of.options.renderDistance.tiny");
         byte var5 = 2;
         if (var11 >= 4) {
            var12 = Х6.format("of.options.renderDistance.short");
            var5 = 4;
         }

         if (var11 >= 8) {
            var12 = Х6.format("of.options.renderDistance.normal");
            var5 = 8;
         }

         if (var11 >= 16) {
            var12 = Х6.format("of.options.renderDistance.far");
            var5 = 16;
         }

         if (var11 >= 32) {
            var12 = OptiFineLanguageManager.translate("of.options.renderDistance.extreme");
            var5 = 32;
         }

         if (var11 >= 48) {
            var12 = OptiFineLanguageManager.translate("of.options.renderDistance.insane");
            var5 = 48;
         }

         if (var11 >= 64) {
            var12 = OptiFineLanguageManager.translate("of.options.renderDistance.ludicrous");
            var5 = 64;
         }

         int var6 = this.renderDistanceChunks - var5;
         String var7 = var12;
         if (var6 > 0) {
            var7 = var12 + "+";
         }

         return var2 + var11 + " " + var7;
      } else if (var1 == Оь.FOG_FANCY) {
         switch (this.ofFogType) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            case 3:
               return var2 + OptiFineLanguageManager.getOffName();
            default:
               return var2 + OptiFineLanguageManager.getOffName();
         }
      } else if (var1 == Оь.FOG_START) {
         return var2 + this.ofFogStart;
      } else if (var1 == Оь.MIPMAP_TYPE) {
         return OfOptionsMessageProvider.getOptionString(var1, (double)this.ofMipmapType);
      } else if (var1 == Оь.SMOOTH_FPS) {
         return this.ofSmoothFps ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SMOOTH_WORLD) {
         return this.ofSmoothWorld ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CLOUDS) {
         switch (this.ofClouds) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            case 3:
               return var2 + OptiFineLanguageManager.getOffName();
            default:
               return var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.TREES) {
         switch (this.ofTrees) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            case 3:
            default:
               return var2 + OptiFineLanguageManager.getDefaultGeneratorName();
            case 4:
               return var2 + OptiFineLanguageManager.translate("of.general.smart");
         }
      } else if (var1 == Оь.DROPPED_ITEMS) {
         switch (this.ofDroppedItems) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            default:
               return var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.RAIN) {
         switch (this.ofRain) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            case 3:
               return var2 + OptiFineLanguageManager.getOffName();
            default:
               return var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.ANIMATED_WATER) {
         switch (this.ofAnimatedWater) {
            case 1:
               return var2 + OptiFineLanguageManager.translate("of.options.animation.dynamic");
            case 2:
               return var2 + OptiFineLanguageManager.getOffName();
            default:
               return var2 + OptiFineLanguageManager.method4002();
         }
      } else if (var1 == Оь.ANIMATED_LAVA) {
         switch (this.ofAnimatedLava) {
            case 1:
               return var2 + OptiFineLanguageManager.translate("of.options.animation.dynamic");
            case 2:
               return var2 + OptiFineLanguageManager.getOffName();
            default:
               return var2 + OptiFineLanguageManager.method4002();
         }
      } else if (var1 == Оь.ANIMATED_FIRE) {
         return this.ofAnimatedFire ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_PORTAL) {
         return this.ofAnimatedPortal ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_REDSTONE) {
         return this.ofAnimatedRedstone ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_EXPLOSION) {
         return this.ofAnimatedExplosion ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_FLAME) {
         return this.ofAnimatedFlame ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_SMOKE) {
         return this.ofAnimatedSmoke ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.VOID_PARTICLES) {
         return this.ofVoidParticles ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.WATER_PARTICLES) {
         return this.ofWaterParticles ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.PORTAL_PARTICLES) {
         return this.ofPortalParticles ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.POTION_PARTICLES) {
         return this.ofPotionParticles ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.FIREWORK_PARTICLES) {
         return this.ofFireworkParticles ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.DRIPPING_WATER_LAVA) {
         return this.ofDrippingWaterLava ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_TERRAIN) {
         return this.ofAnimatedTerrain ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ANIMATED_TEXTURES) {
         return this.ofAnimatedTextures ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.RAIN_SPLASH) {
         return this.ofRainSplash ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.LAGOMETER) {
         return this.ofLagometer ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SHOW_FPS) {
         return this.ofShowFps ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.AUTOSAVE_TICKS) {
         short var10 = 900;
         if (this.ofAutoSaveTicks <= var10) {
            return var2 + OptiFineLanguageManager.translate("of.options.save.45s");
         } else if (this.ofAutoSaveTicks <= 2 * var10) {
            return var2 + OptiFineLanguageManager.translate("of.options.save.90s");
         } else if (this.ofAutoSaveTicks <= 4 * var10) {
            return var2 + OptiFineLanguageManager.translate("of.options.save.3min");
         } else if (this.ofAutoSaveTicks <= 8 * var10) {
            return var2 + OptiFineLanguageManager.translate("of.options.save.6min");
         } else {
            return this.ofAutoSaveTicks <= 16 * var10
               ? var2 + OptiFineLanguageManager.translate("of.options.save.12min")
               : var2 + OptiFineLanguageManager.translate("of.options.save.24min");
         }
      } else if (var1 == Оь.BETTER_GRASS) {
         switch (this.ofBetterGrass) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            default:
               return var2 + OptiFineLanguageManager.getOffName();
         }
      } else if (var1 == Оь.CONNECTED_TEXTURES) {
         switch (this.ofConnectedTextures) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            default:
               return var2 + OptiFineLanguageManager.getOffName();
         }
      } else if (var1 == Оь.WEATHER) {
         return this.ofWeather ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SKY) {
         return this.ofSky ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.STARS) {
         return this.ofStars ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SUN_MOON) {
         return this.ofSunMoon ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.VIGNETTE) {
         switch (this.ofVignette) {
            case 1:
               return var2 + OptiFineLanguageManager.getFastGraphicsName();
            case 2:
               return var2 + OptiFineLanguageManager.getFancyGraphicsName();
            default:
               return var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.CHUNK_UPDATES) {
         return var2 + this.ofChunkUpdates;
      } else if (var1 == Оь.CHUNK_UPDATES_DYNAMIC) {
         return this.ofChunkUpdatesDynamic ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.TIME) {
         if (this.ofTime == 1) {
            return var2 + OptiFineLanguageManager.translate("of.options.time.dayOnly");
         } else {
            return this.ofTime == 2
               ? var2 + OptiFineLanguageManager.translate("of.options.time.nightOnly")
               : var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.AA_LEVEL) {
         return OfOptionsMessageProvider.getOptionString(var1, (double)this.ofAaLevel);
      } else if (var1 == Оь.AF_LEVEL) {
         return OfOptionsMessageProvider.getOptionString(var1, (double)this.ofAfLevel);
      } else if (var1 == Оь.PROFILER) {
         return this.ofProfiler ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.BETTER_SNOW) {
         return this.ofBetterSnow ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SWAMP_COLORS) {
         return this.ofSwampColors ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.RANDOM_ENTITIES) {
         return this.ofRandomEntities ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CUSTOM_FONTS) {
         return this.ofCustomFonts ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CUSTOM_COLORS) {
         return this.ofCustomColors ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CUSTOM_SKY) {
         return this.ofCustomSky ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SHOW_CAPES) {
         return this.ofShowCapes ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CUSTOM_ITEMS) {
         return this.ofCustomItems ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.NATURAL_TEXTURES) {
         return this.ofNaturalTextures ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.EMISSIVE_TEXTURES) {
         return this.ofEmissiveTextures ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.FAST_MATH) {
         return this.ofFastMath ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.FAST_RENDER) {
         return this.ofFastRender ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.TRANSLUCENT_BLOCKS) {
         if (this.ofTranslucentBlocks == 1) {
            return var2 + OptiFineLanguageManager.getFastGraphicsName();
         } else {
            return this.ofTranslucentBlocks == 2
               ? var2 + OptiFineLanguageManager.getFancyGraphicsName()
               : var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.LAZY_CHUNK_LOADING) {
         return this.ofLazyChunkLoading ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.RENDER_REGIONS) {
         return this.ofRenderRegions ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SMART_ANIMATIONS) {
         return this.ofSmartAnimations ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.DYNAMIC_FOV) {
         return this.ofDynamicFov ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ALTERNATE_BLOCKS) {
         return this.ofAlternateBlocks ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.DYNAMIC_LIGHTS) {
         int var9 = indexOf(this.ofDynamicLights, OF_DYNAMIC_LIGHTS);
         return var2 + getTranslation(KEYS_DYNAMIC_LIGHTS, var9);
      } else if (var1 == Оь.SCREENSHOT_SIZE) {
         return this.ofScreenshotSize <= 1 ? var2 + OptiFineLanguageManager.getDefaultGeneratorName() : var2 + this.ofScreenshotSize + "x";
      } else if (var1 == Оь.CUSTOM_ENTITY_MODELS) {
         return this.ofCustomEntityModels ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.CUSTOM_GUIS) {
         return this.ofCustomGuis ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.SHOW_GL_ERRORS) {
         return this.ofShowGlErrors ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.HELD_ITEM_TOOLTIPS) {
         return this.heldItemTooltips ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.ADVANCED_TOOLTIPS) {
         return this.advancedItemTooltips ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 == Оь.FRAMERATE_LIMIT) {
         double var8 = Оь.FRAMERATE_LIMIT.get(this);
         if (var8 == 0.0) {
            return var2 + OptiFineLanguageManager.translate("of.options.framerateLimit.vsync");
         } else {
            return var8 == Оь.FRAMERATE_LIMIT.getMaxValue() ? var2 + Х6.format("options.framerateLimit.max") : var2 + (int)var8 + " fps";
         }
      } else if (var1 == Оь.CHAT_BACKGROUND) {
         if (this.ofChatBackground == 3) {
            return var2 + OptiFineLanguageManager.getOffName();
         } else {
            return this.ofChatBackground == 5
               ? var2 + OptiFineLanguageManager.translate("of.general.compact")
               : var2 + OptiFineLanguageManager.getDefaultGeneratorName();
         }
      } else if (var1 == Оь.CHAT_SHADOW) {
         return this.ofChatShadow ? var2 + OptiFineLanguageManager.method4002() : var2 + OptiFineLanguageManager.getOffName();
      } else if (var1 instanceof Т6) {
         Т6 var3 = (Т6)var1;
         double var4 = var3.get(this);
         return var4 == 0.0 ? var2 + Х6.format("options.off") : var2 + (int)(var4 * 100.0) + "%";
      } else {
         return null;
      }
   }

   static {
      DEFAULT = 0;
      FAST = 0;
      FANCY = 0;
      OFF = 0;
      SMART = 0;
      COMPACT = 0;
      ANIM_ON = 0;
      ANIM_GENERATED = 0;
      ANIM_OFF = 0;
      CHAT_WIDTH_SCALE = 0.0;
   }
}
