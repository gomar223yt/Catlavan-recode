package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.StringSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import sg.жм;
import sg.西ж;

public class ChatFilterModule extends Module implements McContextHolder {
   String hideFriendsNameRu;
   String hideFriendsNameEn;
   static BooleanSetting hideFriendsToggle;
   String hideGriefNameRu;
   String hideGriefNameEn;
   static BooleanSetting hideGriefToggle;
   String hideRankNameRu;
   String hideRankNameEn;
   static BooleanSetting hideRankToggle;
   String hideClanNameRu;
   String hideClanNameEn;
   static BooleanSetting field_Lsg;
   String nicknameLabel;
   String nicknameDefaultText;
   static BooleanSetting hideSiteToggle;
   String hideSiteNameRu;
   String hideSiteNameEn;
   String hideClanNameEn2;
   static StringSetting nicknameInput;
   String griefPattern;
   Pattern griefRegex;
   String rankPattern;
   Pattern rankRegex;
   String clanPattern;
   Pattern clanRegex;
   String sitePattern;
   Pattern siteRegex;
   String rankBadge0;
   String rankBadge1;
   String rankBadge2;
   String rankBadge3;
   String rankBadge4;
   String rankBadge5;
   String rankBadge6;
   String rankBadge7;
   String rankBadge8;
   String rankBadge9;
   String rankBadge10;
   String rankBadge11;
   String rankBadge12;
   String rankBadge13;
   String rankBadge14;
   String rankBadge15;
   String rankBadge16;
   String rankBadge17;
   String rankBadge18;
   String rankBadge19;
   String rankBadge20;
   String rankBadge21;
   String rankBadge22;
   String rankBadge23;
   String rankBadge24;
   String rankBadge25;
   String rankBadge26;
   String rankBadge27;
   String rankBadge28;
   String rankBadge29;
   String rankBadge30;
   String rankBadge31;
   String rankBadge32;
   String rankBadge33;
   String rankBadge34;
   String rankBadge35;
   String rankBadge36;
   String rankBadge37;
   String rankBadge38;
   String rankBadge39;
   String rankBadge40;
   String rankBadge41;
   String rankBadge42;
   String rankBadge43;
   String rankBadge44;
   String rankBadge45;
   String rankBadge46;
   String rankBadge47;
   String rankBadge48;
   String rankBadge49;
   String rankBadge50;
   String rankBadge51;
   String rankBadge52;
   String rankBadge53;
   String rankBadge54;
   String rankBadge55;
   String[] rankBadgeArray;
   String griefReplacement;
   String rankReplacement;
   String rankReplacementAlt;
   String rankBadgeReplacement;
   String clanKeywordRu;
   String clanKeywordEn;
   int cyrillicRangeStart;
   int cyrillicRangeEnd;
   String rankKeywordRu;
   String rankKeywordEn;
   String siteReplacementName;
   String siteReplacementAlt;
   String siteReplacement2;
   String clanReplacement;
   String clanReplacementAlt;
   String siteKeyword1;
   String siteKeyword2;

   public static void init() {
      hideFriendsToggle = new BooleanSetting(hideFriendsNameRu, false, hideFriendsNameEn);
      hideGriefToggle = new BooleanSetting(hideGriefNameRu, true, hideGriefNameEn);
      hideRankToggle = new BooleanSetting(hideRankNameRu, true, hideRankNameEn);
      field_Lsg = new BooleanSetting(hideClanNameRu, true, hideClanNameEn);
      hideSiteToggle = new BooleanSetting(nicknameLabel, true, nicknameDefaultText);
      nicknameInput = new StringSetting(hideSiteNameRu, hideSiteNameEn, hideClanNameEn2);
      griefRegex = Pattern.compile(griefPattern);
      rankRegex = Pattern.compile(rankPattern);
      clanRegex = Pattern.compile(clanPattern);
      siteRegex = Pattern.compile(sitePattern);
      rankBadgeArray = new String[]{
         rankBadge0,
         rankBadge1,
         rankBadge2,
         rankBadge3,
         rankBadge4,
         rankBadge5,
         rankBadge6,
         rankBadge7,
         rankBadge8,
         rankBadge9,
         rankBadge10,
         rankBadge11,
         rankBadge12,
         rankBadge13,
         rankBadge14,
         rankBadge15,
         rankBadge16,
         rankBadge17,
         rankBadge18,
         rankBadge19,
         rankBadge20,
         rankBadge21,
         rankBadge22,
         rankBadge23,
         rankBadge24,
         rankBadge25,
         rankBadge26,
         rankBadge27,
         rankBadge28,
         rankBadge29,
         rankBadge30,
         rankBadge31,
         rankBadge32,
         rankBadge33,
         rankBadge34,
         rankBadge35,
         rankBadge36,
         rankBadge37,
         rankBadge38,
         rankBadge39,
         rankBadge40,
         rankBadge41,
         rankBadge42,
         rankBadge43,
         rankBadge44,
         rankBadge45,
         rankBadge46,
         rankBadge47,
         rankBadge48,
         rankBadge49,
         rankBadge50,
         rankBadge51,
         rankBadge52,
         rankBadge53,
         rankBadge54,
         rankBadge55
      };
   }

   private String replaceWithPattern(String var1, Pattern var2, String var3) {
      Matcher var4 = var2.matcher(var1);
      return !var4.matches() ? var1 : var4.group(1) + var3;
   }

   private boolean isSiteMessage(String var1) {
      return this.containsSubstring(var1, griefReplacement) || this.containsSubstring(var1, rankReplacement);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
      }
   }

   private boolean isGriefMessage(String var1) {
      return this.containsDigit(var1)
         && (var1.indexOf(35) != -1 || var1.indexOf(8470) != -1)
         && (this.containsSubstring(var1, rankReplacementAlt) || this.containsSubstring(var1, rankBadgeReplacement));
   }

   private boolean containsSubstring(String var1, String var2) {
      int var3 = var2.length();
      int var4 = var1.length() - var3;

      for (int var5 = 0; var5 <= var4; var5++) {
         if (var1.regionMatches(true, var5, var2, 0, var3)) {
            return true;
         }
      }

      return false;
   }

   public String filterOwnName(String var1) {
      return var1 != null && this.isEnabled() ? this.filterMessage(this.replaceOwnName(var1), true) : var1;
   }

   private boolean method9722(String var1) {
      return this.containsSubstring(var1, clanKeywordRu) || this.containsSubstring(var1, clanKeywordEn);
   }

   public ChatFilterModule() {
      this.addSettings(new AbstractModuleSetting[]{nicknameInput, hideFriendsToggle, hideGriefToggle, hideRankToggle, field_Lsg, hideSiteToggle});
   }

   private boolean isClanMessage(String var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (var3 >= cyrillicRangeStart && var3 <= cyrillicRangeEnd) {
            return true;
         }
      }

      return false;
   }

   private boolean method2720(String var1) {
      return this.isClanMessage(var1) || this.containsSubstring(var1, rankKeywordRu) || this.containsSubstring(var1, rankKeywordEn);
   }

   private boolean containsDigit(String var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         if (Character.isDigit(var1.charAt(var2))) {
            return true;
         }
      }

      return false;
   }

   public String replaceOwnName(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1;
         if (this.isEnabled()) {
            String var3 = 西ж.getInstance().session.getUsername();
            if (!var3.equals(nicknameInput.getValue()) && var1.contains(var3)) {
               var2 = var1.replace(var3, nicknameInput.getValue());
            }
         }

         return var2;
      }
   }

   private String filterMessage(String var1, boolean var2) {
      String var3 = var1;
      if (hideGriefToggle.getValue() && this.isGriefMessage(var1)) {
         var3 = griefRegex.matcher(var1).replaceAll(Matcher.quoteReplacement(siteReplacementName));
      }

      if (hideRankToggle.getValue() && this.method2720(var3)) {
         var3 = this.replaceWithPattern(var3, rankRegex, siteReplacementAlt);
         if (this.isClanMessage(var3)) {
            for (String var7 : rankBadgeArray) {
               var3 = var3.replace(var7, siteReplacement2);
            }
         }

         if (var2) {
            var3 = this.replaceWithPattern(var3, rankRegex, clanReplacement);
         }
      }

      if (field_Lsg.getValue() && this.method9722(var3)) {
         var3 = this.replaceWithPattern(var3, clanRegex, clanReplacementAlt);
         if (var2) {
            var3 = this.replaceWithPattern(var3, clanRegex, siteKeyword1);
         }
      }

      if (hideSiteToggle.getValue() && this.isSiteMessage(var3)) {
         var3 = siteRegex.matcher(var3).replaceAll(Matcher.quoteReplacement(siteKeyword2));
      }

      return var3;
   }

   static {
      ъН = "\u0001\u0001";
   }
}
