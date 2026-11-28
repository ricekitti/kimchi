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
import com.snowy.z.Recovered_1;
import com.snowy.z.Recovered_10;
import com.snowy.z.Recovered_11;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_19;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1d;
import com.snowy.z.Recovered_1l;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_25;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2s;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_3;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3x;
import com.snowy.z.Recovered_3z;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_45;
import com.snowy.z.b;
import com.snowy.z.f;
import com.snowy.z.t;
import com.snowy.z.u;
import com.snowy.z.v;
import com.snowy.z.y;
import com.snowy.z.z;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;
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
   private static IChatComponent tabServerFooter;
   private static boolean tabFooterSwapped;
   private static boolean inSidebar;
   private static boolean sidebarRectSeen;

   private SnowyHooks() {
   }

   public static void start(Object var0) {
      try {
         SnowyLunar.start((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("J35PenxcDaTR7Q==", -1328135718), var2);
      }
   }

   public static void clientTickStart() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.START));
      } catch (Throwable var1) {
         fail(S.d("0NOrrgOOvzaqY00Dgo/XLwIowfwdU9qyZj5kigag", 769388395), var1);
      }
   }

   public static void clientTickEnd() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.END));
      } catch (Throwable var1) {
         fail(S.d("ZuFwz8Y3lowAccSL6G/kyE/UJqJJF/dKQWQ=", 434603203), var1);
      }
   }

   public static void keyInput() {
      try {
         Snowy.EVENTS.post(new InputEvent.KeyInputEvent());
      } catch (Throwable var1) {
         fail(S.d("J/mdkvlTAl9sunKWNZj/bw==", -45419360), var1);
      }
   }

   public static void renderTickStart() {
      renderTickAnchorWorks = true;
      inRenderTick = true;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("CL3demdcOW09p3YubktvHySppKsAgAkfrDL3BH8I", 1243782937), var1);
      }
   }

   public static void renderTickEnd() {
      inRenderTick = false;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("k+ASd1lluCt/wuqJwrZjWwHFCjtzJMVQOBg=", 1079658921), var1);
      }
   }

   public static void renderTickStartDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = true;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("TEuI9CZN16WjUNoPbZJ6UrvIcLbwGY7oyyDhVo551D7FmXiSGwqFu0Xx", -2077049128), var1);
         }
      }
   }

   public static void renderTickEndDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = false;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("zcDAyEsF16BdE9rW48tPPDDNADYVuPL+qCHXXZNAwTO9IB3nDiE=", -768873895), var1);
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
         fail(S.d("VtBG1AeAFb06BnBHvqlXg5RNfia5z83LfM5e90em", 290301459), var6);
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
         var0 = has(S.d("iR9tCd8Jk+qLSQ/imIbo3eomfOjQHavfe8LraK8knG6xcfGi2uvmBcAH4GgZDR3YEVdzSVywMfyTvGr2/zAzapuxkd+gWOTDpa79yjIhEJmVWIEe", -1807514582))
            && !has(S.d("OfK/jvS9h8Ph8afjvaqwaT5Jdmyf3LDnh0B+11lc32yOqfr162YzQTHRsJU8Qsq5ebcmULK29TXxrRLf2XZ/nwBm0lowIPsI", -675150901))
            && !has(S.d("2CNJDOZWvVT4NgD1eiqFi2pwYo/493SUGLQQ4gKF3hIBXSkJxoUScbBM2bXHfAfVuEuA8AaTlgYMVJjO1ZhswWlEtsw=", 1742911286));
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
            Snowy.EVENTS.post(new WorldEvent.Load((WorldClient)var0));
         }
      } catch (Throwable var2) {
         fail(S.d("baEZcMgk1f+57Bq7sdVPKKrJ", 992912364), var2);
      }
   }

   public static void playerTickStart(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.START, (EntityPlayer)var0));
      } catch (Throwable var2) {
         fail(S.d("BfhccJDgrJiK6taPMN6wHu4vDRsadwUhWGZmN5Az", 781542100), var2);
      }
   }

   public static void playerTickEnd(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, (EntityPlayer)var0));
      } catch (Throwable var2) {
         fail(S.d("sVtlut6rrgG58QBxZJskRXFd+ueKkO7lX0M=", 146854533), var2);
      }
   }

   public static boolean command(Object var0) {
      try {
         return SnowyLunar.onChatSent((String)var0);
      } catch (Throwable var2) {
         fail(S.d("Y37vB9bfTzagH9mkQgY=", -3724579), var2);
         return false;
      }
   }

   public static void screenDrawn() {
      try {
         Minecraft var0 = Minecraft.func_71410_x();
         if (var0.field_71462_r == null) {
            return;
         }

         ScaledResolution var1 = new ScaledResolution(var0);
         int var2 = Mouse.getX() * var1.func_78326_a() / var0.field_71443_c;
         int var3 = var1.func_78328_b() - Mouse.getY() * var1.func_78328_b() / var0.field_71440_d - 1;
         Snowy.EVENTS.post(new GuiScreenEvent.DrawScreenEvent.Post(var0.field_71462_r, var2, var3, GameAccess.renderPartialTicks()));
      } catch (Throwable var4) {
         fail(S.d("YOMJK8INBMgWer1dZX6uym3DgmMV+A==", -2033758546), var4);
      }
   }

   public static void overlayStart() {
      try {
         Recovered_1n.beginHud();
         postOverlayPre();
      } catch (Throwable var1) {
         fail(S.d("bQB/r/rkS5BZcWOYY2J/jozyiikY355H", 1614282224), var1);
      }
   }

   public static void postOverlayPre() {
      Minecraft var0 = Minecraft.func_71410_x();
      var0.field_71460_t.func_78478_c();
      GlStateManager.func_179147_l();
      OVERLAY_PRE_GUARD.begin();

      try {
         ScaledResolution var1 = new ScaledResolution(var0);
         WorldOverlay.inHud(GameAccess.renderPartialTicks(), var1);
         Snowy.EVENTS.post(new RenderGameOverlayEvent.Pre(GameAccess.renderPartialTicks(), var1, RenderGameOverlayEvent.ElementType.ALL));
      } finally {
         OVERLAY_PRE_GUARD.end();
      }
   }

   public static void overlay() {
      try {
         Recovered_1n.endHud();
         ProgressBar.newFrame();
         OVERLAY_GUARD.begin();

         try {
            Snowy.EVENTS
               .post(
                  new RenderGameOverlayEvent.Post(
                     GameAccess.renderPartialTicks(), new ScaledResolution(Minecraft.func_71410_x()), RenderGameOverlayEvent.ElementType.ALL
                  )
               );
         } finally {
            OVERLAY_GUARD.end();
         }
      } catch (Throwable var4) {
         fail(S.d("b0rVLeVeinoqbBLPONc=", 49333173), var4);
      }
   }

   public static boolean clickMouse() {
      try {
         Recovered_41.beforeClick(Minecraft.func_71410_x());
         if (Recovered_25.handleSilentClick(Minecraft.func_71410_x())) {
            return true;
         }

         if (Mods.holdsAttackClick()) {
            return true;
         }

         if (b.blocksLeftClick()) {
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
         fail(S.d("Q/Y0XaTiM1bB7fdBaOHx5AwmWng=", -1814982105), var1);
         return false;
      }
   }

   public static boolean rightClickMouse() {
      try {
         if (Recovered_42.cancelPlaceWhileMining()) {
            return true;
         } else {
            Recovered_42.before();
            b.steerPlacement(Minecraft.func_71410_x());
            if (b.holdsClicks()) {
               b.noteRightClickBlocked(S.d("xkYTgBJoimjWcNEBOf36N2Khwxw=", 1518568337));
               return true;
            } else if (Recovered_10.blocksRightClick()) {
               b.noteRightClickBlocked(S.d("HMhjm6ZWyQR1i7vUV/B7/A==", -574431971));
               return true;
            } else if (Recovered_2s.blocksRightClick()) {
               b.noteRightClickBlocked(S.d("0MVgjtQNmA9WNwQxDJmZjTTL", 1337801644));
               return true;
            } else if (Mods.holdsUseClick()) {
               b.noteRightClickBlocked(S.d("S7aZ4+dbb8Y7lE+hQz8qTwy0bKKvUOw117s=", -184529609));
               return true;
            } else if (InputLock.locked()) {
               b.noteRightClickBlocked(S.d("dQ/DeYtsRvRs18sFdBC8jRWX", -1396693636));
               return true;
            } else if (Recovered_11.blocksRightClick()) {
               b.noteRightClickBlocked(S.d("JyEW5RzxoGs=", -2038149753));
               return true;
            } else {
               Recovered_35.onInteract();
               Recovered_1r.onInteract();
               if (RotationManager.get().isEngaged()) {
                  b.noteRightClickBlocked(S.d("laZYPMviVziCwjWaYso8mNZK5XEw93RIGs5CZbmG", -71444856));
                  return true;
               } else {
                  b.noteUserRightClick();
                  return false;
               }
            }
         }
      } catch (Throwable var1) {
         fail(S.d("5FLoya9sWrWmKsjN1Ic0/LQAPZHt/Q3WmHmI8j8k", -1707593011), var1);
         return false;
      }
   }

   public static void afterRightClick() {
      try {
         Recovered_42.after();
         Recovered_3z.afterPlacement();
      } catch (Throwable var1) {
         fail(S.d("SIDdYO0+fWu+8V9NkDeTz6pTyVd0G4fDLEv6S21u", 469950411), var1);
      }
   }

   public static boolean holdMining() {
      try {
         return RotationManager.get().isEngaged() || InputLock.locked();
      } catch (Throwable var1) {
         fail(S.d("oMKtQ+5BqjTecsejdCfXBPJChak=", 1374381913), var1);
         return false;
      }
   }

   public static void afterMouseOver(Object var0) {
      mouseOverAnchorWorks = true;

      try {
         Recovered_10.afterMouseOver((Minecraft)var0);
      } catch (Throwable var4) {
         fail(S.d("LB9cPUGPOMZfQaRNdz8223KN8Y1epPYG9U6cmA==", -1934560620), var4);
      }

      try {
         Recovered_3e.afterMouseOver((Minecraft)var0);
      } catch (Throwable var3) {
         fail(S.d("PftgX2uWOtn/yLG4j1eCSit1i5CB83YzLvv8KA==", -1065921316), var3);
      }

      try {
         b.steerPlacement((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("UVlxY8UfssUR9FJtK0t0aNJOZ7xu951w/M+ZUw==", -777727662), var2);
      }
   }

   public static void firstPersonStart() {
      try {
         Recovered_2s.beforeFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("XvJYx2p6CqAfurD7r59sZdsINPGRGXOomkft2pJbI8I=", 1200125551), var1);
      }
   }

   public static void firstPersonEnd() {
      try {
         Recovered_2s.afterFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("CVVq8eG/yiQVYE/skGPB/ND6mPsl9Zm0OsVrfg==", -1784021777), var1);
      }
   }

   public static boolean containerClick(Object var0, Object var1, int var2, int var3, int var4) {
      try {
         if (Recovered_19.onClick((GuiContainer)var0, var2, var3, var4)) {
            return true;
         }

         Recovered_3a.beforeManualClick();
         Recovered_1y.onClick((Slot)var1);
         return false;
      } catch (Throwable var6) {
         fail(S.d("nWHxJvN+Wvvp7RULO+ti59EBlJ6AXwlm7KPSAQ==", -90768807), var6);
         return false;
      }
   }

   public static void guiContainerFrame(Object var0) {
      GuiContainer var1 = (GuiContainer)var0;

      try {
         Recovered_41.inventoryFrame(var1, GameAccess.hoveredSlot(var1));
      } catch (Throwable var5) {
         fail(S.d("vOFjzBpgW/sx5LK6i3b2YbcY39F1OgYIi1pTlY2TtSTNSA==", 625894306), var5);
      }

      try {
         Recovered_3a.onFrame(var1);
      } catch (Throwable var4) {
         fail(S.d("pQ8HNSHsY0rcu+EUORAyLMRC1oOUJ8p1l0v/qZKodaCAqg==", -924927408), var4);
      }

      try {
         y.onFrame(var1);
      } catch (Throwable var3) {
         fail(S.d("oq9Ijm5iLqWZG7uKtDyEBJXVJHOhhaQTvqv3n2EoKzQpjw==", 616916074), var3);
      }
   }

   public static void containerClicked() {
      try {
         Recovered_3a.afterManualClick();
      } catch (Throwable var1) {
         fail(S.d("Yjer7QPaeMFlMHLFYge/5VEjRyx5M1oNV8e/6Yrd9Wk=", 894624341), var1);
      }
   }

   public static void getMouseOverPre(Object var0) {
      try {
         Recovered_25.beforeMouseOver(Minecraft.func_71410_x());
      } catch (Throwable var2) {
         fail(S.d("qMjiEtmu1IzJzg7Q4Z4sawbkfpkWHWLRF/OsXxmw", 146985610), var2);
      }
   }

   public static void getMouseOverPost(Object var0) {
      try {
         Recovered_25.afterMouseOver(Minecraft.func_71410_x());
      } catch (Throwable var6) {
         fail(S.d("Q7i7DUBEWOByS36V4uO8gWHR+EJ1eopUKI9nKi32MWs=", -1199722149), var6);
      }

      try {
         Recovered_3e.afterMouseOver(Minecraft.func_71410_x());
      } catch (Throwable var5) {
         fail(S.d("50l/b+/l/BarVNmZLfv//4ecGm7KashT2AWiyJndTJs=", -1905371466), var5);
      }

      if (!mouseOverAnchorWorks && !inRenderTick) {
         Minecraft var1 = Minecraft.func_71410_x();

         try {
            Recovered_10.afterMouseOver(var1);
         } catch (Throwable var4) {
            fail(S.d("Ne2PutF9dPgalTog8gY8037SMLR+icfSd+2SB6R9IXE=", -2129058739), var4);
         }

         try {
            b.steerPlacement(var1);
         } catch (Throwable var3) {
            fail(S.d("3WZuZFyqwBFVj0g/B5hhCHcm3gjJ/Nal5O45CHATMw0=", 1583228896), var3);
         }
      }
   }

   public static void fastMineBeforeClickBlock(Object var0) {
      try {
         Recovered_37.beforeClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("tqouSFpdtGplxxeXetPGd2yNJx/zPCj5CcSuJhNR+5UEouldlHqUfs/AR1Uas4z4", -1903729857), var2);
      }
   }

   public static void fastMineAfterClickBlock(Object var0) {
      try {
         Recovered_37.afterClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("2P8nJNfFffdEW5fhf+zZ8d5vlgKyr9VeveXC//gXalZbx2o0YcNS/BlTKhJ4vw==", 207662015), var2);
      }
   }

   public static void playerSpPreUpdate(Object var0) {
      try {
         EntityPlayerSP var1 = (EntityPlayerSP)var0;
         if (var1.field_70170_p.func_175667_e(new BlockPos(var1.field_70165_t, 0.0, var1.field_70161_v))) {
            Recovered_1b.onPreUpdate();
         }

         RotationManager.get().noteUpdate(var1.field_70154_o != null);
      } catch (Throwable var2) {
         fail(S.d("b8+V7ieJHyOkh9qVGohTznkZXrXgdNBiz4qU14Te1TqHSA==", 931611072), var2);
      }
   }

   public static void fallbackInputCorrection(Object var0) {
      try {
         EntityPlayerSP var1 = (EntityPlayerSP)var0;
         RotationManager var2 = RotationManager.get();
         if (!var2.isLocalPlayer(var1) || var2.takeInputCorrected()) {
            return;
         }

         boolean var3 = false;
         if (var2.shouldCorrectInput()) {
            float[] var4 = RotationManager.correctedInput(
               var1.field_70177_z, var2.getYaw(), var1.field_70701_bs, var1.field_70702_br, var1.field_71158_b != null && var1.field_71158_b.field_78899_d
            );
            if (var4 != null) {
               var1.field_70701_bs = var4[0];
               var1.field_70702_br = var4[1];
               var3 = true;
            }
         }

         f.adjustMovement(var1);
         if (var3 && var1.func_70051_ag() && var1.field_70701_bs < 0.8F && !f.keepsSprint()) {
            var1.func_70031_b(false);
         }

         Recovered_35.adjustMovement(var1);
         Recovered_2g.adjustMovement(var1);
      } catch (Throwable var5) {
         fail(S.d("4rO50BvxFu+Jjwo8cVvBv5BfDDvtegHumEE9MdilRGXFFyyeQeYz8MfKmcU0Uw==", -644829311), var5);
      }
   }

   public static void beforeMovementPacket(Object var0) {
      try {
         if (RotationManager.get().isLocalPlayer((Entity)var0)) {
            b.beforeMovementPacket();
         }
      } catch (Throwable var2) {
         fail(S.d("UZ9PcnZJrnZSa9dRl1Bl8Xd254n6b8zsxiheUxbEs1MzJOYoHCmiNg==", 1126981296), var2);
      }
   }

   public static void afterWalkingPlayer(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         var1.noteWalkingPlayer();
         b.afterMovementPacket();
         z.afterMovementPacket();
         ScriptManager.onPostMotion();
         Recovered_2g.afterMovementPacket();
         var1.endTick();
      } catch (Throwable var2) {
         fail(S.d("vkY4QiRVIuIuEueUwBNRn1Uk9vRXLmlbXs0UIM1CO8EKmfTc", -195845294), var2);
      }
   }

   public static float spoofYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         if (!var1.isActive()) {
            return ((EntityPlayerSP)var0).field_70177_z;
         }

         var1.noteRedirected();
         return var1.getYaw();
      } catch (Throwable var2) {
         fail(S.d("1HnzwxPer9bNL1o58IRtWw==", -1280426750), var2);
         return ((Entity)var0).field_70177_z;
      }
   }

   public static float spoofPitch(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         return var1.isActive() ? var1.getPitch() : ((EntityPlayerSP)var0).field_70125_A;
      } catch (Throwable var2) {
         fail(S.d("o6U0FWzIQInPknkCeKASlyc1j0o=", -2083575915), var2);
         return ((Entity)var0).field_70125_A;
      }
   }

   public static float moveFlyingYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         Entity var2 = (Entity)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.field_70177_z;
      } catch (Throwable var3) {
         fail(S.d("GQhuqjze+vXIFjopSHRA43mSOhLERa5bAaU=", 721247831), var3);
         return ((Entity)var0).field_70177_z;
      }
   }

   public static float jumpYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         EntityLivingBase var2 = (EntityLivingBase)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.field_70177_z;
      } catch (Throwable var3) {
         fail(S.d("CFu89PXVSCeOrqL6fpI=", -1981785851), var3);
         return ((Entity)var0).field_70177_z;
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
         if (var0 == Minecraft.func_71410_x().field_71439_g) {
            Recovered_25.onPreMovement(Minecraft.func_71410_x());
            ServerSprint.beforeMove((EntityPlayerSP)var0);
         }
      } catch (Throwable var2) {
         fail(S.d("9m6K7ppfjK2v1vqQT6nvS7BW4rQ=", 1266731344), var2);
      }
   }

   public static void movementYawIn(Object var0) {
      try {
         if (var0 == Minecraft.func_71410_x().field_71439_g) {
            Recovered_25.onPreMovement(Minecraft.func_71410_x());
            ServerSprint.beforeMove((EntityPlayerSP)var0);
            Mods.beforeMove(var0);
         }

         RotationManager.get().beginMovementYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("NJ6prHCbbiB7DMoBeTYI5lZSvAWHgWYaOEc=", -1709231849), var2);
      }
   }

   public static void movementYawOut(Object var0) {
      try {
         RotationManager.get().endMovementYaw((EntityLivingBase)var0);
         Mods.afterMove(var0);
      } catch (Throwable var2) {
         fail(S.d("nKhTFDcGMHcZtK+h0rCac9ORRmi4v1C4Bgcluw==", -1434597111), var2);
      }
   }

   public static void correctMovement() {
      try {
         Minecraft var0 = Minecraft.func_71410_x();
         if (var0.field_71439_g != null && var0.field_71439_g.field_71158_b != null) {
            RotationManager.get().noteInputCorrected();

            try {
               Mods.adjustInput(var0.field_71439_g.field_71158_b);
               antipearlFix(var0);
            } finally {
               MovementInput var3 = var0.field_71439_g.field_71158_b;
               f.adjustInput(var3);
               Recovered_35.adjustInput(var3);
               ScriptManager.adjustInput(var3);
               Recovered_2u.adjustInput(var3);
               Recovered_2g.adjustInput(var3);
            }
         }

         if (Recovered_15.isBlockingMovement() && var0.field_71439_g != null && var0.field_71439_g.field_71158_b != null) {
            MovementInput var1 = var0.field_71439_g.field_71158_b;
            var1.field_78900_b = 0.0F;
            var1.field_78902_a = 0.0F;
            var1.field_78901_c = false;
            var1.field_78899_d = false;
         }
      } catch (Throwable var7) {
         fail(S.d("fT0xhij4vpMkTuedb/6YReut87nNLBz7z+ub/+Ul", 1526796887), var7);
      }
   }

   private static void antipearlFix(Minecraft var0) {
      RotationManager var1 = RotationManager.get();
      if (var1.shouldCorrectInput()) {
         float[] var2 = RotationManager.correctedInput(
            var0.field_71439_g.field_70177_z,
            var1.getYaw(),
            var0.field_71439_g.field_71158_b.field_78900_b,
            var0.field_71439_g.field_71158_b.field_78902_a,
            var0.field_71439_g.field_71158_b.field_78899_d
         );
         if (var2 != null) {
            var0.field_71439_g.field_71158_b.field_78900_b = var2[0];
            var0.field_71439_g.field_71158_b.field_78902_a = var2[1];
         }
      }
   }

   public static boolean outgoingPacket(Object var0) {
      try {
         Packet var1 = (Packet)var0;
         if (f.deferSend(var1)) {
            return true;
         }

         if (var1 instanceof C03PacketPlayer) {
            C03PacketPlayer var2 = (C03PacketPlayer)var1;
            RotationManager var3 = RotationManager.get();
            boolean var4 = var3.isActive() && !var3.takeBuiltWithOurLook() && (var3.isEngaged() || var3.isPlacing() || b.forcesLook());
            if (var4) {
               Minecraft var5 = Minecraft.func_71410_x();
               if (var5.field_71439_g != null) {
                  t.forceNextMovementLook(var3.getYaw(), var3.getPitch(), var5.field_71439_g.field_70177_z, var5.field_71439_g.field_70125_A);
               }
            }

            if (!var2.func_149463_k()) {
               if (var4) {
                  var3.recordSent(var3.getYaw(), var3.getPitch(), true);
               }
            } else if (var3.isActive() && PacketRotation.apply(var2, var3.getYaw(), var3.getPitch())) {
               var3.recordSent(var3.getYaw(), var3.getPitch(), true);
            } else {
               var3.recordSent(var2.func_149462_g(), var2.func_149470_h(), false);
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
            if (Recovered_1b.onPacketSend(var1)) {
               return true;
            } else {
               return Recovered_3.outbound(var1) ? true : Mods.onSend(var1);
            }
         }
      } catch (Throwable var6) {
         fail(S.d("uuULuo6EqsMlFA8O9fuLCN/ghjlLfd6qKHwDLw==", 1399580707), var6);
         return false;
      }
   }

   public static void velocityHandled(Object var0) {
      try {
         S12PacketEntityVelocity var1 = (S12PacketEntityVelocity)var0;
         InboundPackets.noteHandled(var1);
         if (Minecraft.func_71410_x().func_152345_ab()) {
            Knockback.onVelocityHandled(var1);
            Recovered_2g.onVelocityHandled(var1);
            Recovered_1b.onVelocityHandled(var1);
            Recovered_2s.onVelocityHandled(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("XfbxvqyENPSe9zZFNpLLBaydH9OwIg/6Y1BKJBuF", 333169812), var2);
      }
   }

   public static void collected(Object var0) {
      try {
         S0DPacketCollectItem var1 = (S0DPacketCollectItem)var0;
         if (Minecraft.func_71410_x().func_152345_ab()) {
            Recovered_2p.onCollect(var1);
            Recovered_1d.onCollect(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("PS91hlz/nBKScJkC0nOtZ8Dm", -1251901125), var2);
      }
   }

   public static void equipment(Object var0) {
      try {
         S04PacketEntityEquipment var1 = (S04PacketEntityEquipment)var0;
         if (Minecraft.func_71410_x().func_152345_ab()) {
            Recovered_1d.onEquipment(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("ckCeSErZBBXNyL0wKaW5TW95", -860566763), var2);
      }
   }

   public static void inboundHandled(Object var0) {
      try {
         InboundPackets.noteHandled((Packet<?>)var0);
         b.noteLagback(var0);
      } catch (Throwable var2) {
         fail(S.d("8oJrp1+ymNuQsvKfzVrdOePpOlY60nERYTyK/w==", 340494281), var2);
      }
   }

   public static void blockChange(Object var0) {
      try {
         b.noteBlockChange(var0);
      } catch (Throwable var2) {
         fail(S.d("7Y8pxznUJMSRxtYveKa3lkupdsEoeA==", -1429885134), var2);
      }
   }

   public static boolean inbound(Object var0, Object var1) {
      try {
         return !GameAccess.isClientConnection((NetworkManager)var0) ? false : InboundPackets.intercept((Packet<?>)var1);
      } catch (Throwable var3) {
         fail(S.d("BKP45O8sAK8WBykqKAo=", -980174923), var3);
         return false;
      }
   }

   public static boolean chat(Object var0) {
      try {
         if (!Minecraft.func_71410_x().func_152345_ab()) {
            return false;
         }

         S02PacketChat var1 = (S02PacketChat)var0;
         ClientChatReceivedEvent var2 = Snowy.EVENTS.post(new ClientChatReceivedEvent(var1.func_179841_c(), var1.func_148915_c()));
         return var2.isCanceled();
      } catch (Throwable var3) {
         fail(S.d("Xxt8DBjGcHU=", -1071340545), var3);
         return false;
      }
   }

   public static void disconnect() {
      try {
         Snowy.EVENTS.post(new ClientDisconnectEvent());
      } catch (Throwable var1) {
         fail(S.d("Pg/wOCJGPt3wl7CU8O9HosOe8gA=", -185469136), var1);
      }
   }

   public static void entityJoin(Object var0, Object var1) {
      try {
         World var2 = (World)var0;
         if (var2.field_72995_K) {
            Snowy.EVENTS.post(new EntityJoinWorldEvent((Entity)var1, var2));
         }
      } catch (Throwable var3) {
         fail(S.d("SH619uKZJMcKTwPAhjntWemstVc=", -617587725), var3);
      }
   }

   public static boolean attack(Object var0, Object var1) {
      try {
         if (Recovered_1b.reduceAttacking()) {
            return false;
         }

         Entity var2 = (Entity)var1;
         return f.onAttack(var2) || Recovered_1b.onAttack(var2);
      } catch (Throwable var3) {
         fail(S.d("7q6De09dRCpz9cAY", -1379158650), var3);
         return false;
      }
   }

   public static void digStart(Object var0, Object var1) {
      try {
         PlayerControllerMP var2 = (PlayerControllerMP)var0;
         BlockPos var3 = (BlockPos)var1;
         if (!GameAccess.hittingBlock(var2) || !var3.equals(GameAccess.currentBlock(var2))) {
            Recovered_14.onDigStart(var3);
         }
      } catch (Throwable var4) {
         fail(S.d("FDovUUqddLIC0rnvHlL3nA==", -1369499733), var4);
      }
   }

   public static void digEnd(Object var0) {
      try {
         Recovered_14.onDigEnd((BlockPos)var0);
      } catch (Throwable var2) {
         fail(S.d("zbj8Nuwtlb+Wvzr5", -191741179), var2);
      }
   }

   public static void revealBefore(Object var0) {
      try {
         EntityLivingBase var1 = (EntityLivingBase)var0;
         Recovered_27.beforeRender(var1);
         ServerRotationRender.beforeRender(var1);
         v.beforeRender(var1);
         Mods.beforeRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("rmBUkxlGr4sjmeoXIz6zysdfPeVXRZvX", -1185190597), var2);
      }
   }

   public static float srPitch(Object var0) {
      try {
         return ServerRotationRender.pitch((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("qcLuDrJ6U7cvpmNcXVM=", -296758985), var2);
         return ((EntityLivingBase)var0).field_70125_A;
      }
   }

   public static float srPrevPitch(Object var0) {
      try {
         return ServerRotationRender.prevPitch((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("a2e/gd0EGFBNqdd8afXTlpCHBcssgQ==", 194451882), var2);
         return ((EntityLivingBase)var0).field_70127_C;
      }
   }

   public static float srHeadYaw(Object var0) {
      try {
         return ServerRotationRender.headYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("0PtZT/DOz6iQ9Mg9eNqo/gM0", -1882533891), var2);
         return ((EntityLivingBase)var0).field_70759_as;
      }
   }

   public static float srPrevHeadYaw(Object var0) {
      try {
         return ServerRotationRender.prevHeadYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("WtuGoZ05W1xymopkwLt6E0trt+g1/GDKMrA=", 453896847), var2);
         return ((EntityLivingBase)var0).field_70758_at;
      }
   }

   public static float srBodyYaw(Object var0) {
      try {
         return ServerRotationRender.bodyYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("zi3c4Mka8D9pCHUwRPMr6DmK", -2751677), var2);
         return ((EntityLivingBase)var0).field_70761_aq;
      }
   }

   public static float srPrevBodyYaw(Object var0) {
      try {
         return ServerRotationRender.prevBodyYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("YvT8MunqGncymQxGKBcsGPsP1Y39MAX6AWg=", 1628668904), var2);
         return ((EntityLivingBase)var0).field_70760_ar;
      }
   }

   public static boolean hideName(Object var0) {
      try {
         return Mods.hidesName(var0);
      } catch (Throwable var2) {
         fail(S.d("egf9bpopO/zKIT+RpILPEg==", 2014234225), var2);
         return false;
      }
   }

   public static Object cameraHit(Object var0) {
      try {
         return Recovered_28.cameraHit((MovingObjectPosition)var0);
      } catch (Throwable var2) {
         fail(S.d("Wtef0YSNrRr7atUUlZsyiXYB", -359659873), var2);
         return ((MovingObjectPosition)var0).field_72307_f;
      }
   }

   public static boolean visOpaque() {
      try {
         return Recovered_28.skipOpaque();
      } catch (Throwable var1) {
         fail(S.d("HZnV3Sa+2WSY1MOe9siqeC8y", 326421957), var1);
         return false;
      }
   }

   public static boolean hurtCam() {
      try {
         return Recovered_1l.replace(GameAccess.renderPartialTicks());
      } catch (Throwable var1) {
         fail(S.d("sZUws43uqVkU8M68qvw=", 685602392), var1);
         return false;
      }
   }

   public static void revealAfter(Object var0) {
      try {
         EntityLivingBase var1 = (EntityLivingBase)var0;
         Recovered_27.afterRender(var1);
         v.afterRender(var1);
         ServerRotationRender.afterRender(var1);
         Mods.afterRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("OpENjH4xXIuNIPXA5Knh5G2+hBJSIw==", 704783152), var2);
      }
   }

   public static void screenMouseInput() {
      try {
         int var0 = Mouse.getEventDWheel();
         if (var0 != 0) {
            Recovered_2j.onScroll(var0);
         }

         int var1 = Mouse.getEventButton();
         if (var1 >= 0 && Mouse.getEventButtonState()) {
            Recovered_2j.onKey(var1 - 100);
         }
      } catch (Throwable var2) {
         fail(S.d("+04PrGsczvka/7CaMCZrt1X7uXRMiEJaLir0kc9tmkc=", 1047314821), var2);
      }
   }

   public static void screenKeyboardInput() {
      try {
         if (Keyboard.getEventKeyState() && !Keyboard.isRepeatEvent()) {
            Recovered_2j.onKey(Keyboard.getEventKey());
         }
      } catch (Throwable var1) {
         fail(S.d("0dY71v2eiZuEuLJBdZn8J3FKONB7ZfeAY1sGsrc+t5Cd+VaXZas=", -1232180365), var1);
      }
   }

   public static String nickText(String var0) {
      try {
         return Recovered_1n.transform(var0);
      } catch (Throwable var2) {
         return var0;
      }
   }

   public static int expLevel(Object var0) {
      try {
         return Recovered_1n.level(((EntityPlayer)var0).field_71068_ca);
      } catch (Throwable var2) {
         return ((EntityPlayer)var0).field_71068_ca;
      }
   }

   public static float expFill(Object var0) {
      try {
         return Recovered_1n.fill(((EntityPlayer)var0).field_71106_cc);
      } catch (Throwable var2) {
         return ((EntityPlayer)var0).field_71106_cc;
      }
   }

   public static Object displayName(Object var0, Object var1) {
      try {
         Object var2 = (IChatComponent)var0;
         EntityPlayer var3 = (EntityPlayer)var1;
         String var4 = AboveNametag.inlineText(var3);
         if (var2 != null && var4 != null) {
            ChatComponentText var5 = new ChatComponentText("");
            var5.func_150257_a((IChatComponent)var2);
            var5.func_150257_a(new ChatComponentText(var4));
            var2 = var5;
         }

         if (var2 != null && Recovered_1.marksNametag(var3)) {
            ChatComponentText var7 = new ChatComponentText("");
            var7.func_150257_a(new ChatComponentText(S.d("z5Nceg==", -972911408)).func_150255_a(new ChatStyle().func_150238_a(EnumChatFormatting.RED)));
            var7.func_150257_a((IChatComponent)var2);
            var2 = var7;
         }

         return var2;
      } catch (Throwable var6) {
         fail(S.d("bVbBT2YupZLdKZtwmxWmhD7+xN777w==", -2075819632), var6);
         return var0;
      }
   }

   public static Object playerName(Object var0, Object var1) {
      try {
         String var2 = (String)var0;
         NetworkPlayerInfo var3 = (NetworkPlayerInfo)var1;
         String var4 = var2;
         if (var3 != null && var3.func_178845_a() != null) {
            String var5 = Recovered_3x.tabStats(var3.func_178845_a().getId());
            if (var5 != null) {
               var4 = var4 + var5;
            }
         }

         return Recovered_1.decorateTab(var3, u.decorate(var3, var4));
      } catch (Throwable var6) {
         fail(S.d("1uTGjBu2Sf7zueS/mrwVk0qDrvE=", 1211427663), var6);
         return var0;
      }
   }

   public static void tabBegin(Object var0) {
      inTab = true;

      try {
         u.tabBegin();
         if (tabFooterSwapped) {
            GameAccess.setTabListFooter(var0, tabServerFooter);
            tabFooterSwapped = false;
         }

         IChatComponent var1 = (IChatComponent)GameAccess.tabListFooter(var0);
         IChatComponent var2 = Recovered_45.tabFooter(var1);
         if (var2 != null) {
            tabServerFooter = var1;
            GameAccess.setTabListFooter(var0, var2);
            tabFooterSwapped = true;
         }
      } catch (Throwable var3) {
         fail(S.d("xwOZehvpUfcJycBh8vmJLA==", 2043378122), var3);
      }
   }

   public static void tabText(Object var0, float var1, float var2) {
      if (inTab) {
         try {
            Recovered_45.onTabText((String)var0, var1, var2);
            u.tabText((String)var0, var1, var2);
         } catch (Throwable var4) {
            fail(S.d("5SBEu7vEYFk4Ny5oI5U=", -768995535), var4);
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

         Recovered_45.drawTabIcons();
         u.tabEnd();
      } catch (Throwable var2) {
         fail(S.d("5TJYBVx8oW0VPaJA", 1919677126), var2);
      }

      inTab = false;
   }

   public static void sidebarStart() {
      try {
         inSidebar = Recovered_45.wantsSidebar();
         sidebarRectSeen = false;
         if (inSidebar) {
            Recovered_45.sidebarBegin();
         }
      } catch (Throwable var1) {
         fail(S.d("cZE02N2RLfDaMbAMFcVpbvxiLxyKxoE4", 1477528250), var1);
      }
   }

   public static void sidebarRect(int var0, int var1, int var2, int var3) {
      if (inSidebar) {
         try {
            sidebarRectSeen = true;
            Recovered_45.onSidebarRect(var0, var1, var2, var3);
         } catch (Throwable var5) {
            fail(S.d("LVcdA0YV3XKLUgUZxMORwybzkSxnEA==", 2044301963), var5);
         }
      }
   }

   public static void sidebarDraw() {
      boolean var0 = inSidebar && sidebarRectSeen;
      inSidebar = false;

      try {
         if (!Recovered_45.wantsSidebar()) {
            return;
         }

         if (var0) {
            Recovered_45.sidebarEnd();
            return;
         }

         Minecraft var1 = Minecraft.func_71410_x();
         if (var1.field_71441_e == null) {
            return;
         }

         Scoreboard var2 = var1.field_71441_e.func_96441_U();
         ScoreObjective var3 = var2.func_96539_a(1);
         if (var3 == null) {
            return;
         }

         FontRenderer var4 = var1.field_71466_p;
         List var5 = new ArrayList();

         for (Score var7 : var2.func_96534_i(var3)) {
            if (var7.func_96653_e() != null && !var7.func_96653_e().startsWith(S.d("Zow=", -1551204406))) {
               var5.add(var7);
            }
         }

         if (var5.size() > 15) {
            var5 = var5.subList(var5.size() - 15, var5.size());
         }

         if (var5.isEmpty()) {
            return;
         }

         int var14 = var4.func_78256_a(var3.func_96678_d());

         for (Score var8 : var5) {
            ScorePlayerTeam var9 = var2.func_96509_i(var8.func_96653_e());
            String var10 = ScorePlayerTeam.func_96667_a(var9, var8.func_96653_e())
               + S.d("z3KtzA==", -1868138889)
               + EnumChatFormatting.RED
               + var8.func_96652_c();
            var14 = Math.max(var14, var4.func_78256_a(var10));
         }

         ScaledResolution var16 = new ScaledResolution(var1);
         int var17 = var5.size();
         int var18 = var16.func_78328_b() / 2 + var17 * var4.field_78288_b / 3;
         int var19 = var16.func_78326_a() - var14 - 3 - 2;
         int var11 = var16.func_78326_a() - 1;
         int var12 = var18 - var17 * var4.field_78288_b - var4.field_78288_b - 1;
         Recovered_45.sidebarBegin();
         Recovered_45.onSidebarRect(var19, var12, var11, var18);
         Recovered_45.sidebarEnd();
      } catch (Throwable var13) {
         fail(S.d("oPKeDdGnB8cSB13+sWO1vVsdCTFgPw==", 462023744), var13);
      }
   }

   public static Object skin(Object var0) {
      try {
         return Recovered_1n.skin(((NetworkPlayerInfo)var0).func_178845_a());
      } catch (Throwable var2) {
         fail(S.d("8mjJVOhIFu4=", 2062911589), var2);
         return null;
      }
   }

   public static Object skinModel(Object var0) {
      try {
         return Recovered_1n.skinModel(((NetworkPlayerInfo)var0).func_178845_a());
      } catch (Throwable var2) {
         fail(S.d("4R0ZsSUMJiomBI3zTylorYEl", 1195322365), var2);
         return null;
      }
   }

   private static void fail(String var0, Throwable var1) {
      System.err.println(S.d("oAFVF3xOZ5OrTalBi3f22Rdfmk/fZPnU2XFImw==", 827713678) + var0 + S.d("U9ZUlalJ9cZztCvCRJh15Q==", 801430869) + var1);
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
