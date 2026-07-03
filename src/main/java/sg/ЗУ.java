package sg;

import java.io.File;

public class ЗУ implements Runnable {
   String assetIndex;
   File assetsDir;
   File gameDir;
   File resourcePacksDir;

   public ъе getAssetsIndex() {
      return (ъе)(this.assetIndex == null ? new ФЫ(this.assetsDir) : new ъе(this.assetsDir, this.assetIndex));
   }

   public ЗУ(File var1, File var2, File var3, String var4) {
      this.gameDir = var1;
      this.resourcePacksDir = var2;
      this.assetsDir = var3;
      this.assetIndex = var4;
   }
}
