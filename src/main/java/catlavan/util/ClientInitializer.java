package catlavan.util;

import catlavan.config.AccountFileManager;
import catlavan.config.AutoBuyConfigManager;
import catlavan.config.ConfigManager;
import catlavan.config.DirectoryManager;
import catlavan.config.FirstLoadingState;
import catlavan.event.EventBus;
import catlavan.gui.altmanager.AltManagerScreen;
import catlavan.gui.clickgui.AutoBuyScreen;
import catlavan.gui.clickgui.ClickGuiScreen;
import catlavan.gui.clickgui.ColorPresetManager;
import catlavan.gui.clickgui.ShopScreen;
import catlavan.gui.hud.ChangelogRegistry;
import catlavan.gui.hud.DraggableHudElement;
import catlavan.gui.hud.DraggablePositionManager;
import catlavan.gui.hud.WelcomeScreen;
import catlavan.manager.MacroManager;
import catlavan.manager.ModuleManager;
import catlavan.module.Module;
import catlavan.module.player.AuctionHouseSniper;
import catlavan.module.player.FreecamController;
import catlavan.network.ProxyConfig;
import catlavan.network.ProxyInjector;
import catlavan.network.ViaVersionConfig;
import catlavan.render.ShaderManager;
import catlavan.social.FriendListCommand;
import catlavan.social.StaffListCommand;
import java.io.File;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;
import sg.фи;
import sg.西ж;

public class ClientInitializer implements Runnable {
   static String profileName = "Whls";
   static String username = "fdsffsddfs123";
   static String userId = "66011";
   File clientDir;
   static long initTimestamp = 1781445749231L;
   static String clientFolderPath = "\\catlavan";

   public static void preInit() {
      if (西ж.getInstance().session != null && 西ж.getInstance().session.getUsername() != null && BiConsumerImpl.й != null) {
         BiConsumerImpl.й.saveSession();
      }

      DraggablePositionManager.save();
      DiscordRpcManager.shutdown();
   }

   public void onKeyPress(int var1) {
      EventBus.post(new IntValuePredicate(var1));
      if (BiConsumerImpl.й != null) {
         BiConsumerImpl.й.executeMacroByKey(var1);
      }

      if (var1 == 344) {
         西ж.getInstance().displayGuiScreen(BiConsumerImpl.й);
      }

      for (Module var3 : BiConsumerImpl.й.getModules()) {
         if (var3.keyBind == var1) {
            var3.toggle();
         }
      }
   }

   public void init() {
      ProfileAPI.create(profileName, 0, RoleObject.ADMIN);
      ProfileAPI var1 = ProfileAPI.get();
      username = var1.getModel().getName();
      userId = String.valueOf(var1.getModel().getUserIdentifier());
      DiscordRpcManager.startPresenceThread();
      ShaderManager.initGroupTwo();
      BiConsumerImpl.й = new ModuleManager();
      BiConsumerImpl.й = new AltManagerScreen();
      if (!this.clientDir.exists()) {
         this.clientDir.mkdirs();
      }

      DirectoryManager.createDir();
      ViaVersionConfig.init();
      BiConsumerImpl.й = new AccountFileManager();
      BiConsumerImpl.й.loadAccounts();
      BiConsumerImpl.й = new FriendListCommand();
      BiConsumerImpl.й.loadOrCreate();
      BiConsumerImpl.й = new ChangelogFileManager();
      BiConsumerImpl.й.loadOrCreate();
      BiConsumerImpl.й = new FirstLoadingState();
      BiConsumerImpl.й.initFile();
      BiConsumerImpl.й = new StaffListCommand();
      BiConsumerImpl.й.loadOrCreate();
      BiConsumerImpl.й = new MacroManager();
      BiConsumerImpl.й.loadOrCreate();
      BiConsumerImpl.й = new фи();
      BiConsumerImpl.й.Тэ();
      BiConsumerImpl.й = new LastAccountManager();
      BiConsumerImpl.й.initFile();
      BiConsumerImpl.й = new WelcomeScreen();
      BiConsumerImpl.й = new ClickGuiScreen();
      BiConsumerImpl.й = new AuctionHouseSniper();
      BiConsumerImpl.й.initTargetList();
      BiConsumerImpl.й = new AutoBuyScreen();
      BiConsumerImpl.й = new ShopScreen();
      BiConsumerImpl.й = new AutoBuyConfigManager();
      if (!BiConsumerImpl.й.baseDir.exists()) {
         BiConsumerImpl.й.baseDir.mkdirs();
      }

      BiConsumerImpl.й = new ColorPresetManager();
      BiConsumerImpl.й.method1723();
      BiConsumerImpl.й = new ChangelogRegistry();
      BiConsumerImpl.й.buildChangelogList();
      BiConsumerImpl.й = new ConfigManager();
      BiConsumerImpl.й.init();
      new RotationHelper();
      new FreecamController();
      initTimestamp = System.currentTimeMillis();
      DraggablePositionManager.load();
      BiConsumerImpl.Ъ = new ProxyConfig();
      ProxyInjector.initialize();
   }

   public static String getUserId() {
      return userId;
   }

   public static String getUsername() {
      return username;
   }

   public static DraggableHudElement registerHudElement(Module var0, String var1, float var2, float var3) {
      DraggablePositionManager.positions.put(var1, new DraggableHudElement(var0, var1, var2, var3));
      return (DraggableHudElement)DraggablePositionManager.positions.get(var1);
   }

   public ClientInitializer() {
      this.clientDir = new File(西ж.getInstance().gameDir, clientFolderPath);
   }
}
