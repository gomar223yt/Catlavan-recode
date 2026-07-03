package catlavan.manager;

import catlavan.config.TimerSetting;
import catlavan.event.ScoreboardHealthListener;
import catlavan.gui.clickgui.ArmPositionScreen;
import catlavan.gui.clickgui.SocialButtonsHandler;
import catlavan.module.Module;
import catlavan.module.combat.AntiPushModule;
import catlavan.module.combat.AutoCrystalModule;
import catlavan.module.combat.AutoDuelModule;
import catlavan.module.combat.AutoPotionModule;
import catlavan.module.combat.BowSpeedModule;
import catlavan.module.combat.CustomAimSpeedModule;
import catlavan.module.combat.ExplosionTrapModule;
import catlavan.module.combat.HitboxExpandModule;
import catlavan.module.combat.ItemProtectModule;
import catlavan.module.combat.ItemSnapModule;
import catlavan.module.combat.ItemTimerModule;
import catlavan.module.combat.ItemTimerModule2;
import catlavan.module.combat.KillAuraModule;
import catlavan.module.combat.KillAuraModule2;
import catlavan.module.combat.KillAuraModule3;
import catlavan.module.combat.NoKnockbackSlowdownModule;
import catlavan.module.combat.NoPlayerTraceModule;
import catlavan.module.combat.PearlAimModule;
import catlavan.module.combat.PredictModule;
import catlavan.module.combat.ProjectileAimBotModule;
import catlavan.module.combat.TotemSwapModule;
import catlavan.module.combat.VelocityBypassModule;
import catlavan.module.movement.CatStrafeModule;
import catlavan.module.movement.DragonFlyModule;
import catlavan.module.movement.ElytraBounceModule;
import catlavan.module.movement.ElytraFlightModule;
import catlavan.module.movement.ElytraFlightModule2;
import catlavan.module.movement.ElytraFlightModule3;
import catlavan.module.movement.ElytraFlyModule;
import catlavan.module.movement.ElytraFlyModule2;
import catlavan.module.movement.ElytraModule;
import catlavan.module.movement.NoClipModule;
import catlavan.module.movement.ShulkerSpeedModule;
import catlavan.module.movement.SpeedModule;
import catlavan.module.movement.TimerSpeedModule;
import catlavan.module.movement.WebModule;
import catlavan.module.player.AntiCheatBypassModule;
import catlavan.module.player.ArmorSwapModule;
import catlavan.module.player.AutoClickerModule;
import catlavan.module.player.AutoEatModule;
import catlavan.module.player.AutoElytraModule;
import catlavan.module.player.AutoFishModule;
import catlavan.module.player.AutoLeaveModule;
import catlavan.module.player.AutoRespawnHandler;
import catlavan.module.player.AutoToolModule;
import catlavan.module.player.AutoXpBottleModule;
import catlavan.module.player.BotControlModule;
import catlavan.module.player.BotDetectorModule;
import catlavan.module.player.ChatFilterModule;
import catlavan.module.player.DeathCoordinatesModule;
import catlavan.module.player.EatModule;
import catlavan.module.player.FreecamModule;
import catlavan.module.player.LeaveTrackerModule;
import catlavan.module.player.LiquidInteractModule;
import catlavan.module.player.LocalIpcModule;
import catlavan.module.player.NoCommandsModule;
import catlavan.module.player.NoSlowModule;
import catlavan.module.player.OffhandSwapModule;
import catlavan.module.player.PickupNotifierModule;
import catlavan.module.player.SeeInvisiblesModule;
import catlavan.module.player.ShopModule;
import catlavan.module.player.SoundToggleEventHandler;
import catlavan.module.player.TpAcceptModule;
import catlavan.module.render.AnimationsModule;
import catlavan.module.render.AntiEffectsModule;
import catlavan.module.render.AspectRatioModule;
import catlavan.module.render.AutoGammaModule;
import catlavan.module.render.BlockEspModule;
import catlavan.module.render.ChestEspModule;
import catlavan.module.render.CustomCrosshairModule;
import catlavan.module.render.CustomModelModule;
import catlavan.module.render.DistanceFogModule;
import catlavan.module.render.GhostTrailModule;
import catlavan.module.render.HandAnimationModule;
import catlavan.module.render.HatModule;
import catlavan.module.render.HudElementsModule;
import catlavan.module.render.NameTagsModule;
import catlavan.module.render.ParticleEffectModule;
import catlavan.module.render.ParticleEffectModule2;
import catlavan.module.render.PlayerEspModule;
import catlavan.module.render.ProjectileTrajectoryModule;
import catlavan.module.render.RadarModule;
import catlavan.module.render.ShaderFillModule;
import catlavan.module.render.ShulkerTooltipModule;
import catlavan.module.render.TargetEspModule;
import catlavan.module.render.TracersModule;
import catlavan.module.render.TrailsParticlesModule;
import catlavan.module.render.WingsTentaclesModule;
import catlavan.module.social.AnyDeskMonitorModule;
import catlavan.module.world.BlockFilterSetting;
import catlavan.module.world.ChestStealerModule;
import catlavan.module.world.ChestStealerModule2;
import catlavan.module.world.EntityCleanerModule;
import catlavan.module.world.FastBreakModule;
import catlavan.module.world.FastBreakModule2;
import catlavan.module.world.NetherWartFarmerModule;
import catlavan.module.world.OreEspModule;
import catlavan.module.world.RegionGriefModule;
import catlavan.module.world.ShopPriceAutoStealer;
import catlavan.module.world.TimeChangerModule;
import catlavan.network.AttackPacketBlocker;
import catlavan.network.ResourcePackAcceptHandler;
import catlavan.util.McContextHolder;
import catlavan.util.NopConstructorA;
import catlavan.util.NopConstructorB;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sg.эО;

public class ModuleManager implements McContextHolder {
   List moduleList = new ArrayList();
   KillAuraModule module0;
   TotemSwapModule module1;
   OffhandSwapModule module2;
   AutoCrystalModule module3;
   AntiCheatBypassModule module4;
   AutoPotionModule module5;
   VelocityBypassModule module6;
   BotDetectorModule module7;
   ScoreboardHealthListener module8;
   ProjectileAimBotModule module9;
   TimerSpeedModule module10;
   AttackPacketBlocker module11;
   BlockFilterSetting module12;
   ArmorSwapModule module13;
   BowSpeedModule module14;
   NoPlayerTraceModule module15;
   HitboxExpandModule module16;
   ItemProtectModule module17;
   NopConstructorB module18;
   PredictModule module19;
   ElytraFlightModule module20;
   ElytraFlyModule module21;
   CatStrafeModule module22;
   NoSlowModule module23;
   ChestStealerModule module24;
   NoKnockbackSlowdownModule module25;
   CustomAimSpeedModule module26;
   AutoElytraModule module27;
   ElytraBounceModule module28;
   ShulkerSpeedModule module29;
   ElytraFlightModule3 module30;
   WebModule module31;
   SocialButtonsHandler module32;
   PearlAimModule module33;
   EatModule module34;
   ItemTimerModule module35;
   DragonFlyModule module36;
   ExplosionTrapModule module37;
   ElytraModule module38;
   ItemTimerModule2 module39;
   TpAcceptModule module40;
   RegionGriefModule module41;
   LocalIpcModule module42;
   NoClipModule module43;
   FreecamModule module44;
   AutoXpBottleModule module45;
   LiquidInteractModule module46;
   AntiPushModule module47;
   SpeedModule module48;
   HudElementsModule module49;
   TrailsParticlesModule module50;
   TargetEspModule module51;
   PlayerEspModule module52;
   NameTagsModule module53;
   ShulkerTooltipModule module54;
   ChatFilterModule module55;
   ProjectileTrajectoryModule module56;
   HatModule module57;
   WingsTentaclesModule module58;
   ParticleEffectModule friendsModule;
   RadarModule module60;
   CustomCrosshairModule module61;
   AntiEffectsModule module62;
   AnimationsModule module63;
   DistanceFogModule module64;
   HandAnimationModule module65;
   ShaderFillModule module66;
   ArmPositionScreen module67;
   AutoGammaModule module68;
   TimeChangerModule module69;
   TracersModule module70;
   ShopPriceAutoStealer module71;
   ChestEspModule module72;
   BlockEspModule module73;
   NopConstructorA module74;
   AspectRatioModule module75;
   CustomModelModule module76;
   ParticleEffectModule2 module77;
   GhostTrailModule module78;
   OreEspModule module79;
   BotControlModule module80;
   ShopModule module81;
   SoundToggleEventHandler module82;
   AnyDeskMonitorModule module83;
   AutoLeaveModule field_Lsg;
   NetherWartFarmerModule module85;
   LeaveTrackerModule module86;
   FastBreakModule2 module87;
   ResourcePackAcceptHandler module88;
   TimerSetting module89;
   SeeInvisiblesModule module90;
   ItemSnapModule module91;
   AutoToolModule module92;
   AutoRespawnHandler module93;
   DeathCoordinatesModule module94;
   ChestStealerModule2 module95;
   KillAuraModule2 module96;
   AutoEatModule module97;
   AutoClickerModule module98;
   KillAuraModule3 module99;
   AutoFishModule module100;
   NoCommandsModule module101;
   ElytraFlyModule2 module105;

   public ModuleManager() {
      this.moduleList
         .addAll(
            Arrays.asList(
               this.module0 = new KillAuraModule(),
               this.module1 = new TotemSwapModule(),
               this.module2 = new OffhandSwapModule(),
               this.module3 = new AutoCrystalModule(),
               this.module4 = new AntiCheatBypassModule(),
               this.module5 = new AutoPotionModule(),
               this.module6 = new VelocityBypassModule(),
               this.module7 = new BotDetectorModule(),
               this.module8 = new ScoreboardHealthListener(),
               this.module9 = new ProjectileAimBotModule(),
               this.module10 = new TimerSpeedModule(),
               this.module11 = new AttackPacketBlocker(),
               this.module12 = new BlockFilterSetting(),
               this.module13 = new ArmorSwapModule(),
               this.module14 = new BowSpeedModule(),
               this.module15 = new NoPlayerTraceModule(),
               this.module16 = new HitboxExpandModule(),
               this.module17 = new ItemProtectModule(),
               this.module18 = new NopConstructorB(),
               this.module19 = new PredictModule(),
               this.module20 = new ElytraFlightModule(),
               this.module21 = new ElytraFlyModule(),
               this.module22 = new CatStrafeModule(),
               this.module23 = new NoSlowModule(),
               this.module24 = new ChestStealerModule(),
               this.module25 = new NoKnockbackSlowdownModule(),
               this.module26 = new CustomAimSpeedModule(),
               this.module27 = new AutoElytraModule(),
               this.module28 = new ElytraBounceModule(),
               this.module29 = new ShulkerSpeedModule(),
               this.module30 = new ElytraFlightModule3(),
               this.module31 = new WebModule(),
               this.module32 = new SocialButtonsHandler(),
               this.module33 = new PearlAimModule(),
               this.module34 = new EatModule(),
               this.module35 = new ItemTimerModule(),
               this.module36 = new DragonFlyModule(),
               this.module37 = new ExplosionTrapModule(),
               this.module38 = new ElytraModule(),
               this.module39 = new ItemTimerModule2(),
               this.module40 = new TpAcceptModule(),
               this.module41 = new RegionGriefModule(),
               this.module42 = new LocalIpcModule(),
               this.module43 = new NoClipModule(),
               this.module44 = new FreecamModule(),
               this.module45 = new AutoXpBottleModule(),
               this.module46 = new LiquidInteractModule(),
               this.module47 = new AntiPushModule(),
               this.module48 = new SpeedModule(),
               this.module49 = new HudElementsModule(),
               this.module50 = new TrailsParticlesModule(),
               this.module51 = new TargetEspModule(),
               this.module52 = new PlayerEspModule(),
               this.module53 = new NameTagsModule(),
               this.module54 = new ShulkerTooltipModule(),
               this.module55 = new ChatFilterModule(),
               this.module56 = new ProjectileTrajectoryModule(),
               this.module57 = new HatModule(),
               this.module58 = new WingsTentaclesModule(),
               this.friendsModule = new ParticleEffectModule(),
               this.module60 = new RadarModule(),
               this.module61 = new CustomCrosshairModule(),
               this.module62 = new AntiEffectsModule(),
               this.module63 = new AnimationsModule(),
               this.module64 = new DistanceFogModule(),
               this.module65 = new HandAnimationModule(),
               this.module66 = new ShaderFillModule(),
               this.module67 = new ArmPositionScreen(),
               this.module68 = new AutoGammaModule(),
               this.module69 = new TimeChangerModule(),
               this.module70 = new TracersModule(),
               this.module71 = new ShopPriceAutoStealer(),
               this.module72 = new ChestEspModule(),
               this.module73 = new BlockEspModule(),
               this.module74 = new NopConstructorA(),
               this.module75 = new AspectRatioModule(),
               this.module76 = new CustomModelModule(),
               this.module77 = new ParticleEffectModule2(),
               this.module78 = new GhostTrailModule(),
               this.module79 = new OreEspModule(),
               this.module80 = new BotControlModule(),
               this.module81 = new ShopModule(),
               this.module82 = new SoundToggleEventHandler(),
               this.module83 = new AnyDeskMonitorModule(),
               this.field_Lsg = new AutoLeaveModule(),
               this.module85 = new NetherWartFarmerModule(),
               this.module86 = new LeaveTrackerModule(),
               this.module87 = new FastBreakModule2(),
               this.module88 = new ResourcePackAcceptHandler(),
               this.module89 = new TimerSetting(),
               this.module90 = new SeeInvisiblesModule(),
               this.module91 = new ItemSnapModule(),
               this.module92 = new AutoToolModule(),
               this.module93 = new AutoRespawnHandler(),
               this.module94 = new DeathCoordinatesModule(),
               this.module95 = new ChestStealerModule2(),
               this.module96 = new KillAuraModule2(),
               this.module97 = new AutoEatModule(),
               this.module98 = new AutoClickerModule(),
               this.module99 = new KillAuraModule3(),
               this.module100 = new AutoFishModule(),
               this.module101 = new NoCommandsModule(),
               new EntityCleanerModule(),
               new PickupNotifierModule(),
               new эО(),
               this.module105 = new ElytraFlyModule2(),
               new ElytraFlightModule2(),
               new AutoDuelModule(),
               new FastBreakModule()
            )
         );
   }

   public List getModules() {
      return this.moduleList;
   }

   public Module getModuleByName(String var1) {
      for (Module var3 : this.moduleList) {
         if (var3 != null && var3.name.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }
}
