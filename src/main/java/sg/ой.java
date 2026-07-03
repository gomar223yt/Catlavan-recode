package sg;

public class ой implements Бт {
   boolean preload;
   до name;
   float volume;
   float pitch;
   int weight;
   еБ type;
   boolean streaming;
   int attenuationDistance;

   public boolean shouldPreload() {
      return this.preload;
   }

   @Override
   public String toString() {
      return "Sound[" + this.name + "]";
   }

   public ой(String var1, float var2, float var3, int var4, еБ var5, boolean var6, boolean var7, int var8) {
      this.name = new до(var1);
      this.volume = var2;
      this.pitch = var3;
      this.weight = var4;
      this.type = var5;
      this.streaming = var6;
      this.preload = var7;
      this.attenuationDistance = var8;
   }

   @Override
   public int getWeight() {
      return this.weight;
   }

   public boolean isStreaming() {
      return this.streaming;
   }

   @Override
   public void enqueuePreload(юЗ var1) {
      if (this.preload) {
         var1.enqueuePreload(this);
      }
   }

   public до getSoundAsOggLocation() {
      return new до(this.name.getNamespace(), "sounds/" + this.name.getPath() + ".ogg");
   }

   public float getVolume() {
      return this.volume;
   }

   public int getAttenuationDistance() {
      return this.attenuationDistance;
   }

   public еБ getType() {
      return this.type;
   }

   public до getSoundLocation() {
      return this.name;
   }

   public ой cloneEntry() {
      return this;
   }

   public float getPitch() {
      return this.pitch;
   }
}
