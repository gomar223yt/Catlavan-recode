package sg;

public class КМ {
   static 衣Э REGISTRY;
   Чм BYTE;
   Чм VARINT;
   Чм FLOAT;
   Чм STRING;
   Чм TEXT_COMPONENT;
   Чм OPTIONAL_TEXT_COMPONENT;
   Чм ITEMSTACK;
   Чм OPTIONAL_BLOCK_STATE;
   Чм BOOLEAN;
   Чм PARTICLE_DATA;
   Чм ROTATIONS;
   Чм BLOCK_POS;
   Чм OPTIONAL_BLOCK_POS;
   Чм DIRECTION;
   Чм OPTIONAL_UNIQUE_ID;
   Чм COMPOUND_NBT;
   Чм VILLAGER_DATA;
   Чм OPTIONAL_VARINT;
   Чм POSE;

   public static void registerSerializer(Чм var0) {
      REGISTRY.add(var0);
   }

   public static int getSerializerId(Чм var0) {
      return REGISTRY.getId(var0);
   }

   public static void еАе() {
      REGISTRY = new 衣Э(16);
      BYTE = new 弟б();
      VARINT = new ву();
      FLOAT = new У弟();
      STRING = new Аь();
      TEXT_COMPONENT = new чХ();
      OPTIONAL_TEXT_COMPONENT = new 西Х();
      ITEMSTACK = new МС();
      OPTIONAL_BLOCK_STATE = new рМ();
      BOOLEAN = new 8с();
      PARTICLE_DATA = new ЛО();
      ROTATIONS = new В_();
      BLOCK_POS = new оц();
      OPTIONAL_BLOCK_POS = new 3г();
      DIRECTION = new ла();
      OPTIONAL_UNIQUE_ID = new Ж_();
      COMPOUND_NBT = new 0г();
      VILLAGER_DATA = new Р诶();
      OPTIONAL_VARINT = new Т弟();
      POSE = new НI();
      registerSerializer(BYTE);
      registerSerializer(VARINT);
      registerSerializer(FLOAT);
      registerSerializer(STRING);
      registerSerializer(TEXT_COMPONENT);
      registerSerializer(OPTIONAL_TEXT_COMPONENT);
      registerSerializer(ITEMSTACK);
      registerSerializer(BOOLEAN);
      registerSerializer(ROTATIONS);
      registerSerializer(BLOCK_POS);
      registerSerializer(OPTIONAL_BLOCK_POS);
      registerSerializer(DIRECTION);
      registerSerializer(OPTIONAL_UNIQUE_ID);
      registerSerializer(OPTIONAL_BLOCK_STATE);
      registerSerializer(COMPOUND_NBT);
      registerSerializer(PARTICLE_DATA);
      registerSerializer(VILLAGER_DATA);
      registerSerializer(OPTIONAL_VARINT);
      registerSerializer(POSE);
   }

   public static Чм getSerializer(int var0) {
      return (Чм)REGISTRY.getByValue(var0);
   }
}
