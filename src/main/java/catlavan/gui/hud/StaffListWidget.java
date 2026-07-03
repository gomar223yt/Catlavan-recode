package catlavan.gui.hud;

import catlavan.font.FontManager;
import catlavan.gui.clickgui.ScrollPositionHelper;
import catlavan.module.combat.TargetComparator;
import catlavan.render.MatrixStack;
import catlavan.render.RenderUtil;
import catlavan.render.ScissorUtil;
import catlavan.social.PlayerStatusPredicate;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import catlavan.util.UiScaleUtil;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Pattern;
import sg.Oо;
import sg.ЙЗ;
import sg.а6;
import sg.аЖ;
import sg.жм;
import sg.рЗ;
import sg.щЖ;
import sg.ъА;
import sg.ъЬ;
import sg.ях;
import sg.西ж;

public class StaffListWidget extends ScrollPositionHelper implements McContextHolder {
   String STRIP_SPACE;
   String STRIP_SPACE2;
   String STRIP_SPACE3;
   String NULL_STRING;
   String STRIP_SPACE4;
   ObjectArrayList playerEntries = new ObjectArrayList();
   static String NAME_PATTERN = "^\\w{3,16}$";
   Pattern namePattern = Pattern.compile(NAME_PATTERN);
   static String STAFF_PATTERN = ".*(s?upp|mod|der|adm|help|wne|\\u043c\\u043e\\u0434|\\u0445\\u0435\\u043b\\u043f|\\u043f\\u043e\\u043c\\u043e|\\u0430\\u0434\\u043c|\\u0432\\u043b\\u0430\\u0434\\u0435|\\u043e\\u0442\\u0440\\u0438|\\u0442\\u0430\\u0444|taf|curat|\\u043a\\u0443\\u0440\\u0430\\u0442\\u043e|dev|\\u0440\\u0430\\u0437|\\u0441\\u0430\\u043f\\u043f|yt|\\u044e\\u0442\\u0443\\u0431|\\u0441\\u0442\\u0430\\u0436\\u0435\\u0440|\\u0441\\u043e\\u0442\\u0440\\u0443\\u0434\\u043d\\u0438\\u043a).*";
   Pattern field_attern = Pattern.compile(STAFF_PATTERN);
   static 西ж mc;
   DraggableHudElement widgetBounds;
   static float WIDGET_X = 22.0F;
   static float WIDGET_Y = 3.0F;
   static float WIDGET_HEIGHT = 13.0F;
   static float WIDGET_WIDTH = 31.0F;
   static float DEFAULT_WIDTH = 95.0F;
   String LABEL_SPEC;
   String LABEL_GM3;
   String LABEL_ACTIVE;
   String LABEL_NEAR;
   double ENTRY_EXTRA_WIDTH;
   double ENTRY_HEIGHT;
   static float BG_X_OFFSET = 22.0F;
   static float BG_Y_OFFSET = 3.0F;
   static float BG_HEIGHT_OFFSET = 31.0F;
   static float BG_CORNER_RADIUS = 13.0F;
   static float BG_INNER_X_OFFSET = 0.5F;
   static float BG_INNER_Y_OFFSET = 0.5F;
   static float BG_INNER_CORNER = 3.0F;
   static float BG_INNER_HEIGHT = 8.0F;
   static float BG_INNER2_Y_OFFSET = 3.0F;
   static float BG_INNER2_HEIGHT = 8.0F;
   static float TITLE_BAR_X_OFFSET = 0.5F;
   static float TITLE_BAR_Y_OFFSET = 0.5F;
   static float TITLE_BAR_HEIGHT = 23.0F;
   static float TITLE_BAR_RADIUS = 8.0F;
   static float CONTENT_Y_OFFSET = 22.0F;
   static float TITLE_BG_ALPHA = 8.0F;
   static String TITLE_TEXT = "Staffs";
   static float TITLE_X_PADDING = 8.0F;
   static float TITLE_Y_PADDING = 10.5F;
   static String COUNT_SUFFIX = "c";
   static float COUNT_X_OFFSET = 16.5F;
   static float COUNT_Y_OFFSET = 10.5F;
   static float CONTENT_START_Y = 3.0F;
   float ENTRY_PADDING_X;
   float ENTRY_PADDING_Y;
   double ALPHA_SCALE;
   String ROW_LABEL_SPEC;
   String ROW_LABEL_GM3;
   String ROW_LABEL_ACTIVE;
   String ROW_LABEL_NEAR;
   float NAME_X_OFFSET;
   double NAME_X_LERP_SCALE;
   float PREFIX_X_OFFSET;
   double PREFIX_X_LERP_SCALE;
   float LABEL_X_OFFSET;
   double LABEL_X_LERP_SCALE;
   double LABEL_X_MARGIN;
   double ROW_HEIGHT_SCALE;
   static float BOTTOM_PADDING = 3.0F;
   int fullWidthCharStart;
   int fullWidthCharEnd;
   int fullWidthCharOffset;

   private аЖ buildFilteredText(PlayerStatusPredicate var1) {
      аЖ var2 = new аЖ("");
      if (Oо.е(var1.в.getString().replace(STRIP_SPACE, "")) != null) {
         var2.append(Oо.е(var1.в.getString().replace(STRIP_SPACE2, "")));
         return var2;
      } else {
         for (щЖ var4 : var1.в.getSiblings()) {
            if (!Oо.с(var4.getString().replace(STRIP_SPACE3, "")).contains(NULL_STRING)) {
               var2.append(new аЖ(Oо.с(var4.getString().replace(STRIP_SPACE4, ""))).setStyle(var4.getStyle()));
            } else {
               var2.append(new аЖ(var4.getString()).setStyle(var4.getStyle()));
            }
         }

         return var2;
      }
   }

   public StaffListWidget(DraggableHudElement var1) {
      super(var1);
   }

   private void updatePlayerList() {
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
      // 000: getstatic catlavan/gui/hud/StaffListWidget.mc Lsg/西ж;
      // 003: getfield sg/西ж.world Lsg/Э诶;
      // 006: ifnull 012
      // 009: getstatic catlavan/gui/hud/StaffListWidget.mc Lsg/西ж;
      // 00c: invokevirtual sg/西ж.getConnection ()Lsg/Нг;
      // 00f: ifnonnull 01a
      // 012: aload 0
      // 013: getfield catlavan/gui/hud/StaffListWidget.playerEntries Lit/unimi/dsi/fastutil/objects/ObjectArrayList;
      // 016: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.clear ()V
      // 019: return
      // 01a: aload 0
      // 01b: getfield catlavan/gui/hud/StaffListWidget.playerEntries Lit/unimi/dsi/fastutil/objects/ObjectArrayList;
      // 01e: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectListIterator;
      // 021: astore 1
      // 022: aload 1
      // 023: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 028: ifeq 03d
      // 02b: aload 1
      // 02c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 031: checkcast catlavan/social/PlayerStatusPredicate
      // 034: astore 2
      // 035: aload 2
      // 036: bipush 0
      // 037: putfield catlavan/social/PlayerStatusPredicate.йБ Z
      // 03a: goto 022
      // 03d: new it/unimi/dsi/fastutil/objects/ObjectArraySet
      // 040: dup
      // 041: invokespecial it/unimi/dsi/fastutil/objects/ObjectArraySet.<init> ()V
      // 044: astore 1
      // 045: new it/unimi/dsi/fastutil/objects/ObjectArrayList
      // 048: dup
      // 049: invokespecial it/unimi/dsi/fastutil/objects/ObjectArrayList.<init> ()V
      // 04c: astore 2
      // 04d: getstatic catlavan/gui/hud/StaffListWidget.mc Lsg/西ж;
      // 050: getfield sg/西ж.world Lsg/Э诶;
      // 053: invokevirtual sg/Э诶.getScoreboard ()Lsg/ЯЕ;
      // 056: invokevirtual sg/ЯЕ.getTeams ()Ljava/util/Collection;
      // 059: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 05e: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, sg/ъА.getName ()Ljava/lang/String;, (Lsg/а6;)Ljava/lang/String; ]
      // 063: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // 066: invokeinterface java/util/stream/Stream.sorted (Ljava/util/Comparator;)Ljava/util/stream/Stream; 2
      // 06b: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 070: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 075: astore 3
      // 076: aload 3
      // 077: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07c: ifeq 22f
      // 07f: aload 3
      // 080: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 085: checkcast sg/а6
      // 088: astore 4
      // 08a: aload 4
      // 08c: invokevirtual sg/а6.getMembershipCollection ()Ljava/util/Collection;
      // 08f: invokeinterface java/util/Collection.toString ()Ljava/lang/String; 1
      // 094: astore 5
      // 096: aload 5
      // 098: bipush 1
      // 099: aload 5
      // 09b: invokevirtual java/lang/String.length ()I
      // 09e: bipush 1
      // 09f: isub
      // 0a0: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0a3: astore 5
      // 0a5: aload 0
      // 0a6: getfield catlavan/gui/hud/StaffListWidget.namePattern Ljava/util/regex/Pattern;
      // 0a9: aload 5
      // 0ab: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 0ae: invokevirtual java/util/regex/Matcher.matches ()Z
      // 0b1: ifne 0b7
      // 0b4: goto 076
      // 0b7: aload 1
      // 0b8: aload 5
      // 0ba: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArraySet.contains (Ljava/lang/Object;)Z
      // 0bd: ifeq 0c3
      // 0c0: goto 076
      // 0c3: bipush 0
      // 0c4: istore 6
      // 0c6: bipush 0
      // 0c7: istore 7
      // 0c9: aload 0
      // 0ca: getfield catlavan/gui/hud/StaffListWidget.field_attern Ljava/util/regex/Pattern;
      // 0cd: aload 0
      // 0ce: aload 4
      // 0d0: invokevirtual sg/а6.getPrefix ()Lsg/щЖ;
      // 0d3: invokeinterface sg/щЖ.getString ()Ljava/lang/String; 1
      // 0d8: getstatic java/util/Locale.ROOT Ljava/util/Locale;
      // 0db: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 0de: invokevirtual catlavan/gui/hud/StaffListWidget.normalizeFullWidth (Ljava/lang/String;)Ljava/lang/String;
      // 0e1: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 0e4: invokevirtual java/util/regex/Matcher.matches ()Z
      // 0e7: ifne 0f5
      // 0ea: getstatic catlavan/util/BiConsumerImpl.й Lcatlavan/social/StaffListCommand;
      // 0ed: aload 5
      // 0ef: invokevirtual catlavan/social/StaffListCommand.contains (Ljava/lang/String;)Z
      // 0f2: ifeq 0f8
      // 0f5: bipush 1
      // 0f6: istore 6
      // 0f8: iload 6
      // 0fa: ifne 143
      // 0fd: bipush 1
      // 0fe: istore 7
      // 100: getstatic catlavan/gui/hud/StaffListWidget.mc Lsg/西ж;
      // 103: invokevirtual sg/西ж.getConnection ()Lsg/Нг;
      // 106: invokevirtual sg/Нг.getPlayerInfoMap ()Ljava/util/Collection;
      // 109: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 10e: astore 8
      // 110: aload 8
      // 112: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 117: ifeq 13f
      // 11a: aload 8
      // 11c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 121: checkcast sg/ЙЗ
      // 124: astore 9
      // 126: aload 9
      // 128: invokevirtual sg/ЙЗ.getGameProfile ()Lcom/mojang/authlib/GameProfile;
      // 12b: invokevirtual com/mojang/authlib/GameProfile.getName ()Ljava/lang/String;
      // 12e: aload 5
      // 130: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 133: ifeq 13c
      // 136: bipush 0
      // 137: istore 7
      // 139: goto 13f
      // 13c: goto 110
      // 13f: iload 7
      // 141: istore 6
      // 143: iload 6
      // 145: ifeq 22c
      // 148: aconst_null
      // 149: astore 8
      // 14b: aload 0
      // 14c: getfield catlavan/gui/hud/StaffListWidget.playerEntries Lit/unimi/dsi/fastutil/objects/ObjectArrayList;
      // 14f: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectListIterator;
      // 152: astore 9
      // 154: aload 9
      // 156: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 15b: ifeq 181
      // 15e: aload 9
      // 160: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 165: checkcast catlavan/social/PlayerStatusPredicate
      // 168: astore 10
      // 16a: aload 10
      // 16c: getfield catlavan/social/PlayerStatusPredicate.ю必 Ljava/lang/String;
      // 16f: aload 5
      // 171: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 174: ifeq 17e
      // 177: aload 10
      // 179: astore 8
      // 17b: goto 181
      // 17e: goto 154
      // 181: aload 8
      // 183: ifnull 1ce
      // 186: aload 8
      // 188: bipush 1
      // 189: putfield catlavan/social/PlayerStatusPredicate.йБ Z
      // 18c: aload 8
      // 18e: invokevirtual catlavan/social/PlayerStatusPredicate.refreshStatus ()V
      // 191: iload 7
      // 193: ifeq 225
      // 196: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 199: getstatic sg/ж诶.RED Lsg/ж诶;
      // 19c: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 19f: invokedynamic makeConcatWithConstants (Lsg/ж诶;Lsg/ж诶;Lsg/ж诶;)Ljava/lang/String; bsm=S5iauy/Xe8.фl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: invokestatic sg/щЖ.getTextComponentOrEmpty (Ljava/lang/String;)Lsg/щЖ;
      // 1a7: checkcast sg/рЗ
      // 1aa: astore 9
      // 1ac: aload 9
      // 1ae: aload 4
      // 1b0: invokevirtual sg/а6.getPrefix ()Lsg/щЖ;
      // 1b3: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 1b8: pop
      // 1b9: aload 9
      // 1bb: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 1be: aload 5
      // 1c0: invokedynamic makeConcatWithConstants (Lsg/ж诶;Ljava/lang/String;)Ljava/lang/String; bsm=S5iauy/Xe8.ф必 (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: invokeinterface sg/рЗ.appendString (Ljava/lang/String;)Lsg/рЗ; 2
      // 1ca: pop
      // 1cb: goto 225
      // 1ce: new catlavan/social/PlayerStatusPredicate
      // 1d1: dup
      // 1d2: aload 5
      // 1d4: aload 4
      // 1d6: invokevirtual sg/а6.getPrefix ()Lsg/щЖ;
      // 1d9: invokespecial catlavan/social/PlayerStatusPredicate.<init> (Ljava/lang/String;Lsg/щЖ;)V
      // 1dc: astore 9
      // 1de: aload 9
      // 1e0: bipush 1
      // 1e1: putfield catlavan/social/PlayerStatusPredicate.йБ Z
      // 1e4: iload 7
      // 1e6: ifeq 21e
      // 1e9: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 1ec: getstatic sg/ж诶.RED Lsg/ж诶;
      // 1ef: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 1f2: invokedynamic makeConcatWithConstants (Lsg/ж诶;Lsg/ж诶;Lsg/ж诶;)Ljava/lang/String; bsm=S5iauy/Xe8.фЯ (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: invokestatic sg/щЖ.getTextComponentOrEmpty (Ljava/lang/String;)Lsg/щЖ;
      // 1fa: checkcast sg/рЗ
      // 1fd: astore 10
      // 1ff: aload 10
      // 201: aload 4
      // 203: invokevirtual sg/а6.getPrefix ()Lsg/щЖ;
      // 206: invokeinterface sg/рЗ.append (Lsg/щЖ;)Lsg/рЗ; 2
      // 20b: pop
      // 20c: aload 10
      // 20e: getstatic sg/ж诶.GRAY Lsg/ж诶;
      // 211: aload 5
      // 213: invokedynamic makeConcatWithConstants (Lsg/ж诶;Ljava/lang/String;)Ljava/lang/String; bsm=S5iauy/Xe8.ф_ (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: invokeinterface sg/рЗ.appendString (Ljava/lang/String;)Lsg/рЗ; 2
      // 21d: pop
      // 21e: aload 2
      // 21f: aload 9
      // 221: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.add (Ljava/lang/Object;)Z
      // 224: pop
      // 225: aload 1
      // 226: aload 5
      // 228: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArraySet.add (Ljava/lang/Object;)Z
      // 22b: pop
      // 22c: goto 076
      // 22f: aload 0
      // 230: getfield catlavan/gui/hud/StaffListWidget.playerEntries Lit/unimi/dsi/fastutil/objects/ObjectArrayList;
      // 233: aload 2
      // 234: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.addAll (Ljava/util/Collection;)Z
      // 237: pop
      // 238: aload 0
      // 239: getfield catlavan/gui/hud/StaffListWidget.playerEntries Lit/unimi/dsi/fastutil/objects/ObjectArrayList;
      // 23c: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, catlavan/gui/hud/StaffListWidget.isEntryVisible (Lcatlavan/social/PlayerStatusPredicate;)Z, (Lcatlavan/social/PlayerStatusPredicate;)Z ]
      // 241: invokevirtual it/unimi/dsi/fastutil/objects/ObjectArrayList.removeIf (Ljava/util/function/Predicate;)Z
      // 244: pop
      // 245: return
   }

   @Override
   public void onGameTick(жм var1) {
      this.updatePlayerList();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void render(TargetComparator var1) {
      MatrixStack var2 = var1.range;
      float var3 = this.widgetBounds.getY();
      float var4 = this.widgetBounds.getSavedHeight();
      float var5 = WIDGET_X;
      float var6 = WIDGET_Y;
      float var7 = WIDGET_HEIGHT;
      float var8 = WIDGET_WIDTH;
      float var9 = DEFAULT_WIDTH;
      float var10 = 0.0F;
      int var11 = ColorUtil.method5926(16, 16, 17, 255);
      int var12 = ColorUtil.method5926(19, 19, 20, 255);
      int var13 = ColorUtil.getDefaultColor(0.0F);
      float var14 = UiScaleUtil.getScale();
      float var15 = FontManager.fontsSize18[14].getFontHeight();
      ObjectListIterator var16 = this.playerEntries.iterator();

      while (var16.hasNext()) {
         PlayerStatusPredicate var17 = (PlayerStatusPredicate)var16.next();
         var17.й.8(var17.йБ ? ъЬ.FORWARDS : ъЬ.BACKWARDS);
         аЖ var18 = this.buildFilteredText(var17);
         if (var17.й.l() > 0.0) {
            String var10000;
            switch (ях.Л[var17.й.ordinal()]) {
               case 1:
                  var10000 = LABEL_SPEC;
                  break;
               case 2:
                  var10000 = LABEL_GM3;
                  break;
               case 3:
                  var10000 = LABEL_ACTIVE;
                  break;
               case 4:
                  var10000 = LABEL_NEAR;
                  break;
               default:
                  throw new IncompatibleClassChangeError();
            }

            String var19 = var10000;
            var9 = (float)Math.max(
               (double)var9,
               var17.й.l() * (double)FontManager.fontsSize18[14].getTextWidth(var18)
                  + (double)FontManager.fontsSize18[14].measureStringWidth(var17.ю必)
                  + (double)FontManager.fontsSize18[14].measureStringWidth(var19)
                  + ENTRY_EXTRA_WIDTH
            );
            var10 += (float)(var17.й.l() * ENTRY_HEIGHT);
         }
      }

      float var25 = this.clampScrollOffset(BG_X_OFFSET, BG_Y_OFFSET, BG_HEIGHT_OFFSET, BG_CORNER_RADIUS, var10, var15, var4, var14);
      RenderUtil.drawSimpleRoundedRect(var3 - BG_INNER_X_OFFSET, var4 - BG_INNER_Y_OFFSET + BG_INNER_CORNER, var9 + 1.0F, var25 + 1.0F, BG_INNER_HEIGHT, var12);
      RenderUtil.drawSimpleRoundedRect(var3, var4 + BG_INNER2_Y_OFFSET, var9, var25, BG_INNER2_HEIGHT, var11);
      RenderUtil.drawSimpleRoundedRect(
         var3 - TITLE_BAR_X_OFFSET, var4 - TITLE_BAR_Y_OFFSET, var9 + 1.0F, TITLE_BAR_HEIGHT, TITLE_BAR_RADIUS, ColorUtil.method5926(22, 22, 23, 255)
      );
      RenderUtil.drawSimpleRoundedRect(var3, var4, var9, CONTENT_Y_OFFSET, TITLE_BG_ALPHA, var12);
      FontManager.fontsSize18[14].drawString(var2, TITLE_TEXT, (double)(var3 + TITLE_X_PADDING), (double)(var4 + TITLE_Y_PADDING), -1);
      FontManager.fontsSize24[17].drawString(var2, COUNT_SUFFIX, (double)(var3 + var9 - COUNT_X_OFFSET), (double)(var4 + COUNT_Y_OFFSET), var13);
      ScissorUtil.init();
      ScissorUtil.pushScissorScaled((double)var3, (double)(var4 + CONTENT_START_Y), (double)var9, (double)var25, var14);
      float var26 = 0.0F;
      ObjectListIterator var27 = this.playerEntries.iterator();

      while (var27.hasNext()) {
         PlayerStatusPredicate var28 = (PlayerStatusPredicate)var27.next();
         if (var28.й.l() > 0.0) {
            float var20 = var3 + ENTRY_PADDING_X;
            float var21 = var4 + var26 + ENTRY_PADDING_Y;
            int var22 = (int)(var28.й.l() * ALPHA_SCALE);
            аЖ var23 = this.buildFilteredText(var28);
            String var29;
            switch (ях.Л[var28.й.ordinal()]) {
               case 1:
                  var29 = ROW_LABEL_SPEC;
                  break;
               case 2:
                  var29 = ROW_LABEL_GM3;
                  break;
               case 3:
                  var29 = ROW_LABEL_ACTIVE;
                  break;
               case 4:
                  var29 = ROW_LABEL_NEAR;
                  break;
               default:
                  throw new IncompatibleClassChangeError();
            }

            String var24 = var29;
            FontManager.fontsSize18[14]
               .drawITextFloat(var2, var23, (float)((double)(var20 - NAME_X_OFFSET) + var28.й.l() * NAME_X_LERP_SCALE), var21, ColorUtil.setAlpha(-1, var22));
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var28.ю必,
                  (double)(var20 - PREFIX_X_OFFSET) + var28.й.l() * PREFIX_X_LERP_SCALE + (double)FontManager.fontsSize18[14].getTextWidth(var23),
                  (double)var21,
                  ColorUtil.setAlpha(-1, var22)
               );
            FontManager.fontsSize18[14]
               .drawString(
                  var2,
                  var24,
                  (double)(var20 + LABEL_X_OFFSET)
                     - var28.й.l() * LABEL_X_LERP_SCALE
                     - (double)FontManager.fontsSize18[14].measureStringWidth(var24)
                     + (double)var9
                     - LABEL_X_MARGIN,
                  (double)var21,
                  ColorUtil.setAlpha(-1, var22)
               );
            var26 += (float)(var28.й.l() * ROW_HEIGHT_SCALE);
         }
      }

      ScissorUtil.disableScissor();
      ScissorUtil.popState();
      this.widgetBounds.setWidth(var9);
      this.widgetBounds.setY(var25 + BOTTOM_PADDING);
   }

   private String normalizeFullWidth(String var1) {
      StringBuilder var2 = new StringBuilder(var1.length());

      for (char var6 : var1.toCharArray()) {
         if (var6 >= fullWidthCharStart && var6 <= fullWidthCharEnd) {
            var2.append((char)(var6 - fullWidthCharOffset));
         } else {
            var2.append(var6);
         }
      }

      return var2.toString();
   }

   static {
      юаЙ = "\u0001[\u0001V\u0001] ";
      юа诶 = "\u0001\u0001";
      юаз = "\u0001[\u0001V\u0001] ";
      юаО = "\u0001\u0001";
   }
}
