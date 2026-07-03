package sg;

import java.util.Random;

public class сТ extends гл implements 1р {
   9П template;
   boolean isBeached;
   цМ templatePosition;
   до field_204756_e;
   Х9 rotation;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      int var8 = 256;
      int var9 = 0;
      цМ var10 = this.template.getSize();
      必Ч$西 var11 = this.isBeached ? 必Ч$西.WORLD_SURFACE_WG : 必Ч$西.OCEAN_FLOOR_WG;
      int var12 = var10.getX() * var10.getZ();
      if (var12 == 0) {
         var9 = var1.getHeight(var11, this.templatePosition.getX(), this.templatePosition.getZ());
      } else {
         цМ var13 = this.templatePosition.add(var10.getX() - 1, 0, var10.getZ() - 1);

         for (цМ var15 : цМ.getAllInBoxMutable(this.templatePosition, var13)) {
            int var16 = var1.getHeight(var11, var15.getX(), var15.getZ());
            var9 += var16;
            var8 = Math.min(var8, var16);
         }

         var9 /= var12;
      }

      int var18 = this.isBeached ? var8 - var10.getY() / 2 - var4.nextInt(3) : var9;
      this.templatePosition = new цМ(this.templatePosition.getX(), var18, this.templatePosition.getZ());
      return super.func_230383_a_(var1, var2, var3, var4, var5, var6, var7);
   }

   public сТ(ЗД var1, ЛЛ var2) {
      super(1р.SHIPWRECK, var2);
      this.field_204756_e = new до(var2.getString("Template"));
      this.isBeached = var2.getBoolean("isBeached");
      this.rotation = Х9.valueOf(var2.getString("Rot"));
      this.func_204754_a(var1);
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putString("Template", this.field_204756_e.toString());
      var1.putBoolean("isBeached", this.isBeached);
      var1.putString("Rot", this.rotation.name());
   }

   @Override
   protected void handleDataMarker(String var1, цМ var2, э必 var3, Random var4, сЮ var5) {
      if ("map_chest".equals(var1)) {
         Д_.setLootTable(var3, var4, var2.down(), У2.CHESTS_SHIPWRECK_MAP);
      } else if ("treasure_chest".equals(var1)) {
         Д_.setLootTable(var3, var4, var2.down(), У2.CHESTS_SHIPWRECK_TREASURE);
      } else if ("supply_chest".equals(var1)) {
         Д_.setLootTable(var3, var4, var2.down(), У2.CHESTS_SHIPWRECK_SUPPLY);
      }
   }

   private void func_204754_a(ЗД var1) {
      9П var2 = var1.getTemplateDefaulted(this.field_204756_e);
      КФ var3 = new КФ().setRotation(this.rotation).setMirror(СЮ.NONE).setCenterOffset(чК.STRUCTURE_OFFSET).addProcessor(яр.AIR_AND_STRUCTURE_BLOCK);
      this.setup(var2, this.templatePosition, var3);
   }

   public сТ(ЗД var1, до var2, цМ var3, Х9 var4, boolean var5) {
      super(1р.SHIPWRECK, 0);
      this.templatePosition = var3;
      this.rotation = var4;
      this.field_204756_e = var2;
      this.isBeached = var5;
      this.func_204754_a(var1);
   }
}
