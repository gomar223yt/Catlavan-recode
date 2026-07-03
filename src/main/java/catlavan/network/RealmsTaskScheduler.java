package catlavan.network;

import catlavan.social.LiveStatsFetcher;
import catlavan.social.PendingInviteCountFetcher;
import catlavan.social.TrialAvailabilityFetcher;
import catlavan.util.NewsCheckerTask;
import catlavan.util.RealmsServerListLoader;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.O弟;
import sg.УЯ;
import sg.цк;

public class RealmsTaskScheduler implements Runnable {
   List serverList;
   Set pendingRemovals;
   String currentServerAddress;
   O弟 serverInfo;
   ScheduledExecutorService executor = Executors.newScheduledThreadPool(3);
   boolean isPaused = true;
   Runnable serverListTask = new RealmsServerListLoader(this);
   Runnable pingTask = new PendingInviteCountFetcher(this);
   Runnable trialCheckTask = new TrialAvailabilityFetcher(this);
   Runnable newsCheckTask = new LiveStatsFetcher(this);
   Runnable inviteCheckTask = new NewsCheckerTask(this);
   Map notificationFlags;
   ScheduledFuture serverListFuture;
   ScheduledFuture pingFuture;
   ScheduledFuture trialFuture;
   ScheduledFuture newsFuture;
   ScheduledFuture inviteFuture;
   int pendingInviteCount;
   boolean hasUnreadNews;
   boolean hasPendingInvite;
   Logger LOGGER;

   public synchronized void removeServer(цк var1) {
      this.serverList.remove(var1);
      this.pendingRemovals.add(var1);
   }

   public synchronized String getServerAddress() {
      return this.currentServerAddress;
   }

   public synchronized O弟 getServerInfo() {
      return this.serverInfo;
   }

   public RealmsTaskScheduler() {
      this.pendingRemovals = Sets.newHashSet();
      this.serverList = Lists.newArrayList();
      this.notificationFlags = new ConcurrentHashMap(УЯ.values().length);
   }

   public synchronized void pauseAndResume() {
      this.setPaused();
      this.unpause();
   }

   private void startTasks() {
      for (УЯ var4 : УЯ.values()) {
         this.notificationFlags.put(var4, false);
      }

      this.serverListFuture = this.executor.scheduleAtFixedRate(this.serverListTask, 0L, 60L, TimeUnit.SECONDS);
      this.pingFuture = this.executor.scheduleAtFixedRate(this.pingTask, 0L, 10L, TimeUnit.SECONDS);
      this.trialFuture = this.executor.scheduleAtFixedRate(this.trialCheckTask, 0L, 60L, TimeUnit.SECONDS);
      this.newsFuture = this.executor.scheduleAtFixedRate(this.newsCheckTask, 0L, 10L, TimeUnit.SECONDS);
      this.inviteFuture = this.executor.scheduleAtFixedRate(this.inviteCheckTask, 0L, 300L, TimeUnit.SECONDS);
   }

   private boolean isNotPaused() {
      return !this.isPaused;
   }

   public synchronized int getPendingInviteCount() {
      return this.pendingInviteCount;
   }

   public boolean isPaused() {
      return this.isPaused;
   }

   public synchronized void setPaused() {
      this.isPaused = true;
      this.cancelAllFutures();
   }

   public synchronized boolean hasUnreadNews() {
      return this.hasUnreadNews;
   }

   public synchronized void resumeTasks() {
      if (this.isPaused) {
         this.isPaused = false;
         this.cancelAllFutures();
         this.notificationFlags.put(УЯ.PENDING_INVITE, false);
         this.pingFuture = this.executor.scheduleAtFixedRate(this.pingTask, 0L, 10L, TimeUnit.SECONDS);
         this.notificationFlags.put(УЯ.TRIAL_AVAILABLE, false);
         this.trialFuture = this.executor.scheduleAtFixedRate(this.trialCheckTask, 0L, 60L, TimeUnit.SECONDS);
         this.notificationFlags.put(УЯ.UNREAD_NEWS, false);
         this.inviteFuture = this.executor.scheduleAtFixedRate(this.inviteCheckTask, 0L, 300L, TimeUnit.SECONDS);
      }
   }

   public synchronized void unpause() {
      if (this.isPaused) {
         this.isPaused = false;
         this.cancelAllFutures();
         this.startTasks();
      }
   }

   public synchronized boolean method5143() {
      return this.hasPendingInvite;
   }

   public static void method9241() {
      LOGGER = LogManager.getLogger();
   }

   private void cancelAllFutures() {
      if (this.serverListFuture != null) {
         this.serverListFuture.cancel(false);
      }

      if (this.pingFuture != null) {
         this.pingFuture.cancel(false);
      }

      if (this.trialFuture != null) {
         this.trialFuture.cancel(false);
      }

      if (this.newsFuture != null) {
         this.newsFuture.cancel(false);
      }

      if (this.inviteFuture != null) {
         this.inviteFuture.cancel(false);
      }
   }

   public synchronized List method9369() {
      return Lists.newArrayList(this.serverList);
   }

   private synchronized void updateServerList(List var1) {
      int var2 = 0;

      for (цк var4 : this.pendingRemovals) {
         if (var1.remove(var4)) {
            var2++;
         }
      }

      if (var2 == 0) {
         this.pendingRemovals.clear();
      }

      this.serverList = var1;
   }

   public boolean getNotificationFlag(УЯ var1) {
      Boolean var2 = (Boolean)this.notificationFlags.get(var1);
      return var2 == null ? false : var2;
   }

   public void clearAllNotifications() {
      for (УЯ var2 : this.notificationFlags.keySet()) {
         this.notificationFlags.put(var2, false);
      }
   }
}
