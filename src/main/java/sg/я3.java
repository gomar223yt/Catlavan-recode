package sg;

import java.util.List;
import java.util.Random;

public class я3 extends ЙЭ implements 1р {
   int sectionCount;
   йщ CAVE_AIR;
   boolean hasSpiders;
   boolean spawnerPlaced;
   boolean hasRails;
   сЮ boundingBox;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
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
      // 000: aload 0
      // 001: aload 1
      // 002: aload 5
      // 004: invokevirtual sg/я3.isLiquidInStructureBoundingBox (Lsg/O0;Lsg/сЮ;)Z
      // 007: ifeq 00c
      // 00a: bipush 0
      // 00b: ireturn
      // 00c: bipush 0
      // 00d: istore 8
      // 00f: bipush 2
      // 010: istore 9
      // 012: bipush 0
      // 013: istore 10
      // 015: bipush 2
      // 016: istore 11
      // 018: aload 0
      // 019: getfield sg/я3.sectionCount I
      // 01c: bipush 5
      // 01d: imul
      // 01e: bipush 1
      // 01f: isub
      // 020: istore 12
      // 022: aload 0
      // 023: invokevirtual sg/я3.getPlanksBlock ()Lsg/йщ;
      // 026: astore 13
      // 028: aload 0
      // 029: aload 1
      // 02a: aload 5
      // 02c: bipush 0
      // 02d: bipush 0
      // 02e: bipush 0
      // 02f: bipush 2
      // 030: bipush 1
      // 031: iload 12
      // 033: getstatic sg/я3.CAVE_AIR Lsg/йщ;
      // 036: getstatic sg/я3.CAVE_AIR Lsg/йщ;
      // 039: bipush 0
      // 03a: invokevirtual sg/я3.fillWithBlocks (Lsg/Яу;Lsg/сЮ;IIIIIILsg/йщ;Lsg/йщ;Z)V
      // 03d: aload 0
      // 03e: aload 1
      // 03f: aload 5
      // 041: aload 4
      // 043: ldc 0.8
      // 045: bipush 0
      // 046: bipush 2
      // 047: bipush 0
      // 048: bipush 2
      // 049: bipush 2
      // 04a: iload 12
      // 04c: getstatic sg/я3.CAVE_AIR Lsg/йщ;
      // 04f: getstatic sg/я3.CAVE_AIR Lsg/йщ;
      // 052: bipush 0
      // 053: bipush 0
      // 054: invokevirtual sg/я3.generateMaybeBox (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIIIIIILsg/йщ;Lsg/йщ;ZZ)V
      // 057: aload 0
      // 058: getfield sg/я3.hasSpiders Z
      // 05b: ifeq 07b
      // 05e: aload 0
      // 05f: aload 1
      // 060: aload 5
      // 062: aload 4
      // 064: ldc 0.6
      // 066: bipush 0
      // 067: bipush 0
      // 068: bipush 0
      // 069: bipush 2
      // 06a: bipush 1
      // 06b: iload 12
      // 06d: getstatic sg/Рщ.COBWEB Lsg/Лм;
      // 070: invokevirtual sg/Лм.getDefaultState ()Lsg/йщ;
      // 073: getstatic sg/я3.CAVE_AIR Lsg/йщ;
      // 076: bipush 0
      // 077: bipush 1
      // 078: invokevirtual sg/я3.generateMaybeBox (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIIIIIILsg/йщ;Lsg/йщ;ZZ)V
      // 07b: bipush 0
      // 07c: istore 14
      // 07e: iload 14
      // 080: aload 0
      // 081: getfield sg/я3.sectionCount I
      // 084: if_icmpge 1f6
      // 087: bipush 2
      // 088: iload 14
      // 08a: bipush 5
      // 08b: imul
      // 08c: iadd
      // 08d: istore 15
      // 08f: aload 0
      // 090: aload 1
      // 091: aload 5
      // 093: bipush 0
      // 094: bipush 0
      // 095: iload 15
      // 097: bipush 2
      // 098: bipush 2
      // 099: aload 4
      // 09b: invokevirtual sg/я3.placeSupport (Lsg/Яу;Lsg/сЮ;IIIIILjava/util/Random;)V
      // 09e: aload 0
      // 09f: aload 1
      // 0a0: aload 5
      // 0a2: aload 4
      // 0a4: ldc 0.1
      // 0a6: bipush 0
      // 0a7: bipush 2
      // 0a8: iload 15
      // 0aa: bipush 1
      // 0ab: isub
      // 0ac: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 0af: aload 0
      // 0b0: aload 1
      // 0b1: aload 5
      // 0b3: aload 4
      // 0b5: ldc 0.1
      // 0b7: bipush 2
      // 0b8: bipush 2
      // 0b9: iload 15
      // 0bb: bipush 1
      // 0bc: isub
      // 0bd: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 0c0: aload 0
      // 0c1: aload 1
      // 0c2: aload 5
      // 0c4: aload 4
      // 0c6: ldc 0.1
      // 0c8: bipush 0
      // 0c9: bipush 2
      // 0ca: iload 15
      // 0cc: bipush 1
      // 0cd: iadd
      // 0ce: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 0d1: aload 0
      // 0d2: aload 1
      // 0d3: aload 5
      // 0d5: aload 4
      // 0d7: ldc 0.1
      // 0d9: bipush 2
      // 0da: bipush 2
      // 0db: iload 15
      // 0dd: bipush 1
      // 0de: iadd
      // 0df: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 0e2: aload 0
      // 0e3: aload 1
      // 0e4: aload 5
      // 0e6: aload 4
      // 0e8: ldc 0.05
      // 0ea: bipush 0
      // 0eb: bipush 2
      // 0ec: iload 15
      // 0ee: bipush 2
      // 0ef: isub
      // 0f0: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 0f3: aload 0
      // 0f4: aload 1
      // 0f5: aload 5
      // 0f7: aload 4
      // 0f9: ldc 0.05
      // 0fb: bipush 2
      // 0fc: bipush 2
      // 0fd: iload 15
      // 0ff: bipush 2
      // 100: isub
      // 101: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 104: aload 0
      // 105: aload 1
      // 106: aload 5
      // 108: aload 4
      // 10a: ldc 0.05
      // 10c: bipush 0
      // 10d: bipush 2
      // 10e: iload 15
      // 110: bipush 2
      // 111: iadd
      // 112: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 115: aload 0
      // 116: aload 1
      // 117: aload 5
      // 119: aload 4
      // 11b: ldc 0.05
      // 11d: bipush 2
      // 11e: bipush 2
      // 11f: iload 15
      // 121: bipush 2
      // 122: iadd
      // 123: invokevirtual sg/я3.placeCobWeb (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIII)V
      // 126: aload 4
      // 128: bipush 100
      // 12a: invokevirtual java/util/Random.nextInt (I)I
      // 12d: ifne 143
      // 130: aload 0
      // 131: aload 1
      // 132: aload 5
      // 134: aload 4
      // 136: bipush 2
      // 137: bipush 0
      // 138: iload 15
      // 13a: bipush 1
      // 13b: isub
      // 13c: getstatic sg/У2.CHESTS_ABANDONED_MINESHAFT Lsg/до;
      // 13f: invokevirtual sg/я3.generateChest (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;IIILsg/до;)Z
      // 142: pop
      // 143: aload 4
      // 145: bipush 100
      // 147: invokevirtual java/util/Random.nextInt (I)I
      // 14a: ifne 160
      // 14d: aload 0
      // 14e: aload 1
      // 14f: aload 5
      // 151: aload 4
      // 153: bipush 0
      // 154: bipush 0
      // 155: iload 15
      // 157: bipush 1
      // 158: iadd
      // 159: getstatic sg/У2.CHESTS_ABANDONED_MINESHAFT Lsg/до;
      // 15c: invokevirtual sg/я3.generateChest (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;IIILsg/до;)Z
      // 15f: pop
      // 160: aload 0
      // 161: getfield sg/я3.hasSpiders Z
      // 164: ifeq 1f0
      // 167: aload 0
      // 168: getfield sg/я3.spawnerPlaced Z
      // 16b: ifne 1f0
      // 16e: aload 0
      // 16f: bipush 0
      // 170: invokevirtual sg/я3.getYWithOffset (I)I
      // 173: istore 16
      // 175: iload 15
      // 177: bipush 1
      // 178: isub
      // 179: aload 4
      // 17b: bipush 3
      // 17c: invokevirtual java/util/Random.nextInt (I)I
      // 17f: iadd
      // 180: istore 17
      // 182: aload 0
      // 183: bipush 1
      // 184: iload 17
      // 186: invokevirtual sg/я3.getXWithOffset (II)I
      // 189: istore 18
      // 18b: aload 0
      // 18c: bipush 1
      // 18d: iload 17
      // 18f: invokevirtual sg/я3.getZWithOffset (II)I
      // 192: istore 19
      // 194: new sg/цМ
      // 197: dup
      // 198: iload 18
      // 19a: iload 16
      // 19c: iload 19
      // 19e: invokespecial sg/цМ.<init> (III)V
      // 1a1: astore 20
      // 1a3: aload 5
      // 1a5: aload 20
      // 1a7: invokevirtual sg/сЮ.isVecInside (Lsg/3й;)Z
      // 1aa: ifeq 1f0
      // 1ad: aload 0
      // 1ae: aload 1
      // 1af: bipush 1
      // 1b0: bipush 0
      // 1b1: iload 17
      // 1b3: aload 5
      // 1b5: invokevirtual sg/я3.getSkyBrightness (Lsg/да;IIILsg/сЮ;)Z
      // 1b8: ifeq 1f0
      // 1bb: aload 0
      // 1bc: bipush 1
      // 1bd: putfield sg/я3.spawnerPlaced Z
      // 1c0: aload 1
      // 1c1: aload 20
      // 1c3: getstatic sg/Рщ.SPAWNER Lsg/Лм;
      // 1c6: invokevirtual sg/Лм.getDefaultState ()Lsg/йщ;
      // 1c9: bipush 2
      // 1ca: invokeinterface sg/Яу.setBlockState (Lsg/цМ;Lsg/йщ;I)Z 4
      // 1cf: pop
      // 1d0: aload 1
      // 1d1: aload 20
      // 1d3: invokeinterface sg/Яу.getTileEntity (Lsg/цМ;)Lsg/ев; 2
      // 1d8: astore 21
      // 1da: aload 21
      // 1dc: instanceof sg/нЖ
      // 1df: ifeq 1f0
      // 1e2: aload 21
      // 1e4: checkcast sg/нЖ
      // 1e7: invokevirtual sg/нЖ.getSpawnerBaseLogic ()Lsg/Л3;
      // 1ea: getstatic sg/1Х.CAVE_SPIDER Lsg/1Х;
      // 1ed: invokevirtual sg/Л3.setEntityType (Lsg/1Х;)V
      // 1f0: iinc 14 1
      // 1f3: goto 07e
      // 1f6: bipush 0
      // 1f7: istore 14
      // 1f9: iload 14
      // 1fb: bipush 2
      // 1fc: if_icmpgt 24e
      // 1ff: bipush 0
      // 200: istore 15
      // 202: iload 15
      // 204: iload 12
      // 206: if_icmpgt 248
      // 209: bipush -1
      // 20a: istore 16
      // 20c: aload 0
      // 20d: aload 1
      // 20e: iload 14
      // 210: bipush -1
      // 211: iload 15
      // 213: aload 5
      // 215: invokevirtual sg/я3.getBlockStateFromPos (Lsg/O0;IIILsg/сЮ;)Lsg/йщ;
      // 218: astore 17
      // 21a: aload 17
      // 21c: invokevirtual sg/йщ.isAir ()Z
      // 21f: ifeq 242
      // 222: aload 0
      // 223: aload 1
      // 224: iload 14
      // 226: bipush -1
      // 227: iload 15
      // 229: aload 5
      // 22b: invokevirtual sg/я3.getSkyBrightness (Lsg/да;IIILsg/сЮ;)Z
      // 22e: ifeq 242
      // 231: bipush -1
      // 232: istore 18
      // 234: aload 0
      // 235: aload 1
      // 236: aload 13
      // 238: iload 14
      // 23a: bipush -1
      // 23b: iload 15
      // 23d: aload 5
      // 23f: invokevirtual sg/я3.setBlockState (Lsg/Яу;Lsg/йщ;IIILsg/сЮ;)V
      // 242: iinc 15 1
      // 245: goto 202
      // 248: iinc 14 1
      // 24b: goto 1f9
      // 24e: aload 0
      // 24f: getfield sg/я3.hasRails Z
      // 252: ifeq 2d9
      // 255: getstatic sg/Рщ.RAIL Lsg/Лм;
      // 258: invokevirtual sg/Лм.getDefaultState ()Lsg/йщ;
      // 25b: getstatic sg/оа.SHAPE Lsg/ЦА;
      // 25e: getstatic sg/ЯO.NORTH_SOUTH Lsg/ЯO;
      // 261: invokevirtual sg/йщ.with (Lsg/ЩФ;Ljava/lang/Comparable;)Ljava/lang/Object;
      // 264: checkcast sg/йщ
      // 267: astore 14
      // 269: bipush 0
      // 26a: istore 15
      // 26c: iload 15
      // 26e: iload 12
      // 270: if_icmpgt 2d9
      // 273: aload 0
      // 274: aload 1
      // 275: bipush 1
      // 276: bipush -1
      // 277: iload 15
      // 279: aload 5
      // 27b: invokevirtual sg/я3.getBlockStateFromPos (Lsg/O0;IIILsg/сЮ;)Lsg/йщ;
      // 27e: astore 16
      // 280: aload 16
      // 282: invokevirtual sg/йщ.isAir ()Z
      // 285: ifne 2d3
      // 288: aload 16
      // 28a: aload 1
      // 28b: new sg/цМ
      // 28e: dup
      // 28f: aload 0
      // 290: bipush 1
      // 291: iload 15
      // 293: invokevirtual sg/я3.getXWithOffset (II)I
      // 296: aload 0
      // 297: bipush -1
      // 298: invokevirtual sg/я3.getYWithOffset (I)I
      // 29b: aload 0
      // 29c: bipush 1
      // 29d: iload 15
      // 29f: invokevirtual sg/я3.getZWithOffset (II)I
      // 2a2: invokespecial sg/цМ.<init> (III)V
      // 2a5: invokevirtual sg/йщ.isOpaqueCube (Lsg/O0;Lsg/цМ;)Z
      // 2a8: ifeq 2d3
      // 2ab: aload 0
      // 2ac: aload 1
      // 2ad: bipush 1
      // 2ae: bipush 0
      // 2af: iload 15
      // 2b1: aload 5
      // 2b3: invokevirtual sg/я3.getSkyBrightness (Lsg/да;IIILsg/сЮ;)Z
      // 2b6: ifeq 2be
      // 2b9: ldc 0.7
      // 2bb: goto 2c0
      // 2be: ldc 0.9
      // 2c0: fstore 17
      // 2c2: aload 0
      // 2c3: aload 1
      // 2c4: aload 5
      // 2c6: aload 4
      // 2c8: fload 17
      // 2ca: bipush 1
      // 2cb: bipush 0
      // 2cc: iload 15
      // 2ce: aload 14
      // 2d0: invokevirtual sg/я3.randomlyPlaceBlock (Lsg/Яу;Lsg/сЮ;Ljava/util/Random;FIIILsg/йщ;)V
      // 2d3: iinc 15 1
      // 2d6: goto 26c
      // 2d9: bipush 1
      // 2da: ireturn
   }

   @Override
   protected boolean generateChest(Яу var1, сЮ var2, Random var3, int var4, int var5, int var6, до var7) {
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
      // 00: new sg/цМ
      // 03: dup
      // 04: aload 0
      // 05: iload 4
      // 07: iload 6
      // 09: invokevirtual sg/я3.getXWithOffset (II)I
      // 0c: aload 0
      // 0d: iload 5
      // 0f: invokevirtual sg/я3.getYWithOffset (I)I
      // 12: aload 0
      // 13: iload 4
      // 15: iload 6
      // 17: invokevirtual sg/я3.getZWithOffset (II)I
      // 1a: invokespecial sg/цМ.<init> (III)V
      // 1d: astore 8
      // 1f: aload 2
      // 20: aload 8
      // 22: invokevirtual sg/сЮ.isVecInside (Lsg/3й;)Z
      // 25: ifeq b9
      // 28: aload 1
      // 29: aload 8
      // 2b: invokeinterface sg/Яу.getBlockState (Lsg/цМ;)Lsg/йщ; 2
      // 30: invokevirtual sg/йщ.isAir ()Z
      // 33: ifeq b9
      // 36: aload 1
      // 37: aload 8
      // 39: invokevirtual sg/цМ.down ()Lsg/цМ;
      // 3c: invokeinterface sg/Яу.getBlockState (Lsg/цМ;)Lsg/йщ; 2
      // 41: invokevirtual sg/йщ.isAir ()Z
      // 44: ifne b9
      // 47: getstatic sg/Рщ.RAIL Lsg/Лм;
      // 4a: invokevirtual sg/Лм.getDefaultState ()Lsg/йщ;
      // 4d: getstatic sg/оа.SHAPE Lsg/ЦА;
      // 50: aload 3
      // 51: invokevirtual java/util/Random.nextBoolean ()Z
      // 54: ifeq 5d
      // 57: getstatic sg/ЯO.NORTH_SOUTH Lsg/ЯO;
      // 5a: goto 60
      // 5d: getstatic sg/ЯO.EAST_WEST Lsg/ЯO;
      // 60: invokevirtual sg/йщ.with (Lsg/ЩФ;Ljava/lang/Comparable;)Ljava/lang/Object;
      // 63: checkcast sg/йщ
      // 66: astore 9
      // 68: aload 0
      // 69: aload 1
      // 6a: aload 9
      // 6c: iload 4
      // 6e: iload 5
      // 70: iload 6
      // 72: aload 2
      // 73: invokevirtual sg/я3.setBlockState (Lsg/Яу;Lsg/йщ;IIILsg/сЮ;)V
      // 76: new sg/хВ
      // 79: dup
      // 7a: aload 1
      // 7b: invokeinterface sg/Яу.getWorld ()Lsg/Oм; 1
      // 80: aload 8
      // 82: invokevirtual sg/цМ.getX ()I
      // 85: i2d
      // 86: ldc2_w 0.5
      // 89: dadd
      // 8a: aload 8
      // 8c: invokevirtual sg/цМ.getY ()I
      // 8f: i2d
      // 90: ldc2_w 0.5
      // 93: dadd
      // 94: aload 8
      // 96: invokevirtual sg/цМ.getZ ()I
      // 99: i2d
      // 9a: ldc2_w 0.5
      // 9d: dadd
      // 9e: invokespecial sg/хВ.<init> (Lsg/Вг;DDD)V
      // a1: astore 10
      // a3: aload 10
      // a5: aload 7
      // a7: aload 3
      // a8: invokevirtual java/util/Random.nextLong ()J
      // ab: invokevirtual sg/хВ.setLootTable (Lsg/до;J)V
      // ae: aload 1
      // af: aload 10
      // b1: invokeinterface sg/Яу.addEntity (Lsg/ЪЮ;)Z 2
      // b6: pop
      // b7: bipush 1
      // b8: ireturn
      // b9: bipush 0
      // ba: ireturn
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      int var4 = this.getComponentType();
      int var5 = var3.nextInt(4);
      弟l var6 = this.getCoordBaseMode();
      if (var6 != null) {
         switch (цЛ.$SwitchMap$net$minecraft$util$Direction[var6.ordinal()]) {
            case 1:
            default:
               if (var5 <= 1) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ - 1, var6, var4
                  );
               } else if (var5 == 2) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ, 弟l.WEST, var4
                  );
               } else {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ, 弟l.EAST, var4
                  );
               }
               break;
            case 2:
               if (var5 <= 1) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.maxZ + 1, var6, var4
                  );
               } else if (var5 == 2) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.maxZ - 3, 弟l.WEST, var4
                  );
               } else {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.maxZ - 3, 弟l.EAST, var4
                  );
               }
               break;
            case 3:
               if (var5 <= 1) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ, var6, var4
                  );
               } else if (var5 == 2) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ - 1, 弟l.NORTH, var4
                  );
               } else {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.maxZ + 1, 弟l.SOUTH, var4
                  );
               }
               break;
            case 4:
               if (var5 <= 1) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ, var6, var4
                  );
               } else if (var5 == 2) {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.maxX - 3, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.minZ - 1, 弟l.NORTH, var4
                  );
               } else {
                  Зч.generateAndAddPiece(
                     var1, var2, var3, this.boundingBox.maxX - 3, this.boundingBox.minY - 1 + var3.nextInt(3), this.boundingBox.maxZ + 1, 弟l.SOUTH, var4
                  );
               }
         }
      }

      if (var4 < 8) {
         if (var6 != 弟l.NORTH && var6 != 弟l.SOUTH) {
            for (int var9 = this.boundingBox.minX + 3; var9 + 3 <= this.boundingBox.maxX; var9 += 5) {
               int var10 = var3.nextInt(5);
               if (var10 == 0) {
                  Зч.generateAndAddPiece(var1, var2, var3, var9, this.boundingBox.minY, this.boundingBox.minZ - 1, 弟l.NORTH, var4 + 1);
               } else if (var10 == 1) {
                  Зч.generateAndAddPiece(var1, var2, var3, var9, this.boundingBox.minY, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4 + 1);
               }
            }
         } else {
            for (int var7 = this.boundingBox.minZ + 3; var7 + 3 <= this.boundingBox.maxZ; var7 += 5) {
               int var8 = var3.nextInt(5);
               if (var8 == 0) {
                  Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY, var7, 弟l.WEST, var4 + 1);
               } else if (var8 == 1) {
                  Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY, var7, 弟l.EAST, var4 + 1);
               }
            }
         }
      }
   }

   private void placeSupport(Яу var1, сЮ var2, int var3, int var4, int var5, int var6, int var7, Random var8) {
      if (this.isSupportingBox(var1, var2, var3, var7, var6, var5)) {
         йщ var9 = this.getPlanksBlock();
         йщ var10 = this.getFenceBlock();
         this.fillWithBlocks(var1, var2, var3, var4, var5, var3, var6 - 1, var5, (йщ)var10.with(ХХ.WEST, Boolean.valueOf(true)), CAVE_AIR, false);
         this.fillWithBlocks(var1, var2, var7, var4, var5, var7, var6 - 1, var5, (йщ)var10.with(ХХ.EAST, Boolean.valueOf(true)), CAVE_AIR, false);
         if (var8.nextInt(4) == 0) {
            this.fillWithBlocks(var1, var2, var3, var6, var5, var3, var6, var5, var9, CAVE_AIR, false);
            this.fillWithBlocks(var1, var2, var7, var6, var5, var7, var6, var5, var9, CAVE_AIR, false);
         } else {
            this.fillWithBlocks(var1, var2, var3, var6, var5, var7, var6, var5, var9, CAVE_AIR, false);
            this.randomlyPlaceBlock(var1, var2, var8, 0.05F, var3 + 1, var6, var5 - 1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.NORTH));
            this.randomlyPlaceBlock(var1, var2, var8, 0.05F, var3 + 1, var6, var5 + 1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.SOUTH));
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static сЮ findCorridorSize(List var0, Random var1, int var2, int var3, int var4, 弟l var5) {
      сЮ var6 = new сЮ(var2, var3, var4, var2, var3 + 3 - 1, var4);

      int var7;
      for (var7 = var1.nextInt(3) + 2; var7 > 0; var7--) {
         int var8 = var7 * 5;
         switch (цЛ.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
            case 1:
            default:
               var6.maxX = var2 + 3 - 1;
               var6.minZ = var4 - (var8 - 1);
               break;
            case 2:
               var6.maxX = var2 + 3 - 1;
               var6.maxZ = var4 + var8 - 1;
               break;
            case 3:
               var6.minX = var2 - (var8 - 1);
               var6.maxZ = var4 + 3 - 1;
               break;
            case 4:
               var6.maxX = var2 + var8 - 1;
               var6.maxZ = var4 + 3 - 1;
         }

         if (ыц.findIntersecting(var0, var6) == null) {
            break;
         }
      }

      return var7 > 0 ? var6 : null;
   }

   public я3(ЗД var1, ЛЛ var2) {
      super(1р.MSCORRIDOR, var2);
      this.hasRails = var2.getBoolean("hr");
      this.hasSpiders = var2.getBoolean("sc");
      this.spawnerPlaced = var2.getBoolean("hps");
      this.sectionCount = var2.getInt("Num");
   }

   public я3(int var1, Random var2, сЮ var3, 弟l var4, Жы var5) {
      super(1р.MSCORRIDOR, var1, var5);
      this.setCoordBaseMode(var4);
      this.boundingBox = var3;
      this.hasRails = var2.nextInt(3) == 0;
      this.hasSpiders = !this.hasRails && var2.nextInt(23) == 0;
      if (this.getCoordBaseMode().getAxis() == 弟l$ы.Z) {
         this.sectionCount = var3.getZSize() / 5;
      } else {
         this.sectionCount = var3.getXSize() / 5;
      }
   }

   private void placeCobWeb(Яу var1, сЮ var2, Random var3, float var4, int var5, int var6, int var7) {
      if (this.getSkyBrightness(var1, var5, var6, var7, var2)) {
         this.randomlyPlaceBlock(var1, var2, var3, var4, var5, var6, var7, Рщ.COBWEB.getDefaultState());
      }
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("hr", this.hasRails);
      var1.putBoolean("sc", this.hasSpiders);
      var1.putBoolean("hps", this.spawnerPlaced);
      var1.putInt("Num", this.sectionCount);
   }
}
