package com.snowy.chat;

import com.snowy.auth.S;
import com.snowy.gui.HudStyle;
import com.snowy.gui.Theme;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.unmapped.C_16178213;
import net.minecraft.unmapped.C_29058632;
import net.minecraft.unmapped.C_85740840;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ChatScreen extends C_85740840 {
   private static String conv = S.d("KnQPW0rNhdzkbdHG", -1074114583);
   private final C_85740840 parent;
   private final ChatClient chat = ChatClient.get();
   private ChatScreen.Mode mode = ChatScreen.Mode.CHAT;
   private C_16178213 input;
   private C_16178213 addFriend;
   private C_16178213 nameField;
   private C_16178213 groupName;
   private C_16178213 groupAdd;
   private final Set<String> picked = new HashSet<>();
   private int scroll;
   private int sideScroll;
   private final List<int[]> hitBoxes = new ArrayList<>();
   private final List<Runnable> hitActions = new ArrayList<>();
   private final SimpleDateFormat clock = new SimpleDateFormat(S.d("UXoVwYaT6QiHng==", 1600555318));
   private int px;
   private int py;
   private int pw;
   private int ph;
   private int sideW;
   private int mx;
   private int mw;

   public ChatScreen(C_85740840 var1) {
      this.parent = var1;
   }

   public void m_41805697() {
      Keyboard.enableRepeatEvents(true);
      this.pw = Math.min(620, this.f_05230747 - 24);
      this.ph = Math.min(340, this.f_07021018 - 24);
      this.px = (this.f_05230747 - this.pw) / 2;
      this.py = (this.f_07021018 - this.ph) / 2;
      this.sideW = 150;
      this.mx = this.px + this.sideW + 16;
      this.mw = this.pw - this.sideW - 24;
      this.input = this.field(this.input, this.mx + 4, this.py + this.ph - 26, this.mw - 8, 18, 240);
      this.addFriend = this.field(this.addFriend, this.mx + 4, this.py + 74, this.mw - 110, 16, 16);
      this.nameField = this.field(this.nameField, this.mx + 4, this.py + 34, this.mw - 110, 16, 16);
      this.groupName = this.field(this.groupName, this.mx + 4, this.py + 34, this.mw - 110, 16, 24);
      this.groupAdd = this.field(this.groupAdd, this.mx + this.mw - 170, this.py + 10, 110, 14, 16);
      this.input.m_15958311(true);
      this.chat.screen(true, this.mode == ChatScreen.Mode.CHAT ? conv : null);
   }

   private C_16178213 field(C_16178213 var1, int var2, int var3, int var4, int var5, int var6) {
      C_16178213 var7 = new C_16178213(0, this.f_11884601, var2, var3, var4, var5);
      var7.m_59977312(var6);
      var7.m_10610678(false);
      if (var1 != null) {
         var7.m_31911570(var1.m_79292215());
      }

      return var7;
   }

   public void m_47002234() {
      Keyboard.enableRepeatEvents(false);
      this.chat.screen(false, null);
   }

   public boolean m_94022149() {
      return false;
   }

   public void m_93956703(int var1, int var2, float var3) {
      this.hitBoxes.clear();
      this.hitActions.clear();
      C_29058632.m_57734177(0, 0, this.f_05230747, this.f_07021018, 1879048192);
      HudStyle.card(this.px, this.py, this.pw, this.ph, 8.0F, 0.95F);
      this.drawSide(var1, var2);
      C_29058632.m_57734177(this.px + this.sideW + 8, this.py + 8, this.px + this.sideW + 9, this.py + this.ph - 8, 822083583);
      if (this.chat.needsName()) {
         this.drawNamePrompt(var1, var2);
         String var5 = this.chat.status();
         if (!var5.isEmpty()) {
            this.f_11884601.m_27673420(S.d("/Rpopw==", 1233214458) + var5, this.px + 10, this.py + this.ph + 4, -1);
         }

         super.m_93956703(var1, var2, var3);
      } else {
         switch (this.mode) {
            case FRIENDS:
               this.drawFriends(var1, var2);
               break;
            case NEW_GROUP:
               this.drawNewGroup(var1, var2);
               break;
            default:
               this.drawChat(var1, var2);
         }

         String var4 = this.chat.status();
         if (!var4.isEmpty()) {
            this.f_11884601.m_27673420(S.d("I9auJA==", -1730508614) + this.f_11884601.m_62332220(var4, this.pw - 20), this.px + 10, this.py + this.ph + 4, -1);
         }

         super.m_93956703(var1, var2, var3);
      }
   }

   private void drawSide(int var1, int var2) {
      int var3 = this.px + 8;
      int var4 = this.py + 8;
      this.f_11884601.m_27673420(S.d("gaSf1N0DG6FyZdWNhEDyQNDgrr1mzQ==", -120221316), var3 + 2, var4 + 2, Theme.accent());
      String var5 = this.chat.signedIn() ? S.d("cCaMNCXR", 2098706210) + this.chat.myName() : S.d("k1sa+LoNI145ugSiDV3/XDg0Re8gj3S489I=", 1995308807);
      this.f_11884601.m_27673420(var5, var3 + 2, var4 + 13, HudStyle.textDim());
      int var6 = var4 + 28;
      int var7 = this.py + this.ph - 52;
      ArrayList var8 = new ArrayList();
      var8.add(new String[]{S.d("4Su/yBI1+tH8kEYx", -24289797), S.d("a260kPlwaNM5AYxQ8strOw==", 1611486997), S.d("R1irSg==", 1507268839)});

      for (ChatClient.Group var10 : this.chat.groups()) {
         var8.add(new String[]{S.d("fHitX9eFhYU2AfRg", -1343500115) + var10.id, S.d("VrPriw==", 27557966) + var10.name, S.d("oIYGFA==", -617223488)});
      }

      for (ChatClient.Friend var22 : this.chat.friends()) {
         var8.add(new String[]{S.d("MvB9BEtC", 1418009722) + var22.name, var22.name, var22.online ? S.d("l50=", -954705341) : S.d("6ig=", 126494145)});
      }

      byte var21 = 16;
      int var23 = Math.max(1, (var7 - var6) / var21);
      this.sideScroll = Math.max(0, Math.min(this.sideScroll, var8.size() - var23));

      for (int var11 = this.sideScroll; var11 < var8.size() && var11 < this.sideScroll + var23; var11++) {
         final String[] var12 = (String[])var8.get(var11);
         int var13 = var6 + (var11 - this.sideScroll) * var21;
         boolean var14 = this.mode == ChatScreen.Mode.CHAT && var12[0].equals(conv);
         boolean var15 = inside(var1, var2, var3, var13, this.sideW, var21 - 1);
         if (var14 || var15) {
            C_29058632.m_57734177(var3, var13, var3 + this.sideW, var13 + var21 - 1, var14 ? 1073741824 | Theme.accent() & 16777215 : 419430399);
         }

         int var16 = var3 + 4;
         if (!S.d("jJs2Nw==", -1614967169).equals(var12[2])) {
            C_29058632.m_57734177(var16, var13 + 6, var16 + 4, var13 + 10, S.d("duA=", -251917651).equals(var12[2]) ? -11141291 : -8947849);
            var16 += 8;
         }

         this.f_11884601.m_27673420(this.f_11884601.m_62332220(var12[1], this.sideW - 30), var16, var13 + 4, var14 ? -1 : HudStyle.text());
         int var17 = this.chat.unread(var12[0]);
         if (var17 > 0) {
            String var18 = var17 > 99 ? S.d("R1S2tP6i", -895469975) : String.valueOf(var17);
            int var19 = this.f_11884601.m_09235706(var18) + 6;
            C_29058632.m_57734177(var3 + this.sideW - var19 - 3, var13 + 3, var3 + this.sideW - 3, var13 + 13, Theme.accent());
            this.f_11884601.m_72964882(var18, var3 + this.sideW - var19, var13 + 4, -16248289);
         }

         this.hit(var3, var13, this.sideW, var21 - 1, new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.show(var12[0]);
            }
         });
      }

      int var24 = this.chat.incoming().size();
      this.button(
         var3,
         this.py + this.ph - 46,
         this.sideW,
         16,
         S.d("8zI9ULrNSi1WijmbYos=", 1380442940) + (var24 > 0 ? S.d("9jtqsArWK2c=", 2066047755) + var24 + S.d("x/E=", -1618972493) : ""),
         this.mode == ChatScreen.Mode.FRIENDS,
         var1,
         var2,
         new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.mode = ChatScreen.Mode.FRIENDS;
               ChatScreen.this.chat.screen(true, null);
            }
         }
      );
      this.button(
         var3,
         this.py + this.ph - 26,
         this.sideW,
         16,
         S.d("vCv+FPqOm9PIyewgivsQ1tNFomXT/g==", -1416063431),
         this.mode == ChatScreen.Mode.NEW_GROUP,
         var1,
         var2,
         new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.mode = ChatScreen.Mode.NEW_GROUP;
               ChatScreen.this.picked.clear();
               ChatScreen.this.chat.screen(true, null);
            }
         }
      );
   }

   private void show(String var1) {
      conv = var1;
      this.mode = ChatScreen.Mode.CHAT;
      this.scroll = 0;
      this.input.m_15958311(true);
      this.chat.screen(true, var1);
   }

   private void drawChat(int var1, int var2) {
      int var3 = this.py + 8;
      this.f_11884601.m_27673420(this.chat.title(conv), this.mx + 4, var3 + 4, -1);
      byte var4 = 22;
      if (conv.startsWith(S.d("fcZ/JWJgOAnqYkxv", -1824449635))) {
         final ChatClient.Group var5 = this.group(conv);
         if (var5 != null) {
            this.f_11884601
               .m_27673420(
                  this.f_11884601.m_62332220(join(var5.members), this.mw - 190),
                  this.mx + 4 + this.f_11884601.m_09235706(this.chat.title(conv)) + 8,
                  var3 + 4,
                  HudStyle.textDim()
               );
            this.box(this.groupAdd);
            if (this.groupAdd.m_79292215().isEmpty() && !this.groupAdd.m_88884748()) {
               this.f_11884601
                  .m_72964882(S.d("w3zD6xacidxSrasE5nr4odKGqGnc3vxP", 2037191212), this.groupAdd.f_62122459 + 2, this.groupAdd.f_90267608 + 3, -9408400);
            }

            this.groupAdd.m_30049367();
            this.button(this.mx + this.mw - 56, var3 + 2, 24, 14, S.d("5g5O6Vrd", 823139811), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  String var1x = ChatScreen.this.groupAdd.m_79292215().trim();
                  if (!var1x.isEmpty()) {
                     ChatScreen.this.chat.addToGroup(var5.id, var1x);
                     ChatScreen.this.groupAdd.m_31911570("");
                  }
               }
            });
            this.button(this.mx + this.mw - 30, var3 + 2, 30, 14, S.d("PK99+B3jhRSE9Q==", -1538300484), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  ChatScreen.this.chat.leaveGroup(var5.id);
                  ChatScreen.this.show(S.d("Xhw3Gzc4h7pQ4uZY", -1824997875));
               }
            });
         }
      }

      C_29058632.m_57734177(this.mx, var3 + var4 - 4, this.mx + this.mw, var3 + var4 - 3, 553648127);
      int var14 = var3 + var4;
      int var6 = this.py + this.ph - 32;
      ArrayList var7 = new ArrayList();

      for (ChatClient.Message var9 : this.chat.messages(conv)) {
         boolean var10 = var9.from.equalsIgnoreCase(this.chat.myName());
         String var11 = S.d("A1k9/Q==", -1358775004)
            + this.clock.format(new Date(var9.at * 1000L))
            + S.d("8dg=", 954092107)
            + (var10 ? S.d("5AQ4VA==", -1703102020) : S.d("GYE56A==", -250297440))
            + var9.from
            + S.d("KClIWiPQo1udz7i/", -561581806);
         var7.addAll(this.f_11884601.m_99776868(var11 + var9.text, this.mw - 10));
      }

      int var15 = this.f_11884601.f_30706543 + 1;
      int var16 = Math.max(1, (var6 - var14) / var15);
      this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, var7.size() - var16)));
      int var17 = var7.size() - this.scroll;
      int var18 = Math.max(0, var17 - var16);
      int var12 = var6 - (var17 - var18) * var15;

      for (int var13 = var18; var13 < var17; var13++) {
         this.f_11884601.m_27673420((String)var7.get(var13), this.mx + 4, var12, -1);
         var12 += var15;
      }

      if (var7.isEmpty()) {
         String var19 = this.chat.signedIn()
            ? S.d("zTiqsoWQGvb9X/Abp2PRxxuL4UYAH3Ppmjizw4ghMs27FlMCuvjCuXD4+KAsDPVxv84h3A==", 115072837)
            : S.d("iD5yFlmLd5xei10C3MqDG3ikAD/VHzgxGyE=", 1804285480);
         this.f_11884601.m_27673420(var19, this.mx + (this.mw - this.f_11884601.m_09235706(var19)) / 2, (var14 + var6) / 2, HudStyle.textDim());
      }

      this.box(this.input);
      if (this.input.m_79292215().isEmpty()) {
         this.f_11884601
            .m_72964882(S.d("LroPay9dekW1F9PJdTWVnw==", 402112551) + this.chat.title(conv), this.input.f_62122459 + 2, this.input.f_90267608 + 5, -9408400);
      }

      this.input.f_90267608 += 4;
      this.input.m_30049367();
      this.input.f_90267608 -= 4;
   }

   private void drawFriends(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 10;
      this.f_11884601.m_27673420(S.d("H3F9bbdP1V9sF1Ya/xAL9Jf4owHvJRCCxqPkOonpfnSoVBvKPl677A==", 1863426444) + this.chat.myName(), var3, var4 + 4, -1);
      var4 += 46;
      this.f_11884601.m_27673420(S.d("zA5CbH5VHJoiV7Ovm1eMveABz49E9AvtRlRJyGkSY/98U4sTVjkYKFll8vOke2zZtds=", -683563903), var3, var4 + 4, HudStyle.textDim());
      var4 += 18;
      this.box(this.addFriend);
      this.addFriend.m_30049367();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("toHAPoCZDmnbgkDNk9NhdcIJVv9YtAsM", -1558076923), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.addFriend.m_79292215().trim().isEmpty()) {
               ChatScreen.this.chat.friend(S.d("uIHixbI2dNoiSujhfeY=", -1950626114), ChatScreen.this.addFriend.m_79292215().trim());
               ChatScreen.this.addFriend.m_31911570("");
            }
         }
      });
      var4 += 26;
      int var5 = this.py + this.ph - 10;

      for (String var7 : this.chat.incoming()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.f_11884601
            .m_27673420(
               S.d("CPW0Rw==", -182741151) + var7 + S.d("auY+EMX0muRDlUfpdezPdFasrtOG73xn9x+/Jrf4Bq47pw33o7naBfNJf4I=", 1421146564), var3, var4 + 4, -1
            );
         this.button(
            this.mx + this.mw - 120,
            var4,
            56,
            16,
            S.d("s7wd384L++GLcvOO", 186602564),
            false,
            var1,
            var2,
            this.action(S.d("yP1bxFe3atKH4MjB", 1377902560), var7)
         );
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("Oc037NNKic/iAhNLAZE=", 1508498076),
            false,
            var1,
            var2,
            this.action(S.d("1H4m10tHR9QFr6GVKdc=", -757382055), var7)
         );
         var4 += 19;
      }

      for (String var16 : this.chat.outgoing()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.f_11884601.m_27673420(S.d("5JuwQ6DU0YpvH7ezK+7d0/v5xrE=", -848684989) + var16, var3, var4 + 4, -1);
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("OStiSdtrxJu0FG+c", -735967997),
            false,
            var1,
            var2,
            this.action(S.d("sIajt7Ex70ySa7DM", 1220099355), var16)
         );
         var4 += 19;
      }

      var4 += 4;
      this.f_11884601.m_27673420(S.d("e0tBCfmo4X2VfI39Xd4=", -1943680002), var3, var4 + 4, HudStyle.textDim());
      var4 += 16;
      List var15 = this.chat.friends();
      if (var15.isEmpty()) {
         this.f_11884601
            .m_27673420(S.d("/ILzJQB13UrU7sI7TugqKGjPi21B0MfsuFsJ1dYSH9wBEthOxvBnvIj5210Y4ooGx8Rj98UMqlAgB+R34lP8eDFdvx6GEUQb", 1642432377), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var8 : var15) {
         if (var4 > var5 - 16) {
            break;
         }

         C_29058632.m_57734177(var3, var4 + 6, var3 + 4, var4 + 10, var8.online ? -11141291 : -8947849);
         this.f_11884601.m_27673420(var8.name, var3 + 8, var4 + 4, -1);
         this.button(this.mx + this.mw - 120, var4, 56, 16, S.d("wzFNNjCTo7xt8ZShXJk=", -1809554255), false, var1, var2, new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.show(S.d("y00YSdNo", 1068152039) + var8.name);
            }
         });
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("XB4gHTQvkNYwDp2a", -1412958201),
            false,
            var1,
            var2,
            this.action(S.d("3q4CqZCNVSP2IrZv", 499556954), var8.name)
         );
         var4 += 19;
      }
   }

   private void drawNamePrompt(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 40;
      this.f_11884601.m_27673420(S.d("dDoVJvcJuTS6Tz/uJ2Bz+MbPRQB7AjStclBBbzuhAX6dyzJhWqQRdUnhVhP/KA==", 87960891), var3, var4, -1);
      this.f_11884601
         .m_27673420(
            S.d(
               "RcUc+TzdIZ3HFwxwZAgLQhznI7thtALg+qxv0xq4l0kHFwKUz+oHmgGwyvGuI5HCTSUwsA5VGgGIsOc4mgfnjNcEsRDB80i69qFOjhT5EIBuGKg0IXwUirXKR7unIi8AT+XAfsRjLHlCPeA8+NK6nziK2yf+8FuFSblEUPvhAEezN9D+HhF5m8eXioUW4ftFa0ZvSA==",
               732400559
            ),
            var3,
            var4 + 12,
            HudStyle.textDim()
         );
      this.nameField.f_90267608 = var4 + 32;
      this.box(this.nameField);
      if (this.nameField.m_79292215().isEmpty() && !this.nameField.m_88884748()) {
         this.f_11884601
            .m_72964882(
               S.d("gEn1+Al0WYLsi5+0mYt7Akj5jlU4Iht5z1M9/1k4osL2mX6wKPi1iC2Tb0Bqs5bWxEU=", 14940578),
               this.nameField.f_62122459 + 2,
               this.nameField.f_90267608 + 4,
               -9408400
            );
      }

      this.nameField.m_30049367();
      this.button(this.mx + this.mw - 100, var4 + 30, 96, 16, S.d("PVnnTsfRjmo=", -327847633), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.nameField.m_79292215().trim().isEmpty()) {
               ChatScreen.this.chat.chooseName(ChatScreen.this.nameField.m_79292215().trim());
            }
         }
      });
   }

   private Runnable action(final String var1, final String var2) {
      return new Runnable() {
         @Override
         public void run() {
            ChatScreen.this.chat.friend(var1, var2);
         }
      };
   }

   private void drawNewGroup(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 10;
      this.f_11884601
         .m_27673420(
            S.d("nfkzvK4pimdJMjuULr1fvk+QVrMKtUgwl8bvU+xJqu8lT9L3CbiWq8b0bZLRDS8KpsZA3Oh1luj1aVJG6UFDZV8b9TJD55HcDW7/sBBbPYrE3w==", 710733192),
            var3,
            var4 + 4,
            -1
         );
      var4 += 24;
      this.box(this.groupName);
      if (this.groupName.m_79292215().isEmpty() && !this.groupName.m_88884748()) {
         this.f_11884601.m_72964882(S.d("Y/If5jxEPUlfaNpj75X3DgxqEV8=", -1061212154), this.groupName.f_62122459 + 2, this.groupName.f_90267608 + 4, -9408400);
      }

      this.groupName.m_30049367();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("h5666RdqHkqELr/f", 1913279426), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            String var1x = ChatScreen.this.groupName.m_79292215().trim();
            if (!var1x.isEmpty() && !ChatScreen.this.picked.isEmpty()) {
               ChatScreen.this.chat.createGroup(var1x, new ArrayList<>(ChatScreen.this.picked));
               ChatScreen.this.groupName.m_31911570("");
               ChatScreen.this.picked.clear();
               ChatScreen.this.show(S.d("ZJR39CcrzPlgmixC", -251635505));
            }
         }
      });
      var4 += 26;
      List var5 = this.chat.friends();
      if (var5.isEmpty()) {
         this.f_11884601.m_27673420(S.d("UK7dTSqo1FE2RwA4o3cW3JGzVDNp8F6qxDH4j7RwN/O5G0b5tjH6lZWgHLJ5GQyIO0zPltqYDBLGNIER", 1216199101), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var7 : var5) {
         if (var4 > this.py + this.ph - 26) {
            break;
         }

         boolean var8 = this.picked.contains(var7.name);
         C_29058632.m_57734177(var3, var4 + 3, var3 + 10, var4 + 13, var8 ? Theme.accent() : 1090519039);
         this.f_11884601.m_27673420(var7.name, var3 + 16, var4 + 4, var8 ? -1 : HudStyle.text());
         this.hit(var3, var4, this.mw - 8, 16, new Runnable() {
            @Override
            public void run() {
               if (!ChatScreen.this.picked.remove(var7.name)) {
                  ChatScreen.this.picked.add(var7.name);
               }
            }
         });
         var4 += 18;
      }
   }

   private void box(C_16178213 var1) {
      C_29058632.m_57734177(
         var1.f_62122459 - 2,
         var1.f_90267608 - 2,
         var1.f_62122459 + var1.m_91553814() + 2,
         var1.f_90267608 + 14,
         var1.m_88884748() ? 1342177280 | Theme.accent() & 16777215 : 1073741824
      );
   }

   private void button(int var1, int var2, int var3, int var4, String var5, boolean var6, int var7, int var8, Runnable var9) {
      boolean var10 = inside(var7, var8, var1, var2, var3, var4);
      C_29058632.m_57734177(var1, var2, var1 + var3, var2 + var4, var6 ? Theme.accent() : (var10 ? 1090519039 : 637534207));
      int var11 = this.f_11884601.m_09235706(var5);
      this.f_11884601.m_27673420(var5, var1 + (var3 - var11) / 2, var2 + (var4 - 8) / 2, var6 ? -16248289 : -1);
      this.hit(var1, var2, var3, var4, var9);
   }

   private void hit(int var1, int var2, int var3, int var4, Runnable var5) {
      this.hitBoxes.add(new int[]{var1, var2, var3, var4});
      this.hitActions.add(var5);
   }

   private static boolean inside(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= var2 && var0 < var2 + var4 && var1 >= var3 && var1 < var3 + var5;
   }

   private ChatClient.Group group(String var1) {
      for (ChatClient.Group var3 : this.chat.groups()) {
         if (var1.equals(S.d("WeGOliCthrgCy8VV", -912532827) + var3.id)) {
            return var3;
         }
      }

      return null;
   }

   private static String join(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("IC9H8Q==", 1944410375)).append(var3);
      }

      return var1.toString();
   }

   private List<C_16178213> fields() {
      ArrayList var1 = new ArrayList();
      if (this.chat.needsName()) {
         var1.add(this.nameField);
         return var1;
      }

      if (this.mode == ChatScreen.Mode.CHAT) {
         var1.add(this.input);
         if (conv.startsWith(S.d("beBFYEAw3Ie+G6lI", -1981112964))) {
            var1.add(this.groupAdd);
         }
      } else if (this.mode == ChatScreen.Mode.FRIENDS) {
         var1.add(this.addFriend);
      } else {
         var1.add(this.groupName);
      }

      return var1;
   }

   protected void m_23755539(int var1, int var2, int var3) throws IOException {
      for (C_16178213 var5 : this.fields()) {
         var5.m_27301372(var1, var2, var3);
      }

      if (var3 == 0) {
         for (int var6 = this.hitBoxes.size() - 1; var6 >= 0; var6--) {
            int[] var7 = this.hitBoxes.get(var6);
            if (inside(var1, var2, var7[0], var7[1], var7[2], var7[3])) {
               this.hitActions.get(var6).run();
               return;
            }
         }
      }

      super.m_23755539(var1, var2, var3);
   }

   protected void m_29116903(char var1, int var2) throws IOException {
      if (var2 == 1) {
         this.f_78495264.m_52715402(this.parent);
      } else if ((var2 == 28 || var2 == 156) && this.chat.needsName()) {
         if (!this.nameField.m_79292215().trim().isEmpty()) {
            this.chat.chooseName(this.nameField.m_79292215().trim());
         }
      } else {
         if (var2 == 28 || var2 == 156) {
            if (this.mode == ChatScreen.Mode.CHAT && this.input.m_88884748() && !this.input.m_79292215().trim().isEmpty()) {
               this.chat.send(conv, this.input.m_79292215().trim());
               this.input.m_31911570("");
               this.scroll = 0;
               return;
            }

            if (this.mode == ChatScreen.Mode.FRIENDS && this.addFriend.m_88884748() && !this.addFriend.m_79292215().trim().isEmpty()) {
               this.chat.friend(S.d("iVKJrvygir1IL4yIpZY=", 2103912040), this.addFriend.m_79292215().trim());
               this.addFriend.m_31911570("");
               return;
            }
         }

         for (C_16178213 var4 : this.fields()) {
            if (var4.m_88884748()) {
               var4.m_47314154(var1, var2);
               return;
            }
         }
      }
   }

   public void m_29921564() throws IOException {
      super.m_29921564();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         int var2 = Mouse.getEventX() * this.f_05230747 / this.f_78495264.f_31800787;
         int var3 = var1 > 0 ? 3 : -3;
         if (var2 < this.px + this.sideW + 8) {
            this.sideScroll = Math.max(0, this.sideScroll - (var1 > 0 ? 1 : -1));
         } else {
            this.scroll = Math.max(0, this.scroll + var3);
         }
      }
   }

   public void m_53520780() {
      for (C_16178213 var2 : this.fields()) {
         var2.m_85307449();
      }
   }

   private enum Mode {
      CHAT,
      FRIENDS,
      NEW_GROUP;
   }
}
