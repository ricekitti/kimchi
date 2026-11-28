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
   private static String conv = S.d("gX9yGQ0Z5IeHW13X", -1939233596);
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
   private final SimpleDateFormat clock = new SimpleDateFormat(S.d("++19Dzsj4Wzm2w==", -551113068));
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

   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.pw = Math.min(620, this.width - 24);
      this.ph = Math.min(340, this.height - 24);
      this.px = (this.width - this.pw) / 2;
      this.py = (this.height - this.ph) / 2;
      this.sideW = 150;
      this.mx = this.px + this.sideW + 16;
      this.mw = this.pw - this.sideW - 24;
      this.input = this.field(this.input, this.mx + 4, this.py + this.ph - 26, this.mw - 8, 18, 240);
      this.addFriend = this.field(this.addFriend, this.mx + 4, this.py + 74, this.mw - 110, 16, 16);
      this.nameField = this.field(this.nameField, this.mx + 4, this.py + 34, this.mw - 110, 16, 16);
      this.groupName = this.field(this.groupName, this.mx + 4, this.py + 34, this.mw - 110, 16, 24);
      this.groupAdd = this.field(this.groupAdd, this.mx + this.mw - 170, this.py + 10, 110, 14, 16);
      this.input.setFocused(true);
      this.chat.screen(true, this.mode == ChatScreen.Mode.CHAT ? conv : null);
   }

   private GuiTextField field(GuiTextField var1, int var2, int var3, int var4, int var5, int var6) {
      GuiTextField var7 = new GuiTextField(0, this.fontRendererObj, var2, var3, var4, var5);
      var7.setMaxStringLength(var6);
      var7.setEnableBackgroundDrawing(false);
      if (var1 != null) {
         var7.setText(var1.getText());
      }

      return var7;
   }

   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.chat.screen(false, null);
   }

   public boolean doesGuiPauseGame() {
      return false;
   }

   public void drawScreen(int var1, int var2, float var3) {
      this.hitBoxes.clear();
      this.hitActions.clear();
      Gui.drawRect(0, 0, this.width, this.height, 1879048192);
      HudStyle.card(this.px, this.py, this.pw, this.ph, 8.0F, 0.95F);
      this.drawSide(var1, var2);
      Gui.drawRect(this.px + this.sideW + 8, this.py + 8, this.px + this.sideW + 9, this.py + this.ph - 8, 822083583);
      if (this.chat.needsName()) {
         this.drawNamePrompt(var1, var2);
         String var5 = this.chat.status();
         if (!var5.isEmpty()) {
            this.fontRendererObj.drawStringWithShadow(S.d("wHIZ+Q==", 1168126055) + var5, this.px + 10, this.py + this.ph + 4, -1);
         }

         super.drawScreen(var1, var2, var3);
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
            this.fontRendererObj
               .drawStringWithShadow(
                  S.d("XbKaRA==", -1081122568) + this.fontRendererObj.trimStringToWidth(var4, this.pw - 20), this.px + 10, this.py + this.ph + 4, -1
               );
         }

         super.drawScreen(var1, var2, var3);
      }
   }

   private void drawSide(int var1, int var2) {
      int var3 = this.px + 8;
      int var4 = this.py + 8;
      this.fontRendererObj.drawStringWithShadow(S.d("kisYemos/VvoiemIEUCzNbhTRetmOA==", 751581426), var3 + 2, var4 + 2, Theme.accent());
      String var5 = this.chat.signedIn() ? S.d("RuQxQaf9", -1797895950) + this.chat.myName() : S.d("hOel2jorRIzNOmesFn2p1ECXgpZaVeH8bJ8=", 55130860);
      this.fontRendererObj.drawStringWithShadow(var5, var3 + 2, var4 + 13, HudStyle.textDim());
      int var6 = var4 + 28;
      int var7 = this.py + this.ph - 52;
      ArrayList var8 = new ArrayList();
      var8.add(new String[]{S.d("dRYlxa8P4AjMeeKb", -674828459), S.d("Xk9f7lYVUAKC5R9pS7XxRQ==", -1772276052), S.d("VGKGzg==", 1059681962)});

      for (ChatClient.Group var10 : this.chat.groups()) {
         var8.add(new String[]{S.d("ADKwDOS+KcYqdWYw", -1122979405) + var10.id, S.d("V8WO9A==", 380203176) + var10.name, S.d("KEzBQA==", -975579992)});
      }

      for (ChatClient.Friend var22 : this.chat.friends()) {
         var8.add(new String[]{S.d("77pnNNww", -538535246) + var22.name, var22.name, var22.online ? S.d("lr0=", -2045523386) : S.d("0nA=", 1050317683)});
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
            Gui.drawRect(var3, var13, var3 + this.sideW, var13 + var21 - 1, var14 ? 1073741824 | Theme.accent() & 16777215 : 419430399);
         }

         int var16 = var3 + 4;
         if (!S.d("lvgtuQ==", -333064233).equals(var12[2])) {
            Gui.drawRect(var16, var13 + 6, var16 + 4, var13 + 10, S.d("UYo=", 972347717).equals(var12[2]) ? -11141291 : -8947849);
            var16 += 8;
         }

         this.fontRendererObj
            .drawStringWithShadow(this.fontRendererObj.trimStringToWidth(var12[1], this.sideW - 30), var16, var13 + 4, var14 ? -1 : HudStyle.text());
         int var17 = this.chat.unread(var12[0]);
         if (var17 > 0) {
            String var18 = var17 > 99 ? S.d("6zhZVoRB", -1822606295) : String.valueOf(var17);
            int var19 = this.fontRendererObj.getStringWidth(var18) + 6;
            Gui.drawRect(var3 + this.sideW - var19 - 3, var13 + 3, var3 + this.sideW - 3, var13 + 13, Theme.accent());
            this.fontRendererObj.drawString(var18, var3 + this.sideW - var19, var13 + 4, -16248289);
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
         S.d("o9fcEnHRSgSabn9/wxo=", -1158545379) + (var24 > 0 ? S.d("44TT4DFYp1U=", -2026164191) + var24 + S.d("I/Q=", 868736760) : ""),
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
         S.d("qtucxe1VR8SdZkSBsDXQuG2qboD3dw==", -686490529),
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
      this.input.setFocused(true);
      this.chat.screen(true, var1);
   }

   private void drawChat(int var1, int var2) {
      int var3 = this.py + 8;
      this.fontRendererObj.drawStringWithShadow(this.chat.title(conv), this.mx + 4, var3 + 4, -1);
      byte var4 = 22;
      if (conv.startsWith(S.d("7ghw0+1BfmdjofZ8", -344537044))) {
         final ChatClient.Group var5 = this.group(conv);
         if (var5 != null) {
            this.fontRendererObj
               .drawStringWithShadow(
                  this.fontRendererObj.trimStringToWidth(join(var5.members), this.mw - 190),
                  this.mx + 4 + this.fontRendererObj.getStringWidth(this.chat.title(conv)) + 8,
                  var3 + 4,
                  HudStyle.textDim()
               );
            this.box(this.groupAdd);
            if (this.groupAdd.getText().isEmpty() && !this.groupAdd.isFocused()) {
               this.fontRendererObj
                  .drawString(S.d("v+4/rtxZEB4i07iDf0SPLiXF+cdhdf8o", 126945672), this.groupAdd.xPosition + 2, this.groupAdd.yPosition + 3, -9408400);
            }

            this.groupAdd.drawTextBox();
            this.button(this.mx + this.mw - 56, var3 + 2, 24, 14, S.d("TSLQtAXK", -489126645), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  String var1x = ChatScreen.this.groupAdd.getText().trim();
                  if (!var1x.isEmpty()) {
                     ChatScreen.this.chat.addToGroup(var5.id, var1x);
                     ChatScreen.this.groupAdd.setText("");
                  }
               }
            });
            this.button(this.mx + this.mw - 30, var3 + 2, 30, 14, S.d("R4lqtTdO7GnDMQ==", -1678660301), false, var1, var2, new Runnable() {
               @Override
               public void run() {
                  ChatScreen.this.chat.leaveGroup(var5.id);
                  ChatScreen.this.show(S.d("MFcqfpoSItdRQXN7", 1193831093));
               }
            });
         }
      }

      Gui.drawRect(this.mx, var3 + var4 - 4, this.mx + this.mw, var3 + var4 - 3, 553648127);
      int var14 = var3 + var4;
      int var6 = this.py + this.ph - 32;
      ArrayList var7 = new ArrayList();

      for (ChatClient.Message var9 : this.chat.messages(conv)) {
         boolean var10 = var9.from.equalsIgnoreCase(this.chat.myName());
         String var11 = S.d("1SAlsw==", 1053168819)
            + this.clock.format(new Date(var9.at * 1000L))
            + S.d("4QA=", -1182774387)
            + (var10 ? S.d("ATpWUA==", 1578297089) : S.d("YrFmAA==", 1105905204))
            + var9.from
            + S.d("i0rv/N1c61yKCVyN", -170801144);
         var7.addAll(this.fontRendererObj.listFormattedStringToWidth(var11 + var9.text, this.mw - 10));
      }

      int var15 = this.fontRendererObj.FONT_HEIGHT + 1;
      int var16 = Math.max(1, (var6 - var14) / var15);
      this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, var7.size() - var16)));
      int var17 = var7.size() - this.scroll;
      int var18 = Math.max(0, var17 - var16);
      int var12 = var6 - (var17 - var18) * var15;

      for (int var13 = var18; var13 < var17; var13++) {
         this.fontRendererObj.drawStringWithShadow((String)var7.get(var13), this.mx + 4, var12, -1);
         var12 += var15;
      }

      if (var7.isEmpty()) {
         String var19 = this.chat.signedIn()
            ? S.d("xoFD1sxGRtUbay7QSflpJBzJzRZpYNPydAjYwWJqBF1k7gxBUvAa+WoYh3C03fjgufB61Q==", -244962606)
            : S.d("8MSmMABkjHAJKJ1LiS3HW0fePHWhYRmDMww=", 311934323);
         this.fontRendererObj
            .drawStringWithShadow(var19, this.mx + (this.mw - this.fontRendererObj.getStringWidth(var19)) / 2, (var14 + var6) / 2, HudStyle.textDim());
      }

      this.box(this.input);
      if (this.input.getText().isEmpty()) {
         this.fontRendererObj
            .drawString(S.d("RGZU3JAY5dze/t4LSUG7Bw==", -1617512320) + this.chat.title(conv), this.input.xPosition + 2, this.input.yPosition + 5, -9408400);
      }

      this.input.yPosition += 4;
      this.input.drawTextBox();
      this.input.yPosition -= 4;
   }

   private void drawFriends(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 10;
      this.fontRendererObj
         .drawStringWithShadow(S.d("RogZMoVLIsNwuLjJjiQOyxrJUh3lea1q46i3CiDtc7kmjqFCsvP0tw==", -1808070982) + this.chat.myName(), var3, var4 + 4, -1);
      var4 += 46;
      this.fontRendererObj
         .drawStringWithShadow(S.d("x5Xp1Nv/s/DrW/5dT8FbxkOIEPJsI+QX4f3tDVNuIr4XMVF2He3I/E1fD7AqxO62Qc8=", 304853248), var3, var4 + 4, HudStyle.textDim());
      var4 += 18;
      this.box(this.addFriend);
      this.addFriend.drawTextBox();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("rsrjb64LY2UXCHd/Z+L4tGOWH0Je3t/S", 1303908896), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.addFriend.getText().trim().isEmpty()) {
               ChatScreen.this.chat.friend(S.d("5DgCSH2on6G5ANlkL0I=", 2125504755), ChatScreen.this.addFriend.getText().trim());
               ChatScreen.this.addFriend.setText("");
            }
         }
      });
      var4 += 26;
      int var5 = this.py + this.ph - 10;

      for (String var7 : this.chat.incoming()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.fontRendererObj
            .drawStringWithShadow(
               S.d("ValTMQ==", 1083216709) + var7 + S.d("f+1AyjPA5SQHMK65KoTS7cWyQDO8jmMb07EEFan0Dkqa7R+xXHaZPvOHb+U=", -451421247), var3, var4 + 4, -1
            );
         this.button(
            this.mx + this.mw - 120,
            var4,
            56,
            16,
            S.d("U8njngmvg1LQbNKi", -1629266198),
            false,
            var1,
            var2,
            this.action(S.d("dGnaAuJAnBJEUUUa", 233808199), var7)
         );
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("oumOVA+aoTxr5m6mYsM=", -453710715),
            false,
            var1,
            var2,
            this.action(S.d("UKivmSOEm4EMujWwV88=", 150105079), var7)
         );
         var4 += 19;
      }

      for (String var16 : this.chat.outgoing()) {
         if (var4 > var5 - 16) {
            break;
         }

         this.fontRendererObj.drawStringWithShadow(S.d("FOqYh8wdSlXVMbYIT/IieARq5ec=", 2140949746) + var16, var3, var4 + 4, -1);
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("LfMdD882v0QFNKLP", -1810662344),
            false,
            var1,
            var2,
            this.action(S.d("/t9h92GyNqTjg0L+", 1891504664), var16)
         );
         var4 += 19;
      }

      var4 += 4;
      this.fontRendererObj.drawStringWithShadow(S.d("30fQb3N4B3ZjkP0vagE=", -607949625), var3, var4 + 4, HudStyle.textDim());
      var4 += 16;
      List var15 = this.chat.friends();
      if (var15.isEmpty()) {
         this.fontRendererObj
            .drawStringWithShadow(
               S.d("Tg/Nwc6AMxn8poPlx4rj0fTF104mu4/4mzttCRMfH/5KxgTBqlVvul0Y1uyDO+l++juOBF5lVLuZy3f1REJsTuHkOh8SAKKk", -107188821), var3, var4 + 4, -1
            );
      }

      for (final ChatClient.Friend var8 : var15) {
         if (var4 > var5 - 16) {
            break;
         }

         Gui.drawRect(var3, var4 + 6, var3 + 4, var4 + 10, var8.online ? -11141291 : -8947849);
         this.fontRendererObj.drawStringWithShadow(var8.name, var3 + 8, var4 + 4, -1);
         this.button(this.mx + this.mw - 120, var4, 56, 16, S.d("aHWh+oPtxeRVYKX3NWo=", 321896744), false, var1, var2, new Runnable() {
            @Override
            public void run() {
               ChatScreen.this.show(S.d("9Fx5s/eB", -58074702) + var8.name);
            }
         });
         this.button(
            this.mx + this.mw - 60,
            var4,
            56,
            16,
            S.d("O3hHf1anD2afZScX", 1338230519),
            false,
            var1,
            var2,
            this.action(S.d("R+FXGA6dwz4KbCrE", -1081028061), var8.name)
         );
         var4 += 19;
      }
   }

   private void drawNamePrompt(int var1, int var2) {
      int var3 = this.mx + 4;
      int var4 = this.py + 40;
      this.fontRendererObj.drawStringWithShadow(S.d("pC1dL88mO7IqbCsjSx/wntnelHDV14wRmzB6mDK02797hL+OziwJcjDcJafAWw==", 2049562304), var3, var4, -1);
      this.fontRendererObj
         .drawStringWithShadow(
            S.d(
               "hf8E430Vy/4BHcHsvAfT2c3mmc2u7zusslwEwF0rH5RQMhBYpkm2qBG+YWnZJuLkOYirmB4pOL5SJzq+I8S8uJDlu0u9hJp9sykdGl4D0OQzdtiSvpzHaX/6V80akKbm/mTY9G22wpH2BC0AhTi0MgMoCOgeoZdedHxsdimhlBK/hYpC/4EZz70NPEJzULqZtJDKGQ==",
               -907510715
            ),
            var3,
            var4 + 12,
            HudStyle.textDim()
         );
      this.nameField.yPosition = var4 + 32;
      this.box(this.nameField);
      if (this.nameField.getText().isEmpty() && !this.nameField.isFocused()) {
         this.fontRendererObj
            .drawString(
               S.d("fI9AKVZEZb7VVBNVCcAhxT5TEcMFmJlveh9k/eXsrWrt4dmnBwaLRJUhbMGmyl6WmUk=", 614666422),
               this.nameField.xPosition + 2,
               this.nameField.yPosition + 4,
               -9408400
            );
      }

      this.nameField.drawTextBox();
      this.button(this.mx + this.mw - 100, var4 + 30, 96, 16, S.d("HQfE7bsNLjE=", 1165289403), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            if (!ChatScreen.this.nameField.getText().trim().isEmpty()) {
               ChatScreen.this.chat.chooseName(ChatScreen.this.nameField.getText().trim());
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
      this.fontRendererObj
         .drawStringWithShadow(
            S.d("ik0hQ5bga84gBsY7AT22l9bE3OBHCM0tsALC4GJwBOpYGtgKmWaKT2wsNKLVKZu5vl70c/DL+mpdoQFaIdQ2e1D6FJ5fdhrEwM29c6Txb7Ch9w==", 1126511635),
            var3,
            var4 + 4,
            -1
         );
      var4 += 24;
      this.box(this.groupName);
      if (this.groupName.getText().isEmpty() && !this.groupName.isFocused()) {
         this.fontRendererObj
            .drawString(S.d("DLa+j7s0WU6Cx/xA989nKYEskgA=", -1595996662), this.groupName.xPosition + 2, this.groupName.yPosition + 4, -9408400);
      }

      this.groupName.drawTextBox();
      this.button(this.mx + this.mw - 100, var4, 96, 16, S.d("Pd9cjd0nkVMbRl35", 437705042), false, var1, var2, new Runnable() {
         @Override
         public void run() {
            String var1x = ChatScreen.this.groupName.getText().trim();
            if (!var1x.isEmpty() && !ChatScreen.this.picked.isEmpty()) {
               ChatScreen.this.chat.createGroup(var1x, new ArrayList<>(ChatScreen.this.picked));
               ChatScreen.this.groupName.setText("");
               ChatScreen.this.picked.clear();
               ChatScreen.this.show(S.d("zDme2p/tBLOpY7EX", 1520043612));
            }
         }
      });
      var4 += 26;
      List var5 = this.chat.friends();
      if (var5.isEmpty()) {
         this.fontRendererObj
            .drawStringWithShadow(S.d("EiFlltb+RXYg/eP35rZqKBcDw4zKcItUCYj2W4LiAdaPQhXSE2lzHOPOP8nyOcnQYxF+KJiW46jMY6L5", -1973335701), var3, var4 + 4, -1);
      }

      for (final ChatClient.Friend var7 : var5) {
         if (var4 > this.py + this.ph - 26) {
            break;
         }

         boolean var8 = this.picked.contains(var7.name);
         Gui.drawRect(var3, var4 + 3, var3 + 10, var4 + 13, var8 ? Theme.accent() : 1090519039);
         this.fontRendererObj.drawStringWithShadow(var7.name, var3 + 16, var4 + 4, var8 ? -1 : HudStyle.text());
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
      Gui.drawRect(
         var1.xPosition - 2,
         var1.yPosition - 2,
         var1.xPosition + var1.getWidth() + 2,
         var1.yPosition + 14,
         var1.isFocused() ? 1342177280 | Theme.accent() & 16777215 : 1073741824
      );
   }

   private void button(int var1, int var2, int var3, int var4, String var5, boolean var6, int var7, int var8, Runnable var9) {
      boolean var10 = inside(var7, var8, var1, var2, var3, var4);
      Gui.drawRect(var1, var2, var1 + var3, var2 + var4, var6 ? Theme.accent() : (var10 ? 1090519039 : 637534207));
      int var11 = this.fontRendererObj.getStringWidth(var5);
      this.fontRendererObj.drawStringWithShadow(var5, var1 + (var3 - var11) / 2, var2 + (var4 - 8) / 2, var6 ? -16248289 : -1);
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
         if (var1.equals(S.d("B98J9r9D3o86kBSc", -1204434647) + var3.id)) {
            return var3;
         }
      }

      return null;
   }

   private static String join(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      for (String var3 : var0) {
         var1.append(var1.length() == 0 ? "" : S.d("b4sJOQ==", -1881247021)).append(var3);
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
         if (conv.startsWith(S.d("FUJfLQLuorFW6hdp", 395471148))) {
            var1.add(this.groupAdd);
         }
      } else if (this.mode == ChatScreen.Mode.FRIENDS) {
         var1.add(this.addFriend);
      } else {
         var1.add(this.groupName);
      }

      return var1;
   }

   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      for (GuiTextField var5 : this.fields()) {
         var5.mouseClicked(var1, var2, var3);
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

      super.mouseClicked(var1, var2, var3);
   }

   protected void keyTyped(char var1, int var2) throws IOException {
      if (var2 == 1) {
         this.mc.displayGuiScreen(this.parent);
      } else if ((var2 == 28 || var2 == 156) && this.chat.needsName()) {
         if (!this.nameField.getText().trim().isEmpty()) {
            this.chat.chooseName(this.nameField.getText().trim());
         }
      } else {
         if (var2 == 28 || var2 == 156) {
            if (this.mode == ChatScreen.Mode.CHAT && this.input.isFocused() && !this.input.getText().trim().isEmpty()) {
               this.chat.send(conv, this.input.getText().trim());
               this.input.setText("");
               this.scroll = 0;
               return;
            }

            if (this.mode == ChatScreen.Mode.FRIENDS && this.addFriend.isFocused() && !this.addFriend.getText().trim().isEmpty()) {
               this.chat.friend(S.d("9ZN9rwDoFB4wJm78g8g=", 1513385716), this.addFriend.getText().trim());
               this.addFriend.setText("");
               return;
            }
         }

         for (GuiTextField var4 : this.fields()) {
            if (var4.isFocused()) {
               var4.textboxKeyTyped(var1, var2);
               return;
            }
         }
      }
   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int var1 = Mouse.getEventDWheel();
      if (var1 != 0) {
         int var2 = Mouse.getEventX() * this.width / this.mc.displayWidth;
         int var3 = var1 > 0 ? 3 : -3;
         if (var2 < this.px + this.sideW + 8) {
            this.sideScroll = Math.max(0, this.sideScroll - (var1 > 0 ? 1 : -1));
         } else {
            this.scroll = Math.max(0, this.scroll + var3);
         }
      }
   }

   public void updateScreen() {
      for (GuiTextField var2 : this.fields()) {
         var2.updateCursorCounter();
      }
   }

   private enum Mode {
      CHAT,
      FRIENDS,
      NEW_GROUP;
   }
}
