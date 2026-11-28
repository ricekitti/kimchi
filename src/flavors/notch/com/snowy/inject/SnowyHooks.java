package com.snowy.inject;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.ClientDisconnectEvent;
import com.snowy.core.event.EntityJoinWorldEvent;
import com.snowy.core.event.EventBus;
import com.snowy.core.event.GuiScreenEvent;
import com.snowy.core.event.InputEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.lunar.SnowyLunar;
import com.snowy.module.Mods;
import com.snowy.rotation.PacketRotation;
import com.snowy.rotation.RotationManager;
import com.snowy.script.ScriptManager;
import com.snowy.util.AboveNametag;
import com.snowy.util.GameAccess;
import com.snowy.util.GlSave;
import com.snowy.util.InboundPackets;
import com.snowy.util.InputLock;
import com.snowy.util.Knockback;
import com.snowy.util.ServerRotationRender;
import com.snowy.util.ServerSprint;
import com.snowy.util.TickActions;
import com.snowy.util.WorldOverlay;
import com.snowy.z.Recovered_0;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_13;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_1a;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1i;
import com.snowy.z.Recovered_1m;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_20;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_29;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2k;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2x;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_38;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3v;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_46;
import com.snowy.z.c;
import com.snowy.z.f;
import com.snowy.z.s;
import com.snowy.z.u;
import com.snowy.z.v;
import com.snowy.z.x;
import com.snowy.z.y;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public final class SnowyHooks {
   private static volatile boolean renderTickAnchorWorks;
   private static volatile boolean jumpAnchorWorks;
   private static volatile boolean mouseOverAnchorWorks;
   private static volatile boolean inRenderTick;
   private static boolean worldLastPosted;
   private static boolean worldDepthIntact = true;
   private static final SnowyHooks.MatrixGuard WORLD_GUARD = new SnowyHooks.MatrixGuard();
   private static final SnowyHooks.MatrixGuard OVERLAY_PRE_GUARD = new SnowyHooks.MatrixGuard();
   private static final SnowyHooks.MatrixGuard OVERLAY_GUARD = new SnowyHooks.MatrixGuard();
   private static Boolean forgePresent;
   private static volatile boolean inTab;
   private static eu tabServerFooter;
   private static boolean tabFooterSwapped;
   private static boolean inSidebar;
   private static boolean sidebarRectSeen;

   private SnowyHooks() {
   }

   public static void start(Object var0) {
      try {
         SnowyLunar.start((ave)var0);
      } catch (Throwable var2) {
         fail(S.d("64byp1H3afO/0Q==", 1753542405), var2);
      }
   }

   public static void clientTickStart() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.START));
      } catch (Throwable var1) {
         fail(S.d("55JF3xv/hJs08eh3XiQE+uo21qAlEscTlU5MOkPu", -261071243), var1);
      }
   }

   public static void clientTickEnd() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.END));
      } catch (Throwable var1) {
         fail(S.d("i1u9DamVQopl/RnIMkRemiwvlF/MTGhqI5I=", 2013392938), var1);
      }
   }

   public static void keyInput() {
      try {
         Snowy.EVENTS.post(new InputEvent.KeyInputEvent());
      } catch (Throwable var1) {
         fail(S.d("misAdruwwB2s+03OwMBRWw==", -971526670), var1);
      }
   }

   public static void renderTickStart() {
      renderTickAnchorWorks = true;
      inRenderTick = true;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("vlHZaME7qYOmtjYmSa0R4b7G5YGCwMtayb6lXWzC", 956347320), var1);
      }
   }

   public static void renderTickEnd() {
      inRenderTick = false;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("PQScQFVoM894mMNnPRqYxIyZ01tfo+nbDag=", -579182440), var1);
      }
   }

   public static void renderTickStartDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = true;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("GBdoqvuQ8cN89trDiDHp7gHuDGE16/sf64sDaOL4rgHUFGZwvUWEHn7f", 854737471), var1);
         }
      }
   }

   public static void renderTickEndDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = false;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("ws1ZEtRKGGMtIteNgOpY0NgkFM+0kzLDOYDPuscmd7mEoPTiSYE=", 2064781716), var1);
         }
      }
   }

   public static boolean worldDepthIntact() {
      return worldDepthIntact;
   }

   public static void renderWorldPassStart() {
      worldLastPosted = false;
      worldDepthIntact = true;
   }

   public static void renderWorldLastEarly() {
      if (!onForge() && !worldLastPosted) {
         worldLastPosted = true;
         postRenderWorldLast();
      }
   }

   public static void renderWorldLast() {
      if (!onForge() && !worldLastPosted) {
         worldLastPosted = true;
         postRenderWorldLast();
      }
   }

   public static void renderWorldLastReturn() {
      if (!onForge() && !worldLastPosted) {
         worldLastPosted = true;
         postRenderWorldLast();
      }
   }

   public static void forgeRenderWorldLast() {
      postRenderWorldLast();
   }

   public static void renderHandWorldLast() {
      if (!onForge() && !worldLastPosted) {
         worldDepthIntact = false;
         worldLastPosted = true;
         postRenderWorldLast();
      }
   }

   public static void renderEntitiesWorldLast() {
      if (Names.isOrnitheRuntime() && !onForge() && !worldLastPosted) {
         worldDepthIntact = true;
         worldLastPosted = true;
         postRenderWorldLast();
      }
   }

   private static void postRenderWorldLast() {
      try {
         WORLD_GUARD.begin();
         int[] var0 = cleanWorldDrawState();
         GlSave var1 = GlSave.capture();

         try {
            Snowy.EVENTS.post(new RenderWorldLastEvent(GameAccess.renderPartialTicks()));
         } finally {
            var1.restore();
            restoreWorldDrawState(var0);
            WORLD_GUARD.end();
         }
      } catch (Throwable var6) {
         fail(S.d("6lRx2J5pvGIIE1pRAaR4obsogTrcThqi/GdyF15n", 653309542), var6);
      }
   }

   private static int[] cleanWorldDrawState() {
      int var0 = 0;
      int var1 = 0;

      try {
         var0 = GL11.glGetInteger(35725);
         if (var0 != 0) {
            GL20.glUseProgram(0);
         }
      } catch (Throwable var4) {
      }

      try {
         var1 = GL11.glGetInteger(34229);
         if (var1 != 0) {
            GL30.glBindVertexArray(0);
         }
      } catch (Throwable var3) {
      }

      return new int[]{var0, var1};
   }

   private static void restoreWorldDrawState(int[] var0) {
      try {
         if (var0[0] != 0) {
            GL20.glUseProgram(var0[0]);
         }
      } catch (Throwable var3) {
      }

      try {
         if (var0[1] != 0) {
            GL30.glBindVertexArray(var0[1]);
         }
      } catch (Throwable var2) {
      }
   }

   private static void popMatrixTo(int var0) {
      try {
         GL11.glMatrixMode(5888);

         for (int var1 = GL11.glGetInteger(2979); var1 > var0; var1--) {
            GL11.glPopMatrix();
         }
      } catch (Throwable var2) {
      }
   }

   private static boolean onForge() {
      Boolean var0 = forgePresent;
      if (var0 == null) {
         var0 = has(S.d("/eiMsoufNLhh5tCB8XDBVxQP7fkNnTO1sX5nLwwDiS1F2fCPK4C8gqhAgKxan8/Z0XP3L7du+KtMiIMR4vySeZZhHr2fmI0AlO4ezb+9Pa7ccs/x", -676305147))
            && !has(S.d("apIk0mvsbFjmqkYA9HxPTL1IsgXhWX41nyFY7mlxRA/JJU2JcfnHG3GSOlgXWZ03S3ydrVPxiKg/urwEV67ae9Lzm9VlzrjI", -121838339))
            && !has(S.d("9YgqXqygZk1HIMQkJtITmUdc0dDICpkLo2BO52ce1HKwKarCsQYyn3A7zr/o/QQhSZ+k9tAsWc9cqoEQxundgzTcshE=", -871604793));
         forgePresent = var0;
      }

      return var0;
   }

   private static boolean has(String var0) {
      try {
         Class.forName(var0, false, SnowyHooks.class.getClassLoader());
         return true;
      } catch (Throwable var2) {
         return false;
      }
   }

   public static void worldLoad(Object var0) {
      try {
         if (var0 != null) {
            Snowy.EVENTS.post(new WorldEvent.Load((bdb)var0));
         }
      } catch (Throwable var2) {
         fail(S.d("9VSLznz3jjgzqEFg0uyijWzu", -860538124), var2);
      }
   }

   public static void playerTickStart(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.START, (wn)var0));
      } catch (Throwable var2) {
         fail(S.d("Y2TL5eYu48pPjPzRhhgwMsnT21QD3e6ngi56b/Lw", -1026000726), var2);
      }
   }

   public static void playerTickEnd(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, (wn)var0));
      } catch (Throwable var2) {
         fail(S.d("D4lmBFLy4jPpVSzdvvPwuniKTCeaiBRgXzw=", 1635658568), var2);
      }
   }

   public static boolean command(Object var0) {
      try {
         return SnowyLunar.onChatSent((String)var0);
      } catch (Throwable var2) {
         fail(S.d("i7A1HCmQTqjIwMVaq4M=", 1002448400), var2);
         return false;
      }
   }

   public static void screenDrawn() {
      try {
         ave var0 = ave.A();
         if (var0.m == null) {
            return;
         }

         avr var1 = new avr(var0);
         int var2 = Mouse.getX() * var1.a() / var0.d;
         int var3 = var1.b() - Mouse.getY() * var1.b() / var0.e - 1;
         Snowy.EVENTS.post(new GuiScreenEvent.DrawScreenEvent.Post(var0.m, var2, var3, GameAccess.renderPartialTicks()));
      } catch (Throwable var4) {
         fail(S.d("/+/mETjlfBr/gaVhdbzuNYNIkuIOOg==", -1988184223), var4);
      }
   }

   public static void overlayStart() {
      try {
         Recovered_1i.beginHud();
         postOverlayPre();
      } catch (Throwable var1) {
         fail(S.d("Qt6nsOxpNwIahdZx29M2YLEMigWxtsgF", -767903162), var1);
      }
   }

   public static void postOverlayPre() {
      ave var0 = ave.A();
      var0.o.j();
      bfl.l();
      OVERLAY_PRE_GUARD.begin();

      try {
         avr var1 = new avr(var0);
         WorldOverlay.inHud(GameAccess.renderPartialTicks(), var1);
         Snowy.EVENTS.post(new RenderGameOverlayEvent.Pre(GameAccess.renderPartialTicks(), var1, RenderGameOverlayEvent.ElementType.ALL));
      } finally {
         OVERLAY_PRE_GUARD.end();
      }
   }

   public static void overlay() {
      try {
         Recovered_1i.endHud();
         ProgressBar.newFrame();
         OVERLAY_GUARD.begin();

         try {
            Snowy.EVENTS.post(new RenderGameOverlayEvent.Post(GameAccess.renderPartialTicks(), new avr(ave.A()), RenderGameOverlayEvent.ElementType.ALL));
         } finally {
            OVERLAY_GUARD.end();
         }
      } catch (Throwable var4) {
         fail(S.d("iDCJVAqZDe6HCxN260w=", -1228675463), var4);
      }
   }

   public static boolean clickMouse() {
      try {
         Recovered_41.beforeClick(ave.A());
         if (Recovered_20.handleSilentClick(ave.A())) {
            return true;
         }

         if (Mods.holdsAttackClick()) {
            return true;
         }

         if (c.blocksLeftClick()) {
            return true;
         }

         if (Recovered_10.blocksLeftClick()) {
            return true;
         }

         if (RotationManager.get().isEngaged()) {
            return true;
         }

         f.noteClick();
         Recovered_35.onAttackClick();
         if (InputLock.locked()) {
            return true;
         }

         Recovered_35.onInteract();
         Recovered_1r.onInteract();
         return false;
      } catch (Throwable var1) {
         fail(S.d("0981z2TaxdvRGLE9SYxV2oDgrWs=", -1230538218), var1);
         return false;
      }
   }

   public static boolean rightClickMouse() {
      try {
         if (Recovered_42.cancelPlaceWhileMining()) {
            return true;
         } else {
            Recovered_42.before();
            c.steerPlacement(ave.A());
            if (c.holdsClicks()) {
               c.noteRightClickBlocked(S.d("FD15n3zHz3cD8KVJa3jACahIHf0=", -1294797561));
               return true;
            } else if (Recovered_10.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("uKs/AL2pEe3Q2l7lk5johA==", -589057952));
               return true;
            } else if (Recovered_2t.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("qXaUSmhHcA6Nzh/F696vOfzk", -1074482370));
               return true;
            } else if (Mods.holdsUseClick()) {
               c.noteRightClickBlocked(S.d("oprF7+O5ObNySOYbS7rJAOgcz6DpG7067G4=", 71137981));
               return true;
            } else if (InputLock.locked()) {
               c.noteRightClickBlocked(S.d("TcGuAsVMQYTWIgq+0NuqRRNh", -1720942048));
               return true;
            } else if (x.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("pctiDBPgblc=", 1316236410));
               return true;
            } else {
               Recovered_35.onInteract();
               Recovered_1r.onInteract();
               if (RotationManager.get().isEngaged()) {
                  c.noteRightClickBlocked(S.d("Y76tFyf/qmhx2VUi4V/VZGhWyQoD/371brWgTyyk", -572215107));
                  return true;
               } else {
                  c.noteUserRightClick();
                  return false;
               }
            }
         }
      } catch (Throwable var1) {
         fail(S.d("sxtewEs4rCiq8xk02lP0r+DdtFGECf4HOPr45lGf", 789228658), var1);
         return false;
      }
   }

   public static void afterRightClick() {
      try {
         Recovered_42.after();
         Recovered_3v.afterPlacement();
      } catch (Throwable var1) {
         fail(S.d("LDxaQM2Xntf5aJ1Rz/U9F87Q0tkq9DV/QxaeCQw1", -1511966837), var1);
      }
   }

   public static boolean holdMining() {
      try {
         return RotationManager.get().isEngaged() || InputLock.locked();
      } catch (Throwable var1) {
         fail(S.d("6Ywv1kIKYpODVWyvaHVdiu6tsoM=", 1055283590), var1);
         return false;
      }
   }

   public static void afterMouseOver(Object var0) {
      mouseOverAnchorWorks = true;

      try {
         Recovered_10.afterMouseOver((ave)var0);
      } catch (Throwable var4) {
         fail(S.d("FasTeY0kVZI9P13W70Eh3Ix1oytoGSDgoBo+OA==", 1172047359), var4);
      }

      try {
         Recovered_3e.afterMouseOver((ave)var0);
      } catch (Throwable var3) {
         fail(S.d("UTs3OwhzCWwmUXd0IjIeqLQcmZ0UQlXgZN3zRg==", 846437064), var3);
      }

      try {
         c.steerPlacement((ave)var0);
      } catch (Throwable var2) {
         fail(S.d("0OG5+5F38IOAAsXVturEkbYvKg0T/cmjv6pn/g==", 621074128), var2);
      }
   }

   public static void firstPersonStart() {
      try {
         Recovered_2t.beforeFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("TR+hD+kDgk9c+z995SvxTdFE6DkhRYPsSRaG0dNbasU=", 909286297), var1);
      }
   }

   public static void firstPersonEnd() {
      try {
         Recovered_2t.afterFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("k5MnmoX012mG84UZtDYKgusqW+JRPZpm1iGP3Q==", -1045046900), var1);
      }
   }

   public static boolean containerClick(Object var0, Object var1, int var2, int var3, int var4) {
      try {
         if (Recovered_1a.onClick((ayl)var0, var2, var3, var4)) {
            return true;
         }

         Recovered_38.beforeManualClick();
         Recovered_1y.onClick((yg)var1);
         return false;
      } catch (Throwable var6) {
         fail(S.d("8e5U6SmgQUOqb78ZzgVxziIFyB3hmPSL2GY+FA==", 496345412), var6);
         return false;
      }
   }

   public static void guiContainerFrame(Object var0) {
      ayl var1 = (ayl)var0;

      try {
         Recovered_41.inventoryFrame(var1, GameAccess.hoveredSlot(var1));
      } catch (Throwable var5) {
         fail(S.d("vSudn59VMbFHjqU0S4gmxCR2tiZ/VDYToRVwRtY4ATfyag==", 2009662561), var5);
      }

      try {
         Recovered_38.onFrame(var1);
      } catch (Throwable var4) {
         fail(S.d("xP8WowE+2rzu+76yw7z8wIkL0Yg6/moybNuPw816YsMq6A==", 2016818910), var4);
      }

      try {
         y.onFrame(var1);
      } catch (Throwable var3) {
         fail(S.d("mD6t6zU8G75wPGqfgYytbYrUoDNfC9jFA3EHHVnEtwDkXA==", -1140547759), var3);
      }
   }

   public static void containerClicked() {
      try {
         Recovered_38.afterManualClick();
      } catch (Throwable var1) {
         fail(S.d("mst3Mvh6Hh4wR33Pu6e3NRk+Bxx6ugI40E7EUx4FYFA=", 1659301236), var1);
      }
   }

   public static void getMouseOverPre(Object var0) {
      try {
         Recovered_20.beforeMouseOver(ave.A());
      } catch (Throwable var2) {
         fail(S.d("bKAOBeNFKNhSdJ1h/FTc5MHOWHRhsHSziH6q54UU", -22273502), var2);
      }
   }

   public static void getMouseOverPost(Object var0) {
      try {
         Recovered_20.afterMouseOver(ave.A());
      } catch (Throwable var6) {
         fail(S.d("RNFD3bM9PVK2sG/R/w6EGE766fZyj7JiTQ1AwQJ8QBc=", -991366708), var6);
      }

      try {
         Recovered_3e.afterMouseOver(ave.A());
      } catch (Throwable var5) {
         fail(S.d("L7iPaDwfaL7f9SivWCFkInKuI5B3LxhgFu+UeLZxMqE=", -426581814), var5);
      }

      if (!mouseOverAnchorWorks && !inRenderTick) {
         ave var1 = ave.A();

         try {
            Recovered_10.afterMouseOver(var1);
         } catch (Throwable var4) {
            fail(S.d("YLXEHQI3yc9Q7wPr4oPsSg7GE0Z69NJhdkAnHQZvx6g=", 705433158), var4);
         }

         try {
            c.steerPlacement(var1);
         } catch (Throwable var3) {
            fail(S.d("U+XHWvYjCnY3lMmwh9DzM2U/Q0ZeP7tRX8hptjYdmGk=", -908276181), var3);
         }
      }
   }

   public static void fastMineBeforeClickBlock(Object var0) {
      try {
         Recovered_37.beforeClickBlock((ave)var0);
      } catch (Throwable var2) {
         fail(S.d("dvYf1aYlvV+dHIGmz8GCHCokKsZTt0vzb5m6oP03UDncc58J4LfLgPqW90sAQRPB", 269362843), var2);
      }
   }

   public static void fastMineAfterClickBlock(Object var0) {
      try {
         Recovered_37.afterClickBlock((ave)var0);
      } catch (Throwable var2) {
         fail(S.d("AhJRFq13lHaTmPxM6v3Z/MsNM3/5reZZppqx3bL+fMM42kgYf0noj3/GIHDzBQ==", 895869788), var2);
      }
   }

   public static void playerSpPreUpdate(Object var0) {
      try {
         bew var1 = (bew)var0;
         if (var1.o.e(new cj(var1.s, 0.0, var1.u))) {
            Recovered_1c.onPreUpdate();
         }

         RotationManager.get().noteUpdate(var1.m != null);
      } catch (Throwable var2) {
         fail(S.d("wI2Frl/q7fHL8URnZkZTKM4PHsjI/eo8IomXXL9ufkltsQ==", -1381587818), var2);
      }
   }

   public static void fallbackInputCorrection(Object var0) {
      try {
         bew var1 = (bew)var0;
         RotationManager var2 = RotationManager.get();
         if (!var2.isLocalPlayer(var1) || var2.takeInputCorrected()) {
            return;
         }

         boolean var3 = false;
         if (var2.shouldCorrectInput()) {
            float[] var4 = RotationManager.correctedInput(var1.y, var2.getYaw(), var1.ba, var1.aZ, var1.b != null && var1.b.d);
            if (var4 != null) {
               var1.ba = var4[0];
               var1.aZ = var4[1];
               var3 = true;
            }
         }

         f.adjustMovement(var1);
         if (var3 && var1.aw() && var1.ba < 0.8F && !f.keepsSprint()) {
            var1.d(false);
         }

         Recovered_35.adjustMovement(var1);
         Recovered_2g.adjustMovement(var1);
      } catch (Throwable var5) {
         fail(S.d("uvcGTAZ3WDOf8Ps40tD4KY5eHRG3HEhpbernvJFZDKsczOlx4L0O1SJHgDkI0w==", 1565526476), var5);
      }
   }

   public static void beforeMovementPacket(Object var0) {
      try {
         if (RotationManager.get().isLocalPlayer((pk)var0)) {
            c.beforeMovementPacket();
         }
      } catch (Throwable var2) {
         fail(S.d("hwPhJJ414VgZ+UmHFriv2yWIdaDg69rL49Lb1U9AQl/iOccPagk0FA==", 1432418291), var2);
      }
   }

   public static void afterWalkingPlayer(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         var1.noteWalkingPlayer();
         c.afterMovementPacket();
         Recovered_13.afterMovementPacket();
         ScriptManager.onPostMotion();
         Recovered_2g.afterMovementPacket();
         var1.endTick();
      } catch (Throwable var2) {
         fail(S.d("r9I4nCRM3M4N+vUgM4Wvw8gqhzmk2wEPnaWBX3CH4o94uDnR", -1697001214), var2);
      }
   }

   public static float spoofYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         if (!var1.isActive()) {
            return ((bew)var0).y;
         }

         var1.noteRedirected();
         return var1.getYaw();
      } catch (Throwable var2) {
         fail(S.d("SD6HmHl6aDCVmYtpPQw0Zw==", 1325795592), var2);
         return ((pk)var0).y;
      }
   }

   public static float spoofPitch(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         return var1.isActive() ? var1.getPitch() : ((bew)var0).z;
      } catch (Throwable var2) {
         fail(S.d("0tMbm479ILZRn0J+p+OlZFH49ZI=", 2137279697), var2);
         return ((pk)var0).z;
      }
   }

   public static float moveFlyingYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         pk var2 = (pk)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.y;
      } catch (Throwable var3) {
         fail(S.d("6eF4eUeEPeMbDtpEqY0kUHbfla7zNSzXZ4w=", -771580698), var3);
         return ((pk)var0).y;
      }
   }

   public static float jumpYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         pr var2 = (pr)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.y;
      } catch (Throwable var3) {
         fail(S.d("+NYZoEGo46H4yz8PwlE=", 818235180), var3);
         return ((pk)var0).y;
      }
   }

   public static void beforeJump(Object var0) {
      jumpAnchorWorks = true;
      doBeforeJump(var0);
   }

   public static void beforeJumpDirect(Object var0) {
      if (!jumpAnchorWorks) {
         doBeforeJump(var0);
      }
   }

   private static void doBeforeJump(Object var0) {
      try {
         if (var0 == ave.A().h) {
            Recovered_20.onPreMovement(ave.A());
            ServerSprint.beforeMove((bew)var0);
         }
      } catch (Throwable var2) {
         fail(S.d("Dzhbud3YR08namrUmvPZcU9VbGg=", 2128345879), var2);
      }
   }

   public static void movementYawIn(Object var0) {
      try {
         if (var0 == ave.A().h) {
            Recovered_20.onPreMovement(ave.A());
            ServerSprint.beforeMove((bew)var0);
            Mods.beforeMove(var0);
         }

         RotationManager.get().beginMovementYaw((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("HXPwNHW/20zFsZFGaPKTOrNcRa6nhOz3Cwc=", 1636567302), var2);
      }
   }

   public static void movementYawOut(Object var0) {
      try {
         RotationManager.get().endMovementYaw((pr)var0);
         Mods.afterMove(var0);
      } catch (Throwable var2) {
         fail(S.d("sA3l5SQcGTU3FvPWxLYo1yonKUBDIRYsyZkuug==", 1022162976), var2);
      }
   }

   public static void correctMovement() {
      try {
         ave var0 = ave.A();
         if (var0.h != null && var0.h.b != null) {
            RotationManager.get().noteInputCorrected();

            try {
               Mods.adjustInput(var0.h.b);
               antipearlFix(var0);
            } finally {
               beu var3 = var0.h.b;
               f.adjustInput(var3);
               Recovered_35.adjustInput(var3);
               ScriptManager.adjustInput(var3);
               Recovered_2x.adjustInput(var3);
               Recovered_2g.adjustInput(var3);
            }
         }

         if (Recovered_15.isBlockingMovement() && var0.h != null && var0.h.b != null) {
            beu var1 = var0.h.b;
            var1.b = 0.0F;
            var1.a = 0.0F;
            var1.c = false;
            var1.d = false;
         }
      } catch (Throwable var7) {
         fail(S.d("vcoR+Pm0ocdr3qy2/yWEHNQIjfXAShffQSp/owdm", -1324584989), var7);
      }
   }

   private static void antipearlFix(ave var0) {
      RotationManager var1 = RotationManager.get();
      if (var1.shouldCorrectInput()) {
         float[] var2 = RotationManager.correctedInput(var0.h.y, var1.getYaw(), var0.h.b.b, var0.h.b.a, var0.h.b.d);
         if (var2 != null) {
            var0.h.b.b = var2[0];
            var0.h.b.a = var2[1];
         }
      }
   }

   public static boolean outgoingPacket(Object var0) {
      try {
         ff var1 = (ff)var0;
         if (f.deferSend(var1)) {
            return true;
         }

         if (var1 instanceof ip) {
            ip var2 = (ip)var1;
            RotationManager var3 = RotationManager.get();
            boolean var4 = var3.isActive() && !var3.takeBuiltWithOurLook() && (var3.isEngaged() || var3.isPlacing() || c.forcesLook());
            if (var4) {
               ave var5 = ave.A();
               if (var5.h != null) {
                  s.forceNextMovementLook(var3.getYaw(), var3.getPitch(), var5.h.y, var5.h.z);
               }
            }

            if (!var2.h()) {
               if (var4) {
                  var3.recordSent(var3.getYaw(), var3.getPitch(), true);
               }
            } else if (var3.isActive() && PacketRotation.apply(var2, var3.getYaw(), var3.getPitch())) {
               var3.recordSent(var3.getYaw(), var3.getPitch(), true);
            } else {
               var3.recordSent(var2.d(), var2.e(), false);
            }
         }

         TickActions.sent(var1);
         if (ScriptManager.onPacketSent(var1)) {
            return true;
         } else if (Recovered_2g.onPacketSend(var1)) {
            return true;
         } else if (Recovered_42.onPacketSend(var1)) {
            return true;
         } else {
            f.onQueued(var1);
            if (Recovered_1c.onPacketSend(var1)) {
               return true;
            } else {
               return Recovered_4.outbound(var1) ? true : Mods.onSend(var1);
            }
         }
      } catch (Throwable var6) {
         fail(S.d("xlDtGa9AwvrqhA2ak537ZbKLrkX5J4MaZWsafA==", -1583043218), var6);
         return false;
      }
   }

   public static void velocityHandled(Object var0) {
      try {
         hm var1 = (hm)var0;
         InboundPackets.noteHandled(var1);
         if (ave.A().aJ()) {
            Knockback.onVelocityHandled(var1);
            Recovered_2g.onVelocityHandled(var1);
            Recovered_1c.onVelocityHandled(var1);
            Recovered_2t.onVelocityHandled(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("aTu8Z27P0RvOu0SHztdvRlchtiiqY6c64rHMRGHF", -1860279811), var2);
      }
   }

   public static void collected(Object var0) {
      try {
         hy var1 = (hy)var0;
         if (ave.A().aJ()) {
            Recovered_2p.onCollect(var1);
            Recovered_1d.onCollect(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("zRKLvMWYDQODM5x+agQBhIol", 899346013), var2);
      }
   }

   public static void equipment(Object var0) {
      try {
         hn var1 = (hn)var0;
         if (ave.A().aJ()) {
            Recovered_1d.onEquipment(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("60BwJRMMNH6ikHNz23N0i4Q/", 468322608), var2);
      }
   }

   public static void inboundHandled(Object var0) {
      try {
         InboundPackets.noteHandled((ff<?>)var0);
         c.noteLagback(var0);
      } catch (Throwable var2) {
         fail(S.d("vbyjlpK2Bp3nw/UHv9FRQfyPHVQHEnndoECd8A==", 26395510), var2);
      }
   }

   public static void blockChange(Object var0) {
      try {
         c.noteBlockChange(var0);
      } catch (Throwable var2) {
         fail(S.d("GWhouPKMZUjpv4qedxiRkPFh/bJL5A==", 454368526), var2);
      }
   }

   public static boolean inbound(Object var0, Object var1) {
      try {
         return !GameAccess.isClientConnection((ek)var0) ? false : InboundPackets.intercept((ff<?>)var1);
      } catch (Throwable var3) {
         fail(S.d("oYS0OUqEVWT6q8AK/pk=", -583323622), var3);
         return false;
      }
   }

   public static boolean chat(Object var0) {
      try {
         if (!ave.A().aJ()) {
            return false;
         }

         fy var1 = (fy)var0;
         ClientChatReceivedEvent var2 = Snowy.EVENTS.post(new ClientChatReceivedEvent(var1.c(), var1.a()));
         return var2.isCanceled();
      } catch (Throwable var3) {
         fail(S.d("eFlnKnFAJj8=", -1648951618), var3);
         return false;
      }
   }

   public static void disconnect() {
      try {
         Snowy.EVENTS.post(new ClientDisconnectEvent());
      } catch (Throwable var1) {
         fail(S.d("szQJ2uE+Kwm84ehpXWPdl9osqQk=", -742058961), var1);
      }
   }

   public static void entityJoin(Object var0, Object var1) {
      try {
         adm var2 = (adm)var0;
         if (var2.D) {
            Snowy.EVENTS.post(new EntityJoinWorldEvent((pk)var1, var2));
         }
      } catch (Throwable var3) {
         fail(S.d("9NK85Jouf9hvtwx9rDpS3jGBAgI=", -2073358945), var3);
      }
   }

   public static boolean attack(Object var0, Object var1) {
      try {
         if (Recovered_1c.reduceAttacking()) {
            return false;
         }

         pk var2 = (pk)var1;
         return f.onAttack(var2) || Recovered_1c.onAttack(var2);
      } catch (Throwable var3) {
         fail(S.d("I/7ZtWOUPGxRyX8M", 853109391), var3);
         return false;
      }
   }

   public static void digStart(Object var0, Object var1) {
      try {
         bda var2 = (bda)var0;
         cj var3 = (cj)var1;
         if (!GameAccess.hittingBlock(var2) || !var3.equals(GameAccess.currentBlock(var2))) {
            Recovered_14.onDigStart(var3);
         }
      } catch (Throwable var4) {
         fail(S.d("C4F4x24CY/9Hasn8LqZI3Q==", -2023786050), var4);
      }
   }

   public static void digEnd(Object var0) {
      try {
         Recovered_14.onDigEnd((cj)var0);
      } catch (Throwable var2) {
         fail(S.d("1zDf20/VBahM4p8R", -1936374205), var2);
      }
   }

   public static void revealBefore(Object var0) {
      try {
         pr var1 = (pr)var0;
         Recovered_27.beforeRender(var1);
         ServerRotationRender.beforeRender(var1);
         u.beforeRender(var1);
         Mods.beforeRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("WbJQTYb2mosschix9m6ZfxC/1pgljr9F", -1975615068), var2);
      }
   }

   public static float srPitch(Object var0) {
      try {
         return ServerRotationRender.pitch((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("vUcyN4lZ+YP8Z1KDUrk=", 1362432987), var2);
         return ((pr)var0).z;
      }
   }

   public static float srPrevPitch(Object var0) {
      try {
         return ServerRotationRender.prevPitch((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("Z4fEHy/lYq3Zg7y6ZIefHPcohIEXVg==", -163673334), var2);
         return ((pr)var0).B;
      }
   }

   public static float srHeadYaw(Object var0) {
      try {
         return ServerRotationRender.headYaw((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("1P5cy34CxKzc3tFQAQfLr1GL", -1003775656), var2);
         return ((pr)var0).aK;
      }
   }

   public static float srPrevHeadYaw(Object var0) {
      try {
         return ServerRotationRender.prevHeadYaw((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("1ljxM+ST/g9P5LHOfpfCT5ZHgtSLyS7uCX0=", -1391496599), var2);
         return ((pr)var0).aL;
      }
   }

   public static float srBodyYaw(Object var0) {
      try {
         return ServerRotationRender.bodyYaw((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("nZWxnd2fPmB9GCFH10pOc9gw", -2068035967), var2);
         return ((pr)var0).aI;
      }
   }

   public static float srPrevBodyYaw(Object var0) {
      try {
         return ServerRotationRender.prevBodyYaw((pr)var0);
      } catch (Throwable var2) {
         fail(S.d("Zr0hxujAWUx8kmzrvUVso0E2qjHr2nwyNrk=", 2013778829), var2);
         return ((pr)var0).aJ;
      }
   }

   public static boolean hideName(Object var0) {
      try {
         return Mods.hidesName(var0);
      } catch (Throwable var2) {
         fail(S.d("u4njb1Hrybse2njSaHnCVA==", -495619931), var2);
         return false;
      }
   }

   public static Object cameraHit(Object var0) {
      try {
         return Recovered_29.cameraHit((auh)var0);
      } catch (Throwable var2) {
         fail(S.d("kxurcWY7NpTOjnRPKIwBN6sL", 27884942), var2);
         return ((auh)var0).c;
      }
   }

   public static boolean visOpaque() {
      try {
         return Recovered_29.skipOpaque();
      } catch (Throwable var1) {
         fail(S.d("cSnYWWwrWvb8yp5hebzres1/", 2090098707), var1);
         return false;
      }
   }

   public static boolean hurtCam() {
      try {
         return Recovered_1m.replace(GameAccess.renderPartialTicks());
      } catch (Throwable var1) {
         fail(S.d("lr5Xc9mPpoZKgISYHts=", 267964129), var1);
         return false;
      }
   }

   public static void revealAfter(Object var0) {
      try {
         pr var1 = (pr)var0;
         Recovered_27.afterRender(var1);
         u.afterRender(var1);
         ServerRotationRender.afterRender(var1);
         Mods.afterRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("9XH8DVhoFioCB/t7AXK22tHRgo5RnQ==", -1520340280), var2);
      }
   }

   public static void screenMouseInput() {
      try {
         int var0 = Mouse.getEventDWheel();
         if (var0 != 0) {
            Recovered_2k.onScroll(var0);
         }

         int var1 = Mouse.getEventButton();
         if (var1 >= 0 && Mouse.getEventButtonState()) {
            Recovered_2k.onKey(var1 - 100);
         }
      } catch (Throwable var2) {
         fail(S.d("9Nh+cjBXndn/52QQdoPWqJ1txFF3kfQMqQjwRoA5ZTY=", -1933186477), var2);
      }
   }

   public static void screenKeyboardInput() {
      try {
         if (Keyboard.getEventKeyState() && !Keyboard.isRepeatEvent()) {
            Recovered_2k.onKey(Keyboard.getEventKey());
         }
      } catch (Throwable var1) {
         fail(S.d("jZEPU/ywQHOszkQ+IzDwFp8i6lXf5alf39eGa5FiOW7ZKP2hbYI=", -1308534996), var1);
      }
   }

   public static String nickText(String var0) {
      try {
         return Recovered_1i.transform(var0);
      } catch (Throwable var2) {
         return var0;
      }
   }

   public static int expLevel(Object var0) {
      try {
         return Recovered_1i.level(((wn)var0).bB);
      } catch (Throwable var2) {
         return ((wn)var0).bB;
      }
   }

   public static float expFill(Object var0) {
      try {
         return Recovered_1i.fill(((wn)var0).bD);
      } catch (Throwable var2) {
         return ((wn)var0).bD;
      }
   }

   public static Object displayName(Object var0, Object var1) {
      try {
         Object var2 = (eu)var0;
         wn var3 = (wn)var1;
         String var4 = AboveNametag.inlineText(var3);
         if (var2 != null && var4 != null) {
            fa var5 = new fa("");
            var5.a((eu)var2);
            var5.a(new fa(var4));
            var2 = var5;
         }

         if (var2 != null && Recovered_0.marksNametag(var3)) {
            fa var7 = new fa("");
            var7.a(new fa(S.d("EsnDnQ==", -368991175)).a(new ez().a(a.m)));
            var7.a((eu)var2);
            var2 = var7;
         }

         return var2;
      } catch (Throwable var6) {
         fail(S.d("RnAyQ9+E2St5wwntUmDlDtOiHV5PvQ==", 1595757269), var6);
         return var0;
      }
   }

   public static Object playerName(Object var0, Object var1) {
      try {
         String var2 = (String)var0;
         bdc var3 = (bdc)var1;
         String var4 = var2;
         if (var3 != null && var3.a() != null) {
            String var5 = Recovered_3y.tabStats(var3.a().getId());
            if (var5 != null) {
               var4 = var4 + var5;
            }
         }

         return Recovered_0.decorateTab(var3, v.decorate(var3, var4));
      } catch (Throwable var6) {
         fail(S.d("rwwIRl0E6YuyzOczZQUvm5i2AA4=", -59621610), var6);
         return var0;
      }
   }

   public static void tabBegin(Object var0) {
      inTab = true;

      try {
         v.tabBegin();
         if (tabFooterSwapped) {
            GameAccess.setTabListFooter(var0, tabServerFooter);
            tabFooterSwapped = false;
         }

         eu var1 = (eu)GameAccess.tabListFooter(var0);
         eu var2 = Recovered_46.tabFooter(var1);
         if (var2 != null) {
            tabServerFooter = var1;
            GameAccess.setTabListFooter(var0, var2);
            tabFooterSwapped = true;
         }
      } catch (Throwable var3) {
         fail(S.d("gg/NgDyw806wx25xX9e0FA==", -786957150), var3);
      }
   }

   public static void tabText(Object var0, float var1, float var2) {
      if (inTab) {
         try {
            Recovered_46.onTabText((String)var0, var1, var2);
            v.tabText((String)var0, var1, var2);
         } catch (Throwable var4) {
            fail(S.d("d7XRlWVFoxKt1rfS0Tg=", 1227858304), var4);
         }
      }
   }

   public static void tabEnd(Object var0) {
      try {
         if (tabFooterSwapped) {
            GameAccess.setTabListFooter(var0, tabServerFooter);
            tabFooterSwapped = false;
            tabServerFooter = null;
         }

         Recovered_46.drawTabIcons();
         v.tabEnd();
      } catch (Throwable var2) {
         fail(S.d("4H9aCDHfG3+c7EiG", -515991887), var2);
      }

      inTab = false;
   }

   public static void sidebarStart() {
      try {
         inSidebar = Recovered_46.wantsSidebar();
         sidebarRectSeen = false;
         if (inSidebar) {
            Recovered_46.sidebarBegin();
         }
      } catch (Throwable var1) {
         fail(S.d("HKgnXPaGJ1LcTQIho+MrGTIlFLBMdHxZ", 403450648), var1);
      }
   }

   public static void sidebarRect(int var0, int var1, int var2, int var3) {
      if (inSidebar) {
         try {
            sidebarRectSeen = true;
            Recovered_46.onSidebarRect(var0, var1, var2, var3);
         } catch (Throwable var5) {
            fail(S.d("PvqR/im6bbMc0g8/bEv4I0Vml87N/g==", 867605500), var5);
         }
      }
   }

   public static void sidebarDraw() {
      boolean var0 = inSidebar && sidebarRectSeen;
      inSidebar = false;

      try {
         if (!Recovered_46.wantsSidebar()) {
            return;
         }

         if (var0) {
            Recovered_46.sidebarEnd();
            return;
         }

         ave var1 = ave.A();
         if (var1.f == null) {
            return;
         }

         auo var2 = var1.f.Z();
         auk var3 = var2.a(1);
         if (var3 == null) {
            return;
         }

         avn var4 = var1.k;
         List var5 = new ArrayList();

         for (aum var7 : var2.i(var3)) {
            if (var7.e() != null && !var7.e().startsWith(S.d("B2o=", -962476862))) {
               var5.add(var7);
            }
         }

         if (var5.size() > 15) {
            var5 = var5.subList(var5.size() - 15, var5.size());
         }

         if (var5.isEmpty()) {
            return;
         }

         int var14 = var4.a(var3.d());

         for (aum var8 : var5) {
            aul var9 = var2.h(var8.e());
            String var10 = aul.a(var9, var8.e()) + S.d("C/Kldw==", 1585508001) + a.m + var8.c();
            var14 = Math.max(var14, var4.a(var10));
         }

         avr var16 = new avr(var1);
         int var17 = var5.size();
         int var18 = var16.b() / 2 + var17 * var4.a / 3;
         int var19 = var16.a() - var14 - 3 - 2;
         int var11 = var16.a() - 1;
         int var12 = var18 - var17 * var4.a - var4.a - 1;
         Recovered_46.sidebarBegin();
         Recovered_46.onSidebarRect(var19, var12, var11, var18);
         Recovered_46.sidebarEnd();
      } catch (Throwable var13) {
         fail(S.d("uTmwRM8nKQW8Htosdrj7VQfpgy9+wA==", -177485689), var13);
      }
   }

   public static Object skin(Object var0) {
      try {
         return Recovered_1i.skin(((bdc)var0).a());
      } catch (Throwable var2) {
         fail(S.d("AFih+XrdhRU=", -813519071), var2);
         return null;
      }
   }

   public static Object skinModel(Object var0) {
      try {
         return Recovered_1i.skinModel(((bdc)var0).a());
      } catch (Throwable var2) {
         fail(S.d("nGRSrxs5MQnZZtKwvG5di+Ki", 1475475403), var2);
         return null;
      }
   }

   private static void fail(String var0, Throwable var1) {
      System.err.println(S.d("ORPETHDYxMWeXXeHyi6eJnnDAovCiYPo0Lrv9w==", -463867363) + var0 + S.d("X/DWXniTMYwvNd1HgSkRyw==", 1675721400) + var1);
   }

   private static final class MatrixGuard {
      private static final long EVERY_NANOS = 50000000L;
      private int depth = -1;
      private long measuredAt;
      private boolean measuring;
      private int failures;

      private MatrixGuard() {
      }

      void begin() {
         long var1 = System.nanoTime();
         this.measuring = this.depth < 0 || var1 - this.measuredAt > 50000000L;
         if (this.measuring) {
            this.measuredAt = var1;
            this.depth = GL11.glGetInteger(2979);
         }

         this.failures = EventBus.FAILURES;
      }

      void end() {
         if (this.measuring || EventBus.FAILURES != this.failures) {
            SnowyHooks.popMatrixTo(this.depth);
         }
      }
   }
}
