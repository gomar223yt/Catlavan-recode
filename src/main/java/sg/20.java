package sg;

public class 20 implements жА {
   АЩ blockLight;
   АЩ skyLight;

   public String getDebugInfo(ЮЦ var1, Гд var2) {
      if (var1 == ЮЦ.BLOCK) {
         if (this.blockLight != null) {
            return this.blockLight.getDebugString(var2.asLong());
         }
      } else if (this.skyLight != null) {
         return this.skyLight.getDebugString(var2.asLong());
      }

      return "n/a";
   }

   public void checkBlock(цМ var1) {
      if (this.blockLight != null) {
         this.blockLight.checkLight(var1);
      }

      if (this.skyLight != null) {
         this.skyLight.checkLight(var1);
      }
   }

   public void setData(ЮЦ var1, Гд var2, 1Ъ var3, boolean var4) {
      if (var1 == ЮЦ.BLOCK) {
         if (this.blockLight != null) {
            this.blockLight.setData(var2.asLong(), var3, var4);
         }
      } else if (this.skyLight != null) {
         this.skyLight.setData(var2.asLong(), var3, var4);
      }
   }

   public int getLightSubtracted(цМ var1, int var2) {
      int var3 = this.skyLight == null ? 0 : this.skyLight.getLightFor(var1) - var2;
      int var4 = this.blockLight == null ? 0 : this.blockLight.getLightFor(var1);
      return Math.max(var4, var3);
   }

   public void onBlockEmissionIncrease(цМ var1, int var2) {
      if (this.blockLight != null) {
         this.blockLight.func_215623_a(var1, var2);
      }
   }

   public int tick(int var1, boolean var2, boolean var3) {
      if (this.blockLight != null && this.skyLight != null) {
         int var4 = var1 / 2;
         int var5 = this.blockLight.tick(var4, var2, var3);
         int var6 = var1 - var4 + var5;
         int var7 = this.skyLight.tick(var6, var2, var3);
         return var5 == 0 && var7 > 0 ? this.blockLight.tick(var7, var2, var3) : var7;
      } else if (this.blockLight != null) {
         return this.blockLight.tick(var1, var2, var3);
      } else {
         return this.skyLight != null ? this.skyLight.tick(var1, var2, var3) : var1;
      }
   }

   public Бй getLightEngine(ЮЦ var1) {
      if (var1 == ЮЦ.BLOCK) {
         return (Бй)(this.blockLight == null ? эн.INSTANCE : this.blockLight);
      } else {
         return (Бй)(this.skyLight == null ? эн.INSTANCE : this.skyLight);
      }
   }

   public boolean hasLightWork() {
      return this.skyLight != null && this.skyLight.func_215619_a() ? true : this.blockLight != null && this.blockLight.func_215619_a();
   }

   public void enableLightSources(ъС var1, boolean var2) {
      if (this.blockLight != null) {
         this.blockLight.func_215620_a(var1, var2);
      }

      if (this.skyLight != null) {
         this.skyLight.func_215620_a(var1, var2);
      }
   }

   @Override
   public void updateSectionStatus(Гд var1, boolean var2) {
      if (this.blockLight != null) {
         this.blockLight.updateSectionStatus(var1, var2);
      }

      if (this.skyLight != null) {
         this.skyLight.updateSectionStatus(var1, var2);
      }
   }

   public _0/* $VF was: 20*/(й弟 var1, boolean var2, boolean var3) {
      this.blockLight = var2 ? new Нп(var1) : null;
      this.skyLight = var3 ? new Иъ(var1) : null;
   }

   public void retainData(ъС var1, boolean var2) {
      if (this.blockLight != null) {
         this.blockLight.retainChunkData(var1, var2);
      }

      if (this.skyLight != null) {
         this.skyLight.retainChunkData(var1, var2);
      }
   }
}
