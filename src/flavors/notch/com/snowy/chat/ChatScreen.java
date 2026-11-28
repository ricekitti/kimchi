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
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ChatScreen extends axu {
   private static String conv = S.d("W2bQKisVGa2ohOL1", -95051700);
   private final axu parent;
   private final ChatClient chat = ChatClient.get();
   private ChatScreen.Mode mode = ChatScreen.Mode.CHAT;
   private avw input;
   private avw addFriend;
   private avw nameField;
   private avw groupName;
   private avw groupAdd;
   private final Set<String> picked = new HashSet<>();
   private int scroll;
   private int sideScroll;
   private final List<int[]> hitBoxes = new ArrayList<>();
   private final List<Runnable> hitActions = new ArrayList<>();
   private final SimpleDateFormat clock = new SimpleDateFormat(S.d("34ktkS0GHk42vw==", 920728211));
   private int px;
   private int py;
   private int pw;
   private int ph;
   private int sideW;
   private int mx;
   private int mw;

   public ChatScreen(axu var1) {
      this.parent = var1;
   }

   public void b() {
      Keyboard.enableRepeatEvents(true);
      this.pw = Math.min(620, this.l - 24);
      this.ph = Math.min(340, this.m - 24);
      this.px = (this.l - this.pw) / 2;
      this.py = (this.m - this.ph) / 2;
      this.sideW = 150;
      this.mx = this.px + this.sideW + 16;
      this.mw = this.pw - this.sideW - 24;
      this.input = this.field(this.input, this.mx + 4, this.py + this.ph - 26, this.mw - 8, 18, 240);
      this.addFriend = this.field(this.addFriend, this.mx + 4, this.py + 74, this.mw - 110, 16, 16);
      this.nameField = this.field(this.nameField, this.mx + 4, this.py + 34, this.mw - 110, 16, 16);
      this.groupName = this.field(this.groupName, this.mx + 4, this.py + 34, this.mw - 110, 16, 24);
      this.groupAdd = this.field(this.groupAdd, this.mx + this.mw - 170, this.py + 10, 110, 14, 16);
      this.input.b(true);
      this.chat.screen(true, this.mode == ChatScreen.Mode.CHAT ? conv : null);
   }

   private avw field(avw var1, int var2, int var3, int var4, int var5, int var6) {
      avw var7 = new avw(0, this.q, var2, var3, var4, var5);
      var7.f(var6);
      var7.a(false);
      if (var1 != null) {
         var7.a(var1.b());
      }

      return var7;
   }

   public void m() {
      Keyboard.enableRepeatEvents(false);
      this.chat.screen(false, null);
   }

   public boolean d() {
      return false;
   }

   public void a(int var1, int var2, float var3) {
      this.hitBoxes.clear();
      this.hitActions.clear();
      avp.a(0, 0, this.l, this.m, 1879048192);
      HudStyle.card(this.px, this.py, this.pw, this.ph, 8.0F, 0.95F);
      this.drawSide(var1, var2);
      avp.a(this.px + this.sideW + 8, this.py + 8, this.px + this.sideW + 9, this.py + this.ph - 8, 822083583);
      if (this.chat.needsName()) {
         this.drawNamePrompt(var1, var2);
         String var5 = this.chat.status();
         if (!var5.isEmpty()) {
            this.q.a(S.d("CWwxNQ==", -1666081469) + var5, this.px + 10, this.py + this.ph + 4, -1);
         }

         super.a(var1, var2, var3);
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
            this.q.a(S.d("/oE/CQ==", 420728126) + this.q.a(var4, this.pw - 20), this.px + 10, this.py + this.ph + 4, -1);
         }

         super.a(var1, var2, var3);
      }
   }

   private void drawSide(int var1, int var2) {
      int var3 = this.px + 8;
      int var4 = this.py + 8;
      this.q.a(S.d("8PNvzkLOTf+uxZCDy/4auCuOce1EyA==", 1675031513), var3 + 2, var4 + 2, Theme.accent());
      String var5 = this.chat.signedIn() ? S.d("KxHmVyyo", -1108399326) + this.chat.myName() : S.d("ZEWcuprtdJVhxpsUUDV1hHXeflBnM7HSCMw=", -1065279785);
      this.q.a(var5, var3 + 2, var4 + 13, HudStyle.textDim());
      int var6 = var4 + 28;
      int var7 = this.py + this.ph - 52;
      ArrayList var8 = new ArrayList();
      var8.add(new String[]{S.d("atSX4lkrKrqAt4Cz", 943547325), S.d("/4Vri6XtmHL9IJ8oY+R2Sw==", 2072532983), S.d("7MtAgQ==", 443941094)});

      for (ChatClient.Group var10 : this.chat.groups()) {
         var8.add(new String[]{S.d("p6T7igiVYB3d1oVd", 1332461372) + var10.id, S.d("hjUrAA==", -1179818003) + var10.name, S.d("cqNugw==", 952187467)});
      }

      for (ChatClient.Friend var22 : this.chat.friends()) {
         var8.add(new String[]{S.d("HEcUv6Gp", 998121210) + var22.name, var22.name, var22.online ? S.d("Hgg=", 272479462) : S.d("tVE=", -1771551122)});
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
            avp.a(var3, var13, var3 + this.sideW, var13 + var21 - 1, var14 ? 1073741824 | Theme.accent() & 16777215 : 419430399);
         }

         int var16 = var3 + 4;
         if (!S.d("KqxidQ==", 1944585456).equals(var12[2])) {
            avp.a(var16, var13 + 6, var16 + 4, var13 + 10, S.d("KlQ=", -1860974069).equals(var12[2]) ? -11141291 : -8947849);
            var16 += 8;
         }

         this.q.a(this.q.a(var12[1], this.sideW - 30), var16, var13 + 4, var14 ? -1 : HudStyle.text());
         int var17 = this.chat.unread(var12[0]);
         if (var17 > 0) {
            String var18 = var17 > 99 ? S.d("bOzZEIfo", -1844638742) : String.valueOf(var17);
            int var19 = this.q.a(var18) + 6;
            avp.a(var3 + this.sideW - var19 - 3, var13 + 3, var3 + this.sideW - 3, var13 + 13, Theme.accent());
            this.q.a(var18, var3 + this.sideW - var19, var13 + 4, -16248289);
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
         S.d("/5dA74Ew0M1pvcqFqyQ=", -1390513107) + (var24 > 0 ? S.d("E8RjQTLUcu8=", 582744272) + var24 + S.d("lwE=", -1719812769) : ""),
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
         S.d("lJAC7nspjXPKrCsXZgIYBJTY/aXC+w==", -1791223633),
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
      this.input.b(true);
      this.chat.screen(true, var1);
   }

   private void drawChat(int var1, int var2) {
      int var3 = this.py + 8;
      this.q.a(this.chat.title(conv), this.mx + 4, var3 + 4, -1);
      byte var4 = 22;
      if (conv.startsWith(S.d("LagkNDB7R88JYUrq", -2127233781))) {
         final ChatClient.Group var5 = this.group(conv);
         if (var5 != null) {
            this.q.a(this.q.a(join(var5.members), this.mw - 190), this.mx + 4 + this.q.a(this.chat.title(conv)) + 8, var3 + 4, HudStyle.textDim());
            this.box(this.groupAdd);
            if (this.groupAdd.b().isEmpty() && !this.groupAdd.m()) {
               this.q.a(S.d("aUnE51bfIe3/ao5JIbbXIN28ut+WAS/+", 374423932), this.groupAdd.a + 2, this.groupAdd.f + 3, -9408400);
            }

            this.groupAdd.g();
            this.button(this.mx + this.mw - 56, var3 + 2, 24, 14, S.d("gnQJcBKe", 1590826009), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  String var1x = ChatScreen.this.groupAdd.b().trim();
                  if (!var1x.isEmpty()) {
                     ChatScreen.this.chat.addToGroup(var5.id, var1x);
                     ChatScreen.this.groupAdd.a("");
                  }
               }
            });
            this.button(this.mx + this.mw - 30, var3 + 2, 30, 14, S.d("2mFH6vIdq8Othw==", 1344528869), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  ChatScreen.this.chat.leaveGroup(var5.id);
                  ChatScreen.this.show(S.d("fQo/FdIKcHDIuxFj", 1460473948));
               }
            });
         }
      }

      avp.a(this.mx, var3 + var4 - 4, this.mx + this.mw, var3 + var4 - 3, 553648127);
      int var14 = var3 + var4;
      int var6 = this.py + this.ph - 32;
      ArrayList var7 = new ArrayList();

      for (ChatClient.Message var9 : this.chat.messages(conv)) {
         boolean var10 = var9.from.equalsIgnoreCase(this.chat.myName());
         String var11 = S.d("fFKvpQ==", -680142660)
            + this.clock.format(new Date(var9.at * 1000L))
            + S.d("96o=", 412742207)
            + (var10 ? S.d("qACOAg==", -1004928325) : S.d("NJESFw==", -576277066))
            + var9.from
            + S.d("pRpymeZCQZEfgQJL", 544614897);
         var7.addAll(this.q.c(var11 + var9.text, this.mw - 10));
      }

      int var15 = this.q.a + 1;
      int var16 = Math.max(1, (var6 - var14) / var15);
      this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, var7.size() - var16)));
      int var17 = var7.size() - this.scroll;
      int var18 = Math.max(0, var17 - var16);
      int var12 = var6 - (var17 - var18) * var15;

      for (int var13 = var18; var13 < var17; var13++) {
         this.q.a((String)var7.get(var13), this.mx + 4, var12, -1);
         var12 += var15;
      }

      if (var7.isEmpty()) {
         String var19 = this.chat.signedIn()
            ? S.d("RLzYcBG+usH4n7/h3F7HUJ2TPo+hNyhmvFWd5q/8sLx5D8oYPj+gnecS2HzzmL68LSAItw==", -2082914193)
            : S.d("33Gh+qQ9zUEs5FzfNaEghbntnJ06eLPg7Ew=", 624501995);
         this.q.a(var19, this.mx + (this.mw - this.q.a(var19)) / 2, (var14 + var6) / 2, HudStyle.textDim());
      }

      this.box(this.input);
      if (this.input.b().isEmpty()) {
         this.q.a(S.d("cQzPKc6bC7h1yRwKh9G68w==", -885367236) + this.chat.title(conv), this.input.a + 2, this.input.f + 5, -9408400);
      }

      this.input.f += 4;
      this.input.g();
      this.input.f -= 4;
   }

   private void drawFriends(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 10;
      this.q.a(S.d("qkDUdQIus2KTBLBprm+sfhxX82xKh61Wc1nt/MXDYigiteJ+KCRWpg==", 285133753) + this.chat.myName(), var3, var4 + 4, -1);
      var4 += 46;
      this.q.a(S.d("HXKvKnGgA0m9tVvtyPpZ3hm60XLZx1Pz3K1j3gHziXoBW3HBvZTVdq5ByYBc90cMVnY=", 643796743), var3, var4 + 4, HudStyle.textDim());
      var4 += 18;
      this.box(this.addFriend);
      this.addFriend.g();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("vX+m94egPjQnMYJaNVlMjfW2PY5U6inV", 1154835321), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.addFriend.b().trim().isEmpty()) {
               ChatScreen.this.chat.friend(S.d("sU0IHuChkJ+BvFXTZR4=", -1190816109), ChatScreen.this.addFriend.b().trim());
               ChatScreen.this.addFriend.a("");
            }
         }
      });
      var4 += 26;
      int var5 = this.py + this.ph - 10;

      for (String var7 : this.chat.incoming()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.q.a(S.d("QGdVOA==", 1090300210) + var7 + S.d("9cT2qbO+5GtUOxkTCWMLKxL7tUWCXdwq7LvWO1X9YG/E8XuiaOYdWQOV8Xs=", 1453707556), var3, var4 + 4, -1);
         this.button(
            this.mx + this.mw - 120,
            var4,
            56,
            16,
            S.d("X2yzwZ5lC4rpcetA", -205316238),
            false,
            var1,
            var2,
            this.action(S.d("i9xNEuyD0NFiHtyj", -1949780320), var7)
         );
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("1Vj4rb3MQHU0japqOc0=", 1214002925),
            false,
            var1,
            var2,
            this.action(S.d("l1+kkZ4M4K8InwieflM=", -1198662871), var7)
         );
         var4 += 19;
      }

      for (String var16 : this.chat.outgoing()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.q.a(S.d("6+OLLDFm/gLseP05Kyl1ieNjYEA=", -1011713111) + var16, var3, var4 + 4, -1);
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("bNHrOan1/wSUIpty", 1987463307),
            false,
            var1,
            var2,
            this.action(S.d("TMxNUf9s9DcnlOQk", 537576588), var16)
         );
         var4 += 19;
      }

      var4 += 4;
      this.q.a(S.d("52jyF1Kd3Pbc8hSiZHs=", 69888201), var3, var4 + 4, HudStyle.textDim());
      var4 += 16;
      List var15 = this.chat.friends();
      if (var15.isEmpty()) {
         this.q.a(S.d("Gb/mgf/fq2RH4nWNlBBQoibTsxwzN3ba5Xu7Qq6TtFufMDOmw4KuYKuvpfDbZf2/q3WEu98mHsLLIH+VV2CEaZEAJJv1F00q", -1699025537), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var8 : var15) {
         if (var4 > var5 - 16) {
            break;
         }

         avp.a(var3, var4 + 6, var3 + 4, var4 + 10, var8.online ? -11141291 : -8947849);
         this.q.a(var8.name, var3 + 8, var4 + 4, -1);
         this.button(this.mx + this.mw - 120, var4, 56, 16, S.d("Ja6i7zV7O08cBY0QXGc=", -1175405541), false, var1, var2, new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.show(S.d("KXZtt1hL", -1288498132) + var8.name);
            }
         });
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("mUGHl4+wYUNYDIIW", -1517460114),
            false,
            var1,
            var2,
            this.action(S.d("JF4ZpY0XLUsJ9zDJ", 573998451), var8.name)
         );
         var4 += 19;
      }
   }

   private void drawNamePrompt(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 40;
      this.q.a(S.d("JkCVThOmvUXARyHDKJbgoxO2VTBvenBYGbqNEWzcLKZEkpeWkDwTsdr4/64AUQ==", -1272015045), var3, var4, -1);
      this.q
         .a(
            S.d(
               "4x1er8pzIj29mpbBZImGCW6QopEBsldtXGkBfdYyhfJo2GALsmDWDolZaqOeaWMo1pm19kex02UExflQmDWhhR6cIKhV0XN+3wAkFipsvufYMB83ex3wZkmy8Zv4fp689eLpg/msmm44X+ujIrb9kpPoBatij9BWCf1G3cQiyUJUS2h5+Nn5ufbGvl2fjQBiVqpn8g==",
               897031143
            ),
            var3,
            var4 + 12,
            HudStyle.textDim()
         );
      this.nameField.f = var4 + 32;
      this.box(this.nameField);
      if (this.nameField.b().isEmpty() && !this.nameField.m()) {
         this.q
            .a(S.d("5l1QAWlxmUVu1PZEpqiT9YtAJ25SZQl3eGN3Zes2RnKIEBwtuzPjHnEYwkBHVlrgEGo=", -1458413596), this.nameField.a + 2, this.nameField.f + 4, -9408400);
      }

      this.nameField.g();
      this.button(this.mx + this.mw - 100, var4 + 30, 96, 16, S.d("xHjvN1XGJ64=", 2063432106), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.nameField.b().trim().isEmpty()) {
               ChatScreen.this.chat.chooseName(ChatScreen.this.nameField.b().trim());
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
      this.q
         .a(
            S.d("bwfi9ATeIoljGcOlriA3RE8NOGAZIaHo59lMskoVNam40KAtUxFmpj/BNTYDtFBGi81eJ5Ph/1pr/FD/pDNPZXwXsw3eUcZjUTXIx75Nt4AL+A==", -1829043865),
            var3,
            var4 + 4,
            -1
         );
      var4 += 24;
      this.box(this.groupName);
      if (this.groupName.b().isEmpty() && !this.groupName.m()) {
         this.q.a(S.d("lgzU5BJjOSywh/WdWfuSRky+Kkc=", 2024682883), this.groupName.a + 2, this.groupName.f + 4, -9408400);
      }

      this.groupName.g();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("jLRkbn0Fvmwe7AzR", 1987813671), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            String var1x = ChatScreen.this.groupName.b().trim();
            if (!var1x.isEmpty() && !ChatScreen.this.picked.isEmpty()) {
               ChatScreen.this.chat.createGroup(var1x, new ArrayList<>(ChatScreen.this.picked));
               ChatScreen.this.groupName.a("");
               ChatScreen.this.picked.clear();
               ChatScreen.this.show(S.d("rcvWF8AlcY/JJxhk", -876463180));
            }
         }
      });
      var4 += 26;
      List var5 = this.chat.friends();
      if (var5.isEmpty()) {
         this.q.a(S.d("5uv9lUuKmeLl41dp8bECyJsI2WUL0YIS9eJ+j42HE/oWhFfq9YNTDhP3fNdo69QbIcfXSxnLRh27cmOT", 820732388), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var7 : var5) {
         if (var4 > this.py + this.ph - 26) {
            break;
         }

         boolean var8 = this.picked.contains(var7.name);
         avp.a(var3, var4 + 3, var3 + 10, var4 + 13, var8 ? Theme.accent() : 1090519039);
         this.q.a(var7.name, var3 + 16, var4 + 4, var8 ? -1 : HudStyle.text());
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

   private void box(avw var1) {
      avp.a(var1.a - 2, var1.f - 2, var1.a + var1.p() + 2, var1.f + 14, var1.m() ? 1342177280 | Theme.accent() & 16777215 : 1073741824);
   }

   private void button(int var1, int var2, int var3, int var4, String var5, boolean var6, int var7, int var8, Runnable var9) {
      boolean var10 = inside(var7, var8, var1, var2, var3, var4);
      avp.a(var1, var2, var1 + var3, var2 + var4, var6 ? Theme.accent() : (var10 ? 1090519039 : 637534207));
      int var11 = this.q.a(var5);
      this.q.a(var5, var1 + (var3 - var11) / 2, var2 + (var4 - 8) / 2, var6 ? -16248289 : -1);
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
         if (var1.equals(S.d("Q4g09woO8aYA/G7i", -1426443801) + var3.id)) {
            return var3;
         }
      }

      return null;
   }

   private static String join(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("oQqbJw==", 1414423813)).append(var3);
      }

      return var1.toString();
   }

   private List<avw> fields() {
      ArrayList var1 = new ArrayList();
      if (this.chat.needsName()) {
         var1.add(this.nameField);
         return var1;
      }

      if (this.mode == ChatScreen.Mode.CHAT) {
         var1.add(this.input);
         if (conv.startsWith(S.d("pzO8219LlYCw0Ucm", 705166476))) {
            var1.add(this.groupAdd);
         }
      } else if (this.mode == ChatScreen.Mode.FRIENDS) {
         var1.add(this.addFriend);
      } else {
         var1.add(this.groupName);
      }

      return var1;
   }

   protected void a(int var1, int var2, int var3) throws IOException {
      for (avw var5 : this.fields()) {
         var5.a(var1, var2, var3);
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

      super.a(var1, var2, var3);
   }

   protected void a(char var1, int var2) throws IOException {
      if (var2 == 1) {
         this.j.a(this.parent);
      } else if ((var2 == 28 || var2 == 156) && this.chat.needsName()) {
         if (!this.nameField.b().trim().isEmpty()) {
            this.chat.chooseName(this.nameField.b().trim());
         }
      } else {
         if (var2 == 28 || var2 == 156) {
            if (this.mode == ChatScreen.Mode.CHAT && this.input.m() && !this.input.b().trim().isEmpty()) {
               this.chat.send(conv, this.input.b().trim());
               this.input.a("");
               this.scroll = 0;
               return;
            }

            if (this.mode == ChatScreen.Mode.FRIENDS && this.addFriend.m() && !this.addFriend.b().trim().isEmpty()) {
               this.chat.friend(S.d("MTNANwGSPqlDZZEeksM=", -1755983947), this.addFriend.b().trim());
               this.addFriend.a("");
               return;
            }
         }

         for (avw var4 : this.fields()) {
            if (var4.m()) {
               var4.a(var1, var2);
               return;
            }
         }
      }
   }

   public void k() throws IOException {
      super.k();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         int var2 = Mouse.getEventX() * this.l / this.j.d;
         int var3 = var1 > 0 ? 3 : -3;
         if (var2 < this.px + this.sideW + 8) {
            this.sideScroll = Math.max(0, this.sideScroll - (var1 > 0 ? 1 : -1));
         } else {
            this.scroll = Math.max(0, this.scroll + var3);
         }
      }
   }

   public void e() {
      for (avw var2 : this.fields()) {
         var2.a();
      }
   }

   private enum Mode {
      CHAT,
      FRIENDS,
      NEW_GROUP;
   }
}
