package catlavan.module.world;

import catlavan.module.render.ParticleEffectModule;
import catlavan.util.McContextHolder;
import java.util.function.Supplier;
import sg.ЪЮ;

class MobSpawnParamsSupplier implements Supplier {
   ParticleEffectModule entityContext;
   float baseSpeed;
   static float field_F = 5.0F;
   float speedRatio;
   static String STR_QUEUE_BY_SOURCE = "Чередовать по источнику";
   String STR_TO_SOURCE;
   String field_String;
   String resolvedDirection;
   static String field_String2 = "На источник";
   static String STR_FROM_SOURCE = "От источника";
   static String STR_LEFT_OF_CAMERA = "Влево от камеры";
   static String STR_RIGHT_OF_CAMERA = "Вправо от камеры";
   static String field_String3 = "Вперед от камеры";
   static String field_String4 = "Назад от камеры";
   float LATERAL_SPEED_FACTOR;
   float speedMultiplier;
   ЪЮ entity;
   String STR_FORWARD_OF_CAMERA;
   String STR_BEHIND_CAMERA;
   String STR_TEXTURES;
   boolean isRandomPoint;
   static String field_String5 = "Игнорировать";
   boolean isFatalCollision;
   static String STR_CUBOIDS = "Фатальное столкновение";
   boolean isSlow;
   static String field_String6 = "отскок";
   boolean hasDelay;
   static String STR_TEXTURES_AND_CUBOIDS = "застрять";
   boolean isIgnored;
   boolean isText;
   static String field_String7 = "Случайный пункт";
   float SPEED_BOOST_WEAK;
   static float SPEED_BOOST_STRONG = 0.1F;
   float sizeMultiplier;
   static String STR_WEAK = "слаб";
   String field_String8;
   float STRENGTH_VERY_WEAK;
   float STRENGTH_WEAK;
   static String STR_STRONG = "сильный";
   String STR_VERY_STRONG;
   float STRENGTH_STRONG;
   float strengthMultiplier;
   static String field_String9 = "замедление";
   float DELAY_FACTOR;
   float delayMultiplier;
   float rotationSpeed;
   static float DEFAULT_DIVISOR = 5.0F;
   static String STR_IGNORE = "Чередовать по источнику";
   String STR_FATAL_COLLISION;
   static String STR_BOUNCE = "текст";
   boolean containsText;

   private void update(int var1, int var2) {
      this.baseSpeed = this.entityContext.worldLifeSetting.get().floatValue();
      this.speedRatio = this.baseSpeed / field_F;
      String var3 = this.method2917() ? this.entityContext.worldMotionSetting.getValue() : this.entityContext.field_Lsg2.getValue();
      this.resolvedDirection = STR_QUEUE_BY_SOURCE.equalsIgnoreCase(var3) ? ((float)var1 < (float)var2 / 2.0F ? STR_TO_SOURCE : field_String) : var3;
      float var4 = 1.0F;
      if (field_String2.equals(this.resolvedDirection) || STR_FROM_SOURCE.equals(this.resolvedDirection)) {
         var4 = 2.0F;
      } else if (STR_LEFT_OF_CAMERA.equals(this.resolvedDirection)
         || STR_RIGHT_OF_CAMERA.equals(this.resolvedDirection)
         || field_String3.equals(this.resolvedDirection)
         || field_String4.equals(this.resolvedDirection)) {
         var4 = LATERAL_SPEED_FACTOR;
      }

      this.speedMultiplier = var4 * this.entityContext.collideSetting.get().floatValue();
   }

   private boolean method2917() {
      return this.entity == null || this.entity == McContextHolder.mc.player;
   }

   private String resolveDirection() {
      String[] var1 = new String[]{STR_FORWARD_OF_CAMERA, STR_BEHIND_CAMERA, STR_TEXTURES};
      return var1[this.entityContext.random.nextInt(var1.length)];
   }

   private void updateTextFlag() {
      if (!this.isRandomPoint) {
         this.method2788(this.entityContext.field_Lsg3.getValue());
      }
   }

   private MobSpawnParamsSupplier(ParticleEffectModule var1, ЪЮ var2) {
      this.entityContext = var1;
      super();
      this.entity = var2;
      String var3 = var1.particleCollideSetting.getValue();
      this.isFatalCollision = field_String5.equals(var3);
      this.isSlow = STR_CUBOIDS.equals(var3);
      this.hasDelay = var1.containsIgnoreCase(var3, field_String6);
      this.isIgnored = var1.containsIgnoreCase(var3, STR_TEXTURES_AND_CUBOIDS);
      this.isText = var1.particleCollideEnabled.getValue();
      this.isRandomPoint = field_String7.equals(var1.field_Lsg3.getValue());
      this.method2788(this.isRandomPoint ? this.resolveDirection() : var1.field_Lsg3.getValue());
      float var4 = var1.magnetismSetting.get().floatValue();
      this.sizeMultiplier = var4 > 0.0F ? 1.0F + var4 * SPEED_BOOST_WEAK : 1.0F + var4 * SPEED_BOOST_STRONG;
      this.strengthMultiplier = var1.containsIgnoreCase(var3, STR_WEAK)
         ? (var1.containsIgnoreCase(var3, field_String8) ? STRENGTH_VERY_WEAK : STRENGTH_WEAK)
         : (var1.containsIgnoreCase(var3, STR_STRONG) ? (var1.containsIgnoreCase(var3, STR_VERY_STRONG) ? 2.0F : STRENGTH_STRONG) : 1.0F);
      this.delayMultiplier = var1.containsIgnoreCase(var3, field_String9) ? DELAY_FACTOR : 1.0F;
      this.rotationSpeed = var1.influenceSetting.get().floatValue();
      this.baseSpeed = var1.worldLifeSetting.get().floatValue();
      this.speedRatio = this.baseSpeed / DEFAULT_DIVISOR;
      this.resolvedDirection = this.method2917() ? var1.worldMotionSetting.getValue() : var1.field_Lsg2.getValue();
      if (STR_IGNORE.equalsIgnoreCase(this.resolvedDirection)) {
         this.resolvedDirection = STR_FATAL_COLLISION;
      }

      this.speedMultiplier = var1.collideSetting.get().floatValue();
   }

   private void method2788(String var1) {
      String var2 = var1.toLowerCase();
      this.containsText = var2.contains(STR_BOUNCE);
   }
}
