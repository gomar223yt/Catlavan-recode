package sg;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.util.Either;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Random;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.М3.西;

public class ГЕ extends М3 {
   нЗ stats;
   КУ openContainer;
   0ю connection;
   мХ field_244528_co;
   зы recipeBook;
   Цl interactionManager;
   Ды enteredNetherPosition;
   boolean seenCredits;
   ОЮ server;
   цМ field_241138_cr_;
   boolean field_241139_cs_;
   float field_242108_cn;
   Logger LOGGER;
   мд field_241137_cq_;
   ЭЯ inventory;
   х9 foodStats;
   int experienceLevel;
   int experienceTotal;
   float experience;
   цМ field_242271_ac;
   Вг world;
   int xpSeed;
   жб enterChestInventory;
   static чщ PLAYER_MODEL_FLAG;
   int lastExperience;
   float lastHealth;
   int lastFoodLevel;
   List entityRemoveQueue = Lists.newLinkedList();
   ЗВ container;
   int currentWindowId;
   ЪЮ spectatingEntity;
   дэ chatVisibility;
   boolean chatColours;
   static чщ MAIN_HAND;
   Юа abilities;
   long playerLastActiveTime;
   boolean invulnerableDimensionChange;
   boolean isChangingQuantityOnly;
   boolean removed;
   float rotationYaw;
   float rotationPitch;
   int respawnInvulnerabilityTicks;
   int hurtResistantTime;
   Ды levitationStartPos;
   int ticksExisted;
   int levitatingSince;
   йл advancements;
   float lastHealthScore = Float.MIN_VALUE;
   int lastFoodScore = Integer.MIN_VALUE;
   int lastAirScore = Integer.MIN_VALUE;
   int lastArmorScore = Integer.MIN_VALUE;
   int lastLevelScore = Integer.MIN_VALUE;
   int lastExperienceScore = Integer.MIN_VALUE;
   boolean wasHungry;
   Гд managedSectionPos;
   float stepHeight;
   мЕ activeItemStack;
   boolean queuedEndExit;
   boolean disconnected;
   float moveStrafing;
   float moveForward;
   boolean isJumping;
   int scoreValue;

   @Override
   public void sendMessage(щЖ var1, UUID var2) {
      this.func_241151_a_(var1, ОО.SYSTEM, var2);
   }

   @Override
   public void takeStat(Оы var1) {
      this.stats.setValue(this, var1, 0);
      this.getWorldScoreboard().forAllObjectives(var1, this.getScoreboardName(), Пе::reset);
   }

   @Override
   public void openBook(мЕ var1, ф var2) {
      ф9 var3 = var1.getItem();
      if (var3 == оТ.WRITTEN_BOOK) {
         if (Э7.resolveContents(var1, this.getCommandSource(), this)) {
            this.openContainer.detectAndSendChanges();
         }

         this.connection.sendPacket(new ЕП(var2));
      }
   }

   public мХ func_244529_Q() {
      return this.field_244528_co;
   }

   @Override
   public int unlockRecipes(Collection var1) {
      return this.recipeBook.add(var1, this);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("playerGameType", 99)) {
         if (this.getServer().getForceGamemode()) {
            this.interactionManager.func_241820_a(this.getServer().getGameType(), ТШ.NOT_SET);
         } else {
            this.interactionManager
               .func_241820_a(
                  ТШ.getByID(var1.getInt("playerGameType")),
                  var1.contains("previousPlayerGameType", 3) ? ТШ.getByID(var1.getInt("previousPlayerGameType")) : ТШ.NOT_SET
               );
         }
      }

      if (var1.contains("enteredNetherPosition", 10)) {
         ЛЛ var2 = var1.getCompound("enteredNetherPosition");
         this.enteredNetherPosition = new Ды(var2.getDouble("x"), var2.getDouble("y"), var2.getDouble("z"));
      }

      this.seenCredits = var1.getBoolean("seenCredits");
      if (var1.contains("recipeBook", 10)) {
         this.recipeBook.read(var1.getCompound("recipeBook"), this.server.getRecipeManager());
      }

      if (this.isSleeping()) {
         this.wakeUp();
      }

      if (var1.contains("SpawnX", 99) && var1.contains("SpawnY", 99) && var1.contains("SpawnZ", 99)) {
         this.field_241138_cr_ = new цМ(var1.getInt("SpawnX"), var1.getInt("SpawnY"), var1.getInt("SpawnZ"));
         this.field_241139_cs_ = var1.getBoolean("SpawnForced");
         this.field_242108_cn = var1.getFloat("SpawnAngle");
         if (var1.contains("SpawnDimension")) {
            this.field_241137_cq_ = Вг.CODEC.parse(аб.INSTANCE, var1.get("SpawnDimension")).resultOrPartial(LOGGER::error).orElse(Вг.OVERWORLD);
         }
      }
   }

   @Override
   public void sendStatusMessage(щЖ var1, boolean var2) {
      this.connection.sendPacket(new 诶O(var1, var2 ? ОО.GAME_INFO : ОО.CHAT, 诶У.DUMMY_UUID));
   }

   @Override
   protected void onChangedPotionEffect(хЛ var1, boolean var2) {
      super.onChangedPotionEffect(var1, var2);
      this.connection.sendPacket(new Ва(this.getEntityId(), var1));
      Сl.EFFECTS_CHANGED.trigger(this);
   }

   @Override
   public void awardKillScore(ЪЮ var1, int var2, ЪЭ var3) {
      if (var1 != this) {
         super.awardKillScore(var1, var2, var3);
         this.addScore(var2);
         String var4 = this.getScoreboardName();
         String var5 = var1.getScoreboardName();
         this.getWorldScoreboard().forAllObjectives(弟т.TOTAL_KILL_COUNT, var4, Пе::incrementScore);
         if (var1 instanceof М3) {
            this.addStat(Oс.PLAYER_KILLS);
            this.getWorldScoreboard().forAllObjectives(弟т.PLAYER_KILL_COUNT, var4, Пе::incrementScore);
         } else {
            this.addStat(Oс.MOB_KILLS);
         }

         this.handleTeamKill(var4, var5, 弟т.TEAM_KILL);
         this.handleTeamKill(var5, var4, 弟т.KILLED_BY_TEAM);
         Сl.PLAYER_KILLED_ENTITY.trigger(this, var1, var3);
      }
   }

   public void copyFrom(ГЕ var1, boolean var2) {
      if (var2) {
         this.inventory.copyInventory(var1.inventory);
         this.setHealth(var1.getHealth());
         this.foodStats = var1.foodStats;
         this.experienceLevel = var1.experienceLevel;
         this.experienceTotal = var1.experienceTotal;
         this.experience = var1.experience;
         this.setScore(var1.getScore());
         this.field_242271_ac = var1.field_242271_ac;
      } else if (this.world.getGameRules().getBoolean(вЯ.KEEP_INVENTORY) || var1.isSpectator()) {
         this.inventory.copyInventory(var1.inventory);
         this.experienceLevel = var1.experienceLevel;
         this.experienceTotal = var1.experienceTotal;
         this.experience = var1.experience;
         this.setScore(var1.getScore());
      }

      this.xpSeed = var1.xpSeed;
      this.enterChestInventory = var1.enterChestInventory;
      this.getDataManager().set(PLAYER_MODEL_FLAG, (Byte)var1.getDataManager().get(PLAYER_MODEL_FLAG));
      this.lastExperience = -1;
      this.lastHealth = -1.0F;
      this.lastFoodLevel = -1;
      this.recipeBook.copyFrom(var1.recipeBook);
      this.entityRemoveQueue.addAll(var1.entityRemoveQueue);
      this.seenCredits = var1.seenCredits;
      this.enteredNetherPosition = var1.enteredNetherPosition;
      this.setLeftShoulderEntity(var1.getLeftShoulderEntity());
      this.setRightShoulderEntity(var1.getRightShoulderEntity());
   }

   @Override
   public OptionalInt openContainer(Л4 var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 08
      // 04: invokestatic java/util/OptionalInt.empty ()Ljava/util/OptionalInt;
      // 07: areturn
      // 08: aload 0
      // 09: getfield sg/ГЕ.openContainer Lsg/КУ;
      // 0c: aload 0
      // 0d: getfield sg/ГЕ.container Lsg/ЗВ;
      // 10: if_acmpeq 17
      // 13: aload 0
      // 14: invokevirtual sg/ГЕ.closeScreen ()V
      // 17: aload 0
      // 18: invokevirtual sg/ГЕ.getNextWindowId ()V
      // 1b: aload 1
      // 1c: aload 0
      // 1d: getfield sg/ГЕ.currentWindowId I
      // 20: aload 0
      // 21: getfield sg/ГЕ.inventory Lsg/ЭЯ;
      // 24: aload 0
      // 25: invokeinterface sg/Л4.createMenu (ILsg/ЭЯ;Lsg/М3;)Lsg/КУ; 4
      // 2a: astore 2
      // 2b: aload 2
      // 2c: ifnonnull 4f
      // 2f: aload 0
      // 30: invokevirtual sg/ГЕ.isSpectator ()Z
      // 33: ifeq 4b
      // 36: aload 0
      // 37: new sg/йа
      // 3a: dup
      // 3b: ldc_w "container.spectatorCantOpen"
      // 3e: invokespecial sg/йа.<init> (Ljava/lang/String;)V
      // 41: getstatic sg/ж诶.RED Lsg/ж诶;
      // 44: invokevirtual sg/йа.mergeStyle (Lsg/ж诶;)Lsg/рЗ;
      // 47: bipush 1
      // 48: invokevirtual sg/ГЕ.sendStatusMessage (Lsg/щЖ;Z)V
      // 4b: invokestatic java/util/OptionalInt.empty ()Ljava/util/OptionalInt;
      // 4e: areturn
      // 4f: aload 0
      // 50: getfield sg/ГЕ.connection Lsg/0ю;
      // 53: new sg/ПВ
      // 56: dup
      // 57: aload 2
      // 58: getfield sg/КУ.windowId I
      // 5b: aload 2
      // 5c: invokevirtual sg/КУ.getType ()Lsg/аЭ;
      // 5f: aload 1
      // 60: invokeinterface sg/Л4.getDisplayName ()Lsg/щЖ; 1
      // 65: invokespecial sg/ПВ.<init> (ILsg/аЭ;Lsg/щЖ;)V
      // 68: invokevirtual sg/0ю.sendPacket (Lsg/Вя;)V
      // 6b: aload 2
      // 6c: aload 0
      // 6d: invokevirtual sg/КУ.addListener (Lsg/фА;)V
      // 70: aload 0
      // 71: aload 2
      // 72: putfield sg/ГЕ.openContainer Lsg/КУ;
      // 75: aload 0
      // 76: getfield sg/ГЕ.currentWindowId I
      // 79: invokestatic java/util/OptionalInt.of (I)Ljava/util/OptionalInt;
      // 7c: areturn
   }

   public boolean func_241142_M_() {
      return this.field_241139_cs_;
   }

   @Override
   public void sendEndCombat() {
      super.sendEndCombat();
      this.connection.sendPacket(new пе(this.getCombatTracker(), ис.END_COMBAT));
   }

   @Override
   public boolean canAttackPlayer(М3 var1) {
      return !this.canPlayersAttack() ? false : super.canAttackPlayer(var1);
   }

   public void setSpectatingEntity(ЪЮ var1) {
      ЪЮ var2 = this.getSpectatingEntity();
      this.spectatingEntity = (ЪЮ)(var1 == null ? this : var1);
      if (var2 != this.spectatingEntity) {
         this.connection.sendPacket(new IШ(this.spectatingEntity));
         this.setPositionAndUpdate(this.spectatingEntity.getPosX(), this.spectatingEntity.getPosY(), this.spectatingEntity.getPosZ());
      }
   }

   public void handleClientSettings(с6 var1) {
      this.chatVisibility = var1.getChatVisibility();
      this.chatColours = var1.isColorsEnabled();
      this.getDataManager().set(PLAYER_MODEL_FLAG, (byte)var1.getModelPartFlags());
      this.getDataManager().set(MAIN_HAND, (byte)(var1.getMainHand() == аь.LEFT ? 0 : 1));
   }

   @Override
   public void openHorseInventory(У6 var1, ЬЕ var2) {
      if (this.openContainer != this.container) {
         this.closeScreen();
      }

      this.getNextWindowId();
      this.connection.sendPacket(new Ць(this.currentWindowId, var2.getSizeInventory(), var1.getEntityId()));
      this.openContainer = new пы(this.currentWindowId, this.inventory, var2, var1);
      this.openContainer.addListener(this);
   }

   public void sendAllContents(КУ var1, нп var2) {
      this.connection.sendPacket(new 5П(var1.windowId, var2));
      this.connection.sendPacket(new Тп(-1, -1, this.inventory.getItemStack()));
   }

   public void handleFalling(double var1, boolean var3) {
      цМ var4 = this.getOnPosition();
      if (this.world.isBlockLoaded(var4)) {
         super.updateFallState(var1, var3, this.world.getBlockState(var4), var4);
      }
   }

   @Override
   protected дП createCooldownTracker() {
      return new lр(this);
   }

   @Override
   public void sendPlayerAbilities() {
      if (this.connection != null) {
         this.connection.sendPacket(new Г7(this.abilities));
         this.updatePotionMetadata();
      }
   }

   public Oм getServerWorld() {
      return (Oм)this.world;
   }

   @Override
   public boolean isSpectatedByPlayer(ГЕ var1) {
      if (var1.isSpectator()) {
         return this.getSpectatingEntity() == this;
      } else {
         return this.isSpectator() ? false : super.isSpectatedByPlayer(var1);
      }
   }

   public void sendChunkUnload(ъС var1) {
      if (this.isAlive()) {
         this.connection.sendPacket(new Iп(var1.x, var1.z));
      }
   }

   private void sendTileEntityUpdate(ев var1) {
      if (var1 != null) {
         Щх var2 = var1.getUpdatePacket();
         if (var2 != null) {
            this.connection.sendPacket(var2);
         }
      }
   }

   public void markPlayerActive() {
      this.playerLastActiveTime = 诶У.milliTime();
   }

   public ЪЮ getSpectatingEntity() {
      return (ЪЮ)(this.spectatingEntity == null ? this : this.spectatingEntity);
   }

   private void getNextWindowId() {
      this.currentWindowId = this.currentWindowId % 100 + 1;
   }

   public void addSelfToInternalCraftingInventory() {
      this.openContainer.addListener(this);
   }

   public void sendWindowProperty(КУ var1, int var2, int var3) {
      this.connection.sendPacket(new Аъ(var1.windowId, var2, var3));
   }

   private boolean canPlayersAttack() {
      return this.server.isPVPEnabled();
   }

   public void func_242111_a(мд var1, цМ var2, float var3, boolean var4, boolean var5) {
      if (var2 != null) {
         boolean var6 = var2.equals(this.field_241138_cr_) && var1.equals(this.field_241137_cq_);
         if (var5 && !var6) {
            this.sendMessage(new йа("block.minecraft.set_spawn"), 诶У.DUMMY_UUID);
         }

         this.field_241138_cr_ = var2;
         this.field_241137_cq_ = var1;
         this.field_242108_cn = var3;
         this.field_241139_cs_ = var4;
      } else {
         this.field_241138_cr_ = null;
         this.field_241137_cq_ = Вг.OVERWORLD;
         this.field_242108_cn = 0.0F;
         this.field_241139_cs_ = false;
      }
   }

   @Override
   public void openSignEditor(ФШ var1) {
      var1.setPlayer(this);
      this.connection.sendPacket(new ЧБ(var1.getPos()));
   }

   public boolean isInvulnerableDimensionChange() {
      return this.invulnerableDimensionChange;
   }

   @Override
   public void onCriticalHit(ЪЮ var1) {
      this.getServerWorld().getChunkProvider().sendToTrackingAndSelf(this, new Нк(var1, 4));
   }

   public void loadResourcePack(String var1, String var2) {
      this.connection.sendPacket(new тЪ(var1, var2));
   }

   public void updateHeldItem() {
      if (!this.isChangingQuantityOnly) {
         this.connection.sendPacket(new Тп(-1, -1, this.inventory.getItemStack()));
      }
   }

   @Override
   public void onItemPickup(ЪЮ var1, int var2) {
      super.onItemPickup(var1, var2);
      this.openContainer.detectAndSendChanges();
   }

   public void setExperienceLevel(int var1) {
      this.experienceLevel = var1;
      this.lastExperience = -1;
   }

   private void func_205734_a(Oм var1) {
      цМ var2 = var1.getSpawnPoint();
      if (var1.getDimensionType().hasSkyLight() && var1.getServer().func_240793_aU_().getGameType() != ТШ.ADVENTURE) {
         int var3 = Math.max(0, this.server.getSpawnRadius(var1));
         int var4 = УХ.floor(var1.getWorldBorder().getClosestDistance((double)var2.getX(), (double)var2.getZ()));
         if (var4 < var3) {
            var3 = var4;
         }

         if (var4 <= 1) {
            var3 = 1;
         }

         long var5 = (long)(var3 * 2 + 1);
         long var7 = var5 * var5;
         int var9 = var7 > 2147483647L ? Integer.MAX_VALUE : (int)var7;
         int var10 = this.func_205735_q(var9);
         int var11 = new Random().nextInt(var9);

         for (int var12 = 0; var12 < var9; var12++) {
            int var13 = (var11 + var10 * var12) % var9;
            int var14 = var13 % (var3 * 2 + 1);
            int var15 = var13 / (var3 * 2 + 1);
            цМ var16 = вl.func_241092_a_(var1, var2.getX() + var14 - var3, var2.getZ() + var15 - var3, false);
            if (var16 != null) {
               this.moveToBlockPosAndAngles(var16, 0.0F, 0.0F);
               if (var1.hasNoCollisions(this)) {
                  break;
               }
            }
         }
      } else {
         this.moveToBlockPosAndAngles(var2, 0.0F, 0.0F);

         while (!var1.hasNoCollisions(this) && this.getPosY() < 255.0) {
            this.setPosition(this.getPosX(), this.getPosY() + 1.0, this.getPosZ());
         }
      }
   }

   @Override
   public void startSleeping(цМ var1) {
      this.takeStat(Oс.CUSTOM.get(Oс.TIME_SINCE_REST));
      super.startSleeping(var1);
   }

   @Override
   public boolean isCreative() {
      return this.interactionManager.getGameType() == ТШ.CREATIVE;
   }

   public void teleport(Oм var1, double var2, double var4, double var6, float var8, float var9) {
      this.setSpectatingEntity(this);
      this.stopRiding();
      if (var1 == this.world) {
         this.connection.setPlayerLocation(var2, var4, var6, var8, var9);
      } else {
         Oм var10 = this.getServerWorld();
         Д0 var11 = var1.getWorldInfo();
         this.connection
            .sendPacket(
               new зР(
                  var1.getDimensionType(),
                  var1.getDimensionKey(),
                  ют.getHashedSeed(var1.getSeed()),
                  this.interactionManager.getGameType(),
                  this.interactionManager.func_241815_c_(),
                  var1.isDebug(),
                  var1.func_241109_A_(),
                  true
               )
            );
         this.connection.sendPacket(new рЙ(var11.getDifficulty(), var11.isDifficultyLocked()));
         this.server.getPlayerList().updatePermissionLevel(this);
         var10.removePlayer(this);
         this.removed = false;
         this.setLocationAndAngles(var2, var4, var6, var8, var9);
         this.setWorld(var1);
         var1.addDuringCommandTeleport(this);
         this.func_213846_b(var10);
         this.connection.setPlayerLocation(var2, var4, var6, var8, var9);
         this.interactionManager.setWorld(var1);
         this.server.getPlayerList().sendWorldInfo(this, var1);
         this.server.getPlayerList().sendInventory(this);
      }
   }

   @Override
   public void onEnchantmentCritical(ЪЮ var1) {
      this.getServerWorld().getChunkProvider().sendToTrackingAndSelf(this, new Нк(var1, 5));
   }

   public нЗ getStats() {
      return this.stats;
   }

   @Override
   public boolean startRiding(ЪЮ var1, boolean var2) {
      ЪЮ var3 = this.getRidingEntity();
      if (!super.startRiding(var1, var2)) {
         return false;
      } else {
         ЪЮ var4 = this.getRidingEntity();
         if (var4 != var3 && this.connection != null) {
            this.connection.setPlayerLocation(this.getPosX(), this.getPosY(), this.getPosZ(), this.rotationYaw, this.rotationPitch);
         }

         return true;
      }
   }

   @Override
   public void unlockRecipes(до[] var1) {
      ArrayList var2 = Lists.newArrayList();

      for (до var6 : var1) {
         this.server.getRecipeManager().getRecipe(var6).ifPresent(var2::add);
      }

      this.unlockRecipes(var2);
   }

   private void func_241157_eT_() {
      эл var1 = new эл(this.getPosition()).grow(32.0, 10.0, 32.0);
      this.world.getLoadedEntitiesWithinAABB(0Ф.class, var1).stream().filter(var0 -> var0 instanceof Iж).forEach(var1x -> ((Iж)var1x).func_233681_b_(this));
   }

   @Override
   public void stopRiding() {
      ЪЮ var1 = this.getRidingEntity();
      super.stopRiding();
      ЪЮ var2 = this.getRidingEntity();
      if (var2 != var1 && this.connection != null) {
         this.connection.setPlayerLocation(this.getPosX(), this.getPosY(), this.getPosZ(), this.rotationYaw, this.rotationPitch);
      }
   }

   private boolean func_241147_a_(цМ var1, 弟l var2) {
      return this.func_241158_g_(var1) || this.func_241158_g_(var1.offset(var2.getOpposite()));
   }

   @Override
   public void sendEnterCombat() {
      super.sendEnterCombat();
      this.connection.sendPacket(new пе(this.getCombatTracker(), ис.ENTER_COMBAT));
   }

   @Override
   public void lookAt(Су$西 var1, Ды var2) {
      super.lookAt(var1, var2);
      this.connection.sendPacket(new ни(var1, var2.x, var2.y, var2.z));
   }

   @Override
   public void swingArm(ф var1) {
      super.swingArm(var1);
      this.resetCooldown();
   }

   @Override
   public void tick() {
      this.interactionManager.tick();
      this.respawnInvulnerabilityTicks--;
      if (this.hurtResistantTime > 0) {
         this.hurtResistantTime--;
      }

      this.openContainer.detectAndSendChanges();
      if (!this.world.isRemote && !this.openContainer.canInteractWith(this)) {
         this.closeScreen();
         this.openContainer = this.container;
      }

      while (!this.entityRemoveQueue.isEmpty()) {
         int var1 = Math.min(this.entityRemoveQueue.size(), Integer.MAX_VALUE);
         int[] var2 = new int[var1];
         Iterator var3 = this.entityRemoveQueue.iterator();
         int var4 = 0;

         while (var3.hasNext() && var4 < var1) {
            var2[var4++] = (Integer)var3.next();
            var3.remove();
         }

         this.connection.sendPacket(new А2(var2));
      }

      ЪЮ var5 = this.getSpectatingEntity();
      if (var5 != this) {
         if (var5.isAlive()) {
            this.setPositionAndRotation(var5.getPosX(), var5.getPosY(), var5.getPosZ(), var5.rotationYaw, var5.rotationPitch);
            this.getServerWorld().getChunkProvider().updatePlayerPosition(this);
            if (this.wantsToStopRiding()) {
               this.setSpectatingEntity(this);
            }
         } else {
            this.setSpectatingEntity(this);
         }
      }

      Сl.TICK.trigger(this);
      if (this.levitationStartPos != null) {
         Сl.LEVITATION.trigger(this, this.levitationStartPos, this.ticksExisted - this.levitatingSince);
      }

      this.advancements.flushDirty(this);
   }

   public ГЕ(ОЮ var1, Oм var2, GameProfile var3, Цl var4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 2
      // 02: aload 2
      // 03: invokevirtual sg/Oм.getSpawnPoint ()Lsg/цМ;
      // 06: aload 2
      // 07: invokevirtual sg/Oм.func_242107_v ()F
      // 0a: aload 3
      // 0b: invokespecial sg/М3.<init> (Lsg/Вг;Lsg/цМ;FLcom/mojang/authlib/GameProfile;)V
      // 0e: aload 0
      // 0f: invokestatic com/google/common/collect/Lists.newLinkedList ()Ljava/util/LinkedList;
      // 12: putfield sg/ГЕ.entityRemoveQueue Ljava/util/List;
      // 15: aload 0
      // 16: ldc_w 1.4E-45
      // 19: putfield sg/ГЕ.lastHealthScore F
      // 1c: aload 0
      // 1d: ldc_w -2147483648
      // 20: putfield sg/ГЕ.lastFoodScore I
      // 23: aload 0
      // 24: ldc_w -2147483648
      // 27: putfield sg/ГЕ.lastAirScore I
      // 2a: aload 0
      // 2b: ldc_w -2147483648
      // 2e: putfield sg/ГЕ.lastArmorScore I
      // 31: aload 0
      // 32: ldc_w -2147483648
      // 35: putfield sg/ГЕ.lastLevelScore I
      // 38: aload 0
      // 39: ldc_w -2147483648
      // 3c: putfield sg/ГЕ.lastExperienceScore I
      // 3f: aload 0
      // 40: ldc_w -1.0E8
      // 43: putfield sg/ГЕ.lastHealth F
      // 46: aload 0
      // 47: ldc_w -99999999
      // 4a: putfield sg/ГЕ.lastFoodLevel I
      // 4d: aload 0
      // 4e: bipush 1
      // 4f: putfield sg/ГЕ.wasHungry Z
      // 52: aload 0
      // 53: ldc_w -99999999
      // 56: putfield sg/ГЕ.lastExperience I
      // 59: aload 0
      // 5a: bipush 60
      // 5c: putfield sg/ГЕ.respawnInvulnerabilityTicks I
      // 5f: aload 0
      // 60: bipush 1
      // 61: putfield sg/ГЕ.chatColours Z
      // 64: aload 0
      // 65: invokestatic sg/诶У.milliTime ()J
      // 68: putfield sg/ГЕ.playerLastActiveTime J
      // 6b: aload 0
      // 6c: new sg/зы
      // 6f: dup
      // 70: invokespecial sg/зы.<init> ()V
      // 73: putfield sg/ГЕ.recipeBook Lsg/зы;
      // 76: aload 0
      // 77: bipush 0
      // 78: bipush 0
      // 79: bipush 0
      // 7a: invokestatic sg/Гд.of (III)Lsg/Гд;
      // 7d: putfield sg/ГЕ.managedSectionPos Lsg/Гд;
      // 80: aload 0
      // 81: getstatic sg/Вг.OVERWORLD Lsg/мд;
      // 84: putfield sg/ГЕ.field_241137_cq_ Lsg/мд;
      // 87: aload 4
      // 89: aload 0
      // 8a: putfield sg/Цl.player Lsg/ГЕ;
      // 8d: aload 0
      // 8e: aload 4
      // 90: putfield sg/ГЕ.interactionManager Lsg/Цl;
      // 93: aload 0
      // 94: aload 1
      // 95: putfield sg/ГЕ.server Lsg/ОЮ;
      // 98: aload 0
      // 99: aload 1
      // 9a: invokevirtual sg/ОЮ.getPlayerList ()Lsg/l3;
      // 9d: aload 0
      // 9e: invokevirtual sg/l3.getPlayerStats (Lsg/М3;)Lsg/нЗ;
      // a1: putfield sg/ГЕ.stats Lsg/нЗ;
      // a4: aload 0
      // a5: aload 1
      // a6: invokevirtual sg/ОЮ.getPlayerList ()Lsg/l3;
      // a9: aload 0
      // aa: invokevirtual sg/l3.getPlayerAdvancements (Lsg/ГЕ;)Lsg/йл;
      // ad: putfield sg/ГЕ.advancements Lsg/йл;
      // b0: aload 0
      // b1: fconst_1
      // b2: putfield sg/ГЕ.stepHeight F
      // b5: aload 0
      // b6: aload 2
      // b7: invokevirtual sg/ГЕ.func_205734_a (Lsg/Oм;)V
      // ba: aload 0
      // bb: aload 1
      // bc: aload 0
      // bd: invokevirtual sg/ОЮ.func_244435_a (Lsg/ГЕ;)Lsg/мХ;
      // c0: putfield sg/ГЕ.field_244528_co Lsg/мХ;
      // c3: return
   }

   @Override
   public void openMerchantContainer(int var1, жа var2, int var3, int var4, boolean var5, boolean var6) {
      this.connection.sendPacket(new ЫЪ(var1, var2, var3, var4, var5, var6));
   }

   private boolean func_241158_g_(цМ var1) {
      Ды var2 = Ды.copyCenteredHorizontally(var1);
      return Math.abs(this.getPosX() - var2.getX()) <= 3.0 && Math.abs(this.getPosY() - var2.getY()) <= 2.0 && Math.abs(this.getPosZ() - var2.getZ()) <= 3.0;
   }

   public зы getRecipeBook() {
      return this.recipeBook;
   }

   @Override
   public void setGameType(ТШ var1) {
      this.interactionManager.setGameType(var1);
      this.connection.sendPacket(new уБ(уБ.field_241767_d_, (float)var1.getID()));
      if (var1 == ТШ.SPECTATOR) {
         this.spawnShoulderEntities();
         this.stopRiding();
      } else {
         this.setSpectatingEntity(this);
      }

      this.sendPlayerAbilities();
      this.markPotionsDirty();
   }

   public static void бы() {
      LOGGER = LogManager.getLogger();
   }

   public void sendSlotContents(КУ var1, int var2, мЕ var3) {
      if (!(var1.getSlot(var2) instanceof т2)) {
         if (var1 == this.container) {
            Сl.INVENTORY_CHANGED.test(this, this.inventory, var3);
         }

         if (!this.isChangingQuantityOnly) {
            this.connection.sendPacket(new Тп(var1.windowId, var2, var3));
         }
      }
   }

   @Override
   protected void onItemUseFinish() {
      if (!this.activeItemStack.isEmpty() && this.isHandActive()) {
         this.connection.sendPacket(new Ь4(this, (byte)9));
         super.onItemUseFinish();
      }
   }

   public void closeContainer() {
      this.openContainer.onContainerClosed(this);
      this.openContainer = this.container;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else {
         boolean var3 = this.server.isDedicatedServer() && this.canPlayersAttack() && "fall".equals(var1.damageType);
         if (!var3 && this.respawnInvulnerabilityTicks > 0 && var1 != ЪЭ.OUT_OF_WORLD) {
            return false;
         } else {
            if (var1 instanceof Хш) {
               ЪЮ var4 = var1.getTrueSource();
               if (var4 instanceof М3 && !this.canAttackPlayer((М3)var4)) {
                  return false;
               }

               if (var4 instanceof жг) {
                  жг var5 = (жг)var4;
                  ЪЮ var6 = var5.func_234616_v_();
                  if (var6 instanceof М3 && !this.canAttackPlayer((М3)var6)) {
                     return false;
                  }
               }
            }

            return super.attackEntityFrom(var1, var2);
         }
      }
   }

   @Override
   public void closeScreen() {
      this.connection.sendPacket(new о6(this.openContainer.windowId));
      this.closeContainer();
   }

   private void handleTeamKill(String var1, String var2, 弟т[] var3) {
      а6 var4 = this.getWorldScoreboard().getPlayersTeam(var2);
      if (var4 != null) {
         int var5 = var4.getColor().getColorIndex();
         if (var5 >= 0 && var5 < var3.length) {
            this.getWorldScoreboard().forAllObjectives(var3[var5], var1, Пе::incrementScore);
         }
      }
   }

   public long getLastActiveTime() {
      return this.playerLastActiveTime;
   }

   public void setManagedSectionPos(Гд var1) {
      this.managedSectionPos = var1;
   }

   @Override
   public boolean isSpectator() {
      return this.interactionManager.getGameType() == ТШ.SPECTATOR;
   }

   @Override
   protected void updateFallState(double var1, boolean var3, йщ var4, цМ var5) {
   }

   public void sendContainerToPlayer(КУ var1) {
      this.sendAllContents(var1, var1.getInventory());
   }

   public void setPlayerHealthUpdated() {
      this.lastHealth = -1.0E8F;
   }

   private boolean func_241156_b_(цМ var1, 弟l var2) {
      цМ var3 = var1.up();
      return !this.isNormalCube(var3) || !this.isNormalCube(var3.offset(var2.getOpposite()));
   }

   public дэ getChatVisibility() {
      return this.chatVisibility;
   }

   @Override
   public ЪЮ changeDimension(Oм var1) {
      this.invulnerableDimensionChange = true;
      Oм var2 = this.getServerWorld();
      мд var3 = var2.getDimensionKey();
      if (var3 == Вг.THE_END && var1.getDimensionKey() == Вг.OVERWORLD) {
         this.detach();
         this.getServerWorld().removePlayer(this);
         if (!this.queuedEndExit) {
            this.queuedEndExit = true;
            this.connection.sendPacket(new уБ(уБ.field_241768_e_, this.seenCredits ? 0.0F : 1.0F));
            this.seenCredits = true;
         }

         return this;
      } else {
         Д0 var4 = var1.getWorldInfo();
         this.connection
            .sendPacket(
               new зР(
                  var1.getDimensionType(),
                  var1.getDimensionKey(),
                  ют.getHashedSeed(var1.getSeed()),
                  this.interactionManager.getGameType(),
                  this.interactionManager.func_241815_c_(),
                  var1.isDebug(),
                  var1.func_241109_A_(),
                  true
               )
            );
         this.connection.sendPacket(new рЙ(var4.getDifficulty(), var4.isDifficultyLocked()));
         l3 var5 = this.server.getPlayerList();
         var5.updatePermissionLevel(this);
         var2.removePlayer(this);
         this.removed = false;
         ЧК var6 = this.func_241829_a(var1);
         if (var6 != null) {
            var2.getProfiler().startSection("moving");
            if (var3 == Вг.OVERWORLD && var1.getDimensionKey() == Вг.THE_NETHER) {
               this.enteredNetherPosition = this.getPositionVec();
            } else if (var1.getDimensionKey() == Вг.THE_END) {
               this.func_242110_a(var1, new цМ(var6.pos));
            }

            var2.getProfiler().endSection();
            var2.getProfiler().startSection("placing");
            this.setWorld(var1);
            var1.addDuringPortalTeleport(this);
            this.setRotation(var6.rotationYaw, var6.rotationPitch);
            this.moveForced(var6.pos.x, var6.pos.y, var6.pos.z);
            var2.getProfiler().endSection();
            this.func_213846_b(var2);
            this.interactionManager.setWorld(var1);
            this.connection.sendPacket(new Г7(this.abilities));
            var5.sendWorldInfo(this, var1);
            var5.sendInventory(this);

            for (хЛ var8 : this.getActivePotionEffects()) {
               this.connection.sendPacket(new Ва(this.getEntityId(), var8));
            }

            this.connection.sendPacket(new ЮO(1032, цМ.ZERO, 0, false));
            this.lastExperience = -1;
            this.lastHealth = -1.0F;
            this.lastFoodLevel = -1;
         }

         return this;
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("playerGameType", this.interactionManager.getGameType().getID());
      var1.putInt("previousPlayerGameType", this.interactionManager.func_241815_c_().getID());
      var1.putBoolean("seenCredits", this.seenCredits);
      if (this.enteredNetherPosition != null) {
         ЛЛ var2 = new ЛЛ();
         var2.putDouble("x", this.enteredNetherPosition.x);
         var2.putDouble("y", this.enteredNetherPosition.y);
         var2.putDouble("z", this.enteredNetherPosition.z);
         var1.put("enteredNetherPosition", var2);
      }

      ЪЮ var6 = this.getLowestRidingEntity();
      ЪЮ var3 = this.getRidingEntity();
      if (var3 != null && var6 != this && var6.isOnePlayerRiding()) {
         ЛЛ var4 = new ЛЛ();
         ЛЛ var5 = new ЛЛ();
         var6.writeUnlessPassenger(var5);
         var4.putUniqueId("Attach", var3.getUniqueID());
         var4.put("Entity", var5);
         var1.put("RootVehicle", var4);
      }

      var1.put("recipeBook", this.recipeBook.write());
      var1.putString("Dimension", this.world.getDimensionKey().getLocation().toString());
      if (this.field_241138_cr_ != null) {
         var1.putInt("SpawnX", this.field_241138_cr_.getX());
         var1.putInt("SpawnY", this.field_241138_cr_.getY());
         var1.putInt("SpawnZ", this.field_241138_cr_.getZ());
         var1.putBoolean("SpawnForced", this.field_241139_cs_);
         var1.putFloat("SpawnAngle", this.field_242108_cn);
         до.CODEC
            .encodeStart(аб.INSTANCE, this.field_241137_cq_.getLocation())
            .resultOrPartial(LOGGER::error)
            .ifPresent(var1x -> var1.put("SpawnDimension", var1x));
      }
   }

   private void updateScorePoints(弟т var1, int var2) {
      this.getWorldScoreboard().forAllObjectives(var1, this.getScoreboardName(), var1x -> var1x.setScorePoints(var2));
   }

   public void clearInvulnerableDimensionChange() {
      this.invulnerableDimensionChange = false;
   }

   public цМ func_241140_K_() {
      return this.field_241138_cr_;
   }

   @Override
   public void onEnchant(мЕ var1, int var2) {
      super.onEnchant(var1, var2);
      this.lastExperience = -1;
   }

   private void func_213846_b(Oм var1) {
      мд var2 = var1.getDimensionKey();
      мд var3 = this.world.getDimensionKey();
      Сl.CHANGED_DIMENSION.testForAll(this, var2, var3);
      if (var2 == Вг.THE_NETHER && var3 == Вг.OVERWORLD && this.enteredNetherPosition != null) {
         Сl.NETHER_TRAVEL.trigger(this, this.enteredNetherPosition);
      }

      if (var3 != Вг.THE_NETHER) {
         this.enteredNetherPosition = null;
      }
   }

   @Override
   public void playSound(бВ var1, А衣 var2, float var3, float var4) {
      this.connection.sendPacket(new ЕБ(var1, var2, this.getPosX(), this.getPosY(), this.getPosZ(), var3, var4));
   }

   public boolean hasDisconnected() {
      return this.disconnected;
   }

   @Override
   public void addExperienceLevel(int var1) {
      super.addExperienceLevel(var1);
      this.lastExperience = -1;
   }

   public void playerTick() {
      if (!this.isSpectator() || this.world.isBlockLoaded(this.getPosition())) {
         super.tick();
      }

      for (int var1 = 0; var1 < this.inventory.getSizeInventory(); var1++) {
         мЕ var2 = this.inventory.getStackInSlot(var1);
         if (var2.getItem().isComplex()) {
            Вя var3 = ((тВ)var2.getItem()).getUpdatePacket(var2, this.world, this);
            if (var3 != null) {
               this.connection.sendPacket(var3);
            }
         }
      }

      if (this.getHealth() != this.lastHealth
         || this.lastFoodLevel != this.foodStats.getFoodLevel()
         || this.foodStats.getSaturationLevel() == 0.0F != this.wasHungry) {
         this.connection.sendPacket(new ЫЗ(this.getHealth(), this.foodStats.getFoodLevel(), this.foodStats.getSaturationLevel()));
         this.lastHealth = this.getHealth();
         this.lastFoodLevel = this.foodStats.getFoodLevel();
         this.wasHungry = this.foodStats.getSaturationLevel() == 0.0F;
      }

      if (this.getHealth() + this.getAbsorptionAmount() != this.lastHealthScore) {
         this.lastHealthScore = this.getHealth() + this.getAbsorptionAmount();
         this.updateScorePoints(弟т.HEALTH, УХ.ceil(this.lastHealthScore));
      }

      if (this.foodStats.getFoodLevel() != this.lastFoodScore) {
         this.lastFoodScore = this.foodStats.getFoodLevel();
         this.updateScorePoints(弟т.FOOD, УХ.ceil((float)this.lastFoodScore));
      }

      if (this.getAir() != this.lastAirScore) {
         this.lastAirScore = this.getAir();
         this.updateScorePoints(弟т.AIR, УХ.ceil((float)this.lastAirScore));
      }

      if (this.getTotalArmorValue() != this.lastArmorScore) {
         this.lastArmorScore = this.getTotalArmorValue();
         this.updateScorePoints(弟т.ARMOR, УХ.ceil((float)this.lastArmorScore));
      }

      if (this.experienceTotal != this.lastExperienceScore) {
         this.lastExperienceScore = this.experienceTotal;
         this.updateScorePoints(弟т.XP, УХ.ceil((float)this.lastExperienceScore));
      }

      if (this.experienceLevel != this.lastLevelScore) {
         this.lastLevelScore = this.experienceLevel;
         this.updateScorePoints(弟т.LEVEL, УХ.ceil((float)this.lastLevelScore));
      }

      if (this.experienceTotal != this.lastExperience) {
         this.lastExperience = this.experienceTotal;
         this.connection.sendPacket(new х2(this.experience, this.experienceTotal, this.experienceLevel));
      }

      if (this.ticksExisted % 20 == 0) {
         Сl.LOCATION.trigger(this);
      }
   }

   @Override
   public void setPositionAndUpdate(double var1, double var3, double var5) {
      this.connection.setPlayerLocation(var1, var3, var5, this.rotationYaw, this.rotationPitch);
   }

   public Гд getManagedSectionPos() {
      return this.managedSectionPos;
   }

   public void func_241151_a_(щЖ var1, ОО var2, UUID var3) {
      this.connection
         .sendPacket(
            new 诶O(var1, var2, var3),
            var4 -> {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.StackOverflowError
               //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
               //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
               //
               // Bytecode:
               // 00: aload 4
               // 02: invokeinterface io/netty/util/concurrent/Future.isSuccess ()Z 1
               // 07: ifne 64
               // 0a: aload 1
               // 0b: getstatic sg/ОО.GAME_INFO Lsg/ОО;
               // 0e: if_acmpeq 18
               // 11: aload 1
               // 12: getstatic sg/ОО.SYSTEM Lsg/ОО;
               // 15: if_acmpne 64
               // 18: sipush 256
               // 1b: istore 5
               // 1d: aload 2
               // 1e: sipush 256
               // 21: invokeinterface sg/щЖ.getStringTruncated (I)Ljava/lang/String; 2
               // 26: astore 6
               // 28: new sg/аЖ
               // 2b: dup
               // 2c: aload 6
               // 2e: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
               // 31: getstatic sg/ж诶.YELLOW Lsg/ж诶;
               // 34: invokevirtual sg/аЖ.mergeStyle (Lsg/ж诶;)Lsg/рЗ;
               // 37: astore 7
               // 39: aload 0
               // 3a: getfield sg/ГЕ.connection Lsg/0ю;
               // 3d: new sg/诶O
               // 40: dup
               // 41: new sg/йа
               // 44: dup
               // 45: ldc_w "multiplayer.message_not_delivered"
               // 48: bipush 1
               // 49: anewarray 698
               // 4c: dup
               // 4d: bipush 0
               // 4e: aload 7
               // 50: aastore
               // 51: invokespecial sg/йа.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
               // 54: getstatic sg/ж诶.RED Lsg/ж诶;
               // 57: invokevirtual sg/йа.mergeStyle (Lsg/ж诶;)Lsg/рЗ;
               // 5a: getstatic sg/ОО.SYSTEM Lsg/ОО;
               // 5d: aload 3
               // 5e: invokespecial sg/诶O.<init> (Lsg/щЖ;Lsg/ОО;Ljava/util/UUID;)V
               // 61: invokevirtual sg/0ю.sendPacket (Lsg/Вя;)V
               // 64: return
            }
         );
   }

   @Override
   protected void onInsideBlock(йщ var1) {
      Сl.ENTER_BLOCK.trigger(this, var1);
   }

   @Override
   public void giveExperiencePoints(int var1) {
      super.giveExperiencePoints(var1);
      this.lastExperience = -1;
   }

   public void removeEntity(ЪЮ var1) {
      if (var1 instanceof М3) {
         this.connection.sendPacket(new А2(var1.getEntityId()));
      } else {
         this.entityRemoveQueue.add(var1.getEntityId());
      }
   }

   @Override
   public Вя createSpawnPacket() {
      return new Зф(this);
   }

   public void func_195394_a(int var1) {
      float var2 = (float)this.xpBarCap();
      float var3 = (var2 - 1.0F) / var2;
      this.experience = УХ.clamp((float)var1 / var2, 0.0F, var3);
      this.lastExperience = -1;
   }

   public float func_242109_L() {
      return this.field_242108_cn;
   }

   public String getPlayerIP() {
      String var1 = this.connection.netManager.getRemoteAddress().toString();
      var1 = var1.substring(var1.indexOf("/") + 1);
      return var1.substring(0, var1.indexOf(":"));
   }

   @Override
   protected void updatePotionMetadata() {
      if (this.isSpectator()) {
         this.resetPotionEffectMetadata();
         this.setInvisible(true);
      } else {
         super.updatePotionMetadata();
      }
   }

   @Override
   protected void onNewPotionEffect(хЛ var1) {
      super.onNewPotionEffect(var1);
      this.connection.sendPacket(new Ва(this.getEntityId(), var1));
      if (var1.getPotion() == кЕ.LEVITATION) {
         this.levitatingSince = this.ticksExisted;
         this.levitationStartPos = this.getPositionVec();
      }

      Сl.EFFECTS_CHANGED.trigger(this);
   }

   @Override
   protected void frostWalk(цМ var1) {
      if (!this.isSpectator()) {
         super.frostWalk(var1);
      }
   }

   @Override
   public Either trySleep(цМ var1) {
      弟l var2 = (弟l)this.world.getBlockState(var1).get(рЬ.HORIZONTAL_FACING);
      if (this.isSleeping() || !this.isAlive()) {
         return Either.left(西.OTHER_PROBLEM);
      } else if (!this.world.getDimensionType().isNatural()) {
         return Either.left(西.NOT_POSSIBLE_HERE);
      } else if (!this.func_241147_a_(var1, var2)) {
         return Either.left(西.TOO_FAR_AWAY);
      } else if (this.func_241156_b_(var1, var2)) {
         return Either.left(西.OBSTRUCTED);
      } else {
         this.func_242111_a(this.world.getDimensionKey(), var1, this.rotationYaw, false, true);
         if (this.world.isDaytime()) {
            return Either.left(西.NOT_POSSIBLE_NOW);
         } else {
            if (!this.isCreative()) {
               double var3 = 8.0;
               double var5 = 5.0;
               Ды var7 = Ды.copyCenteredHorizontally(var1);
               List var8 = this.world
                  .getEntitiesWithinAABB(
                     ЗO.class,
                     new эл(var7.getX() - 8.0, var7.getY() - 5.0, var7.getZ() - 8.0, var7.getX() + 8.0, var7.getY() + 5.0, var7.getZ() + 8.0),
                     var1x -> var1x.func_230292_f_(this)
                  );
               if (!var8.isEmpty()) {
                  return Either.left(西.NOT_SAFE);
               }
            }

            Either var9 = super.trySleep(var1).ifRight(var1x -> {
               this.addStat(Oс.SLEEP_IN_BED);
               Сl.SLEPT_IN_BED.trigger(this);
            });
            ((Oм)this.world).updateAllPlayersSleepingFlag();
            return var9;
         }
      }
   }

   @Override
   public void addStat(Оы var1, int var2) {
      this.stats.increment(this, var1, var2);
      this.getWorldScoreboard().forAllObjectives(var1, this.getScoreboardName(), var1x -> var1x.increaseScore(var2));
   }

   @Override
   public void moveForced(double var1, double var3, double var5) {
      this.setPositionAndUpdate(var1, var3, var5);
      this.connection.captureCurrentPosition();
   }

   public void setEntityActionState(float var1, float var2, boolean var3, boolean var4) {
      if (this.isPassenger()) {
         if (var1 >= -1.0F && var1 <= 1.0F) {
            this.moveStrafing = var1;
         }

         if (var2 >= -1.0F && var2 <= 1.0F) {
            this.moveForward = var2;
         }

         this.isJumping = var3;
         this.setSneaking(var4);
      }
   }

   @Override
   public void onDeath(ЪЭ var1) {
      boolean var2 = this.world.getGameRules().getBoolean(вЯ.SHOW_DEATH_MESSAGES);
      if (var2) {
         щЖ var3 = this.getCombatTracker().getDeathMessage();
         this.connection
            .sendPacket(
               new пе(this.getCombatTracker(), ис.ENTITY_DIED, var3),
               var2x -> {
                  // $VF: Couldn't be decompiled
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  // java.lang.StackOverflowError
                  //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
                  //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:174)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //   at org.jetbrains.java.decompiler.struct.StructClass.getMethodRecursive(StructClass.java:186)
                  //
                  // Bytecode:
                  // 00: aload 2
                  // 01: invokeinterface io/netty/util/concurrent/Future.isSuccess ()Z 1
                  // 06: ifne 72
                  // 09: sipush 256
                  // 0c: istore 3
                  // 0d: aload 1
                  // 0e: sipush 256
                  // 11: invokeinterface sg/щЖ.getStringTruncated (I)Ljava/lang/String; 2
                  // 16: astore 4
                  // 18: new sg/йа
                  // 1b: dup
                  // 1c: ldc_w "death.attack.message_too_long"
                  // 1f: bipush 1
                  // 20: anewarray 698
                  // 23: dup
                  // 24: bipush 0
                  // 25: new sg/аЖ
                  // 28: dup
                  // 29: aload 4
                  // 2b: invokespecial sg/аЖ.<init> (Ljava/lang/String;)V
                  // 2e: getstatic sg/ж诶.YELLOW Lsg/ж诶;
                  // 31: invokevirtual sg/аЖ.mergeStyle (Lsg/ж诶;)Lsg/рЗ;
                  // 34: aastore
                  // 35: invokespecial sg/йа.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
                  // 38: astore 5
                  // 3a: new sg/йа
                  // 3d: dup
                  // 3e: ldc_w "death.attack.even_more_magic"
                  // 41: bipush 1
                  // 42: anewarray 698
                  // 45: dup
                  // 46: bipush 0
                  // 47: aload 0
                  // 48: invokevirtual sg/ГЕ.getDisplayName ()Lsg/щЖ;
                  // 4b: aastore
                  // 4c: invokespecial sg/йа.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
                  // 4f: aload 5
                  // 51: invokedynamic apply (Lsg/щЖ;)Ljava/util/function/UnaryOperator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, sg/ГЕ.lambda$onDeath$2 (Lsg/щЖ;Lsg/衣8;)Lsg/衣8;, (Lsg/衣8;)Lsg/衣8; ]
                  // 56: invokevirtual sg/йа.modifyStyle (Ljava/util/function/UnaryOperator;)Lsg/рЗ;
                  // 59: astore 6
                  // 5b: aload 0
                  // 5c: getfield sg/ГЕ.connection Lsg/0ю;
                  // 5f: new sg/пе
                  // 62: dup
                  // 63: aload 0
                  // 64: invokevirtual sg/ГЕ.getCombatTracker ()Lsg/еТ;
                  // 67: getstatic sg/ис.ENTITY_DIED Lsg/ис;
                  // 6a: aload 6
                  // 6c: invokespecial sg/пе.<init> (Lsg/еТ;Lsg/ис;Lsg/щЖ;)V
                  // 6f: invokevirtual sg/0ю.sendPacket (Lsg/Вя;)V
                  // 72: return
               }
            );
         ъА var4 = this.getTeam();
         if (var4 == null || var4.getDeathMessageVisibility() == sg.ъА.ф.ALWAYS) {
            this.server.getPlayerList().func_232641_a_(var3, ОО.SYSTEM, 诶У.DUMMY_UUID);
         } else if (var4.getDeathMessageVisibility() == sg.ъА.ф.HIDE_FOR_OTHER_TEAMS) {
            this.server.getPlayerList().sendMessageToAllTeamMembers(this, var3);
         } else if (var4.getDeathMessageVisibility() == sg.ъА.ф.HIDE_FOR_OWN_TEAM) {
            this.server.getPlayerList().sendMessageToTeamOrAllPlayers(this, var3);
         }
      } else {
         this.connection.sendPacket(new пе(this.getCombatTracker(), ис.ENTITY_DIED));
      }

      this.spawnShoulderEntities();
      if (this.world.getGameRules().getBoolean(вЯ.FORGIVE_DEAD_PLAYERS)) {
         this.func_241157_eT_();
      }

      if (!this.isSpectator()) {
         this.spawnDrops(var1);
      }

      this.getWorldScoreboard().forAllObjectives(弟т.DEATH_COUNT, this.getScoreboardName(), Пе::incrementScore);
      ск var5 = this.getAttackingEntity();
      if (var5 != null) {
         this.addStat(Oс.ENTITY_KILLED_BY.get(var5.getType()));
         var5.awardKillScore(this, this.scoreValue, var1);
         this.createWitherRose(var5);
      }

      this.world.setEntityState(this, (byte)3);
      this.addStat(Oс.DEATHS);
      this.takeStat(Oс.CUSTOM.get(Oс.TIME_SINCE_DEATH));
      this.takeStat(Oс.CUSTOM.get(Oс.TIME_SINCE_REST));
      this.extinguish();
      this.setFlag(0, false);
      this.getCombatTracker().reset();
   }

   @Override
   public void stopSleepInBed(boolean var1, boolean var2) {
      if (this.isSleeping()) {
         this.getServerWorld().getChunkProvider().sendToTrackingAndSelf(this, new Нк(this, 2));
      }

      super.stopSleepInBed(var1, var2);
      if (this.connection != null) {
         this.connection.setPlayerLocation(this.getPosX(), this.getPosY(), this.getPosZ(), this.rotationYaw, this.rotationPitch);
      }
   }

   @Override
   public void attackTargetEntityWithCurrentItem(ЪЮ var1) {
      if (this.interactionManager.getGameType() == ТШ.SPECTATOR) {
         this.setSpectatingEntity(var1);
      } else {
         super.attackTargetEntityWithCurrentItem(var1);
      }
   }

   @Override
   public void openCommandBlock(фъ var1) {
      var1.setSendToClient(true);
      this.sendTileEntityUpdate(var1);
   }

   @Override
   protected void decrementTimeUntilPortal() {
      if (!this.invulnerableDimensionChange) {
         super.decrementTimeUntilPortal();
      }
   }

   @Override
   protected ЧК func_241829_a(Oм var1) {
      ЧК var2 = super.func_241829_a(var1);
      if (var2 != null && this.world.getDimensionKey() == Вг.OVERWORLD && var1.getDimensionKey() == Вг.THE_END) {
         Ды var3 = var2.pos.add(0.0, -1.0, 0.0);
         return new ЧК(var3, Ды.ZERO, 90.0F, 0.0F);
      } else {
         return var2;
      }
   }

   private int func_205735_q(int var1) {
      return var1 <= 16 ? var1 - 1 : 17;
   }

   public void sendChunkLoad(ъС var1, Вя var2, Вя var3) {
      this.connection.sendPacket(var3);
      this.connection.sendPacket(var2);
   }

   @Override
   protected void onFinishedPotionEffect(хЛ var1) {
      super.onFinishedPotionEffect(var1);
      this.connection.sendPacket(new ц9(this.getEntityId(), var1.getPotion()));
      if (var1.getPotion() == кЕ.LEVITATION) {
         this.levitationStartPos = null;
      }

      Сl.EFFECTS_CHANGED.trigger(this);
   }

   @Override
   protected Optional func_241830_a(Oм var1, цМ var2, boolean var3) {
      Optional var4 = super.func_241830_a(var1, var2, var3);
      if (var4.isPresent()) {
         return var4;
      } else {
         弟l$ы var5 = this.world.getBlockState(this.field_242271_ac).func_235903_d_(тл.AXIS).orElse(弟l$ы.X);
         Optional var6 = var1.getDefaultTeleporter().makePortal(var2, var5);
         if (!var6.isPresent()) {
            LOGGER.error("Unable to create a portal, likely target out of worldborder");
         }

         return var6;
      }
   }

   public void disconnect() {
      this.disconnected = true;
      this.removePassengers();
      if (this.isSleeping()) {
         this.stopSleepInBed(true, false);
      }
   }

   private void func_242110_a(Oм var1, цМ var2) {
      цМ$Л var3 = var2.toMutable();

      for (int var4 = -2; var4 <= 2; var4++) {
         for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -1; var6 < 3; var6++) {
               йщ var7 = var6 == -1 ? Рщ.OBSIDIAN.getDefaultState() : Рщ.AIR.getDefaultState();
               var1.setBlockState(var3.setPos(var2).move(var5, var6, var4), var7);
            }
         }
      }
   }

   @Override
   protected int getPermissionLevel() {
      return this.server.getPermissionLevel(this.getGameProfile());
   }

   @Override
   public int resetRecipes(Collection var1) {
      return this.recipeBook.remove(var1, this);
   }

   public щЖ getTabListDisplayName() {
      return null;
   }

   public мд func_241141_L_() {
      return this.field_241137_cq_;
   }

   @Override
   public нр dropItem(мЕ var1, boolean var2, boolean var3) {
      нр var4 = super.dropItem(var1, var2, var3);
      if (var4 == null) {
         return null;
      } else {
         this.world.addEntity(var4);
         мЕ var5 = var4.getItem();
         if (var3) {
            if (!var5.isEmpty()) {
               this.addStat(Oс.ITEM_DROPPED.get(var5.getItem()), var1.getCount());
            }

            this.addStat(Oс.DROP);
         }

         return var4;
      }
   }

   public йл getAdvancements() {
      return this.advancements;
   }

   public void addEntity(ЪЮ var1) {
      this.entityRemoveQueue.remove(Integer.valueOf(var1.getEntityId()));
   }

   public void lookAt(Су$西 var1, ЪЮ var2, Су$西 var3) {
      Ды var4 = var3.apply(var2);
      super.lookAt(var1, var4);
      this.connection.sendPacket(new ни(var1, var2, var3));
   }

   @Override
   public boolean isInvulnerableTo(ЪЭ var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:316)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //   at org.jetbrains.java.decompiler.struct.StructClass.getAllGenerics(StructClass.java:318)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: invokespecial sg/М3.isInvulnerableTo (Lsg/ЪЭ;)Z
      // 05: ifne 20
      // 08: aload 0
      // 09: invokevirtual sg/ГЕ.isInvulnerableDimensionChange ()Z
      // 0c: ifne 20
      // 0f: aload 0
      // 10: getfield sg/ГЕ.abilities Lsg/Юа;
      // 13: getfield sg/Юа.disableDamage Z
      // 16: ifeq 24
      // 19: aload 1
      // 1a: getstatic sg/ЪЭ.WITHER Lsg/ЪЭ;
      // 1d: if_acmpne 24
      // 20: bipush 1
      // 21: goto 25
      // 24: bipush 0
      // 25: ireturn
   }
}
