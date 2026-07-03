package sg;

import com.mojang.serialization.Dynamic;

public final class ап implements AutoCloseable {
   яl difficulty;
   String worldName;
   boolean hardcoreEnabled;
   ТШ gameType;
   boolean commandsAllowed;
   вЯ gameRules;
   мц datapackCodec;

   public яl getDifficulty() {
      return this.difficulty;
   }

   public String getWorldName() {
      return this.worldName;
   }

   public boolean isHardcoreEnabled() {
      return this.hardcoreEnabled;
   }

   public ТШ getGameType() {
      return this.gameType;
   }

   public ап(String var1, ТШ var2, boolean var3, яl var4, boolean var5, вЯ var6, мц var7) {
      this.worldName = var1;
      this.gameType = var2;
      this.hardcoreEnabled = var3;
      this.difficulty = var4;
      this.commandsAllowed = var5;
      this.gameRules = var6;
      this.datapackCodec = var7;
   }

   public мц getDatapackCodec() {
      return this.datapackCodec;
   }

   public static ап decodeWorldSettings(Dynamic var0, мц var1) {
      ТШ var2 = ТШ.getByID(var0.get("GameType").asInt(0));
      return new ап(
         var0.get("LevelName").asString(""),
         var2,
         var0.get("hardcore").asBoolean(false),
         var0.get("Difficulty").asNumber().map(var0x -> яl.byId(var0x.byteValue())).result().orElse(яl.NORMAL),
         var0.get("allowCommands").asBoolean(var2 == ТШ.CREATIVE),
         new вЯ(var0.get("GameRules")),
         var1
      );
   }

   public ап clone() {
      return new ап(this.worldName, this.gameType, this.hardcoreEnabled, this.difficulty, this.commandsAllowed, this.gameRules.clone(), this.datapackCodec);
   }

   public вЯ getGameRules() {
      return this.gameRules;
   }

   public boolean isCommandsAllowed() {
      return this.commandsAllowed;
   }

   public ап setDifficulty(яl var1) {
      return new ап(this.worldName, this.gameType, this.hardcoreEnabled, var1, this.commandsAllowed, this.gameRules, this.datapackCodec);
   }

   public ап setGameType(ТШ var1) {
      return new ап(this.worldName, var1, this.hardcoreEnabled, this.difficulty, this.commandsAllowed, this.gameRules, this.datapackCodec);
   }

   public ап setDatapackCodec(мц var1) {
      return new ап(this.worldName, this.gameType, this.hardcoreEnabled, this.difficulty, this.commandsAllowed, this.gameRules, var1);
   }
}
