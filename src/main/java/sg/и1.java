package sg;

import java.util.function.Function;

public class и1 implements Function {
   String fileName;
   и1 ADVANCEMENTS;
   и1 STATS;
   и1 PLAYERDATA;
   и1 PLAYERS;
   и1 LEVEL_DAT;
   и1 GENERATED;
   и1 DATAPACKS;
   и1 RESOURCES_ZIP;
   и1 DOT;

   @Override
   public String toString() {
      return "/" + this.fileName;
   }

   public static void ФСШ() {
      ADVANCEMENTS = new и1("advancements");
      STATS = new и1("stats");
      PLAYERDATA = new и1("playerdata");
      PLAYERS = new и1("players");
      LEVEL_DAT = new и1("level.dat");
      GENERATED = new и1("generated");
      DATAPACKS = new и1("datapacks");
      RESOURCES_ZIP = new и1("resources.zip");
      DOT = new и1(".");
   }

   public String getFileName() {
      return this.fileName;
   }

   private и1(String var1) {
      this.fileName = var1;
   }
}
