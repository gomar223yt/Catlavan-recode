package sg;

public interface жЬ {
   жЬ TERRAIN_SHEET;
   жЬ PARTICLE_SHEET_OPAQUE;
   жЬ PARTICLE_SHEET_TRANSLUCENT;
   жЬ PARTICLE_SHEET_LIT;
   жЬ CUSTOM;
   жЬ NO_RENDER;

   void finishRender(Я3 var1);

   static void ЙЮщ() {
      TERRAIN_SHEET = new 5с();
      PARTICLE_SHEET_OPAQUE = new 7Й();
      PARTICLE_SHEET_TRANSLUCENT = new х8();
      PARTICLE_SHEET_LIT = new Чт();
      CUSTOM = new х西();
      NO_RENDER = new то();
   }

   void beginRender(ЖБ var1, цЩ var2);
}
