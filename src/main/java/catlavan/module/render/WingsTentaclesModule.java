package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.render.BipedPoseData;
import catlavan.render.BlockRenderData;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.util.ColorUtil;
import catlavan.util.EntityConsumerNode;
import catlavan.util.McContextHolder;
import catlavan.util.Vec3f2;
import org.lwjgl.opengl.GL11;
import sg.0с;
import sg.2э;
import sg.IO;
import sg.Ды;
import sg.ЖБ;
import sg.К衣;
import sg.М3;
import sg.УХ;
import sg.Ун;
import sg.Ф8;
import sg.ЪЮ;
import sg.Я3;
import sg.йУ;
import sg.лМ;
import sg.м2;
import sg.оТ;
import sg.ск;
import sg.西ж;

public class WingsTentaclesModule extends Module implements McContextHolder {
   FloatSliderSetting tentacleSegmentsSetting;
   FloatSliderSetting tentaclesThicknessSetting;
   FloatSliderSetting tentaclesLengthSetting;
   FloatSliderSetting tentaclesMotionSetting;
   long tentacleStrikeStartTime;
   double WING_ANIMATION_SPEED;
   static 西ж mc;
   BooleanSetting tentacleStrikeSetting;
   ЪЮ tentacleStrikeTarget;
   long strikeTargetTimestamp;
   long STRIKE_FADE_DURATION;
   double FLAP_PERIOD;
   double FLAP_ACTIVE_FRACTION;
   float WING_ALPHA_SCALE;
   float SECONDARY_WING_COLOR_MIX;
   float WING_ROOT_X1;
   float WING_ROOT_Y1;
   float WING_ROOT_Z1;
   float WING_ROOT_W1;
   float WING_ROOT_H1;
   float WING_ROOT_D1;
   float WING_ROOT_X2;
   float WING_ROOT_Y2;
   float WING_ROOT_Z2;
   float WING_ROOT_W2;
   float WING_ROOT_H2;
   float WING_ROOT_D2;
   float WING_MIRROR_SCALE;
   float WING_ANGLE_STEP;
   float[][] leftWingControlPoints;
   float[][] rightWingControlPoints;
   float STRIKE_ANIM_DURATION;
   float STRIKE_WING_OFFSET;
   float STRIKE_ANIM_LERP;
   float STRIKE_SWING_AMP;
   float STRIKE_SIDE_OFFSET;
   float STRIKE_Y_OFFSET_LEFT;
   float STRIKE_Y_OFFSET_RIGHT;
   float WING_SIZE_SCALE;
   double FLAP_AMP1;
   double FLAP_FREQ1;
   double FLAP_FREQ2;
   double FLAP_AMP2;
   double FLAP_FREQ3;
   double FLAP_AMP3;
   double FLAP_FREQ4;
   double FLAP_FREQ5;
   double FLAP_AMP4;
   double FLAP_AMP5;
   double FLAP_FREQ6;
   double FLAP_AMP6;
   float WING_ROOT_BOX_HALF_X1;
   float WING_ROOT_BOX_HALF_Y1;
   float WING_ROOT_BOX_HALF_Z1;
   float WING_ROOT_BOX_HALF_X2;
   float WING_ROOT_BOX_HALF_Y2;
   float WING_ROOT_BOX_HALF_Z2;
   float WING_SPINE_TIP_FACTOR;
   float TANGENT_EPSILON;
   float TANGENT_ABS_THRESHOLD;
   float BITANGENT_EPSILON;
   float RIB_WIDTH_BASE;
   float RIB_TAPER;
   float RIB_SCALLOP;
   float RIB_SEGMENTS;
   float BRIGHTNESS_Y_SCALE;
   float BRIGHTNESS_Y_BIAS;
   ЖБ wingVertexBuilder;
   float TIP_BULGE_BASE;
   float TIP_BULGE_STRIKE;
   float TIP_SINE_AMP;
   double TIP_SINE_FREQ;
   float TIP_RADIUS;
   float TIP_RADIUS_STRIKE;
   float TIP_SPINE_OFFSET_X;
   float TIP_SPINE_OFFSET_Y;
   float TIP_SPINE_OFFSET_Z;
   float TIP_AXIS_X;
   float TIP_AXIS_Y;
   float TIP_AXIS_Z;
   float TIP_TANGENT_SCALE_X;
   float TIP_TANGENT_SCALE_Y;
   float TIP_TANGENT_SCALE_Z;
   float TIP_BITANGENT_SCALE_X;
   float TIP_BITANGENT_SCALE_Y;
   float TIP_BITANGENT_SCALE_Z;
   float CLAW_COUNT;
   float CLAW_ANGLE_OFFSET;
   float CLAW_CROSS_EPSILON;
   float CLAW_OFFSET_ALONG_X;
   float CLAW_OFFSET_ALONG_Y;
   float CLAW_OFFSET_ALONG_Z;
   float CLAW_RADIAL_OFFSET_X;
   float CLAW_RADIAL_OFFSET_Y;
   float CLAW_RADIAL_OFFSET_Z;
   float CLAW_TANGENT_SCALE_X;
   float CLAW_TANGENT_SCALE_Y;
   float CLAW_TANGENT_SCALE_Z;
   float CLAW_BITANGENT_SCALE_X;
   float CLAW_BITANGENT_SCALE_Y;
   float CLAW_BITANGENT_SCALE_Z;
   float CLAW_NORMAL_SCALE_X;
   float CLAW_NORMAL_SCALE_Y;
   float CLAW_NORMAL_SCALE_Z;
   float CLAW2_RADIAL_OFFSET_X;
   float CLAW2_RADIAL_OFFSET_Y;
   float CLAW2_RADIAL_OFFSET_Z;
   float CLAW2_TANGENT_SCALE_X;
   float CLAW2_TANGENT_SCALE_Y;
   float CLAW2_TANGENT_SCALE_Z;
   float CLAW2_BITANGENT_SCALE_X;
   float CLAW2_BITANGENT_SCALE_Y;
   float CLAW2_BITANGENT_SCALE_Z;
   float CLAW2_NORMAL_SCALE_X;
   float CLAW2_NORMAL_SCALE_Y;
   float CLAW2_NORMAL_SCALE_Z;
   float CLAW2_COLOR_SCALE_X;
   float CLAW2_COLOR_SCALE_Y;
   float CLAW2_COLOR_SCALE_Z;
   float TIP_CAP_OFFSET_X;
   float TIP_CAP_OFFSET_Y;
   float TIP_CAP_OFFSET_Z;
   float TIP_CAP_SCALE_X;
   float TIP_CAP_SCALE_Y;
   float TIP_CAP_SCALE_Z;
   float TIP_CAP_EXTRUDE;
   float TUBE_HALF_X;
   float TUBE_HALF_Y;
   float TUBE_HALF_Z;
   float TUBE_AXIS_X;
   float TUBE_AXIS_Y;
   float TUBE_AXIS_Z;
   float TUBE_SIDE_X;
   float TUBE_SIDE_Y;
   float TUBE_SIDE_Z;
   float TUBE_TOP_X;
   float TUBE_TOP_Y;
   static Я3 bufferBuilder;
   boolean yawInitialized;
   float smoothedYaw;
   static float YAW_SMOOTHING_RATE = 14.0F;
   BooleanSetting showPlayersSetting;
   static Vec3f2[] tentacleVertices;
   ModeSetting modeSetting;
   static String TENTACLES_MODE_VALUE = "Щупальца";
   float TENTACLE_CONTROL_COEFF_A;
   float TENTACLE_SEGMENT_X_BLEND;
   float TENTACLE_SEGMENT_Y_BLEND;
   float TENTACLE_SEGMENT_Z_BLEND;
   float TENTACLE_CONTROL_Y_OFFSET;
   float TENTACLE_CONTROL_Z_BLEND;
   float TENTACLE_CONTROL_Z_OFFSET;
   float TENTACLE_WAVE_AMP;
   double TENTACLE_WAVE_FREQ_X;
   double TENTACLE_WAVE_PHASE;
   float TENTACLE_WAVE_AMP_Y;
   double TENTACLE_WAVE_FREQ_Y;
   double TENTACLE_WAVE_PHASE_Y;
   double TENTACLE_WAVE_PERIOD_Y;
   static float TENTACLE_OUTLINE_WIDTH = 1.35F;
   static int WHITE_COLOR = 16777215;
   float CATMULL_ROM_COEFF;
   float CATMULL_5_COEFF;
   float CATMULL_4_COEFF;
   float CATMULL_3_COEFF;
   float TENTACLE_ATTACH_Y;
   float field_F;
   float TENTACLE_MAX_REACH;
   float TENTACLE_REACH_MIN;
   float CATMULL_0_COEFF;
   float BOX_FACE_X_NEG_SCALE;
   float BOX_FACE_X_POS_SCALE;
   float BOX_FACE_Z_NEG_SCALE;
   float BOX_FACE_Z_POS_SCALE;
   float BOX_FACE_Y_NEG_SCALE;
   float BOX_FACE_Y_POS_SCALE;
   float BOX_CORNER_V_X;
   float BOX_CORNER_V_Y;
   float BOX_CORNER_V_Z;
   float BOX_CORNER_W_X;
   float BOX_CORNER_W_Y;
   float BOX_CORNER_W_Z;
   float BOX_AXIS_NEG;
   float BOX_AXIS_NEG2;
   static float BOX_AXIS_NEG3 = 1.38F;
   static float BOX_FACE_SHADE_SIDE1 = 0.1F;
   static float BOX_FACE_SHADE_TOP1 = 0.18F;
   static float BOX_FACE_SHADE_TOP2 = 4.5F;
   static float BOX_FACE_SHADE_BOT1 = 0.06F;
   static float BOX_FACE_SHADE_BOT2 = 0.02F;
   static float BOX_FACE_SHADE_SIDE2 = -11.0F;
   static float SECONDARY_WING_ALPHA_SHIFT = -4.0F;
   static float STANDING_WING_SPREAD_Y = 0.12F;
   FloatSliderSetting wingSizeSetting;
   FloatSliderSetting wingSpreadSetting;
   FloatSliderSetting wingAlphaSetting;
   static float YAW_ROTATION_OFFSET = 180.0F;
   static float SECONDARY_SIDE_SCALE = -1.0F;
   static String MODE_KEY = "Мод";
   static String MODE_DEFAULT = "Mode";
   static String WINGS_MODE_NAME = "Крылья";
   static String SELF_KEY;
   static String SELF_DEFAULT;
   static String PLAYERS_KEY = "На себя";
   static String PLAYERS_DEFAULT = "Self";
   BooleanSetting selfSetting;
   static String WING_SIZE_KEY = "Игроки";
   static String WING_SPREAD_KEY = "Players";
   static String WING_ALPHA_KEY = "Крылья: размер";
   static float WING_SIZE_MIN = 0.75F;
   static float WING_SIZE_MAX = 1.35F;
   static float WING_SIZE_STEP = 0.05F;
   static String WING_SIZE_LABEL = "Wing size";
   static String WING_SPREAD_LABEL = "Крылья: размах";
   static float WING_SPREAD_MIN = 8.0F;
   static float WING_SPREAD_MAX = 14.0F;
   static float WING_SPREAD_STEP = 0.25F;
   static String WING_SPREAD_KEY2 = "Wing spread";
   static String WING_ALPHA_LABEL = "Крылья: альфа";
   static float WING_ALPHA_MIN = 220.0F;
   static float WING_ALPHA_MAX = 30.0F;
   static float WING_ALPHA_STEP = 255.0F;
   static String WING_ALPHA_KEY2 = "Wing alpha";
   static String TENTACLES_SCALE_LABEL = "Щупальца: размер";
   static float TENTACLES_SCALE_MIN = 0.6F;
   static float TENTACLES_SCALE_MAX = 1.6F;
   static float TENTACLES_SCALE_STEP = 0.05F;
   static String TENTACLES_SCALE_KEY = "Tentacles scale";
   FloatSliderSetting tentaclesScaleSetting;
   static String TENTACLES_LENGTH_LABEL = "Щупальца: длина";
   static float TENTACLES_LENGTH_MIN = 0.9F;
   static float TENTACLES_LENGTH_MAX = 0.5F;
   static float TENTACLES_LENGTH_STEP = 1.6F;
   static float TENTACLES_LENGTH_DEFAULT = 0.05F;
   static String TENTACLES_LENGTH_KEY = "Tentacles length";
   static String TENTACLES_SEGMENTS_LABEL = "Щупальца: сегменты";
   static float TENTACLES_SEGMENTS_MIN = 16.0F;
   static float TENTACLES_SEGMENTS_MAX = 8.0F;
   static float TENTACLES_SEGMENTS_DEFAULT = 28.0F;
   static String TENTACLES_SEGMENTS_KEY = "Tentacles segments";
   static String TENTACLES_THICKNESS_LABEL = "Щупальца: толщина";
   static float TENTACLES_THICKNESS_MIN = 0.6F;
   static float TENTACLES_THICKNESS_MAX = 1.6F;
   static float TENTACLES_THICKNESS_STEP = 0.05F;
   static String TENTACLES_THICKNESS_KEY = "Tentacles thickness";
   static String TENTACLES_MOTION_LABEL = "Щупальца: движение";
   static float TENTACLES_MOTION_MIN = 0.6F;
   static float TENTACLES_MOTION_MAX = 1.5F;
   static float TENTACLES_MOTION_STEP = 0.05F;
   static String TENTACLES_MOTION_KEY = "Tentacles motion";
   static String TENTACLES_STRIKE_LABEL = "Щупальца: рывок при ударе";
   static String TENTACLES_STRIKE_KEY = "Tentacles strike";
   double PLAYER_Y_OFFSET;
   double TARGET_HEIGHT_SCALE;
   float DEG_TO_RAD;
   float TARGET_MAX_DIST_SCALE;
   float TARGET_MIN_DIST;
   float BOX_CORNER_NEG_X;
   float BOX_CORNER_NEG_Y;
   float BOX_CORNER_NEG_Z;
   float BOX_SHADE_SIDE1;
   float BOX_SHADE_SIDE2;
   float BOX_SHADE_TOP1;
   static int BASE_COLOR_INT = -1;
   static float SECONDARY_COLOR_MIX = 0.28F;
   static float TENTACLE_LINES_WIDTH = 0.9F;
   static float TENTACLE_VERTEX_ALPHA_SCALE = 0.75F;
   static String WINGS_MODE_KEY = "Крылья";
   float BOX_SHADE_BOT1;
   float BOX_SHADE_TOP2;
   float BOX_SHADE_BOT2;
   float BOX_SHADE_SIDE3;
   long STRIKE_TIMEOUT_MS;
   static float SECONDARY_ALPHA_SCALE1 = 1.22F;
   static float SECONDARY_ALPHA_SCALE2 = 0.22F;
   static float SECONDARY_ALPHA_SCALE3 = 0.84F;
   static float PRIMARY_ALPHA_SCALE = 0.26F;
   static float PRIMARY_ALPHA_MIN_SCALE = 0.22F;
   static float OUTLINE_ALPHA_SCALE = 0.62F;
   static float TIPS_ALPHA_SCALE = 0.96F;
   static float TIPS_SECONDARY_ALPHA_SCALE = 0.2F;
   float SECONDARY_WING_COLOR_MIX2;
   float BOX_FACE_SHADE_0;
   float BOX_FACE_SHADE_1;
   float BOX_FACE_SHADE_2;
   float BOX_FACE_SHADE_3;
   float BOX_FACE_SHADE_4;
   float BOX_FACE_SHADE_5;
   float BOX_FACE_SHADE_6;
   float BOX_FACE_SHADE_7;
   float TENTACLE_VERTEX_X0;
   float TENTACLE_VERTEX_Y0;
   float TENTACLE_VERTEX_ALPHA0;
   float TENTACLE_VERTEX_X1;
   float TENTACLE_VERTEX_Y1;
   float TENTACLE_VERTEX_ALPHA1;
   float TENTACLE_VERTEX_X2;
   float TENTACLE_VERTEX_Y2;
   float TENTACLE_VERTEX_ALPHA2;
   float TENTACLE_VERTEX_X3;
   float TENTACLE_VERTEX_Y3;
   float TENTACLE_VERTEX_ALPHA3;
   float TENTACLE_VERTEX_X4;
   float TENTACLE_VERTEX_Y4;
   float TENTACLE_VERTEX_ALPHA4;
   float TENTACLE_VERTEX_X5;
   float TENTACLE_VERTEX_Y5;
   float TENTACLE_VERTEX_ALPHA5;
   float TENTACLE_VERTEX_X6;
   float TENTACLE_VERTEX_Y6;
   float TENTACLE_VERTEX_ALPHA6;
   float TENTACLE_VERTEX_X7;
   float TENTACLE_VERTEX_Y7;
   float TENTACLE_VERTEX_ALPHA7;
   float TENTACLE_VERTEX_X8;
   float TENTACLE_VERTEX_Y8;
   float TENTACLE_VERTEX_ALPHA8;
   float TENTACLE_VERTEX_X9;
   float TENTACLE_VERTEX_Y9;
   float TENTACLE_VERTEX_ALPHA9;
   float TENTACLE_VERTEX_X10;
   float TENTACLE_VERTEX_Y10;
   float TENTACLE_VERTEX_ALPHA10;
   float TENTACLE_VERTEX_X11;
   float TENTACLE_VERTEX_Y11;
   float TENTACLE_VERTEX_ALPHA11;
   float TENTACLE_VERTEX_X12;
   float TENTACLE_VERTEX_ALPHA12;
   float TENTACLE_VERTEX_Y12;
   float LEFT_WING_CP_X0;
   float LEFT_WING_CP_Y0;
   float LEFT_WING_CP_Z0;
   float LEFT_WING_CP_X1;
   float LEFT_WING_CP_Y1;
   float LEFT_WING_CP_Z1;
   float LEFT_WING_CP_X2;
   float LEFT_WING_CP_Y2;
   float LEFT_WING_CP_Z2;
   float LEFT_WING_CP_X3;
   float LEFT_WING_CP_Y3;
   float LEFT_WING_CP_Z3;
   float LEFT_WING_CP_X4;
   float LEFT_WING_CP_Y4;
   float LEFT_WING_CP_Z4;
   float RIGHT_WING_CP_X0;
   float RIGHT_WING_CP_Y0;
   float RIGHT_WING_CP_Z0;
   float RIGHT_WING_CP_X1;
   float RIGHT_WING_CP_Y1;
   float RIGHT_WING_CP_Z1;
   float RIGHT_WING_CP_X2;
   float RIGHT_WING_CP_Y2;
   float RIGHT_WING_CP_Z2;
   float RIGHT_WING_CP_X3;
   float RIGHT_WING_CP_Y3;
   float RIGHT_WING_CP_Z3;
   float RIGHT_WING_CP_X4;
   float RIGHT_WING_CP_Y4;
   float RIGHT_WING_CP_Z4;
   float ELYTRA_PITCH_EASING_TIME;
   float ELYTRA_MAX_PITCH_CLAMP;
   float ELYTRA_SNEAK_SPREAD_Y;
   float ELYTRA_SNEAK_SPREAD_Z;
   float STANDING_WING_SPREAD_Z;
   static float SECONDARY_COLOR_BLEND = 0.55F;
   float YAW_ROTATION_OFFSET_TENTACLES;

   private void addColoredVertex(ЖБ var1, Ф8 var2, float var3, float var4, float var5, int var6) {
      var1.Х(var2, var3, var4, var5).color(getRedComponent(var6), getGreenComponent(var6), getBlueComponent(var6), getAlphaComponent(var6)).endVertex();
   }

   private void renderWings(MatrixStack var1, М3 var2) {
      int var3 = УХ.clamp(this.tentacleSegmentsSetting.get().intValue(), 8, 28) * 2;
      float var4 = this.tentaclesThicknessSetting.get().floatValue();
      float var5 = this.tentaclesLengthSetting.get().floatValue();
      float var6 = this.tentaclesMotionSetting.get().floatValue();
      double var7 = (double)(System.currentTimeMillis() - tentacleStrikeStartTime) * WING_ANIMATION_SPEED;
      float[] var9 = null;
      long var10 = 0L;
      if (var2 == mc.player && this.tentacleStrikeSetting.getValue() && this.tentacleStrikeTarget != null && this.tentacleStrikeTarget.world == mc.world) {
         var10 = System.currentTimeMillis() - this.strikeTargetTimestamp;
         if (var10 < STRIKE_FADE_DURATION) {
            var9 = this.computeStrikeTargetOffset(var2, this.tentacleStrikeTarget, var4);
         }
      }

      boolean var12 = var7 % FLAP_PERIOD < FLAP_ACTIVE_FRACTION;
      float var13 = Math.min(var6 / WING_ALPHA_SCALE, 2.0F);
      Ф8 var14 = var1.peek().getKey();
      int var15 = this.getBlendedColor();
      float[] var16 = ColorUtil.toRgbaFloatArray(var15);
      float[] var17 = ColorUtil.toRgbaFloatArray(ColorUtil.adjustBrightness(var15, SECONDARY_WING_COLOR_MIX));
      float[] var18 = ColorUtil.toRgbaFloatArray(method2503(150, 152, 160, 255));
      float[] var19 = ColorUtil.toRgbaFloatArray(method2503(46, 48, 54, 255));
      float[] var20 = ColorUtil.toRgbaFloatArray(method2503(250, 190, 70, 255));
      if (beginDrawing(7, лМ.POSITION_COLOR)) {
         this.renderWingRootBox(var14, WING_ROOT_X1, WING_ROOT_Y1, WING_ROOT_Z1, WING_ROOT_W1, WING_ROOT_H1, WING_ROOT_D1, var17[0], var17[1], var17[2], 1.0F);
         this.renderWingRootBox(var14, WING_ROOT_X2, WING_ROOT_Y2, WING_ROOT_Z2, WING_ROOT_W2, WING_ROOT_H2, WING_ROOT_D2, var16[0], var16[1], var16[2], 1.0F);
         float[][] var21 = new float[var3 + 1][3];
         float[][] var22 = new float[8][3];
         float[][] var23 = new float[8][3];
         float[] var24 = new float[8];
         float[] var25 = new float[8];

         for (int var26 = 0; var26 < 4; var26++) {
            boolean var27 = var26 < 2;
            float var28 = (var26 & 1) == 0 ? 1.0F : WING_MIRROR_SCALE;
            float var29 = (float)var26 * WING_ANGLE_STEP;
            float[][] var30 = var27 ? leftWingControlPoints : rightWingControlPoints;
            float var31 = 0.0F;
            float[] var32 = null;
            if (var9 != null) {
               float var33 = ((float)var10 / STRIKE_ANIM_DURATION - (float)var26 * STRIKE_WING_OFFSET) / STRIKE_ANIM_LERP;
               if (var33 > 0.0F && var33 < 1.0F) {
                  var31 = УХ.sin(var33 * STRIKE_SWING_AMP);
                  var32 = new float[]{var9[0] + var28 * STRIKE_SIDE_OFFSET, var9[1] + (var27 ? STRIKE_Y_OFFSET_LEFT : STRIKE_Y_OFFSET_RIGHT), var9[2]};
               }
            }

            float var81 = var13 * (var27 ? 1.0F : WING_SIZE_SCALE);
            float var34 = 0.0F;
            float var35 = 0.0F;
            if (var12) {
               var34 = var81
                  * (float)(FLAP_AMP1 * Math.sin(var7 * FLAP_FREQ1 + (double)var29 * FLAP_FREQ2) + FLAP_AMP2 * Math.sin(var7 * FLAP_FREQ3 + (double)var29));
               var35 = var81
                  * (float)(
                     FLAP_AMP3 * Math.sin(var7 * FLAP_FREQ4 + (double)var29 * FLAP_FREQ5 + FLAP_AMP4)
                        + FLAP_AMP5 * Math.sin(var7 * FLAP_FREQ6 + (double)var29 * FLAP_AMP6)
                  );
            }

            var34 *= 1.0F - var31;
            var35 *= 1.0F - var31;

            for (int var36 = 0; var36 <= var3; var36++) {
               this.computeWingSpinePoint(var21[var36], var30, var28, (float)var36 / (float)var3, var4, var6, var29, var7, var31, var32, var34, var35);
            }

            this.renderWingRootBox(
               var14,
               var28 * var30[0][0] - WING_ROOT_BOX_HALF_X1,
               var30[0][1] - WING_ROOT_BOX_HALF_Y1,
               var30[0][2] - WING_ROOT_BOX_HALF_Z1,
               var28 * var30[0][0] + WING_ROOT_BOX_HALF_X2,
               var30[0][1] + WING_ROOT_BOX_HALF_Y2,
               var30[0][2] + WING_ROOT_BOX_HALF_Z2,
               var17[0],
               var17[1],
               var17[2],
               1.0F
            );
            float var84 = 0.0F;
            float var37 = var27 ? WING_SPINE_TIP_FACTOR : 1.0F;
            float var38 = 0.0F;
            float var39 = 1.0F;
            float var40 = 0.0F;
            float var41 = 0.0F;
            float var42 = 0.0F;
            float var43 = 0.0F;
            float var44 = 1.0F;
            float[][] var45 = var22;
            float[][] var46 = var23;
            float[] var47 = var24;
            float[] var48 = var25;
            float[] var49 = null;

            for (int var50 = 0; var50 <= var3; var50++) {
               int var51 = Math.max(var50 - 1, 0);
               int var52 = Math.min(var50 + 1, var3);
               float var53 = var21[var52][0] - var21[var51][0];
               float var54 = var21[var52][1] - var21[var51][1];
               float var55 = var21[var52][2] - var21[var51][2];
               float var56 = УХ.sqrt(var53 * var53 + var54 * var54 + var55 * var55);
               if (var56 > TANGENT_EPSILON) {
                  var84 = var53 / var56;
                  var37 = var54 / var56;
                  var38 = var55 / var56;
               }

               if (var50 == 0) {
                  float var57 = 0.0F;
                  float var58 = 1.0F;
                  float var59 = 0.0F;
                  if (Math.abs(var37) > TANGENT_ABS_THRESHOLD) {
                     var57 = 1.0F;
                     var58 = 0.0F;
                  }

                  var39 = var37 * var59 - var38 * var58;
                  var40 = var38 * var57 - var84 * var59;
                  var41 = var84 * var58 - var37 * var57;
               } else {
                  float var95 = var39 * var84 + var40 * var37 + var41 * var38;
                  var39 -= var84 * var95;
                  var40 -= var37 * var95;
                  var41 -= var38 * var95;
               }

               float var96 = УХ.sqrt(var39 * var39 + var40 * var40 + var41 * var41);
               if (var96 < BITANGENT_EPSILON) {
                  var39 = 1.0F;
                  var40 = 0.0F;
                  var41 = 0.0F;
                  var96 = 1.0F;
               }

               var39 /= var96;
               var40 /= var96;
               var41 /= var96;
               var42 = var37 * var41 - var38 * var40;
               var43 = var38 * var39 - var84 * var41;
               var44 = var84 * var40 - var37 * var39;
               float var98 = (float)var50 / (float)var3;
               float var100 = RIB_WIDTH_BASE * var5 * (1.0F - RIB_TAPER * var98);
               float var60 = var100 * ((var50 & 1) == 0 ? 1.0F : RIB_SCALLOP);
               float[] var61 = (var50 & 1) == 0 ? var16 : var17;

               for (int var62 = 0; var62 < 8; var62++) {
                  float var63 = УХ.PI2 * (float)var62 / RIB_SEGMENTS;
                  float var64 = УХ.cos(var63);
                  float var65 = УХ.sin(var63);
                  float var66 = var39 * var64 + var42 * var65;
                  float var67 = var40 * var64 + var43 * var65;
                  float var68 = var41 * var64 + var44 * var65;
                  var45[var62][0] = var21[var50][0] + var66 * var60;
                  var45[var62][1] = var21[var50][1] + var67 * var60;
                  var45[var62][2] = var21[var50][2] + var68 * var60;
                  var47[var62] = BRIGHTNESS_Y_SCALE - BRIGHTNESS_Y_BIAS * var67;
               }

               if (var50 > 0 && var49 != null) {
                  for (int var106 = 0; var106 < 8; var106++) {
                     int var110 = (var106 + 1) % 8;
                     wingVertexBuilder.Х(var14, var46[var106][0], var46[var106][1], var46[var106][2])
                        .Х(var49[0] * var48[var106], var49[1] * var48[var106], var49[2] * var48[var106], 1.0F)
                        .endVertex();
                     wingVertexBuilder.Х(var14, var46[var110][0], var46[var110][1], var46[var110][2])
                        .Х(var49[0] * var48[var110], var49[1] * var48[var110], var49[2] * var48[var110], 1.0F)
                        .endVertex();
                     wingVertexBuilder.Х(var14, var45[var110][0], var45[var110][1], var45[var110][2])
                        .Х(var61[0] * var47[var110], var61[1] * var47[var110], var61[2] * var47[var110], 1.0F)
                        .endVertex();
                     wingVertexBuilder.Х(var14, var45[var106][0], var45[var106][1], var45[var106][2])
                        .Х(var61[0] * var47[var106], var61[1] * var47[var106], var61[2] * var47[var106], 1.0F)
                        .endVertex();
                  }
               }

               float[][] var107 = var46;
               var46 = var45;
               var45 = var107;
               float[] var111 = var48;
               var48 = var47;
               var47 = var111;
               var49 = var61;
            }

            float[] var88 = var21[var3];
            float var89 = (TIP_BULGE_BASE + TIP_BULGE_STRIKE * var31) * var5
               + TIP_SINE_AMP * var5 * (float)Math.sin(var7 * TIP_SINE_FREQ + (double)var29) * Math.min(var6, 1.0F);
            float var90 = TIP_RADIUS + TIP_RADIUS_STRIKE * var31;
            this.renderOrientedBox(
               var14,
               var88[0] + var84 * TIP_SPINE_OFFSET_X,
               var88[1] + var37 * TIP_SPINE_OFFSET_Y,
               var88[2] + var38 * TIP_SPINE_OFFSET_Z,
               var84 * TIP_AXIS_X,
               var37 * TIP_AXIS_Y,
               var38 * TIP_AXIS_Z,
               var39 * TIP_TANGENT_SCALE_X,
               var40 * TIP_TANGENT_SCALE_Y,
               var41 * TIP_TANGENT_SCALE_Z,
               var42 * TIP_BITANGENT_SCALE_X,
               var43 * TIP_BITANGENT_SCALE_Y,
               var44 * TIP_BITANGENT_SCALE_Z,
               var19[0],
               var19[1],
               var19[2],
               1.0F
            );

            for (int var91 = 0; var91 < 3; var91++) {
               float var92 = УХ.PI2 * (float)var91 / CLAW_COUNT + (float)var26 * CLAW_ANGLE_OFFSET;
               float var93 = УХ.cos(var92);
               float var94 = УХ.sin(var92);
               float var97 = var39 * var93 + var42 * var94;
               float var99 = var40 * var93 + var43 * var94;
               float var101 = var41 * var93 + var44 * var94;
               float var102 = var84 + var97 * var90;
               float var104 = var37 + var99 * var90;
               float var108 = var38 + var101 * var90;
               float var112 = УХ.sqrt(var102 * var102 + var104 * var104 + var108 * var108);
               var102 /= var112;
               var104 /= var112;
               var108 /= var112;
               float var113 = var104 * var101 - var108 * var99;
               float var115 = var108 * var97 - var102 * var101;
               float var117 = var102 * var99 - var104 * var97;
               float var119 = УХ.sqrt(var113 * var113 + var115 * var115 + var117 * var117);
               if (var119 < CLAW_CROSS_EPSILON) {
                  var113 = var42;
                  var115 = var43;
                  var117 = var44;
                  var119 = 1.0F;
               }

               var113 /= var119;
               var115 /= var119;
               var117 /= var119;
               float var120 = var115 * var108 - var117 * var104;
               float var69 = var117 * var102 - var113 * var108;
               float var70 = var113 * var104 - var115 * var102;
               float var71 = var88[0] + var84 * CLAW_OFFSET_ALONG_X + var97 * var89 + var102 * CLAW_OFFSET_ALONG_Y;
               float var72 = var88[1] + var37 * CLAW_OFFSET_ALONG_Z + var99 * var89 + var104 * CLAW_RADIAL_OFFSET_X;
               float var73 = var88[2] + var38 * CLAW_RADIAL_OFFSET_Y + var101 * var89 + var108 * CLAW_RADIAL_OFFSET_Z;
               this.renderOrientedBox(
                  var14,
                  var71,
                  var72,
                  var73,
                  var102 * CLAW_TANGENT_SCALE_X,
                  var104 * CLAW_TANGENT_SCALE_Y,
                  var108 * CLAW_TANGENT_SCALE_Z,
                  var120 * CLAW_BITANGENT_SCALE_X,
                  var69 * CLAW_BITANGENT_SCALE_Y,
                  var70 * CLAW_BITANGENT_SCALE_Z,
                  var113 * CLAW_NORMAL_SCALE_X,
                  var115 * CLAW_NORMAL_SCALE_Y,
                  var117 * CLAW_NORMAL_SCALE_Z,
                  var18[0],
                  var18[1],
                  var18[2],
                  1.0F
               );
               float var74 = var84 - var97 * CLAW2_RADIAL_OFFSET_X;
               float var75 = var37 - var99 * CLAW2_RADIAL_OFFSET_Y;
               float var76 = var38 - var101 * CLAW2_RADIAL_OFFSET_Z;
               float var77 = УХ.sqrt(var74 * var74 + var75 * var75 + var76 * var76);
               var74 /= var77;
               var75 /= var77;
               var76 /= var77;
               float var78 = var71 + var102 * CLAW2_TANGENT_SCALE_X + var74 * CLAW2_TANGENT_SCALE_Y;
               float var79 = var72 + var104 * CLAW2_TANGENT_SCALE_Z + var75 * CLAW2_BITANGENT_SCALE_X;
               float var80 = var73 + var108 * CLAW2_BITANGENT_SCALE_Y + var76 * CLAW2_BITANGENT_SCALE_Z;
               this.renderOrientedBox(
                  var14,
                  var78,
                  var79,
                  var80,
                  var74 * CLAW2_NORMAL_SCALE_X,
                  var75 * CLAW2_NORMAL_SCALE_Y,
                  var76 * CLAW2_NORMAL_SCALE_Z,
                  var120 * CLAW2_COLOR_SCALE_X,
                  var69 * CLAW2_COLOR_SCALE_Y,
                  var70 * CLAW2_COLOR_SCALE_Z,
                  var113 * TIP_CAP_OFFSET_X,
                  var115 * TIP_CAP_OFFSET_Y,
                  var117 * TIP_CAP_OFFSET_Z,
                  var18[0] * TIP_CAP_SCALE_X,
                  var18[1] * TIP_CAP_SCALE_Y,
                  var18[2] * TIP_CAP_SCALE_Z,
                  1.0F
               );
            }

            this.renderOrientedBox(
               var14,
               var88[0] + var84 * TIP_CAP_EXTRUDE,
               var88[1] + var37 * TUBE_HALF_X,
               var88[2] + var38 * TUBE_HALF_Y,
               var84 * TUBE_HALF_Z,
               var37 * TUBE_AXIS_X,
               var38 * TUBE_AXIS_Y,
               var39 * TUBE_AXIS_Z,
               var40 * TUBE_SIDE_X,
               var41 * TUBE_SIDE_Y,
               var42 * TUBE_SIDE_Z,
               var43 * TUBE_TOP_X,
               var44 * TUBE_TOP_Y,
               var20[0],
               var20[1],
               var20[2],
               1.0F
            );
         }

         bufferBuilder.draw();
      }
   }

   private float getBodyYaw(М3 var1, float var2) {
      float var3 = УХ.interpolateAngle(var2, var1.prevRenderYawOffset, var1.renderYawOffset);
      if (var1 != mc.player) {
         return var3;
      } else if (this.yawInitialized && var1.ticksExisted >= 2) {
         this.smoothedYaw = method8480(this.smoothedYaw, var3, YAW_SMOOTHING_RATE);
         return this.smoothedYaw;
      } else {
         this.smoothedYaw = var3;
         this.yawInitialized = true;
         return this.smoothedYaw;
      }
   }

   private void handleRenderEventTentacles(BlockRenderData var1) {
      MatrixStack var2 = var1.getBlockRenderView();
      float var3 = var1.getPartialTick();
      Ды var4 = var1.getFluidState().getProjectedView();
      var2.push();
      RenderSystem.enableTexture();
      RenderSystem.clearDepth();
      RenderSystem.disableTexture();
      RenderSystem.enableScissor();
      RenderSystem.setLineSmooth(false);
      RenderSystem.clearBuffer();
      RenderSystem.uniform1f(516, 0.0F);
      RenderSystem.framebufferTextureTarget(7425);
      if (this.isSelfEnabled() && mc.player.isAlive() && !this.hasElytra(mc.player)) {
         this.renderEntityWings(var2, mc.player, var3, var4);
      }

      if (this.showPlayersSetting.getValue()) {
         for (М3 var6 : mc.world.getPlayers()) {
            if (var6 != mc.player && var6.isAlive() && !this.hasElytra(var6)) {
               this.renderEntityWings(var2, var6, var3, var4);
            }
         }
      }

      GL11.glLineWidth(1.0F);
      RenderSystem.framebufferTextureTarget(7424);
      RenderSystem.finishInitialization();
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableLighting();
      RenderSystem.enableCull();
      RenderSystem.disableScissorTest();
      RenderSystem.setupDefaultBlendFunc();
      var2.pop();
   }

   private void renderWingFilledShape(MatrixStack var1, float var2, float var3, int var4, int var5) {
      Ф8 var6 = var1.peek().getKey();
      ЖБ var7 = bufferBuilder.getBuffer();
      var7.begin(4, лМ.POSITION_COLOR);

      for (int var8 = 0; var8 < tentacleVertices.length; var8++) {
         Vec3f2 var9 = tentacleVertices[var8];
         Vec3f2 var10 = tentacleVertices[(var8 + 1) % tentacleVertices.length];
         this.addColoredVertex(var7, var6, 0.0F, 0.0F, 0.0F, var4);
         this.addColoredVertex(var7, var6, var2 * var9.x * var3, var9.y * var3, 0.0F, this.scaleAlpha(var5, var9.z));
         this.addColoredVertex(var7, var6, var2 * var10.x * var3, var10.y * var3, 0.0F, this.scaleAlpha(var5, var10.z));
      }

      bufferBuilder.draw();
   }

   private boolean isTentaclesMode() {
      return this.modeSetting.is(TENTACLES_MODE_VALUE);
   }

   private void computeWingSpinePoint(
      float[] var1,
      float[][] var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      double var8,
      float var10,
      float[] var11,
      float var12,
      float var13
   ) {
      evalCatmullRom(var2, var4, var1);
      float var14 = var2[0][0];
      float var15 = var2[0][1];
      float var16 = var2[0][2];
      var1[0] = var3 * (var14 + (var1[0] - var14) * var5);
      var1[1] = var15 + (var1[1] - var15) * var5;
      var1[2] = var16 + (var1[2] - var16) * var5;
      if (var12 != 0.0F || var13 != 0.0F) {
         float var17 = var3 * var14;
         float var18 = var4 * var4 * (TENTACLE_CONTROL_COEFF_A - 2.0F * var4);
         float var19 = var1[0] - var17;
         float var20 = var1[1] - var15;
         float var21 = var1[2] - var16;
         float var22 = var12 * var18;
         float var23 = УХ.cos(var22);
         float var24 = УХ.sin(var22);
         float var25 = var19 * var23 - var21 * var24;
         float var26 = var19 * var24 + var21 * var23;
         float var27 = var13 * var18;
         float var28 = УХ.cos(var27);
         float var29 = УХ.sin(var27);
         float var30 = var20 * var28 - var26 * var29;
         var26 = var20 * var29 + var26 * var28;
         var1[0] = var17 + var25;
         var1[1] = var15 + var30;
         var1[2] = var16 + var26;
      }

      if (var10 > 0.0F && var11 != null) {
         float var31 = var3 * var14;
         float var32 = (var31 + var11[0]) * TENTACLE_SEGMENT_X_BLEND + var3 * TENTACLE_SEGMENT_Y_BLEND * var5;
         float var33 = (var15 + var11[1]) * TENTACLE_SEGMENT_Z_BLEND - TENTACLE_CONTROL_Y_OFFSET * var5;
         float var34 = (var16 + var11[2]) * TENTACLE_CONTROL_Z_BLEND + TENTACLE_CONTROL_Z_OFFSET * var5;
         float var35 = 1.0F - var4;
         float var36 = var35 * var35 * var31 + 2.0F * var35 * var4 * var32 + var4 * var4 * var11[0];
         float var37 = var35 * var35 * var15 + 2.0F * var35 * var4 * var33 + var4 * var4 * var11[1];
         float var38 = var35 * var35 * var16 + 2.0F * var35 * var4 * var34 + var4 * var4 * var11[2];
         float var39 = var10 * var4 * УХ.sqrt(var4);
         var1[0] += (var36 - var1[0]) * var39;
         var1[1] += (var37 - var1[1]) * var39;
         var1[2] += (var38 - var1[2]) * var39;
      }

      var1[0] += var6 * var4 * TENTACLE_WAVE_AMP * (float)Math.sin(var8 * TENTACLE_WAVE_FREQ_X + (double)var7 + (double)var4 * TENTACLE_WAVE_PHASE);
      var1[1] += var6
         * var4
         * TENTACLE_WAVE_AMP_Y
         * (float)Math.sin(var8 * TENTACLE_WAVE_FREQ_Y + (double)var7 * TENTACLE_WAVE_PHASE_Y + (double)var4 * TENTACLE_WAVE_PERIOD_Y);
   }

   private static int getAlphaComponent(int var0) {
      return var0 >> 24 & 0xFF;
   }

   private int getBaseColor() {
      return ColorUtil.getDefaultColor(0.0F);
   }

   private void renderTentacleOutline(MatrixStack var1, float var2, float var3, int var4) {
      Ф8 var5 = var1.peek().getKey();
      ЖБ var6 = bufferBuilder.getBuffer();
      GL11.glEnable(2848);
      GL11.glLineWidth(TENTACLE_OUTLINE_WIDTH);
      var6.begin(3, лМ.POSITION_COLOR);

      for (Vec3f2 var10 : tentacleVertices) {
         this.addColoredVertex(var6, var5, var2 * var10.x * var3, var10.y * var3, 0.0F, var4);
      }

      this.addColoredVertex(var6, var5, var2 * tentacleVertices[0].x * var3, tentacleVertices[0].y * var3, 0.0F, var4);
      bufferBuilder.draw();
      GL11.glDisable(2848);
   }

   private static int method2143(int var0, int var1) {
      return УХ.clamp(var1, 0, 255) << 24 | var0 & WHITE_COLOR;
   }

   private BipedPoseData getWingPoseParams(М3 var1, float var2) {
      float var3 = УХ.lerp(var2, var1.prevRotationPitch, var1.rotationPitch);
      if (var1.isElytraFlying()) {
         float var4 = (float)var1.getTicksElytraFlying() + var2;
         float var5 = УХ.clamp(var4 * var4 / CATMULL_ROM_COEFF, 0.0F, 1.0F);
         float var6 = var5 * (CATMULL_5_COEFF - var3);
         return new BipedPoseData(
            CATMULL_4_COEFF,
            CATMULL_3_COEFF,
            0.0F,
            0.0F,
            var6,
            0.0F,
            TENTACLE_ATTACH_Y,
            field_F,
            TENTACLE_MAX_REACH,
            TENTACLE_REACH_MIN,
            CATMULL_0_COEFF,
            BOX_FACE_X_NEG_SCALE,
            BOX_FACE_X_POS_SCALE,
            BOX_FACE_Z_NEG_SCALE,
            BOX_FACE_Z_POS_SCALE
         );
      } else if (var1.isInWater()) {
         return null;
      } else {
         return var1.isSneaking()
            ? new BipedPoseData(
               0.0F,
               0.0F,
               BOX_FACE_Y_NEG_SCALE,
               BOX_FACE_Y_POS_SCALE,
               BOX_CORNER_V_X,
               0.0F,
               1.0F,
               1.0F,
               BOX_CORNER_V_Y,
               BOX_CORNER_V_Z,
               BOX_CORNER_W_X,
               BOX_CORNER_W_Y,
               BOX_CORNER_W_Z,
               BOX_AXIS_NEG,
               BOX_AXIS_NEG2
            )
            : new BipedPoseData(
               0.0F,
               0.0F,
               BOX_AXIS_NEG3,
               BOX_FACE_SHADE_SIDE1,
               0.0F,
               0.0F,
               1.0F,
               1.0F,
               BOX_FACE_SHADE_TOP1,
               BOX_FACE_SHADE_TOP2,
               BOX_FACE_SHADE_BOT1,
               BOX_FACE_SHADE_BOT2,
               BOX_FACE_SHADE_SIDE2,
               SECONDARY_WING_ALPHA_SHIFT,
               STANDING_WING_SPREAD_Y
            );
      }
   }

   private void renderEntityWings(MatrixStack var1, М3 var2, float var3, Ды var4) {
      double var5 = УХ.lerp((double)var3, var2.lastTickPosX, var2.getPosX()) - var4.x;
      double var7 = УХ.lerp((double)var3, var2.lastTickPosY, var2.getPosY()) - var4.y;
      double var9 = УХ.lerp((double)var3, var2.lastTickPosZ, var2.getPosZ()) - var4.z;
      float var11 = this.getBodyYaw(var2, var3);
      float var12 = УХ.clamp(УХ.lerp(var3, var2.prevLimbSwingAmount, var2.limbSwingAmount), 0.0F, 1.0F);
      BipedPoseData var13 = this.getWingPoseParams(var2, var3);
      if (var13 != null) {
         float var14 = (float)Math.sin((double)(((float)var2.ticksExisted + var3) * var13.value15)) * var13.value9;
         float var15 = (this.wingSizeSetting.get().floatValue() + var14 + var12 * var13.value8) * var13.value6;
         float var16 = this.wingSpreadSetting.get().floatValue() * var13.value7;
         int var17 = УХ.clamp(Math.round(this.wingAlphaSetting.get().floatValue()), 0, 255);
         int var18 = this.getBaseColor();
         int var19 = this.blendPrimaryColor(var18);
         int var20 = this.blendSecondaryColor(var18);
         var1.push();
         var1.translate(var5, var7, var9);
         var1.multiply(0с.YP.rotationDegrees(YAW_ROTATION_OFFSET - var11));
         if (var13.value0 != 0.0F || var13.value1 != 0.0F) {
            var1.translate(0.0, (double)var13.value0, (double)var13.value1);
         }

         if (var13.value4 != 0.0F) {
            var1.multiply(0с.XP.rotationDegrees(var13.value4));
         }

         if (var13.value5 != 0.0F) {
            var1.multiply(0с.ZP.rotationDegrees(var13.value5));
         }

         var1.translate(0.0, (double)var13.value2, (double)var13.value3);
         var1.scale(var16, var16, var16);
         this.renderWingSide(var1, SECONDARY_SIDE_SCALE, var15, var18, var19, var20, var13, var17);
         this.renderWingSide(var1, 1.0F, var15, var18, var19, var20, var13, var17);
         var1.pop();
      }
   }

   public WingsTentaclesModule() {
      this.modeSetting = new ModeSetting(MODE_KEY, MODE_DEFAULT, WINGS_MODE_NAME, SELF_KEY, SELF_DEFAULT);
      this.selfSetting = new BooleanSetting(PLAYERS_KEY, true, PLAYERS_DEFAULT);
      this.showPlayersSetting = new BooleanSetting(WING_SIZE_KEY, false, WING_SPREAD_KEY);
      this.wingSpreadSetting = new FloatSliderSetting(WING_ALPHA_KEY, 1.0F, WING_SIZE_MIN, WING_SIZE_MAX, WING_SIZE_STEP, WING_SIZE_LABEL)
         .withSupplier(this::isWingsMode);
      this.wingSizeSetting = new FloatSliderSetting(WING_SPREAD_LABEL, WING_SPREAD_MIN, 2.0F, WING_SPREAD_MAX, WING_SPREAD_STEP, WING_SPREAD_KEY2)
         .withSupplier(this::isWingsMode);
      this.wingAlphaSetting = new FloatSliderSetting(WING_ALPHA_LABEL, WING_ALPHA_MIN, WING_ALPHA_MAX, WING_ALPHA_STEP, 1.0F, WING_ALPHA_KEY2)
         .withSupplier(this::isWingsMode);
      this.tentaclesScaleSetting = new FloatSliderSetting(
            TENTACLES_SCALE_LABEL, 1.0F, TENTACLES_SCALE_MIN, TENTACLES_SCALE_MAX, TENTACLES_SCALE_STEP, TENTACLES_SCALE_KEY
         )
         .withSupplier(this::isTentaclesMode);
      this.tentaclesThicknessSetting = new FloatSliderSetting(
            TENTACLES_LENGTH_LABEL, TENTACLES_LENGTH_MIN, TENTACLES_LENGTH_MAX, TENTACLES_LENGTH_STEP, TENTACLES_LENGTH_DEFAULT, TENTACLES_LENGTH_KEY
         )
         .withSupplier(this::isTentaclesMode);
      this.tentacleSegmentsSetting = new FloatSliderSetting(
            TENTACLES_SEGMENTS_LABEL, TENTACLES_SEGMENTS_MIN, TENTACLES_SEGMENTS_MAX, TENTACLES_SEGMENTS_DEFAULT, 1.0F, TENTACLES_SEGMENTS_KEY
         )
         .withSupplier(this::isTentaclesMode);
      this.tentaclesLengthSetting = new FloatSliderSetting(
            TENTACLES_THICKNESS_LABEL, 1.0F, TENTACLES_THICKNESS_MIN, TENTACLES_THICKNESS_MAX, TENTACLES_THICKNESS_STEP, TENTACLES_THICKNESS_KEY
         )
         .withSupplier(this::isTentaclesMode);
      this.tentaclesMotionSetting = new FloatSliderSetting(
            TENTACLES_MOTION_LABEL, TENTACLES_MOTION_MIN, 0.0F, TENTACLES_MOTION_MAX, TENTACLES_MOTION_STEP, TENTACLES_MOTION_KEY
         )
         .withSupplier(this::isTentaclesMode);
      this.tentacleStrikeSetting = new BooleanSetting(TENTACLES_STRIKE_LABEL, true, TENTACLES_STRIKE_KEY).setSupplier(this::isTentaclesMode);
      this.addSettings(
         new AbstractModuleSetting[]{
            this.modeSetting,
            this.selfSetting,
            this.showPlayersSetting,
            this.wingSpreadSetting,
            this.wingSizeSetting,
            this.wingAlphaSetting,
            this.tentaclesScaleSetting,
            this.tentaclesThicknessSetting,
            this.tentacleSegmentsSetting,
            this.tentaclesLengthSetting,
            this.tentaclesMotionSetting,
            this.tentacleStrikeSetting
         }
      );
   }

   private float[] computeStrikeTargetOffset(М3 var1, ЪЮ var2, float var3) {
      float var4 = mc.getRenderPartialTicks();
      double var5 = УХ.lerp((double)var4, var1.lastTickPosX, var1.getPosX());
      double var7 = УХ.lerp((double)var4, var1.lastTickPosY, var1.getPosY()) + PLAYER_Y_OFFSET;
      double var9 = УХ.lerp((double)var4, var1.lastTickPosZ, var1.getPosZ());
      double var11 = УХ.lerp((double)var4, var2.lastTickPosX, var2.getPosX());
      double var13 = УХ.lerp((double)var4, var2.lastTickPosY, var2.getPosY()) + (double)var2.getHeight() * TARGET_HEIGHT_SCALE;
      double var15 = УХ.lerp((double)var4, var2.lastTickPosZ, var2.getPosZ());
      float var17 = (float)(var11 - var5);
      float var18 = (float)(var13 - var7);
      float var19 = (float)(var15 - var9);
      float var20 = УХ.lerp(var4, var1.prevRenderYawOffset, var1.renderYawOffset) * DEG_TO_RAD;
      float var21 = УХ.cos(var20);
      float var22 = УХ.sin(var20);
      float var23 = var17 * var21 + var19 * var22;
      float var24 = -var18;
      float var25 = var17 * var22 - var19 * var21;
      float var26 = УХ.sqrt(var23 * var23 + var24 * var24 + var25 * var25);
      float var27 = var3 * TARGET_MAX_DIST_SCALE;
      if (var26 > var27 && var26 > TARGET_MIN_DIST) {
         float var28 = var27 / var26;
         var23 *= var28;
         var24 *= var28;
         var25 *= var28;
      }

      return new float[]{var23, var24, var25};
   }

   private void handleRenderEventWings(BlockRenderData var1) {
      MatrixStack var2 = var1.getBlockRenderView();
      float var3 = var1.getPartialTick();
      Ды var4 = var1.getFluidState().getProjectedView();
      this.clearStrikeTarget();
      var2.push();
      RenderSystem.enableTexture();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.disableTexture();
      RenderSystem.enableScissor();
      RenderSystem.setLineSmooth(false);
      RenderSystem.framebufferTextureTarget(7425);
      if (this.isSelfEnabled() && mc.player.isAlive()) {
         this.renderEntityTentacles(var2, mc.player, var3, var4);
      }

      if (this.showPlayersSetting.getValue()) {
         for (М3 var6 : mc.world.getPlayers()) {
            if (var6 != mc.player && var6.isAlive()) {
               this.renderEntityTentacles(var2, var6, var3, var4);
            }
         }
      }

      if (wingVertexBuilder.isDrawing()) {
         bufferBuilder.draw();
      }

      RenderSystem.framebufferTextureTarget(7424);
      RenderSystem.setLineSmooth(true);
      RenderSystem.enableLighting();
      RenderSystem.enableCull();
      RenderSystem.disableScissorTest();
      var2.pop();
   }

   private void renderWingRootBox(
      Ф8 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = var8 * BOX_CORNER_NEG_X;
      float var13 = var9 * BOX_CORNER_NEG_Y;
      float var14 = var10 * BOX_CORNER_NEG_Z;
      float var15 = var8 * BOX_SHADE_SIDE1;
      float var16 = var9 * BOX_SHADE_SIDE2;
      float var17 = var10 * BOX_SHADE_TOP1;
      wingVertexBuilder.Х(var1, var2, var3, var4).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var4).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var4).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var4).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var3, var7).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var7).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var7).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var7).Х(var8, var9, var10, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var3, var4).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var4).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var7).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var3, var7).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var7).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var7).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var4).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var4).Х(var12, var13, var14, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var4).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var4).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var6, var7).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var6, var7).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var3, var7).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var7).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var5, var3, var4).Х(var15, var16, var17, var11).endVertex();
      wingVertexBuilder.Х(var1, var2, var3, var4).Х(var15, var16, var17, var11).endVertex();
   }

   private int blendPrimaryColor(int var1) {
      return ColorUtil.lerpColorsF(var1, BASE_COLOR_INT, SECONDARY_COLOR_MIX);
   }

   private int scaleAlpha(int var1, float var2) {
      return method2143(var1, Math.max(0, Math.min(255, Math.round((float)getAlphaComponent(var1) * var2))));
   }

   private void renderTentaclePins(MatrixStack var1, float var2, float var3, int var4) {
      Ф8 var5 = var1.peek().getKey();
      ЖБ var6 = bufferBuilder.getBuffer();
      int[] var7 = new int[]{2, 4, 7, 9, 11};
      GL11.glLineWidth(TENTACLE_LINES_WIDTH);
      var6.begin(1, лМ.POSITION_COLOR);

      for (int var11 : var7) {
         Vec3f2 var12 = tentacleVertices[var11];
         this.addColoredVertex(
            var6, var5, 0.0F, 0.0F, 0.0F, method2143(var4, Math.max(8, Math.round((float)getAlphaComponent(var4) * TENTACLE_VERTEX_ALPHA_SCALE)))
         );
         this.addColoredVertex(var6, var5, var2 * var12.x * var3, var12.y * var3, 0.0F, this.scaleAlpha(var4, var12.z));
      }

      bufferBuilder.draw();
   }

   private boolean isWingsMode() {
      return this.modeSetting.is(WINGS_MODE_KEY);
   }

   private static float method8480(float var0, float var1, float var2) {
      float var3 = УХ.wrapDegrees(var1 - var0);
      var3 = УХ.clamp(var3, -var2, var2);
      return var0 + var3;
   }

   private static int getGreenComponent(int var0) {
      return var0 >> 8 & 0xFF;
   }

   private static void evalCatmullRom(float[][] var0, float var1, float[] var2) {
      int var3 = var0.length;
      float var4 = УХ.clamp(var1, 0.0F, 1.0F) * (float)(var3 - 1);
      int var5 = УХ.clamp((int)var4, 0, var3 - 2);
      float var6 = var4 - (float)var5;
      float[] var7 = var0[Math.max(var5 - 1, 0)];
      float[] var8 = var0[var5];
      float[] var9 = var0[var5 + 1];
      float[] var10 = var0[Math.min(var5 + 2, var3 - 1)];

      for (int var11 = 0; var11 < 3; var11++) {
         var2[var11] = var8[var11]
            + BOX_SHADE_BOT1
               * var6
               * (
                  var9[var11]
                     - var7[var11]
                     + var6
                        * (
                           2.0F * var7[var11]
                              - BOX_SHADE_TOP2 * var8[var11]
                              + BOX_SHADE_BOT2 * var9[var11]
                              - var10[var11]
                              + var6 * (BOX_SHADE_SIDE3 * (var8[var11] - var9[var11]) + var10[var11] - var7[var11])
                        )
               );
      }
   }

   private static int getRedComponent(int var0) {
      return var0 >> 16 & 0xFF;
   }

   private void clearStrikeTarget() {
      if (this.tentacleStrikeTarget != null) {
         if (mc.world != null && this.tentacleStrikeTarget.world == mc.world && this.tentacleStrikeTarget.isAlive()) {
            if (System.currentTimeMillis() - this.strikeTargetTimestamp >= STRIKE_TIMEOUT_MS) {
               this.tentacleStrikeTarget = null;
               this.strikeTargetTimestamp = 0L;
            }
         } else {
            this.tentacleStrikeTarget = null;
            this.strikeTargetTimestamp = 0L;
         }
      }
   }

   private void renderWingSide(MatrixStack var1, float var2, float var3, int var4, int var5, int var6, BipedPoseData var7, int var8) {
      var1.push();
      var1.translate((double)(var2 * var7.value10), (double)var7.value11, (double)var7.value12);
      var1.multiply(0с.YP.rotationDegrees(var2 * var3));
      var1.multiply(0с.ZP.rotationDegrees(var2 * var7.value13));
      var1.multiply(0с.XP.rotationDegrees(var7.value14));
      RenderSystem.blendFuncEnum4(2э.SRC_ALPHA, йУ.ONE);
      this.renderWingFilledShape(var1, var2, SECONDARY_ALPHA_SCALE1, method2143(var5, Math.round((float)var8 * SECONDARY_ALPHA_SCALE2)), method2143(var5, 0));
      this.renderWingFilledShape(var1, var2, SECONDARY_ALPHA_SCALE3, method2143(var6, Math.round((float)var8 * PRIMARY_ALPHA_SCALE)), method2143(var6, 0));
      RenderSystem.blendFuncEnum4(2э.SRC_ALPHA, йУ.ONE_MINUS_SRC_ALPHA);
      this.renderWingFilledShape(var1, var2, 1.0F, method2143(var4, var8), method2143(var4, Math.max(18, Math.round((float)var8 * PRIMARY_ALPHA_MIN_SCALE))));
      RenderSystem.blendFuncEnum4(2э.SRC_ALPHA, йУ.ONE);
      this.renderTentacleOutline(var1, var2, 1.0F, method2143(var4, Math.round((float)var8 * OUTLINE_ALPHA_SCALE)));
      this.renderTentaclePins(var1, var2, TIPS_ALPHA_SCALE, method2143(var5, Math.round((float)var8 * TIPS_SECONDARY_ALPHA_SCALE)));
      var1.pop();
   }

   private int getBlendedColor() {
      return ColorUtil.lerpColorsF(method2503(64, 66, 72, 255), ColorUtil.getDefaultColor(0.0F), SECONDARY_WING_COLOR_MIX2);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof EntityConsumerNode) {
         EntityConsumerNode var2 = (EntityConsumerNode)var1;
         this.onAttackEvent(var2);
      }

      if (var1 instanceof BlockRenderData) {
         BlockRenderData var3 = (BlockRenderData)var1;
         if (mc.player != null && mc.world != null && var3.getFluidState() != null) {
            if (this.isWingsMode()) {
               this.handleRenderEventTentacles(var3);
            } else {
               this.handleRenderEventWings(var3);
            }
         }
      }
   }

   private static boolean beginDrawing(int var0, К衣 var1) {
      if (wingVertexBuilder.isDrawing()) {
         bufferBuilder.draw();
         if (wingVertexBuilder.isDrawing()) {
            wingVertexBuilder.reset();
         }
      }

      wingVertexBuilder.begin(var0, var1);
      return true;
   }

   private void renderOrientedBox(
      Ф8 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17
   ) {
      float[][] var18 = new float[8][3];

      for (int var19 = 0; var19 < 8; var19++) {
         float var20 = (var19 & 1) == 0 ? BOX_FACE_SHADE_0 : 1.0F;
         float var21 = (var19 & 2) == 0 ? BOX_FACE_SHADE_1 : 1.0F;
         float var22 = (var19 & 4) == 0 ? BOX_FACE_SHADE_2 : 1.0F;
         var18[var19][0] = var2 + var5 * var20 + var8 * var21 + var11 * var22;
         var18[var19][1] = var3 + var6 * var20 + var9 * var21 + var12 * var22;
         var18[var19][2] = var4 + var7 * var20 + var10 * var21 + var13 * var22;
      }

      int[][] var27 = new int[][]{{0, 1, 3, 2}, {4, 6, 7, 5}, {0, 4, 5, 1}, {2, 3, 7, 6}, {0, 2, 6, 4}, {1, 5, 7, 3}};
      float[] var28 = new float[]{1.0F, BOX_FACE_SHADE_3, BOX_FACE_SHADE_4, BOX_FACE_SHADE_5, BOX_FACE_SHADE_6, BOX_FACE_SHADE_7};

      for (int var29 = 0; var29 < 6; var29++) {
         float var30 = var28[var29];

         for (int var26 : var27[var29]) {
            wingVertexBuilder.Х(var1, var18[var26][0], var18[var26][1], var18[var26][2]).Х(var14 * var30, var15 * var30, var16 * var30, var17).endVertex();
         }
      }
   }

   public static void init() {
      bufferBuilder = Я3.getInstance();
      wingVertexBuilder = bufferBuilder.getBuffer();
      BASE_COLOR_INT = method2503(255, 255, 255, 255);
      tentacleStrikeStartTime = System.currentTimeMillis();
      tentacleVertices = new Vec3f2[]{
         new Vec3f2(TENTACLE_VERTEX_X0, TENTACLE_VERTEX_Y0, TENTACLE_VERTEX_ALPHA0),
         new Vec3f2(TENTACLE_VERTEX_X1, TENTACLE_VERTEX_Y1, TENTACLE_VERTEX_ALPHA1),
         new Vec3f2(TENTACLE_VERTEX_X2, TENTACLE_VERTEX_Y2, TENTACLE_VERTEX_ALPHA2),
         new Vec3f2(TENTACLE_VERTEX_X3, TENTACLE_VERTEX_Y3, TENTACLE_VERTEX_ALPHA3),
         new Vec3f2(TENTACLE_VERTEX_X4, TENTACLE_VERTEX_Y4, TENTACLE_VERTEX_ALPHA4),
         new Vec3f2(TENTACLE_VERTEX_X5, TENTACLE_VERTEX_Y5, TENTACLE_VERTEX_ALPHA5),
         new Vec3f2(TENTACLE_VERTEX_X6, TENTACLE_VERTEX_Y6, TENTACLE_VERTEX_ALPHA6),
         new Vec3f2(TENTACLE_VERTEX_X7, TENTACLE_VERTEX_Y7, TENTACLE_VERTEX_ALPHA7),
         new Vec3f2(TENTACLE_VERTEX_X8, TENTACLE_VERTEX_Y8, TENTACLE_VERTEX_ALPHA8),
         new Vec3f2(TENTACLE_VERTEX_X9, TENTACLE_VERTEX_Y9, TENTACLE_VERTEX_ALPHA9),
         new Vec3f2(TENTACLE_VERTEX_X10, TENTACLE_VERTEX_Y10, TENTACLE_VERTEX_ALPHA10),
         new Vec3f2(TENTACLE_VERTEX_X11, TENTACLE_VERTEX_Y11, TENTACLE_VERTEX_ALPHA11),
         new Vec3f2(TENTACLE_VERTEX_X12, TENTACLE_VERTEX_ALPHA12, TENTACLE_VERTEX_Y12)
      };
      leftWingControlPoints = new float[][]{
         {LEFT_WING_CP_X0, LEFT_WING_CP_Y0, LEFT_WING_CP_Z0},
         {LEFT_WING_CP_X1, LEFT_WING_CP_Y1, LEFT_WING_CP_Z1},
         {LEFT_WING_CP_X2, LEFT_WING_CP_Y2, LEFT_WING_CP_Z2},
         {LEFT_WING_CP_X3, LEFT_WING_CP_Y3, LEFT_WING_CP_Z3},
         {LEFT_WING_CP_X4, LEFT_WING_CP_Y4, LEFT_WING_CP_Z4}
      };
      rightWingControlPoints = new float[][]{
         {RIGHT_WING_CP_X0, RIGHT_WING_CP_Y0, RIGHT_WING_CP_Z0},
         {RIGHT_WING_CP_X1, RIGHT_WING_CP_Y1, RIGHT_WING_CP_Z1},
         {RIGHT_WING_CP_X2, RIGHT_WING_CP_Y2, RIGHT_WING_CP_Z2},
         {RIGHT_WING_CP_X3, RIGHT_WING_CP_Y3, RIGHT_WING_CP_Z3},
         {RIGHT_WING_CP_X4, RIGHT_WING_CP_Y4, RIGHT_WING_CP_Z4}
      };
   }

   private void onAttackEvent(EntityConsumerNode var1) {
      if (this.isTentaclesMode() && mc.player != null) {
         ЪЮ var2 = var1.target;
         if (var2 instanceof ск && var2 != mc.player) {
            this.tentacleStrikeTarget = var2;
            this.strikeTargetTimestamp = System.currentTimeMillis();
         }
      }
   }

   private boolean hasElytra(М3 var1) {
      return var1.getItemStackFromSlot(м2.CHEST).getItem() == оТ.ELYTRA;
   }

   private IO getTentaclePoseParams(М3 var1, float var2) {
      if (var1.isInWater() || var1.isElytraFlying()) {
         return null;
      } else {
         return var1.isSneaking()
            ? new IO(0.0F, 0.0F, ELYTRA_PITCH_EASING_TIME, ELYTRA_MAX_PITCH_CLAMP, ELYTRA_SNEAK_SPREAD_Y, 0.0F)
            : new IO(0.0F, 0.0F, ELYTRA_SNEAK_SPREAD_Z, STANDING_WING_SPREAD_Z, 0.0F, 0.0F);
      }
   }

   private boolean isSelfEnabled() {
      return this.selfSetting.getValue() && mc.gameSettings.getPointOfView() != Ун.FIRST_PERSON;
   }

   private static int method2503(int var0, int var1, int var2, int var3) {
      return var3 << 24 | var0 << 16 | var1 << 8 | var2;
   }

   private static int getBlueComponent(int var0) {
      return var0 & 0xFF;
   }

   private int blendSecondaryColor(int var1) {
      return ColorUtil.lerpColorsF(var1, BASE_COLOR_INT, SECONDARY_COLOR_BLEND);
   }

   @Override
   protected void onDisable() {
      this.yawInitialized = false;
      this.tentacleStrikeTarget = null;
      this.strikeTargetTimestamp = 0L;
      super.onDisable();
   }

   private void renderEntityTentacles(MatrixStack var1, М3 var2, float var3, Ды var4) {
      IO var5 = this.getTentaclePoseParams(var2, var3);
      if (var5 != null) {
         double var6 = УХ.lerp((double)var3, var2.lastTickPosX, var2.getPosX()) - var4.x;
         double var8 = УХ.lerp((double)var3, var2.lastTickPosY, var2.getPosY()) - var4.y;
         double var10 = УХ.lerp((double)var3, var2.lastTickPosZ, var2.getPosZ()) - var4.z;
         float var12 = this.getBodyYaw(var2, var3);
         var1.push();
         var1.translate(var6, var8, var10);
         var1.multiply(0с.YP.rotationDegrees(YAW_ROTATION_OFFSET_TENTACLES - var12));
         if (var5.Ал != 0.0F || var5.А必 != 0.0F) {
            var1.translate(0.0, (double)var5.Ал, (double)var5.А必);
         }

         if (var5.А西 != 0.0F) {
            var1.multiply(0с.XP.rotationDegrees(var5.А西));
         }

         if (var5.Ац != 0.0F) {
            var1.multiply(0с.ZP.rotationDegrees(var5.Ац));
         }

         var1.translate(0.0, (double)var5.АЕ, (double)var5.Ау);
         float var13 = this.tentaclesScaleSetting.get().floatValue();
         var1.scale(var13, var13, var13);
         this.renderWings(var1, var2);
         var1.pop();
      }
   }

   static {
      КК = 0.0F;
      та = 0;
      те = 0;
      юч = 0L;
   }
}
