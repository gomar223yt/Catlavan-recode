package sg;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;
import com.mojang.authlib.properties.Property;
import java.util.List;

public class у西 implements Вя {
   List players = Lists.newArrayList();
   ЬС action;

   public у西() {
   }

   public у西(ЬС var1, ГЕ... var2) {
      this.action = var1;

      for (ГЕ var6 : var2) {
         this.players.add(new йи(this, var6.getGameProfile(), var6.ping, var6.interactionManager.getGameType(), var6.getTabListDisplayName()));
      }
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).add("action", this.action).add("entries", this.players).toString();
   }

   public void processPacket(8_ var1) {
      var1.handlePlayerListItem(this);
   }

   public ЬС getAction() {
      return this.action;
   }

   public у西(ЬС var1, Iterable var2) {
      this.action = var1;

      for (ГЕ var4 : var2) {
         this.players.add(new йи(this, var4.getGameProfile(), var4.ping, var4.interactionManager.getGameType(), var4.getTabListDisplayName()));
      }
   }

   @Override
   public void readPacketData(6д param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
      //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: ldc sg/ЬС
      // 004: invokevirtual sg/6д.readEnumValue (Ljava/lang/Class;)Ljava/lang/Enum;
      // 007: checkcast sg/ЬС
      // 00a: putfield sg/у西.action Lsg/ЬС;
      // 00d: aload 1
      // 00e: invokevirtual sg/6д.readVarInt ()I
      // 011: istore 2
      // 012: bipush 0
      // 013: istore 3
      // 014: iload 3
      // 015: iload 2
      // 016: if_icmpge 174
      // 019: aconst_null
      // 01a: astore 4
      // 01c: bipush 0
      // 01d: istore 5
      // 01f: aconst_null
      // 020: astore 6
      // 022: aconst_null
      // 023: astore 7
      // 025: getstatic sg/Вн.$SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action [I
      // 028: aload 0
      // 029: getfield sg/у西.action Lsg/ЬС;
      // 02c: invokevirtual sg/ЬС.ordinal ()I
      // 02f: iaload
      // 030: tableswitch 292 1 5 36 187 216 242 275
      // 054: new com/mojang/authlib/GameProfile
      // 057: dup
      // 058: aload 1
      // 059: invokevirtual sg/6д.readUniqueId ()Ljava/util/UUID;
      // 05c: aload 1
      // 05d: bipush 16
      // 05f: invokevirtual sg/6д.readString (I)Ljava/lang/String;
      // 062: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 065: astore 4
      // 067: aload 1
      // 068: invokevirtual sg/6д.readVarInt ()I
      // 06b: istore 8
      // 06d: bipush 0
      // 06e: istore 9
      // 070: iload 9
      // 072: iload 8
      // 074: if_icmpge 0cc
      // 077: aload 1
      // 078: sipush 32767
      // 07b: invokevirtual sg/6д.readString (I)Ljava/lang/String;
      // 07e: astore 10
      // 080: aload 1
      // 081: sipush 32767
      // 084: invokevirtual sg/6д.readString (I)Ljava/lang/String;
      // 087: astore 11
      // 089: aload 1
      // 08a: invokevirtual sg/6д.readBoolean ()Z
      // 08d: ifeq 0b0
      // 090: aload 4
      // 092: invokevirtual com/mojang/authlib/GameProfile.getProperties ()Lcom/mojang/authlib/properties/PropertyMap;
      // 095: aload 10
      // 097: new com/mojang/authlib/properties/Property
      // 09a: dup
      // 09b: aload 10
      // 09d: aload 11
      // 09f: aload 1
      // 0a0: sipush 32767
      // 0a3: invokevirtual sg/6д.readString (I)Ljava/lang/String;
      // 0a6: invokespecial com/mojang/authlib/properties/Property.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 0a9: invokevirtual com/mojang/authlib/properties/PropertyMap.put (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0ac: pop
      // 0ad: goto 0c6
      // 0b0: aload 4
      // 0b2: invokevirtual com/mojang/authlib/GameProfile.getProperties ()Lcom/mojang/authlib/properties/PropertyMap;
      // 0b5: aload 10
      // 0b7: new com/mojang/authlib/properties/Property
      // 0ba: dup
      // 0bb: aload 10
      // 0bd: aload 11
      // 0bf: invokespecial com/mojang/authlib/properties/Property.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0c2: invokevirtual com/mojang/authlib/properties/PropertyMap.put (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0c5: pop
      // 0c6: iinc 9 1
      // 0c9: goto 070
      // 0cc: aload 1
      // 0cd: invokevirtual sg/6д.readVarInt ()I
      // 0d0: invokestatic sg/ТШ.getByID (I)Lsg/ТШ;
      // 0d3: astore 6
      // 0d5: aload 1
      // 0d6: invokevirtual sg/6д.readVarInt ()I
      // 0d9: istore 5
      // 0db: aload 1
      // 0dc: invokevirtual sg/6д.readBoolean ()Z
      // 0df: ifeq 154
      // 0e2: aload 1
      // 0e3: invokevirtual sg/6д.readTextComponent ()Lsg/щЖ;
      // 0e6: astore 7
      // 0e8: goto 154
      // 0eb: new com/mojang/authlib/GameProfile
      // 0ee: dup
      // 0ef: aload 1
      // 0f0: invokevirtual sg/6д.readUniqueId ()Ljava/util/UUID;
      // 0f3: aconst_null
      // 0f4: checkcast java/lang/String
      // 0f7: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 0fa: astore 4
      // 0fc: aload 1
      // 0fd: invokevirtual sg/6д.readVarInt ()I
      // 100: invokestatic sg/ТШ.getByID (I)Lsg/ТШ;
      // 103: astore 6
      // 105: goto 154
      // 108: new com/mojang/authlib/GameProfile
      // 10b: dup
      // 10c: aload 1
      // 10d: invokevirtual sg/6д.readUniqueId ()Ljava/util/UUID;
      // 110: aconst_null
      // 111: checkcast java/lang/String
      // 114: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 117: astore 4
      // 119: aload 1
      // 11a: invokevirtual sg/6д.readVarInt ()I
      // 11d: istore 5
      // 11f: goto 154
      // 122: new com/mojang/authlib/GameProfile
      // 125: dup
      // 126: aload 1
      // 127: invokevirtual sg/6д.readUniqueId ()Ljava/util/UUID;
      // 12a: aconst_null
      // 12b: checkcast java/lang/String
      // 12e: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 131: astore 4
      // 133: aload 1
      // 134: invokevirtual sg/6д.readBoolean ()Z
      // 137: ifeq 154
      // 13a: aload 1
      // 13b: invokevirtual sg/6д.readTextComponent ()Lsg/щЖ;
      // 13e: astore 7
      // 140: goto 154
      // 143: new com/mojang/authlib/GameProfile
      // 146: dup
      // 147: aload 1
      // 148: invokevirtual sg/6д.readUniqueId ()Ljava/util/UUID;
      // 14b: aconst_null
      // 14c: checkcast java/lang/String
      // 14f: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 152: astore 4
      // 154: aload 0
      // 155: getfield sg/у西.players Ljava/util/List;
      // 158: new sg/йи
      // 15b: dup
      // 15c: aload 0
      // 15d: aload 4
      // 15f: iload 5
      // 161: aload 6
      // 163: aload 7
      // 165: invokespecial sg/йи.<init> (Lsg/у西;Lcom/mojang/authlib/GameProfile;ILsg/ТШ;Lsg/щЖ;)V
      // 168: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 16d: pop
      // 16e: iinc 3 1
      // 171: goto 014
      // 174: return
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void writePacketData(6д var1) {
      var1.writeEnumValue(this.action);
      var1.writeVarInt(this.players.size());

      for (йи var3 : this.players) {
         switch (Вн.$SwitchMap$net$minecraft$network$play$server$SPlayerListItemPacket$Action[this.action.ordinal()]) {
            case 1:
               var1.writeUniqueId(var3.getProfile().getId());
               var1.writeString(var3.getProfile().getName());
               var1.writeVarInt(var3.getProfile().getProperties().size());

               for (Property var5 : var3.getProfile().getProperties().values()) {
                  var1.writeString(var5.getName());
                  var1.writeString(var5.getValue());
                  if (var5.hasSignature()) {
                     var1.writeBoolean(true);
                     var1.writeString(var5.getSignature());
                  } else {
                     var1.writeBoolean(false);
                  }
               }

               var1.writeVarInt(var3.getGameMode().getID());
               var1.writeVarInt(var3.getPing());
               if (var3.getDisplayName() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.writeTextComponent(var3.getDisplayName());
               }
               break;
            case 2:
               var1.writeUniqueId(var3.getProfile().getId());
               var1.writeVarInt(var3.getGameMode().getID());
               break;
            case 3:
               var1.writeUniqueId(var3.getProfile().getId());
               var1.writeVarInt(var3.getPing());
               break;
            case 4:
               var1.writeUniqueId(var3.getProfile().getId());
               if (var3.getDisplayName() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.writeTextComponent(var3.getDisplayName());
               }
               break;
            case 5:
               var1.writeUniqueId(var3.getProfile().getId());
         }
      }
   }

   public List getEntries() {
      return this.players;
   }
}
