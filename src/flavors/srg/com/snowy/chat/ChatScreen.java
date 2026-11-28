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
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class ChatScreen extends GuiScreen {
   private static String conv = S.d("CiQNcs1S4RT0RxF1", 1591488257);
   private final GuiScreen parent;
   private final ChatClient chat = ChatClient.get();
   private ChatScreen.Mode mode = ChatScreen.Mode.CHAT;
   private GuiTextField input;
   private GuiTextField addFriend;
   private GuiTextField nameField;
   private GuiTextField groupName;
   private GuiTextField groupAdd;
   private final Set<String> picked = new HashSet<>();
   private int scroll;
   private int sideScroll;
   private final List<int[]> hitBoxes = new ArrayList<>();
   private final List<Runnable> hitActions = new ArrayList<>();
   private final SimpleDateFormat clock = new SimpleDateFormat(S.d("tcp4l8CBgoqC+A==", -91187640));
   private int px;
   private int py;
   private int pw;
   private int ph;
   private int sideW;
   private int mx;
   private int mw;

   public ChatScreen(GuiScreen var1) {
      this.parent = var1;
   }

   public void func_73866_w_() {
      Keyboard.enableRepeatEvents(true);
      this.pw = Math.min(620, this.field_146294_l - 24);
      this.ph = Math.min(340, this.field_146295_m - 24);
      this.px = (this.field_146294_l - this.pw) / 2;
      this.py = (this.field_146295_m - this.ph) / 2;
      this.sideW = 150;
      this.mx = this.px + this.sideW + 16;
      this.mw = this.pw - this.sideW - 24;
      this.input = this.field(this.input, this.mx + 4, this.py + this.ph - 26, this.mw - 8, 18, 240);
      this.addFriend = this.field(this.addFriend, this.mx + 4, this.py + 74, this.mw - 110, 16, 16);
      this.nameField = this.field(this.nameField, this.mx + 4, this.py + 34, this.mw - 110, 16, 16);
      this.groupName = this.field(this.groupName, this.mx + 4, this.py + 34, this.mw - 110, 16, 24);
      this.groupAdd = this.field(this.groupAdd, this.mx + this.mw - 170, this.py + 10, 110, 14, 16);
      this.input.func_146195_b(true);
      this.chat.screen(true, this.mode == ChatScreen.Mode.CHAT ? conv : null);
   }

   private GuiTextField field(GuiTextField var1, int var2, int var3, int var4, int var5, int var6) {
      GuiTextField var7 = new GuiTextField(0, this.field_146289_q, var2, var3, var4, var5);
      var7.func_146203_f(var6);
      var7.func_146185_a(false);
      if (var1 != null) {
         var7.func_146180_a(var1.func_146179_b());
      }

      return var7;
   }

   public void func_146281_b() {
      Keyboard.enableRepeatEvents(false);
      this.chat.screen(false, null);
   }

   public boolean func_73868_f() {
      return false;
   }

   public void func_73863_a(int var1, int var2, float var3) {
      this.hitBoxes.clear();
      this.hitActions.clear();
      Gui.func_73734_a(0, 0, this.field_146294_l, this.field_146295_m, 1879048192);
      HudStyle.card(this.px, this.py, this.pw, this.ph, 8.0F, 0.95F);
      this.drawSide(var1, var2);
      Gui.func_73734_a(this.px + this.sideW + 8, this.py + 8, this.px + this.sideW + 9, this.py + this.ph - 8, 822083583);
      if (this.chat.needsName()) {
         this.drawNamePrompt(var1, var2);
         String var5 = this.chat.status();
         if (!var5.isEmpty()) {
            this.field_146289_q.func_175063_a(S.d("ypQBtQ==", 1148370460) + var5, this.px + 10, this.py + this.ph + 4, -1);
         }

         super.func_73863_a(var1, var2, var3);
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
            this.field_146289_q
               .func_175063_a(S.d("OxIQVQ==", 279176134) + this.field_146289_q.func_78269_a(var4, this.pw - 20), this.px + 10, this.py + this.ph + 4, -1);
         }

         super.func_73863_a(var1, var2, var3);
      }
   }

   private void drawSide(int var1, int var2) {
      int var3 = this.px + 8;
      int var4 = this.py + 8;
      this.field_146289_q.func_175063_a(S.d("wV0LIzmiUJV6W0YtUSA/MqVfCbSumA==", 122639137), var3 + 2, var4 + 2, Theme.accent());
      String var5 = this.chat.signedIn() ? S.d("fhtSfkYJ", -1092314197) + this.chat.myName() : S.d("96IUKwoZvICssAOFzO5MOTHTkvz4yI3vIt0=", 637814090);
      this.field_146289_q.func_175063_a(var5, var3 + 2, var4 + 13, HudStyle.textDim());
      int var6 = var4 + 28;
      int var7 = this.py + this.ph - 52;
      ArrayList var8 = new ArrayList();
      var8.add(new String[]{S.d("oA+0lAgzTqw4KIwz", 342589657), S.d("amaGrm16Fpntc87avXKXTg==", 1468668471), S.d("+ZNPYw==", -2087637080)});

      for (ChatClient.Group var10 : this.chat.groups()) {
         var8.add(new String[]{S.d("hx34GysJv4VZ2Qm/", -626719112) + var10.id, S.d("gn9s4Q==", 1574353165) + var10.name, S.d("MSyU/w==", -1053498429)});
      }

      for (ChatClient.Friend var22 : this.chat.friends()) {
         var8.add(new String[]{S.d("ErydRiKG", 616070858) + var22.name, var22.name, var22.online ? S.d("Jr8=", 181097683) : S.d("HRQ=", 1384168691)});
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
            Gui.func_73734_a(var3, var13, var3 + this.sideW, var13 + var21 - 1, var14 ? 1073741824 | Theme.accent() & 16777215 : 419430399);
         }

         int var16 = var3 + 4;
         if (!S.d("5ZOdvg==", -1565322256).equals(var12[2])) {
            Gui.func_73734_a(var16, var13 + 6, var16 + 4, var13 + 10, S.d("yL4=", 68988165).equals(var12[2]) ? -11141291 : -8947849);
            var16 += 8;
         }

         this.field_146289_q.func_175063_a(this.field_146289_q.func_78269_a(var12[1], this.sideW - 30), var16, var13 + 4, var14 ? -1 : HudStyle.text());
         int var17 = this.chat.unread(var12[0]);
         if (var17 > 0) {
            String var18 = var17 > 99 ? S.d("d6FL6lu1", -1209236371) : String.valueOf(var17);
            int var19 = this.field_146289_q.func_78256_a(var18) + 6;
            Gui.func_73734_a(var3 + this.sideW - var19 - 3, var13 + 3, var3 + this.sideW - 3, var13 + 13, Theme.accent());
            this.field_146289_q.func_78276_b(var18, var3 + this.sideW - var19, var13 + 4, -16248289);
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
         S.d("jI1GNaNNEDtEvjigoKc=", 2053327200) + (var24 > 0 ? S.d("YQK23Vaj5UU=", -280998751) + var24 + S.d("BLQ=", 2073689078) : ""),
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
         S.d("XTHSLfxc04y+CKJ+Z0lxlYZOjyfLQQ==", -141538004),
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
      this.input.func_146195_b(true);
      this.chat.screen(true, var1);
   }

   private void drawChat(int var1, int var2) {
      int var3 = this.py + 8;
      this.field_146289_q.func_175063_a(this.chat.title(conv), this.mx + 4, var3 + 4, -1);
      byte var4 = 22;
      if (conv.startsWith(S.d("UR6OtZQmpygoM+9Y", 1659830608))) {
         final ChatClient.Group var5 = this.group(conv);
         if (var5 != null) {
            this.field_146289_q
               .func_175063_a(
                  this.field_146289_q.func_78269_a(join(var5.members), this.mw - 190),
                  this.mx + 4 + this.field_146289_q.func_78256_a(this.chat.title(conv)) + 8,
                  var3 + 4,
                  HudStyle.textDim()
               );
            this.box(this.groupAdd);
            if (this.groupAdd.func_146179_b().isEmpty() && !this.groupAdd.func_146206_l()) {
               this.field_146289_q
                  .func_78276_b(
                     S.d("w/X13rR0RRBHZn+Pg6eQW6VSFuJtC0hR", 1463913344), this.groupAdd.field_146209_f + 2, this.groupAdd.field_146210_g + 3, -9408400
                  );
            }

            this.groupAdd.func_146194_f();
            this.button(this.mx + this.mw - 56, var3 + 2, 24, 14, S.d("mIZpvX0E", -81358482), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  String var1x = ChatScreen.this.groupAdd.func_146179_b().trim();
                  if (!var1x.isEmpty()) {
                     ChatScreen.this.chat.addToGroup(var5.id, var1x);
                     ChatScreen.this.groupAdd.func_146180_a("");
                  }
               }
            });
            this.button(this.mx + this.mw - 30, var3 + 2, 30, 14, S.d("HVQf+MkxfkogHg==", -12392187), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  ChatScreen.this.chat.leaveGroup(var5.id);
                  ChatScreen.this.show(S.d("e7hehZGGSAOylGiJ", 1549467485));
               }
            });
         }
      }

      Gui.func_73734_a(this.mx, var3 + var4 - 4, this.mx + this.mw, var3 + var4 - 3, 553648127);
      int var14 = var3 + var4;
      int var6 = this.py + this.ph - 32;
      ArrayList var7 = new ArrayList();

      for (ChatClient.Message var9 : this.chat.messages(conv)) {
         boolean var10 = var9.from.equalsIgnoreCase(this.chat.myName());
         String var11 = S.d("0v5qQA==", 741671432)
            + this.clock.format(new Date(var9.at * 1000L))
            + S.d("2kQ=", -2025745065)
            + (var10 ? S.d("Jm30rA==", 1814667825) : S.d("JEY8CA==", 634282346))
            + var9.from
            + S.d("zxZ7wGxFXXzv1/Ep", -1999432326);
         var7.addAll(this.field_146289_q.func_78271_c(var11 + var9.text, this.mw - 10));
      }

      int var15 = this.field_146289_q.field_78288_b + 1;
      int var16 = Math.max(1, (var6 - var14) / var15);
      this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, var7.size() - var16)));
      int var17 = var7.size() - this.scroll;
      int var18 = Math.max(0, var17 - var16);
      int var12 = var6 - (var17 - var18) * var15;

      for (int var13 = var18; var13 < var17; var13++) {
         this.field_146289_q.func_175063_a((String)var7.get(var13), this.mx + 4, var12, -1);
         var12 += var15;
      }

      if (var7.isEmpty()) {
         String var19 = this.chat.signedIn()
            ? S.d("qdM5Zs0UwKK62oV/VAKPvZkycdXd08DkMN5mc94Kmipgfy5eiEisO15/F43Itmi3+1Nz0w==", -2131213666)
            : S.d("/M7qMBQEeHkZcl19G7UvmMr4SBe18JedMkE=", -1730935558);
         this.field_146289_q.func_175063_a(var19, this.mx + (this.mw - this.field_146289_q.func_78256_a(var19)) / 2, (var14 + var6) / 2, HudStyle.textDim());
      }

      this.box(this.input);
      if (this.input.func_146179_b().isEmpty()) {
         this.field_146289_q
            .func_78276_b(
               S.d("/FH7wKOb7CpGPL7/366Dog==", 2008465408) + this.chat.title(conv), this.input.field_146209_f + 2, this.input.field_146210_g + 5, -9408400
            );
      }

      this.input.field_146210_g += 4;
      this.input.func_146194_f();
      this.input.field_146210_g -= 4;
   }

   private void drawFriends(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 10;
      this.field_146289_q.func_175063_a(S.d("8GNHq4Y5yF4YeNEUjFusluc/6SdZKa7uE/bVXMKL+0XmF1S4tk8IUg==", -2004474132) + this.chat.myName(), var3, var4 + 4, -1);
      var4 += 46;
      this.field_146289_q
         .func_175063_a(S.d("MKWgGvqGriArW8Lq0mCjYFVabboJ+TKU2ds1+7xG+3J1rDZccHSzsxgF8UNRwSRH3kI=", 799113556), var3, var4 + 4, HudStyle.textDim());
      var4 += 18;
      this.box(this.addFriend);
      this.addFriend.func_146194_f();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("QB5pIYq4FdRlL1VOVdAqw2z5t5cOJj+q", 138441154), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.addFriend.func_146179_b().trim().isEmpty()) {
               ChatScreen.this.chat.friend(S.d("e11/OSeObENI1W+xx2k=", -1047177806), ChatScreen.this.addFriend.func_146179_b().trim());
               ChatScreen.this.addFriend.func_146180_a("");
            }
         }
      });
      var4 += 26;
      int var5 = this.py + this.ph - 10;

      for (String var7 : this.chat.incoming()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.field_146289_q
            .func_175063_a(
               S.d("xLXOoQ==", -1266936171) + var7 + S.d("5vH67y006QNRKHx4UKdrmBgWGC4l48Gljwjn40L+cC9COicqqdgbZmuxjzw=", -1386422822), var3, var4 + 4, -1
            );
         this.button(
            this.mx + this.mw - 120,
            var4,
            56,
            16,
            S.d("vR2zbDPg2Rfg0mfu", 1742872594),
            false,
            var1,
            var2,
            this.action(S.d("XwqQHd1ryCg7v/tO", 264368449), var7)
         );
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("y7UFFJEem9kW/eE5UG8=", 1793102417),
            false,
            var1,
            var2,
            this.action(S.d("q9n/HrsgXMYcZdkWIPk=", -1229028581), var7)
         );
         var4 += 19;
      }

      for (String var16 : this.chat.outgoing()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.field_146289_q.func_175063_a(S.d("vbl0o//oUH5Ec6IRnTgdstVgYqA=", 12957276) + var16, var3, var4 + 4, -1);
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("oEUxn/09vw/tyJOT", -1691664204),
            false,
            var1,
            var2,
            this.action(S.d("MBZaSYiR+8BBjQAm", 1402998314), var16)
         );
         var4 += 19;
      }

      var4 += 4;
      this.field_146289_q.func_175063_a(S.d("juPoQIfm0nZCWRL6obM=", -904358845), var3, var4 + 4, HudStyle.textDim());
      var4 += 16;
      List var15 = this.chat.friends();
      if (var15.isEmpty()) {
         this.field_146289_q
            .func_175063_a(
               S.d("OS+KbfsTu2g23mI0BTSmkNa3PuUhg2Fmx/Pb3eGsBQ6Hd993zVsCFlZmsliXOPaDIClVRlT8CGT++Wo6UEzS2c38ULQZC4wY", -1337835974), var3, var4 + 4, -1
            );
      }

      for (final ChatClient.Friend var8 : var15) {
         if (var4 > var5 - 16) {
            break;
         }

         Gui.func_73734_a(var3, var4 + 6, var3 + 4, var4 + 10, var8.online ? -11141291 : -8947849);
         this.field_146289_q.func_175063_a(var8.name, var3 + 8, var4 + 4, -1);
         this.button(this.mx + this.mw - 120, var4, 56, 16, S.d("kGbOzKiiWzNR2OuN/to=", 960638433), false, var1, var2, new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.show(S.d("X3Xd321g", -1320800824) + var8.name);
            }
         });
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("vsbYaChao5KLmRpX", -1897277283),
            false,
            var1,
            var2,
            this.action(S.d("P1Zg1e6ndDCic6UM", 1632086345), var8.name)
         );
         var4 += 19;
      }
   }

   private void drawNamePrompt(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 40;
      this.field_146289_q.func_175063_a(S.d("tt81d1A0vvW+hGuHEmT9J4rU63IBUHqMnMOmEI6Ijgd9zXadKfAqObDXhvKZSg==", -1218235641), var3, var4, -1);
      this.field_146289_q
         .func_175063_a(
            S.d(
               "nBn1a4QzYeGupHJeSClmZoWE77CPpFoBcAChmvNGckLi5kw5hwo1uehJ7uhhxV/K+6nAh7TwtX+vhHB+OqZHQTnsShrKXEwbovw13s6+aa8iGUFcWhkJORkWl8eVcqS3/s7fBiApi6brcRFIVSP6tuH0JsOL5IUyBqGI4VLqS7kOgJp4iAeUdkuQUbEmexivxBUClA==",
               1799237464
            ),
            var3,
            var4 + 12,
            HudStyle.textDim()
         );
      this.nameField.field_146210_g = var4 + 32;
      this.box(this.nameField);
      if (this.nameField.func_146179_b().isEmpty() && !this.nameField.func_146206_l()) {
         this.field_146289_q
            .func_78276_b(
               S.d("E+8+HiBvoQwoQHVqEiV6MjwTHzNwIiK3xXXpKiHDT5B88cowtjEPspYXjsmGbun1Jk0=", -1866162022),
               this.nameField.field_146209_f + 2,
               this.nameField.field_146210_g + 4,
               -9408400
            );
      }

      this.nameField.func_146194_f();
      this.button(this.mx + this.mw - 100, var4 + 30, 96, 16, S.d("k1fXoY/fju4=", -1057583000), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.nameField.func_146179_b().trim().isEmpty()) {
               ChatScreen.this.chat.chooseName(ChatScreen.this.nameField.func_146179_b().trim());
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
      this.field_146289_q
         .func_175063_a(
            S.d("UucOjbjytoBFHkkj7Tzb8EGnZUMmXYp2TQgtE/hELBNBeUBmpIU+YoNBntWp6JloiEks92IhQx2pu8bkT1AxFQUz6RB5DmHT75Td04FFhQVWxw==", 705120648),
            var3,
            var4 + 4,
            -1
         );
      var4 += 24;
      this.box(this.groupName);
      if (this.groupName.func_146179_b().isEmpty() && !this.groupName.func_146206_l()) {
         this.field_146289_q
            .func_78276_b(S.d("+lx8+Fk9B2aG2vyr6za4mcjWips=", -1369326342), this.groupName.field_146209_f + 2, this.groupName.field_146210_g + 4, -9408400);
      }

      this.groupName.func_146194_f();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("iQSVS/hycN5qaSd4", 244301247), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            String var1x = ChatScreen.this.groupName.func_146179_b().trim();
            if (!var1x.isEmpty() && !ChatScreen.this.picked.isEmpty()) {
               ChatScreen.this.chat.createGroup(var1x, new ArrayList<>(ChatScreen.this.picked));
               ChatScreen.this.groupName.func_146180_a("");
               ChatScreen.this.picked.clear();
               ChatScreen.this.show(S.d("7U3YRPZkosour7fi", 56226768));
            }
         }
      });
      var4 += 26;
      List var5 = this.chat.friends();
      if (var5.isEmpty()) {
         this.field_146289_q
            .func_175063_a(S.d("w1rA6APhChImChrx/Bz49SxmP1HLgHupni7U8TMw+U/U7Jzcfp4BEAESOu4QfU0ENbRUYkTZkz1d3r0f", -411515831), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var7 : var5) {
         if (var4 > this.py + this.ph - 26) {
            break;
         }

         boolean var8 = this.picked.contains(var7.name);
         Gui.func_73734_a(var3, var4 + 3, var3 + 10, var4 + 13, var8 ? Theme.accent() : 1090519039);
         this.field_146289_q.func_175063_a(var7.name, var3 + 16, var4 + 4, var8 ? -1 : HudStyle.text());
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

   private void box(GuiTextField var1) {
      Gui.func_73734_a(
         var1.field_146209_f - 2,
         var1.field_146210_g - 2,
         var1.field_146209_f + var1.func_146200_o() + 2,
         var1.field_146210_g + 14,
         var1.func_146206_l() ? 1342177280 | Theme.accent() & 16777215 : 1073741824
      );
   }

   private void button(int var1, int var2, int var3, int var4, String var5, boolean var6, int var7, int var8, Runnable var9) {
      boolean var10 = inside(var7, var8, var1, var2, var3, var4);
      Gui.func_73734_a(var1, var2, var1 + var3, var2 + var4, var6 ? Theme.accent() : (var10 ? 1090519039 : 637534207));
      int var11 = this.field_146289_q.func_78256_a(var5);
      this.field_146289_q.func_175063_a(var5, var1 + (var3 - var11) / 2, var2 + (var4 - 8) / 2, var6 ? -16248289 : -1);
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
         if (var1.equals(S.d("R0e+agG9HAF7CTBH", 154735935) + var3.id)) {
            return var3;
         }
      }

      return null;
   }

   private static String join(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("ojM6Pg==", -1716376386)).append(var3);
      }

      return var1.toString();
   }

   private List<GuiTextField> fields() {
      ArrayList var1 = new ArrayList();
      if (this.chat.needsName()) {
         var1.add(this.nameField);
         return var1;
      }

      if (this.mode == ChatScreen.Mode.CHAT) {
         var1.add(this.input);
         if (conv.startsWith(S.d("O6doFmGx2K/Pktz3", 1398032329))) {
            var1.add(this.groupAdd);
         }
      } else if (this.mode == ChatScreen.Mode.FRIENDS) {
         var1.add(this.addFriend);
      } else {
         var1.add(this.groupName);
      }

      return var1;
   }

   protected void func_73864_a(int var1, int var2, int var3) throws IOException {
      for (GuiTextField var5 : this.fields()) {
         var5.func_146192_a(var1, var2, var3);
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

      super.func_73864_a(var1, var2, var3);
   }

   protected void func_73869_a(char var1, int var2) throws IOException {
      if (var2 == 1) {
         this.field_146297_k.func_147108_a(this.parent);
      } else if ((var2 == 28 || var2 == 156) && this.chat.needsName()) {
         if (!this.nameField.func_146179_b().trim().isEmpty()) {
            this.chat.chooseName(this.nameField.func_146179_b().trim());
         }
      } else {
         if (var2 == 28 || var2 == 156) {
            if (this.mode == ChatScreen.Mode.CHAT && this.input.func_146206_l() && !this.input.func_146179_b().trim().isEmpty()) {
               this.chat.send(conv, this.input.func_146179_b().trim());
               this.input.func_146180_a("");
               this.scroll = 0;
               return;
            }

            if (this.mode == ChatScreen.Mode.FRIENDS && this.addFriend.func_146206_l() && !this.addFriend.func_146179_b().trim().isEmpty()) {
               this.chat.friend(S.d("ZuQNMttPjL2zUSu+V9I=", -2058117023), this.addFriend.func_146179_b().trim());
               this.addFriend.func_146180_a("");
               return;
            }
         }

         for (GuiTextField var4 : this.fields()) {
            if (var4.func_146206_l()) {
               var4.func_146201_a(var1, var2);
               return;
            }
         }
      }
   }

   public void func_146274_d() throws IOException {
      super.func_146274_d();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         int var2 = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
         int var3 = var1 > 0 ? 3 : -3;
         if (var2 < this.px + this.sideW + 8) {
            this.sideScroll = Math.max(0, this.sideScroll - (var1 > 0 ? 1 : -1));
         } else {
            this.scroll = Math.max(0, this.scroll + var3);
         }
      }
   }

   public void func_73876_c() {
      for (GuiTextField var2 : this.fields()) {
         var2.func_146178_a();
      }
   }

   private enum Mode {
      CHAT,
      FRIENDS,
      NEW_GROUP;
   }
}
