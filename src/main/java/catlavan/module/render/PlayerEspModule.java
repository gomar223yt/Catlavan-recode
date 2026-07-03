package catlavan.module.render;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.config.SettingsChain;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.Module;
import catlavan.module.player.ChatFilterModule;
import catlavan.render.AnimKeyframe;
import catlavan.render.ChunkRenderSection;
import catlavan.render.ItemStackRenderState;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.render.RenderUtil;
import catlavan.render.ScreenBoundsTracker;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import catlavan.util.NamedFloatSupplier;
import catlavan.util.WorldToScreenUtil;
import de.maxhenkel.voicechat.plugins.impl.VoicechatClientApiImpl;
import de.maxhenkel.voicechat.voice.client.ClientManager;
import de.maxhenkel.voicechat.voice.client.ClientPlayerStateManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import org.lwjgl.opengl.GL11;
import sg.2э;
import sg.Oо;
import sg.Ды;
import sg.ЖБ;
import sg.ЙЗ;
import sg.М3;
import sg.Ун;
import sg.Я3;
import sg.въ;
import sg.жЭ;
import sg.жм;
import sg.ж诶;
import sg.йУ;
import sg.лМ;
import sg.мЕ;
import sg.рЗ;
import sg.щЖ;
import sg.эл;
import sg.弟4;
import sg.衣х;
import sg.西ж;

public class PlayerEspModule extends Module implements McContextHolder {
   static 西ж mc;
   long lastGameTime;
   int lastRenderTickBits;
   Ун lastPointOfView;
   List visiblePlayers;
   Set field_tilSet;
   static double minDistanceBase = 1.0E-4;
   String romanNumeral1;
   String romanNumeral2;
   String romanNumeral3;
   String romanNumeral4;
   String romanNumeral5;
   String romanNumeral6;
   String romanNumeral7;
   String romanNumeral8;
   String romanNumeral9;
   String romanNumeral10;
   String[] field_String;
   Map playerDataCache;
   int configHash;
   static double MIN_DIST_BASE = 16.0;
   static double RENDER_DIST_MULTIPLIER = 16.0;
   static double CORNER_X_FACTOR = 0.18;
   static double CORNER_X2_FACTOR = 0.38;
   static double CORNER_Z_FACTOR = 0.18;
   static double CORNER_Z2_FACTOR = 0.38;
   static double CORNER_Y_FACTOR = 0.42;
   static double CORNER_Y2_FACTOR = 0.24;
   static float INVALID_SCREEN_X = Float.MAX_VALUE;
   static float INVALID_SCREEN_Y = Float.MAX_VALUE;
   float hurtTimeMax;
   float NAME_TAG_OFFSET_Y;
   float NAME_BG_HEIGHT;
   float NAME_BG_OFFSET_X;
   float NAME_BG_OFFSET_Y;
   float NAME_INNER_BOX_W;
   float NAME_INNER_BOX_H;
   float NAME_TEXT_OFFSET_Y;
   float HEALTH_BAR_HEIGHT;
   String friendPrefix;
   String healthOverflowLabel;
   MultiBoxSetting settings;
   static String OPTION_3D_BOXES = "3D Boxes";
   static double BOX_GROW_X = 0.035;
   static double BOX_GROW_Y = 0.025;
   static double BOX_GROW_Z = 0.035;
   static float BOX_FACE_ALPHA_FACTOR = 0.18F;
   static float BOX_EDGE_ALPHA_FACTOR = 0.28F;
   static float BOX_LINE_ALPHA_FACTOR = 0.55F;
   static float BOX_LINE_WIDTH_THICK = 3.0F;
   static double BOX_LINE_GROW = 0.008;
   static float BOX_LINE_WIDTH_THIN = 1.15F;
   ScreenBoundsTracker screenProjector;
   static String OPTION_ARMOR = "Armor";
   static float NAME_DIST_ABOVE_HEAD = 1.5F;
   static float NAME_BG_PAD_W = 4.0F;
   static float NAME_BG_RENDER_HEIGHT = 12.0F;
   static float NAME_TEXT_Y_OFFSET = 6.5F;
   float field_F;
   float field_F2;
   float field_F3;
   float field_F4;
   static String field_String2 = "Voice";
   String teamPrefixStripStr;
   String spaceSuffix;
   String spaceSeparator;
   String spaceEnd;
   String spacePrefix;
   int playerIterIndex;
   static String field_String3 = "Armor";
   static float ARMOR_ICON_SCALE = 0.75F;
   static float ARMOR_SLOT_STEP = 12.0F;
   static float ARMOR_SLOT_START_OFFSET = 5.0F;
   static float ARMOR_SLOT_Y_OFFSET = 6.0F;
   static float ARMOR_SLOT_HEIGHT = 12.0F;
   float ARMOR_OFFHAND_Y_OFFSET;
   static float ARMOR_ICON_PAD_LEFT = 0.5F;
   static float ARMOR_ICON_PAD_TOP = 0.5F;
   static float ARMOR_ICON_SIZE = 0.75F;
   static String OPTION_DURABILITY = "Durability";
   static String OPTION_ENCHANTMENTS = "Enchantments";
   String OPTION_DURABILITY_CHECK;
   float ENCHANT_Y_OFFSET_WITH_DUR;
   long INITIAL_GAME_TIME;
   int INITIAL_RENDER_BITS;
   int INITIAL_CONFIG_HASH;
   static String field_String4 = "3D Boxes";
   static String field_String5 = "Armor";
   static String field_String6 = "Durability";
   static String field_String7 = "Enchantments";
   static String field_String8 = "Voice";
   static float VOICE_INDICATOR_LEFT_OFFSET = 3.0F;
   static float field_F5 = 12.0F;
   static float VOICE_INDICATOR_RIGHT_OFFSET = 12.0F;
   static String field_String9 = "Elements";
   static String field_String10 = "Elements";
   static String field_String11;
   static String field_String12 = "3D Boxes";
   static String field_String13;
   static String field_String14 = "Armor";
   static String field_String15;
   static String field_String16 = "Durability";
   static String field_String17;
   static String field_String18 = "Enchantments";
   static String field_String19;
   static String field_String20 = "Voice";
   static long SENTINEL_GAME_TIME = Long.MIN_VALUE;
   static int field_I = Integer.MIN_VALUE;
   static int field_I2 = Integer.MIN_VALUE;
   static double field_D = 1.5;
   static double field_D2 = 0.1;
   double field_D3;
   float HEALTH_HIGH_THRESHOLD;
   float HEALTH_HIGH_START;
   float HEALTH_HIGH_RANGE;
   float HEALTH_HIGH_R_MAX;
   float HEALTH_HIGH_ALPHA;
   float HEALTH_MID_THRESHOLD;
   float HEALTH_MID_START;
   float HEALTH_MID_RANGE;
   float HEALTH_MID_G_BASE;
   float HEALTH_MID_G_RANGE;
   float HEALTH_LOW_DIVISOR;
   float HEALTH_LOW_G_BASE;
   float HEALTH_LOW_G_RANGE;

   private void resetState() {
      long var1 = mc.world.getGameTime();
      int var3 = Float.floatToIntBits(mc.getRenderPartialTicks());
      Ун var4 = mc.gameSettings.getPointOfView();
      if (var1 != this.lastGameTime || var3 != this.lastRenderTickBits || var4 != this.lastPointOfView) {
         this.visiblePlayers.clear();
         this.field_tilSet.clear();
         double var5 = this.method6630();
         this.clearNameTagCache();

         for (М3 var8 : mc.world.getPlayers()) {
            if (this.isInRange(var8, var5)) {
               this.field_tilSet.add(var8.getUniqueID());
               if (this.isPlayerVisible(var8, var5)) {
                  this.visiblePlayers.add(var8);
               }
            }
         }

         this.rebuildFrustum();
         this.lastGameTime = var1;
         this.lastRenderTickBits = var3;
         this.lastPointOfView = var4;
      }
   }

   private int interpolateColor(double var1, double var3, double var5, int var7, int var8) {
      return var5 - var3 < minDistanceBase ? var8 : ColorUtil.lerpColorsF(var7, var8, (float)((var1 - var3) / (var5 - var3)));
   }

   public static void initRomanNumerals() {
      field_String = new String[]{
         "",
         romanNumeral1,
         romanNumeral2,
         romanNumeral3,
         romanNumeral4,
         romanNumeral5,
         romanNumeral6,
         romanNumeral7,
         romanNumeral8,
         romanNumeral9,
         romanNumeral10
      };
   }

   private ChunkRenderSection getOrCreatePlayerCache(М3 var1) {
      UUID var2 = var1.getUniqueID();
      ChunkRenderSection var3 = (ChunkRenderSection)this.playerDataCache.get(var2);
      if (var3 == null) {
         var3 = new ChunkRenderSection(this);
         this.playerDataCache.put(var2, var3);
      }

      if (var3.passIndex != this.configHash) {
         var3.reset(this.configHash);
      }

      return var3;
   }

   @Override
   public void onEvent(Event var1) {
      if (mc.world != null && mc.player != null) {
         this.checkConfigChange();
         if (var1 instanceof жм) {
            this.purgeStaleCache();
         } else if (var1 instanceof RenderEventData) {
            RenderEventData var2 = (RenderEventData)var1;
            if (var2.is3D()) {
               this.resetState();
               this.updateVisiblePlayers();
            } else {
               if (var2.is2D()) {
                  this.resetState();
                  this.renderNameTags(var2.renderType);
               }
            }
         }
      }
   }

   private double method6630() {
      double var1 = Math.max(MIN_DIST_BASE, (double)mc.gameSettings.renderDistanceChunks * RENDER_DIST_MULTIPLIER);
      return var1 * var1;
   }

   private void clearNameTagCache() {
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
      // 00: getstatic sg/Б弟.frustum Lsg/т4;
      // 03: ifnull 12
      // 06: getstatic catlavan/module/render/PlayerEspModule.mc Lsg/西ж;
      // 09: invokevirtual sg/西ж.getRenderManager ()Lsg/西_;
      // 0c: getfield sg/西_.info Lsg/П诶;
      // 0f: ifnonnull 13
      // 12: return
      // 13: getstatic catlavan/module/render/PlayerEspModule.mc Lsg/西ж;
      // 16: invokevirtual sg/西ж.getRenderManager ()Lsg/西_;
      // 19: getfield sg/西_.info Lsg/П诶;
      // 1c: invokevirtual sg/П诶.getProjectedView ()Lsg/Ды;
      // 1f: astore 1
      // 20: getstatic sg/Б弟.frustum Lsg/т4;
      // 23: aload 1
      // 24: getfield sg/Ды.x D
      // 27: aload 1
      // 28: getfield sg/Ды.y D
      // 2b: aload 1
      // 2c: getfield sg/Ды.z D
      // 2f: invokevirtual sg/т4.setCameraPosition (DDD)V
      // 32: return
   }

   private void updateFrustumCamera() {
      this.playerDataCache.clear();
   }

   private void renderNameTagRow(MatrixStack var1, CustomFontRenderer var2, SettingsChain var3, float var4, float var5, int var6) {
      float var7 = 0.0F;

      for (AnimKeyframe var11 : var3.entries) {
         var2.drawString(var1, var11.name, (double)(var4 + var7), (double)var5, ColorUtil.setAlpha(var11.index, var6));
         var7 += var11.value;
      }
   }

   private void drawBoxCorners(ЖБ var1, эл var2, int var3) {
      double var4 = Math.min(CORNER_X_FACTOR, (var2.maxX - var2.minX) * CORNER_X2_FACTOR);
      double var6 = Math.min(CORNER_Z_FACTOR, (var2.maxZ - var2.minZ) * CORNER_Z2_FACTOR);
      double var8 = Math.min(CORNER_Y_FACTOR, (var2.maxY - var2.minY) * CORNER_Y2_FACTOR);
      this.drawCornerLines(var1, var2.minX, var2.minY, var2.minZ, var4, var8, var6, 1, 1, 1, var3);
      this.drawCornerLines(var1, var2.maxX, var2.minY, var2.minZ, var4, var8, var6, -1, 1, 1, var3);
      this.drawCornerLines(var1, var2.maxX, var2.minY, var2.maxZ, var4, var8, var6, -1, 1, -1, var3);
      this.drawCornerLines(var1, var2.minX, var2.minY, var2.maxZ, var4, var8, var6, 1, 1, -1, var3);
      this.drawCornerLines(var1, var2.minX, var2.maxY, var2.minZ, var4, var8, var6, 1, -1, 1, var3);
      this.drawCornerLines(var1, var2.maxX, var2.maxY, var2.minZ, var4, var8, var6, -1, -1, 1, var3);
      this.drawCornerLines(var1, var2.maxX, var2.maxY, var2.maxZ, var4, var8, var6, -1, -1, -1, var3);
      this.drawCornerLines(var1, var2.minX, var2.maxY, var2.maxZ, var4, var8, var6, 1, -1, -1, var3);
   }

   private void projectToScreen(ScreenBoundsTracker var1, double var2, double var4, double var6) {
      衣х var8 = WorldToScreenUtil.worldToScreen(var2, var4, var6);
      if (var8 != null && var8.x != INVALID_SCREEN_X && var8.y != INVALID_SCREEN_Y) {
         var1.expand(var8.x, var8.y);
      }
   }

   private int getEntityColor(М3 var1) {
      int var2 = this.isFriend(var1) ? ColorUtil.method5926(66, 238, 115, 255) : ColorUtil.getDefaultColor(0.0F);
      return var1.hurtTime <= 0
         ? var2
         : ColorUtil.lerpColorsF(var2, ColorUtil.method5926(255, 84, 84, 255), Math.min(1.0F, (float)var1.hurtTime / hurtTimeMax));
   }

   private int computeTextHash(щЖ var1) {
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 1;
         var2 = 31 * var2 + Objects.hashCode(var1.getString());
         var2 = 31 * var2 + this.getTextColor(var1, 0);

         for (щЖ var4 : var1.getSiblings()) {
            var2 = 31 * var2 + this.computeTextHash(var4);
         }

         return var2;
      }
   }

   private boolean isInFrustum(М3 var1) {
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
      // 00: getstatic sg/Б弟.frustum Lsg/т4;
      // 03: ifnull 1a
      // 06: getstatic sg/Б弟.frustum Lsg/т4;
      // 09: aload 1
      // 0a: invokevirtual sg/М3.getBoundingBox ()Lsg/эл;
      // 0d: invokevirtual sg/т4.isBoundingBoxInFrustum (Lsg/эл;)Z
      // 10: ifne 1a
      // 13: aload 1
      // 14: getfield sg/М3.ignoreFrustumCheck Z
      // 17: ifeq 1e
      // 1a: bipush 1
      // 1b: goto 1f
      // 1e: bipush 0
      // 1f: ireturn
   }

   private void renderHealthBar(ItemStackRenderState var1, float var2, float var3, float var4) {
      float var5 = var3 - NAME_TAG_OFFSET_Y;
      RenderUtil.drawSimpleRoundedRect(var2, var5, var4, NAME_BG_HEIGHT, 1.0F, ColorUtil.method5926(15, 15, 15, 200));
      RenderUtil.drawSimpleRoundedRect(
         var2 + NAME_BG_OFFSET_X, var5 + NAME_BG_OFFSET_Y, var4 - 1.0F, NAME_INNER_BOX_W, NAME_INNER_BOX_H, ColorUtil.method5926(40, 40, 40, 255)
      );
      float var6 = (var4 - 2.0F) * var1.durabilityPercent;
      if (var6 > 0.0F) {
         RenderUtil.drawSimpleRoundedRect(var2 + 1.0F, var5 + NAME_TEXT_OFFSET_Y, var6, 1.0F, HEALTH_BAR_HEIGHT, var1.durabilityColor);
      }
   }

   private void drawGradientBoxFace(
      ЖБ var1,
      int var2,
      int var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24,
      double var26
   ) {
      double var28 = Math.min(Math.min(var6, var12), Math.min(var18, var24));
      double var30 = Math.max(Math.max(var6, var12), Math.max(var18, var24));
      this.addColorVertex(var1, var4, var6, var8, this.interpolateColor(var6, var28, var30, var2, var3));
      this.addColorVertex(var1, var10, var12, var14, this.interpolateColor(var12, var28, var30, var2, var3));
      this.addColorVertex(var1, var16, var18, var20, this.interpolateColor(var18, var28, var30, var2, var3));
      this.addColorVertex(var1, var22, var24, var26, this.interpolateColor(var24, var28, var30, var2, var3));
   }

   private щЖ buildNameTagText(М3 var1, ЙЗ var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //
      // Bytecode:
      // 00: new sg/аЖ
      // 03: dup
      // 04: ldc_w ""
      // 07: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 0a: astore 3
      // 0b: aload 0
      // 0c: aload 1
      // 0d: invokevirtual catlavan/module/render/PlayerEspModule.isFriend (Lsg/М3;)Z
      // 10: ifeq 30
      // 13: aload 3
      // 14: new sg/аЖ
      // 17: dup
      // 18: getstatic catlavan/module/render/PlayerEspModule.friendPrefix Ljava/lang/String;
      // 1b: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 1e: getstatic sg/衣8.EMPTY Lsg/衣8;
      // 21: getstatic sg/ж诶.GREEN Lsg/ж诶;
      // 24: invokevirtual sg/衣8.setFormatting (Lsg/ж诶;)Lsg/衣8;
      // 27: invokevirtual sg/аЖ.setStyle (Lsg/衣8;)Lsg/рЗ;
      // 2a: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 2f: pop
      // 30: aload 0
      // 31: aload 3
      // 32: aload 2
      // 33: invokevirtual catlavan/module/render/PlayerEspModule.appendTeamPrefix (Lsg/рЗ;Lsg/ЙЗ;)V
      // 36: aload 3
      // 37: new sg/аЖ
      // 3a: dup
      // 3b: aload 0
      // 3c: aload 1
      // 3d: invokevirtual catlavan/module/render/PlayerEspModule.getEntityDisplayName (Lsg/М3;)Ljava/lang/String;
      // 40: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 43: getstatic sg/衣8.EMPTY Lsg/衣8;
      // 46: getstatic sg/ж诶.WHITE Lsg/ж诶;
      // 49: invokevirtual sg/衣8.setFormatting (Lsg/ж诶;)Lsg/衣8;
      // 4c: invokevirtual sg/аЖ.setStyle (Lsg/衣8;)Lsg/рЗ;
      // 4f: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 54: pop
      // 55: aload 1
      // 56: invokevirtual sg/М3.getHealth ()F
      // 59: f2i
      // 5a: istore 4
      // 5c: iload 4
      // 5e: sipush 990
      // 61: if_icmple 6a
      // 64: getstatic catlavan/module/render/PlayerEspModule.healthOverflowLabel Ljava/lang/String;
      // 67: goto 71
      // 6a: iload 4
      // 6c: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=S5iauy/Xe8.фЧ (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: astore 5
      // 73: aload 3
      // 74: new sg/аЖ
      // 77: dup
      // 78: aload 5
      // 7a: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 7d: getstatic sg/衣8.EMPTY Lsg/衣8;
      // 80: getstatic sg/ж诶.RED Lsg/ж诶;
      // 83: invokevirtual sg/衣8.setFormatting (Lsg/ж诶;)Lsg/衣8;
      // 86: invokevirtual sg/аЖ.setStyle (Lsg/衣8;)Lsg/рЗ;
      // 89: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 8e: pop
      // 8f: aload 3
      // 90: areturn
   }

   private String getEntityDisplayName(М3 var1) {
      boolean var2 = this.isFriend(var1);
      return BiConsumerImpl.й.module55.enabled && ChatFilterModule.hideFriendsToggle.getValue() && var2
         ? ChatFilterModule.nicknameInput.getValue()
         : var1.getName().getString();
   }

   private void updateVisiblePlayers() {
      if (this.settings.isCheckedByNameOnly(OPTION_3D_BOXES) && !this.visiblePlayers.isEmpty()) {
         float var1 = mc.getRenderPartialTicks();
         Ды var2 = mc.getRenderManager().info.getProjectedView();
         RenderSystem.disableDepthMask();
         RenderSystem.enableTexture();
         RenderSystem.enableLineSmooth();
         RenderSystem.setLineSmooth(false);
         RenderSystem.disableTexture();
         RenderSystem.clearDepth();
         RenderSystem.setupDefaultBlendFunc();
         RenderSystem.blendFuncSeparateEnum4(2э.SRC_ALPHA, йУ.ONE, 2э.ZERO, йУ.ONE);
         RenderSystem.framebufferTextureTarget(7425);
         GL11.glEnable(2848);
         Я3 var3 = Я3.getInstance();
         ЖБ var4 = var3.getBuffer();

         for (М3 var6 : this.visiblePlayers) {
            double var7 = var6.lastTickPosX + (var6.getPosX() - var6.lastTickPosX) * (double)var1;
            double var9 = var6.lastTickPosY + (var6.getPosY() - var6.lastTickPosY) * (double)var1;
            double var11 = var6.lastTickPosZ + (var6.getPosZ() - var6.lastTickPosZ) * (double)var1;
            эл var13 = var6.getBoundingBox()
               .offset(var7 - var6.getPosX() - var2.x, var9 - var6.getPosY() - var2.y, var11 - var6.getPosZ() - var2.z)
               .grow(BOX_GROW_X, BOX_GROW_Y, BOX_GROW_Z);
            int var14 = this.getEntityColor(var6);
            int var15 = ColorUtil.method6692(ColorUtil.lerpColorsF(var14, ColorUtil.method5926(255, 255, 255, 255), BOX_FACE_ALPHA_FACTOR), 64);
            int var16 = ColorUtil.method6692(var14, 18);
            int var17 = ColorUtil.method6692(var14, 92);
            int var18 = ColorUtil.method6692(ColorUtil.lerpColorsF(var14, ColorUtil.method5926(255, 255, 255, 255), BOX_EDGE_ALPHA_FACTOR), 230);
            int var19 = ColorUtil.method6692(ColorUtil.lerpColorsF(var14, ColorUtil.method5926(255, 255, 255, 255), BOX_LINE_ALPHA_FACTOR), 255);
            var4.begin(7, лМ.POSITION_COLOR);
            this.drawBoxFaces(var4, var13, var16, var15);
            var3.draw();
            GL11.glLineWidth(BOX_LINE_WIDTH_THICK);
            var4.begin(1, лМ.POSITION_COLOR);
            this.drawBoxLines(var4, var13.grow(BOX_LINE_GROW), var17);
            var3.draw();
            GL11.glLineWidth(BOX_LINE_WIDTH_THIN);
            var4.begin(1, лМ.POSITION_COLOR);
            this.drawBoxLines(var4, var13, var18);
            this.drawBoxCorners(var4, var13, var19);
            var3.draw();
         }

         GL11.glLineWidth(1.0F);
         GL11.glDisable(2848);
         RenderSystem.framebufferTextureTarget(7424);
         RenderSystem.enableCull();
         RenderSystem.enableLighting();
         RenderSystem.setLineSmooth(true);
         RenderSystem.enableScissor();
         RenderSystem.disableScissorTest();
         RenderSystem.disablePolygonOffset();
      }
   }

   private void renderNameTags(MatrixStack var1) {
      if (!this.visiblePlayers.isEmpty()) {
         ClientPlayerStateManager var2 = this.getVoiceChatManager();

         for (М3 var4 : this.visiblePlayers) {
            эл var5 = this.computePlayerAABB(var4);
            if (this.projectAABBToScreen(var5, this.screenProjector)) {
               ChunkRenderSection var6 = this.getOrCreatePlayerCache(var4);
               float var7 = this.screenProjector.minX;
               float var8 = this.screenProjector.minY;
               float var9 = this.screenProjector.maxX;
               this.renderPlayerNameTag(var1, var4, var6, var2, var7, var9, var8);
               if (this.settings.isCheckedByNameOnly(OPTION_ARMOR)) {
                  this.renderArmorItems(var1, var6, var7, var9, var8);
               }
            }
         }
      }
   }

   private int slotItemIntoCache(ChunkRenderSection var1, int var2, мЕ var3) {
      if (!var3.isEmpty() && var2 < 6) {
         var1.renderSlots[var2].update(var3);
         return var2 + 1;
      } else {
         return var2;
      }
   }

   private SettingsChain layoutNameTagText(щЖ var1, CustomFontRenderer var2) {
      ArrayList var3 = new ArrayList();
      if (!var1.getSiblings().isEmpty()) {
         for (щЖ var5 : var1.getSiblings()) {
            for (щЖ var7 : var5.getSiblings()) {
               this.addTextLine(var3, var2, var7.getString(), this.getTextColor(var7, -1));
            }

            if (var5.getSiblings().size() <= 1) {
               this.addTextLine(var3, var2, this.method591(var5.getString()), this.getTextColor(var5, -1));
            }
         }
      } else {
         this.addTextLine(var3, var2, this.method591(var1.getString()), this.getTextColor(var1, -1));
      }

      if (var3.isEmpty()) {
         return SettingsChain.emptyInstance;
      } else {
         float var8 = 0.0F;
         AnimKeyframe[] var9 = new AnimKeyframe[var3.size()];

         for (int var10 = 0; var10 < var3.size(); var10++) {
            AnimKeyframe var11 = (AnimKeyframe)var3.get(var10);
            var9[var10] = var11;
            var8 += var11.value;
         }

         return new SettingsChain(var9, var8);
      }
   }

   private void renderPlayerNameTag(MatrixStack var1, М3 var2, ChunkRenderSection var3, ClientPlayerStateManager var4, float var5, float var6, float var7) {
      SettingsChain var8 = var3.primaryBuffer;
      if (!var8.isEmpty()) {
         CustomFontRenderer var9 = FontManager.fontsSize18[14];
         float var10 = var5 + (var6 - var5) / 2.0F;
         float var11 = var8.weight;
         float var12 = var7 - var9.getFontHeight() * NAME_DIST_ABOVE_HEAD;
         boolean var13 = this.isFriend(var2);
         RenderUtil.drawSimpleRoundedRect(
            var10 - var11 / 2.0F - 2.0F,
            var12 + 1.0F,
            var11 + NAME_BG_PAD_W,
            NAME_BG_RENDER_HEIGHT,
            0.0F,
            var13 ? ColorUtil.method5926(35, 81, 41, 150) : ColorUtil.method5926(20, 20, 20, 150)
         );
         this.renderVoiceIcon(var2, var4, var10, var12, var11);
         this.renderNameTagRow(var1, var9, var8, var10 - var11 / 2.0F, var12 + NAME_TEXT_Y_OFFSET, 255);
         if (var3.dirty && !var3.secondaryBuffer.isEmpty()) {
            float var14 = var3.secondaryBuffer.weight;
            RenderUtil.drawSimpleRoundedRect(
               var10 - var14 / 2.0F - 2.0F,
               var12 - field_F,
               var14 + field_F2,
               field_F3,
               0.0F,
               var13 ? ColorUtil.method5926(35, 81, 41, 150) : ColorUtil.method5926(20, 20, 20, 150)
            );
            this.renderNameTagRow(var1, var9, var3.secondaryBuffer, var10 - var14 / 2.0F, var12 - field_F4, 255);
         }
      }
   }

   private int getTextColor(щЖ var1, int var2) {
      return var1.getStyle().getColor() == null ? var2 : var1.getStyle().getColor().getColor();
   }

   private boolean itemStacksEqual(мЕ var1, мЕ var2) {
      return !var1.isEmpty() && !var2.isEmpty() && мЕ.areItemStacksEqual(var1, var2) && var1.getDamage() == var2.getDamage();
   }

   private ClientPlayerStateManager getVoiceChatManager() {
      if (!this.settings.isCheckedByNameOnly(field_String2)) {
         return null;
      } else {
         return VoicechatClientApiImpl.instance().isDisconnected() ? null : ClientManager.getPlayerStateManager();
      }
   }

   private void drawBoxFaces(ЖБ var1, эл var2, int var3, int var4) {
      this.drawBoxQuad(
         var1, var3, var2.minX, var2.minY, var2.minZ, var2.maxX, var2.minY, var2.minZ, var2.maxX, var2.minY, var2.maxZ, var2.minX, var2.minY, var2.maxZ
      );
      this.drawBoxQuad(
         var1, var4, var2.minX, var2.maxY, var2.minZ, var2.minX, var2.maxY, var2.maxZ, var2.maxX, var2.maxY, var2.maxZ, var2.maxX, var2.maxY, var2.minZ
      );
      this.drawGradientBoxFace(
         var1, var3, var4, var2.minX, var2.minY, var2.minZ, var2.minX, var2.maxY, var2.minZ, var2.maxX, var2.maxY, var2.minZ, var2.maxX, var2.minY, var2.minZ
      );
      this.drawGradientBoxFace(
         var1, var3, var4, var2.minX, var2.minY, var2.maxZ, var2.maxX, var2.minY, var2.maxZ, var2.maxX, var2.maxY, var2.maxZ, var2.minX, var2.maxY, var2.maxZ
      );
      this.drawGradientBoxFace(
         var1, var3, var4, var2.minX, var2.minY, var2.minZ, var2.minX, var2.minY, var2.maxZ, var2.minX, var2.maxY, var2.maxZ, var2.minX, var2.maxY, var2.minZ
      );
      this.drawGradientBoxFace(
         var1, var3, var4, var2.maxX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var2.maxX, var2.minY, var2.maxZ
      );
   }

   private boolean isValidPlayer(М3 var1) {
      if (!var1.isAlive()) {
         return false;
      } else {
         return var1 == mc.player
            ? mc.gameSettings.getPointOfView() != Ун.FIRST_PERSON
            : var1.getUniqueID().equals(М3.getOfflineUUID(var1.getGameProfile().getName()));
      }
   }

   private void drawCornerLines(
      ЖБ var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, int var16, int var17
   ) {
      this.drawLineSegment(var1, var2, var4, var6, var2 + var8 * (double)var14, var4, var6, var17);
      this.drawLineSegment(var1, var2, var4, var6, var2, var4 + var10 * (double)var15, var6, var17);
      this.drawLineSegment(var1, var2, var4, var6, var2, var4, var6 + var12 * (double)var16, var17);
   }

   private void appendTeamPrefix(рЗ var1, ЙЗ var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ifnull 00b
      // 004: aload 2
      // 005: invokevirtual sg/ЙЗ.getPlayerTeam ()Lsg/а6;
      // 008: ifnonnull 00c
      // 00b: return
      // 00c: aload 2
      // 00d: invokevirtual sg/ЙЗ.getPlayerTeam ()Lsg/а6;
      // 010: invokevirtual sg/а6.getPrefix ()Lsg/щЖ;
      // 013: astore 3
      // 014: aload 3
      // 015: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 01a: getstatic catlavan/module/render/PlayerEspModule.teamPrefixStripStr Ljava/lang/String;
      // 01d: ldc_w ""
      // 020: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 023: astore 4
      // 025: aload 4
      // 027: invokestatic sg/Oо.е (Ljava/lang/String;)Lsg/弟4;
      // 02a: astore 5
      // 02c: aload 5
      // 02e: ifnull 03e
      // 031: aload 1
      // 032: aload 5
      // 034: invokevirtual sg/弟4.deepCopy ()Lsg/рЗ;
      // 037: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 03c: pop
      // 03d: return
      // 03e: aload 3
      // 03f: invokeinterface sg/щЖ.getSiblings ()Ljava/util/List; 1
      // 044: invokeinterface java/util/List.isEmpty ()Z 1
      // 049: ifeq 090
      // 04c: aload 3
      // 04d: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 052: invokevirtual java/lang/String.isEmpty ()Z
      // 055: ifne 08f
      // 058: aload 1
      // 059: new sg/аЖ
      // 05c: dup
      // 05d: aload 3
      // 05e: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 063: invokestatic sg/Oо.с (Ljava/lang/String;)Ljava/lang/String;
      // 066: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 069: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 06e: pop
      // 06f: aload 3
      // 070: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 075: getstatic catlavan/module/render/PlayerEspModule.spaceSuffix Ljava/lang/String;
      // 078: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 07b: ifne 08f
      // 07e: aload 1
      // 07f: new sg/аЖ
      // 082: dup
      // 083: getstatic catlavan/module/render/PlayerEspModule.spaceSeparator Ljava/lang/String;
      // 086: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 089: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 08e: pop
      // 08f: return
      // 090: aload 3
      // 091: invokeinterface sg/щЖ.getSiblings ()Ljava/util/List; 1
      // 096: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 09b: astore 6
      // 09d: aload 6
      // 09f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a4: ifeq 0eb
      // 0a7: aload 6
      // 0a9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ae: checkcast sg/щЖ
      // 0b1: astore 7
      // 0b3: aload 7
      // 0b5: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 0ba: astore 8
      // 0bc: aload 8
      // 0be: invokevirtual java/lang/String.isEmpty ()Z
      // 0c1: ifeq 0c7
      // 0c4: goto 09d
      // 0c7: aload 8
      // 0c9: invokestatic sg/Oо.с (Ljava/lang/String;)Ljava/lang/String;
      // 0cc: astore 9
      // 0ce: aload 1
      // 0cf: new sg/аЖ
      // 0d2: dup
      // 0d3: aload 9
      // 0d5: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 0d8: aload 7
      // 0da: invokeinterface sg/щЖ.getStyle ()Lsg/衣8; 1
      // 0df: invokevirtual sg/аЖ.setStyle (Lsg/衣8;)Lsg/рЗ;
      // 0e2: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 0e7: pop
      // 0e8: goto 09d
      // 0eb: aload 3
      // 0ec: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 0f1: getstatic catlavan/module/render/PlayerEspModule.spaceEnd Ljava/lang/String;
      // 0f4: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0f7: ifne 10b
      // 0fa: aload 1
      // 0fb: new sg/аЖ
      // 0fe: dup
      // 0ff: getstatic catlavan/module/render/PlayerEspModule.spacePrefix Ljava/lang/String;
      // 102: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
      // 105: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 10a: pop
      // 10b: return
   }

   private boolean isFriend(М3 var1) {
      return BiConsumerImpl.й.contains(var1.getName().getString());
   }

   private int getHealthInt(М3 var1) {
      int var2 = (int)var1.getHealth();
      return var2 > 990 ? 991 : var2;
   }

   private void renderItemIcon(мЕ var1, float var2, float var3, float var4) {
      RenderSystem.disableDepthMask();
      RenderSystem.translate3f(var2, var3, 0.0F);
      RenderSystem.scale3f(var4, var4, 1.0F);
      mc.getItemRenderer().renderItemAndEffectIntoGUI(var1, 0, 0);
      if (var1.getCount() != 1) {
         mc.getItemRenderer().renderItemOverlays(mc.fontRenderer, var1, 0, 0);
      }

      RenderSystem.disablePolygonOffset();
   }

   private void addColorVertex(ЖБ var1, double var2, double var4, double var6, int var8) {
      var1.pos(var2, var4, var6).Х(ColorUtil.getRedRaw(var8), ColorUtil.getGreenF(var8), ColorUtil.getBlueF(var8), ColorUtil.getAlphaF(var8)).endVertex();
   }

   private void purgeStaleCache() {
      List var1 = mc.world.getPlayers();
      if (var1.isEmpty()) {
         this.playerIterIndex = 0;
      } else {
         double var2 = this.method6630();
         int var4 = var1.size();
         int var5 = 0;
         int var6 = 0;

         while (var5 < var4 && var6 < 2) {
            if (this.playerIterIndex >= var4) {
               this.playerIterIndex = 0;
            }

            М3 var7 = (М3)var1.get(this.playerIterIndex++);
            var5++;
            if (this.isInRange(var7, var2)) {
               ЙЗ var8 = mc.getConnection() == null ? null : mc.getConnection().getPlayerInfo(var7.getUniqueID());
               ChunkRenderSection var9 = this.getOrCreatePlayerCache(var7);
               this.updateNameTagCache(var9, var7, var8);
               this.updateOffhandItem(var9, var7);
               if (this.settings.isCheckedByNameOnly(field_String3)) {
                  this.updateArmorItems(var9, var7);
               }

               var6++;
            }
         }

         if (this.playerIterIndex >= var4) {
            this.playerIterIndex = 0;
         }
      }
   }

   private void updateNameTagCache(ChunkRenderSection var1, М3 var2, ЙЗ var3) {
      boolean var4 = this.isFriend(var2);
      int var5 = 1;
      var5 = 31 * var5 + (var4 ? 1 : 0);
      var5 = 31 * var5 + Objects.hashCode(var2.getName().getString());
      var5 = 31 * var5 + Objects.hashCode(this.getEntityDisplayName(var2));
      var5 = 31 * var5 + this.getHealthInt(var2);
      var5 = 31 * var5 + this.computeTextHash(var3 != null && var3.getPlayerTeam() != null ? var3.getPlayerTeam().getPrefix() : null);
      if (var5 != var1.renderCount) {
         var1.primaryBuffer = this.layoutNameTagText(this.buildNameTagText(var2, var3), FontManager.fontsSize18[14]);
         var1.renderCount = var5;
      }
   }

   private void renderDurabilityBar(MatrixStack var1, CustomFontRenderer var2, ItemStackRenderState var3, float var4, float var5, float var6) {
      float var7 = 0.0F;
      float var8 = var4 + var6 / 2.0F;

      for (NamedFloatSupplier var12 : var3.enchantmentGlints) {
         var2.drawString(var1, var12.name, (double)(var8 - var12.value / 2.0F), (double)(var5 - var6 / 2.0F + var7), -1);
         var7 -= var2.getFontHeight();
      }
   }

   private boolean isPlayerVisible(М3 var1, double var2) {
      return this.isInRange(var1, var2) && this.isInFrustum(var1);
   }

   private String method591(String var1) {
      String var2 = ж诶.getTextWithoutFormattingCodes(var1);
      return var2 == null ? var1 : var2;
   }

   private void addTextLine(List var1, CustomFontRenderer var2, String var3, int var4) {
      if (var3 != null && !var3.isEmpty()) {
         float var5 = var2.measureStringWidth(var3);
         if (!(var5 <= 0.0F)) {
            var1.add(new AnimKeyframe(var3, var4, var5));
         }
      }
   }

   private void updateOffhandItem(ChunkRenderSection var1, М3 var2) {
      мЕ var3 = var2.getHeldItemOffhand();
      if (!(var3.getItem() instanceof въ)) {
         var1.blockData = мЕ.EMPTY;
         var1.secondaryBuffer = SettingsChain.emptyInstance;
         var1.dirty = false;
      } else if (this.itemStacksEqual(var1.blockData, var3)) {
         var1.dirty = true;
      } else {
         var1.blockData = var3.copy();
         var1.secondaryBuffer = this.layoutNameTagText(var3.getDisplayName(), FontManager.fontsSize18[14]);
         var1.dirty = true;
      }
   }

   private void renderArmorItems(MatrixStack var1, ChunkRenderSection var2, float var3, float var4, float var5) {
      if (var2.vertexCount != 0) {
         CustomFontRenderer var6 = FontManager.fontsSize18[11];
         float var7 = ARMOR_ICON_SCALE;
         float var8 = ARMOR_SLOT_STEP;
         float var9 = var3 + (var4 - var3) / 2.0F - (float)var2.vertexCount * var8 / 2.0F - ARMOR_SLOT_START_OFFSET;
         float var10 = var5
            - FontManager.fontsSize18[12].getFontHeight()
            - ARMOR_SLOT_Y_OFFSET
            - ARMOR_SLOT_HEIGHT
            - (var2.dirty ? ARMOR_OFFHAND_Y_OFFSET : 0.0F);

         for (int var11 = 0; var11 < var2.vertexCount; var11++) {
            ItemStackRenderState var12 = var2.renderSlots[var11];
            RenderUtil.drawSimpleRoundedRect(
               var9 - ARMOR_ICON_PAD_LEFT, var10 - ARMOR_ICON_PAD_TOP, var8 + 1.0F, var8 + 1.0F, 0.0F, ColorUtil.method5926(20, 20, 20, 150)
            );
            this.renderItemIcon(var12.currentStack, var9, var10, ARMOR_ICON_SIZE);
            if (this.settings.isCheckedByNameOnly(OPTION_DURABILITY) && var12.isDamageable) {
               this.renderHealthBar(var12, var9, var10, var8);
            }

            if (this.settings.isCheckedByNameOnly(OPTION_ENCHANTMENTS) && var12.enchantmentGlints.length > 0) {
               this.renderDurabilityBar(
                  var1,
                  var6,
                  var12,
                  var9,
                  var10 - (var12.isDamageable && this.settings.isCheckedByNameOnly(OPTION_DURABILITY_CHECK) ? ENCHANT_Y_OFFSET_WITH_DUR : 0.0F),
                  var8
               );
            }

            var9 += var8 + 2.0F;
         }
      }
   }

   private String formatEnchantLevel(Entry var1) {
      int var2 = (Integer)var1.getValue();
      if (var2 < 0) {
         return "";
      } else {
         String var3 = ((жЭ)var1.getKey()).getDisplayName(0).getString();
         String var4 = var3.length() >= 2 ? var3.substring(0, 2) : var3;
         if (var2 == 1 && ((жЭ)var1.getKey()).getMaxLevel() == 1) {
            return var4;
         } else if (var2 == 32767) {
            return Xe8.фЮ<"makeConcatWithConstants">(var4);
         } else {
            return var2 > 10 ? var4 + var2 : var4 + field_String[var2];
         }
      }
   }

   private void onDisable() {
      this.visiblePlayers.clear();
      this.field_tilSet.clear();
      this.updateFrustumCamera();
      this.lastGameTime = INITIAL_GAME_TIME;
      this.lastRenderTickBits = INITIAL_RENDER_BITS;
      this.lastPointOfView = null;
      this.configHash = INITIAL_CONFIG_HASH;
      this.playerIterIndex = 0;
   }

   private void updateArmorItems(ChunkRenderSection var1, М3 var2) {
      int var3 = 0;
      var3 = this.slotItemIntoCache(var1, var3, var2.getHeldItemMainhand());

      for (мЕ var5 : var2.getArmorInventoryList()) {
         var3 = this.slotItemIntoCache(var1, var3, var5);
      }

      var3 = this.slotItemIntoCache(var1, var3, var2.getHeldItemOffhand());

      for (int var8 = var3; var8 < 6; var8++) {
         var1.renderSlots[var8].reset();
      }

      var1.vertexCount = var3;
   }

   private void drawBoxQuad(
      ЖБ var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      double var25
   ) {
      this.addColorVertex(var1, var3, var5, var7, var2);
      this.addColorVertex(var1, var9, var11, var13, var2);
      this.addColorVertex(var1, var15, var17, var19, var2);
      this.addColorVertex(var1, var21, var23, var25, var2);
   }

   private int computeConfigHash() {
      CustomFontRenderer var1 = FontManager.fontsSize18[14];
      CustomFontRenderer var2 = FontManager.fontsSize18[11];
      CustomFontRenderer var3 = FontManager.fontsSize18[12];
      int var4 = 1;
      var4 = 31 * var4 + (this.settings.isCheckedByNameOnly(field_String4) ? 1 : 0);
      var4 = 31 * var4 + (this.settings.isCheckedByNameOnly(field_String5) ? 1 : 0);
      var4 = 31 * var4 + (this.settings.isCheckedByNameOnly(field_String6) ? 1 : 0);
      var4 = 31 * var4 + (this.settings.isCheckedByNameOnly(field_String7) ? 1 : 0);
      var4 = 31 * var4 + (this.settings.isCheckedByNameOnly(field_String8) ? 1 : 0);
      var4 = 31 * var4 + System.identityHashCode(var1);
      var4 = 31 * var4 + System.identityHashCode(var2);
      var4 = 31 * var4 + System.identityHashCode(var3);
      var4 = 31 * var4 + Float.floatToIntBits(var1.getFontHeight());
      var4 = 31 * var4 + Float.floatToIntBits(var2.getFontHeight());
      var4 = 31 * var4 + Float.floatToIntBits(var3.getFontHeight());
      var4 = 31 * var4 + (BiConsumerImpl.й.module55.enabled ? 1 : 0);
      var4 = 31 * var4 + (ChatFilterModule.hideFriendsToggle.getValue() ? 1 : 0);
      return 31 * var4 + Objects.hashCode(ChatFilterModule.nicknameInput.getValue());
   }

   private void renderVoiceIcon(М3 var1, ClientPlayerStateManager var2, float var3, float var4, float var5) {
      if (var2 != null) {
         int var6;
         if (var2.isPlayerDisconnected(var1)) {
            var6 = ColorUtil.method5926(255, 0, 0, 255);
         } else if (var2.isPlayerDisabled(var1)) {
            var6 = ColorUtil.method5926(255, 200, 0, 255);
         } else {
            var6 = ColorUtil.method5926(0, 255, 0, 255);
         }

         RenderUtil.drawSimpleRoundedRect(var3 - var5 / 2.0F - VOICE_INDICATOR_LEFT_OFFSET, var4 + 1.0F, 1.0F, field_F5, 0.0F, var6);
         RenderUtil.drawSimpleRoundedRect(var3 + var5 / 2.0F + 2.0F, var4 + 1.0F, 1.0F, VOICE_INDICATOR_RIGHT_OFFSET, 0.0F, var6);
      }
   }

   private void rebuildFrustum() {
      Iterator var1 = this.playerDataCache.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         if (!this.field_tilSet.contains(var2.getKey())) {
            var1.remove();
         }
      }
   }

   private boolean projectAABBToScreen(эл var1, ScreenBoundsTracker var2) {
      var2.reset();
      this.projectToScreen(var2, var1.minX, var1.minY, var1.minZ);
      this.projectToScreen(var2, var1.minX, var1.maxY, var1.minZ);
      this.projectToScreen(var2, var1.maxX, var1.minY, var1.minZ);
      this.projectToScreen(var2, var1.maxX, var1.maxY, var1.minZ);
      this.projectToScreen(var2, var1.minX, var1.minY, var1.maxZ);
      this.projectToScreen(var2, var1.minX, var1.maxY, var1.maxZ);
      this.projectToScreen(var2, var1.maxX, var1.minY, var1.maxZ);
      this.projectToScreen(var2, var1.maxX, var1.maxY, var1.maxZ);
      return var2.isValid();
   }

   private boolean isInRange(М3 var1, double var2) {
      return this.isValidPlayer(var1) && mc.player.getDistanceSq(var1) <= var2;
   }

   private void drawBoxLines(ЖБ var1, эл var2, int var3) {
      this.drawLineSegment(var1, var2.minX, var2.minY, var2.minZ, var2.maxX, var2.minY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.minY, var2.minZ, var2.maxX, var2.minY, var2.maxZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.minY, var2.maxZ, var2.minX, var2.minY, var2.maxZ, var3);
      this.drawLineSegment(var1, var2.minX, var2.minY, var2.maxZ, var2.minX, var2.minY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.minX, var2.maxY, var2.minZ, var2.maxX, var2.maxY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.maxY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.maxY, var2.maxZ, var2.minX, var2.maxY, var2.maxZ, var3);
      this.drawLineSegment(var1, var2.minX, var2.maxY, var2.maxZ, var2.minX, var2.maxY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.minX, var2.minY, var2.minZ, var2.minX, var2.maxY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.minZ, var3);
      this.drawLineSegment(var1, var2.maxX, var2.minY, var2.maxZ, var2.maxX, var2.maxY, var2.maxZ, var3);
      this.drawLineSegment(var1, var2.minX, var2.minY, var2.maxZ, var2.minX, var2.maxY, var2.maxZ, var3);
   }

   private void drawLineSegment(ЖБ var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14) {
      this.addColorVertex(var1, var2, var4, var6, var14);
      this.addColorVertex(var1, var8, var10, var12, var14);
   }

   public PlayerEspModule() {
      this.settings = new MultiBoxSetting(
         field_String9,
         field_String10,
         new BooleanSetting(field_String11, true, field_String12),
         new BooleanSetting(field_String13, true, field_String14),
         new BooleanSetting(field_String15, true, field_String16),
         new BooleanSetting(field_String17, true, field_String18),
         new BooleanSetting(field_String19, true, field_String20)
      );
      this.visiblePlayers = new ArrayList();
      this.field_tilSet = new HashSet();
      this.playerDataCache = new HashMap();
      this.screenProjector = new ScreenBoundsTracker();
      this.lastGameTime = SENTINEL_GAME_TIME;
      this.lastRenderTickBits = field_I;
      this.lastPointOfView = null;
      this.configHash = field_I2;
      this.addSettings(new AbstractModuleSetting[]{this.settings});
   }

   private эл computePlayerAABB(М3 var1) {
      float var2 = mc.getRenderPartialTicks();
      double var3 = var1.lastTickPosX + (var1.getPosX() - var1.lastTickPosX) * (double)var2;
      double var5 = var1.lastTickPosY + (var1.getPosY() - var1.lastTickPosY) * (double)var2;
      double var7 = var1.lastTickPosZ + (var1.getPosZ() - var1.lastTickPosZ) * (double)var2;
      double var9 = (double)var1.getWidth() / field_D;
      double var11 = (double)var1.getHeight() + field_D2 - (var1.isSneaking() ? field_D3 : 0.0);
      return new эл(var3 - var9, var5, var7 - var9, var3 + var9, var5 + var11, var7 + var9);
   }

   private int healthFractionToColor(float var1) {
      int var2;
      int var3;
      byte var4;
      if (var1 > HEALTH_HIGH_THRESHOLD) {
         float var5 = (var1 - HEALTH_HIGH_START) / HEALTH_HIGH_RANGE;
         var2 = (int)(HEALTH_HIGH_R_MAX * (1.0F - var5) * HEALTH_HIGH_ALPHA);
         var3 = 255;
         var4 = 50;
      } else if (var1 > HEALTH_MID_THRESHOLD) {
         float var6 = (var1 - HEALTH_MID_START) / HEALTH_MID_RANGE;
         var2 = 255;
         var3 = (int)(HEALTH_MID_G_BASE + HEALTH_MID_G_RANGE * var6);
         var4 = 30;
      } else {
         float var7 = var1 / HEALTH_LOW_DIVISOR;
         var2 = 255;
         var3 = (int)(HEALTH_LOW_G_BASE + HEALTH_LOW_G_RANGE * var7);
         var4 = 30;
      }

      return ColorUtil.method5926(var2, var3, var4, 255);
   }

   private void checkConfigChange() {
      int var1 = this.computeConfigHash();
      if (var1 != this.configHash) {
         this.configHash = var1;
         this.updateFrustumCamera();
      }
   }

   protected void onDisable2() {
      this.onDisable();
      super.onDisable();
   }

   static {
      衣м = 0;
      衣л = 0;
      юйх = "\u0001 MAX";
      юй2 = "\u0001 \u0001";
      юйи = "\u0001 \u0001";
      юйЬ = " [\u0001]";
   }
}
