package catlavan.event;

import catlavan.module.Module;
import catlavan.module.combat.ItemTimerModule;
import catlavan.module.combat.TargetComparator;
import catlavan.module.player.FreecamController;
import catlavan.module.world.GriefJoinerCommand;
import catlavan.module.world.ShopPurchaseListener;
import catlavan.network.PacketEntry;
import catlavan.util.BiConsumerImpl;
import catlavan.util.CpsTracker;
import catlavan.util.HubCommand;
import catlavan.util.InventoryUtil;
import catlavan.util.RotationHelper;
import de.maxhenkel.voicechat.net.FabricNetManager;
import de.maxhenkel.voicechat.voice.client.ClientManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import sg.2Ш;
import sg.Вя;
import sg.Йс;
import sg.жм;
import sg.ж诶;
import sg.西ж;
import sg.诶O;

public class EventBus implements ThreadFactory {
   static String ON_EVENT_METHOD_NAME = "onEvent";
   static Map priorityCache;
   static List sortedListeners;
   static int cachedListenerCount = 109;

   private static int getAnnotatedPriority(Class var0) {
      Method var1 = var0.getMethod(ON_EVENT_METHOD_NAME, Event.class);
      2Ш var2 = var1.getAnnotation(2Ш.class);
      return var2 != null ? var2.priority() : 0;
   }

   public static void init() {
      priorityCache = new HashMap();
      sortedListeners = List.of();
      cachedListenerCount = -1;
   }

   public static void post(Event var0) {
      西ж var1 = 西ж.getInstance();
      if (var1.player != null && var1.world != null) {
         if (!var0.isCancelled()) {
            dispatch(var0);
         }
      }
   }

   private static void dispatch(Event var0) {
      RotationHelper.instance.onEvent(var0);
      FreecamController.instance.onEvent(var0);
      CpsTracker.instance.method5955(var0);
      if (var0 instanceof TargetComparator) {
         TargetComparator var7 = (TargetComparator)var0;
         method5876(var7);
      } else {
         for (Module var2 : getSortedListeners()) {
            if (var2.isEnabled()) {
               var2.onEvent(var0);
            }
         }

         if (var0 instanceof PacketEntry) {
            PacketEntry var4 = (PacketEntry)var0;
            GriefJoinerCommand.onPacketReceive(var4);
            ShopPurchaseListener.onChatReceived(var4);
            Вя var3 = var4.getPacket();
            if (var3 instanceof 诶O) {
               诶O var8 = (诶O)var3;
               ж诶.getTextWithoutFormattingCodes(var8.getChatComponent().getString());
            }

            InventoryUtil.method8344(var4);
            FabricNetManager var9 = FabricNetManager.getInstance();
            if (var9 != null) {
               var9.onPacket(var4);
            }
         }

         if (var0 instanceof Йс) {
            Йс var5 = (Йс)var0;
            ClientManager.instance().onEventLoadWorld(var5);
         }

         if (var0 instanceof RenderEventData) {
            RenderEventData var6 = (RenderEventData)var0;
            if (!ItemTimerModule.activeTimers.isEmpty()) {
               ItemTimerModule.renderTimers(var6);
            }
         }

         if (var0 instanceof жм) {
            ClientManager.instance().connectToCurrentServer();
            GriefJoinerCommand.onTick();
            HubCommand.handleGuiNavigation();
         }
      }
   }

   private static void method5876(TargetComparator var0) {
      for (Module var2 : getSortedListeners()) {
         if (var2.isEnabled()) {
            var2.onEvent(var0);
         }
      }
   }

   private static int method582(Module var0) {
      return priorityCache.computeIfAbsent(var0.getClass(), EventBus::getAnnotatedPriority);
   }

   private static List getSortedListeners() {
      List var0 = BiConsumerImpl.й.getModules();
      if (sortedListeners.isEmpty() || cachedListenerCount != var0.size()) {
         ArrayList var1 = new ArrayList(var0);
         var1.sort((var0x, var1x) -> Integer.compare(method582(var1x), method582(var0x)));
         sortedListeners = var1;
         cachedListenerCount = var0.size();
      }

      return sortedListeners;
   }
}
