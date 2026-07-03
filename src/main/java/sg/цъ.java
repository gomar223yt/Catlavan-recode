package sg;

public class цъ extends lц implements ДМ {
   float volume;
   float pitch;
   double x;
   double y;
   double z;
   boolean repeat;
   int repeatDelay;
   кР attenuationType;
   boolean global;

   public цъ(бВ var1, А衣 var2, float var3, float var4, double var5, double var7, double var9) {
      this(var1, var2, var3, var4, false, 0, кР.LINEAR, var5, var7, var9);
   }

   public static цъ music(бВ var0) {
      return new цъ(var0.getName(), А衣.MUSIC, 1.0F, 1.0F, false, 0, кР.NONE, 0.0, 0.0, 0.0, true);
   }

   public цъ(бВ var1, А衣 var2, float var3, float var4, цМ var5) {
      this(var1, var2, var3, var4, (double)var5.getX() + 0.5, (double)var5.getY() + 0.5, (double)var5.getZ() + 0.5);
   }

   public static цъ master(бВ var0, float var1) {
      return master(var0, var1, 0.25F);
   }

   public static цъ master(бВ var0, float var1, float var2) {
      return new цъ(var0.getName(), А衣.MASTER, var2, var1, false, 0, кР.NONE, 0.0, 0.0, 0.0, true);
   }

   public static цъ ambientWithoutAttenuation(бВ var0, float var1, float var2) {
      return new цъ(var0.getName(), А衣.AMBIENT, var2, var1, false, 0, кР.NONE, 0.0, 0.0, 0.0, true);
   }

   public static цъ ambient(бВ var0) {
      return ambientWithoutAttenuation(var0, 1.0F, 1.0F);
   }

   public static цъ ambientWithAttenuation(бВ var0, double var1, double var3, double var5) {
      return new цъ(var0, А衣.AMBIENT, 1.0F, 1.0F, false, 0, кР.LINEAR, var1, var3, var5);
   }

   private цъ(бВ var1, А衣 var2, float var3, float var4, boolean var5, int var6, кР var7, double var8, double var10, double var12) {
      this(var1.getName(), var2, var3, var4, var5, var6, var7, var8, var10, var12, false);
   }

   public цъ(до var1, А衣 var2, float var3, float var4, boolean var5, int var6, кР var7, double var8, double var10, double var12, boolean var14) {
      super(var1, var2);
      this.volume = var3;
      this.pitch = var4;
      this.x = var8;
      this.y = var10;
      this.z = var12;
      this.repeat = var5;
      this.repeatDelay = var6;
      this.attenuationType = var7;
      this.global = var14;
   }

   public static цъ record(бВ var0, double var1, double var3, double var5) {
      return new цъ(var0, А衣.RECORDS, 4.0F, 1.0F, false, 0, кР.LINEAR, var1, var3, var5);
   }
}
