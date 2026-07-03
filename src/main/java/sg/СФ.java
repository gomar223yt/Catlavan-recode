package sg;

public final class СФ implements AutoCloseable {
   ЗЦ datapackRegistries;
   9Э resourcePackList;
   ьа serverConfiguration;

   public ЗЦ getDataPackRegistries() {
      return this.datapackRegistries;
   }

   @Override
   public void close() {
      this.resourcePackList.close();
      this.datapackRegistries.close();
   }

   public 9Э getResourcePacks() {
      return this.resourcePackList;
   }

   public ьа getServerConfiguration() {
      return this.serverConfiguration;
   }

   private СФ(9Э var1, ЗЦ var2, ьа var3) {
      this.resourcePackList = var1;
      this.datapackRegistries = var2;
      this.serverConfiguration = var3;
   }
}
