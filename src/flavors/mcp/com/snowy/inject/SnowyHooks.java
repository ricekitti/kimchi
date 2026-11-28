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
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_16;
import com.snowy.z.Recovered_17;
import com.snowy.z.Recovered_1a;
import com.snowy.z.Recovered_1b;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1j;
import com.snowy.z.Recovered_1u;
import com.snowy.z.Recovered_1v;
import com.snowy.z.Recovered_1z;
import com.snowy.z.Recovered_26;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_2j;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2s;
import com.snowy.z.Recovered_3b;
import com.snowy.z.Recovered_3w;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_43;
import com.snowy.z.Recovered_45;
import com.snowy.z.Recovered_46;
import com.snowy.z.Recovered_6;
import com.snowy.z.c;
import com.snowy.z.d;
import com.snowy.z.f;
import com.snowy.z.g;
import com.snowy.z.h;
import com.snowy.z.j;
import com.snowy.z.n;
import com.snowy.z.q;
import com.snowy.z.s;
import com.snowy.z.v;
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
         fail(S.d("6jJsTL3XPqfOIw==", -1682672528), var2);
      }
   }

   public static void clientTickStart() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.START));
      } catch (Throwable var1) {
         fail(S.d("5BXnHg8rBDI4LuxbSlbJ7G0K2bcFaWlyNABPl5VP", 988662895), var1);
      }
   }

   public static void clientTickEnd() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.END));
      } catch (Throwable var1) {
         fail(S.d("SDfgwm242OejsyI9poKfDwd52tBQROGWtQs=", 439245008), var1);
      }
   }

   public static void keyInput() {
      try {
         Snowy.EVENTS.post(new InputEvent.KeyInputEvent());
      } catch (Throwable var1) {
         fail(S.d("dsqTjIArYthW4aFEGaOMTA==", 357205439), var1);
      }
   }

   public static void renderTickStart() {
      renderTickAnchorWorks = true;
      inRenderTick = true;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("cdd5U22LWmAQuDwAOIjcEXOmdWm7mYxoMaR3cnai", -1210120737), var1);
      }
   }

   public static void renderTickEnd() {
      inRenderTick = false;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("RK+79/cNWwjifOqMYa5wv8pazSHpANncKKo=", -89793913), var1);
      }
   }

   public static void renderTickStartDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = true;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("yhBtmDJiOnrDAgKlaQy20I9ybSHO6m07hlIjNAnUyHV+7MhM5aNDJ4QY", 237285394), var1);
         }
      }
   }

   public static void renderTickEndDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = false;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("uwYtpVWP8qTq0N2XyLgWF8NkhSCsBxheVE9v3HZPJ8PWdaPUbxc=", 864143477), var1);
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
         fail(S.d("4otUTFXISoA32+e8IrjhqxN+5A+yiPw4DDWMKH4N", -1586864101), var6);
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
         var0 = has(S.d("1OU+3S4F5Z8/lni6Y2o/dbPWx8eOD+CRpqTisI3wSnTTSP9IBI7Au+/Tx7z+Z1mvMG8/hyFZ4QgP5Pox8CBT3eBSM3mg+XjAlfctqqoPXQm4UQlS", 1783645786))
            && !has(S.d("DzbC4H144kWUwbIqaqEEBmDQWXuM/HQaNc+jZBTbvqq9DMaJo1lZ4WWejRkjL3DakQ543SdMCBaeKgfgxteqjbXkTssGd8DQ", 670696304))
            && !has(S.d("l1W7zRX6o0faAouXkeMqTCJc3LNLLIjQ+VC2qg97FCkwjR8US/4zyhiJ36Mer4duq6Ju6RPmQl/N2C9Vfm1rtPGT8t8=", 1163883654));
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
         fail(S.d("OAQcEmVDFepRAx/lqBgsO2iS", -1025075967), var2);
      }
   }

   public static void playerTickStart(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.START, (EntityPlayer)var0));
      } catch (Throwable var2) {
         fail(S.d("pXI5SBMmIZFjX2UyLMqC7vHHx1qV7d6918BRLQA4", -1903629160), var2);
      }
   }

   public static void playerTickEnd(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, (EntityPlayer)var0));
      } catch (Throwable var2) {
         fail(S.d("sr9wlEGKMkgMSY08rAmnhdLaLP8Ql/6xd2Y=", 1462356153), var2);
      }
   }

   public static boolean command(Object var0) {
      try {
         return SnowyLunar.onChatSent((String)var0);
      } catch (Throwable var2) {
         fail(S.d("UhKgKZPFqTd1IPoTzis=", 788761158), var2);
         return false;
      }
   }

   public static void screenDrawn() {
      try {
         Minecraft var0 = Minecraft.getMinecraft();
         if (var0.currentScreen == null) {
            return;
         }

         ScaledResolution var1 = new ScaledResolution(var0);
         int var2 = Mouse.getX() * var1.getScaledWidth() / var0.displayWidth;
         int var3 = var1.getScaledHeight() - Mouse.getY() * var1.getScaledHeight() / var0.displayHeight - 1;
         Snowy.EVENTS.post(new GuiScreenEvent.DrawScreenEvent.Post(var0.currentScreen, var2, var3, GameAccess.renderPartialTicks()));
      } catch (Throwable var4) {
         fail(S.d("dkaXXJFWvlndBFkMXASxub5Fzjb3aA==", 559843515), var4);
      }
   }

   public static void overlayStart() {
      try {
         Recovered_1z.beginHud();
         postOverlayPre();
      } catch (Throwable var1) {
         fail(S.d("8YbZm8vwQ8NMgRIg4GyFyaqoCdqV3D4x", -923617811), var1);
      }
   }

   public static void postOverlayPre() {
      Minecraft var0 = Minecraft.getMinecraft();
      var0.entityRenderer.setupOverlayRendering();
      GlStateManager.enableBlend();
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
         Recovered_1z.endHud();
         ProgressBar.newFrame();
         OVERLAY_GUARD.begin();

         try {
            Snowy.EVENTS
               .post(
                  new RenderGameOverlayEvent.Post(
                     GameAccess.renderPartialTicks(), new ScaledResolution(Minecraft.getMinecraft()), RenderGameOverlayEvent.ElementType.ALL
                  )
               );
         } finally {
            OVERLAY_GUARD.end();
         }
      } catch (Throwable var4) {
         fail(S.d("TDMpVtdQqPJfI+9sppU=", 761180546), var4);
      }
   }

   public static boolean clickMouse() {
      try {
         d.beforeClick(Minecraft.getMinecraft());
         if (Recovered_0.handleSilentClick(Minecraft.getMinecraft())) {
            return true;
         }

         if (Mods.holdsAttackClick()) {
            return true;
         }

         if (g.blocksLeftClick()) {
            return true;
         }

         if (Recovered_14.blocksLeftClick()) {
            return true;
         }

         if (RotationManager.get().isEngaged()) {
            return true;
         }

         h.noteClick();
         f.onAttackClick();
         if (InputLock.locked()) {
            return true;
         }

         f.onInteract();
         s.onInteract();
         return false;
      } catch (Throwable var1) {
         fail(S.d("9LJPIv2UCMbjVpEWB3lLgJ/1a4w=", -1734239502), var1);
         return false;
      }
   }

   public static boolean rightClickMouse() {
      try {
         if (Recovered_1c.cancelPlaceWhileMining()) {
            return true;
         } else {
            Recovered_1c.before();
            g.steerPlacement(Minecraft.getMinecraft());
            if (g.holdsClicks()) {
               g.noteRightClickBlocked(S.d("1q9+PVdJdwn1gbzcdFYkXAsNtQo=", -286629309));
               return true;
            } else if (Recovered_14.blocksRightClick()) {
               g.noteRightClickBlocked(S.d("KlCVzvUff75LKFISMRuGpg==", 56104750));
               return true;
            } else if (c.blocksRightClick()) {
               g.noteRightClickBlocked(S.d("eB7KpbuHaAdePYBz6jtjpXoQ", -1234699958));
               return true;
            } else if (Mods.holdsUseClick()) {
               g.noteRightClickBlocked(S.d("KXQI0mibT4q4KpO1SOgyf+tty6j2LgtAGJU=", -2024315389));
               return true;
            } else if (InputLock.locked()) {
               g.noteRightClickBlocked(S.d("abv7+Yzv/n5/hEovcY/vJNyj", 1356464166));
               return true;
            } else if (q.blocksRightClick()) {
               g.noteRightClickBlocked(S.d("qUYkW0+sUTU=", -782835506));
               return true;
            } else {
               f.onInteract();
               s.onInteract();
               if (RotationManager.get().isEngaged()) {
                  g.noteRightClickBlocked(S.d("E7yk9EgemeUVfgtSEvvwjHfNHGUEJxin8omJAL7M", 28504542));
                  return true;
               } else {
                  g.noteUserRightClick();
                  return false;
               }
            }
         }
      } catch (Throwable var1) {
         fail(S.d("AtL4N5DUBkHht6EQi6CaMvNISa5pV9GVrYGGuh+Z", 1044346822), var1);
         return false;
      }
   }

   public static void afterRightClick() {
      try {
         Recovered_1c.after();
         Recovered_16.afterPlacement();
      } catch (Throwable var1) {
         fail(S.d("jQanWTwGMEFpPZCw/RthSfQhd1hqlMWu3zFSOIeV", 2005628298), var1);
      }
   }

   public static boolean holdMining() {
      try {
         return RotationManager.get().isEngaged() || InputLock.locked();
      } catch (Throwable var1) {
         fail(S.d("C+Nd0gN3GzuRQACCcLaoUBNpWGA=", 45420950), var1);
         return false;
      }
   }

   public static void afterMouseOver(Object var0) {
      mouseOverAnchorWorks = true;

      try {
         Recovered_14.afterMouseOver((Minecraft)var0);
      } catch (Throwable var4) {
         fail(S.d("WGwi7N9o2Js6oywnFPtIZXIFGPjcqxH4cFy/vw==", -72977921), var4);
      }

      try {
         Recovered_1a.afterMouseOver((Minecraft)var0);
      } catch (Throwable var3) {
         fail(S.d("HLSag+SAS4C9re3Jp8PglXCWXvNA0Bgzg702bA==", 653696300), var3);
      }

      try {
         g.steerPlacement((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("T4l7RjZH2XPAiTer97D6WQOdBMk7XCI+u+03+Q==", 616420210), var2);
      }
   }

   public static void firstPersonStart() {
      try {
         c.beforeFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("Tl2HScq5rcmXLK9mpDfy/SVAOrACU3g+GV4QlsAUBaI=", -1205624683), var1);
      }
   }

   public static void firstPersonEnd() {
      try {
         c.afterFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("NxOeNroq1NVQaJ+p6c1V/cnf7wj1usqKc/oq3A==", 183765569), var1);
      }
   }

   public static boolean containerClick(Object var0, Object var1, int var2, int var3, int var4) {
      try {
         if (Recovered_3y.onClick((GuiContainer)var0, var2, var3, var4)) {
            return true;
         }

         Recovered_1b.beforeManualClick();
         Recovered_42.onClick((Slot)var1);
         return false;
      } catch (Throwable var6) {
         fail(S.d("yMYvKCcq2eQK4NC8WcZhd9nh3jwuZ8strNSg6A==", 1021591774), var6);
         return false;
      }
   }

   public static void guiContainerFrame(Object var0) {
      GuiContainer var1 = (GuiContainer)var0;

      try {
         d.inventoryFrame(var1, GameAccess.hoveredSlot(var1));
      } catch (Throwable var5) {
         fail(S.d("vRfqKEoV1noKSyOxc8K3ZyYucikUvXLbDVENrjLP8tlx2w==", -2089762241), var5);
      }

      try {
         Recovered_1b.onFrame(var1);
      } catch (Throwable var4) {
         fail(S.d("7sxBbldUNgMDkHyNFoUg/Z1kgPgqHYBNsWKeaRd7uLuNTQ==", 789541460), var4);
      }

      try {
         Recovered_3w.onFrame(var1);
      } catch (Throwable var3) {
         fail(S.d("+7ePpzDIGP7b24dimdulfikhNJlQjOrsW8d+VQE9GeA5mg==", -1194515403), var3);
      }
   }

   public static void containerClicked() {
      try {
         Recovered_1b.afterManualClick();
      } catch (Throwable var1) {
         fail(S.d("hw/M2Lx0k1YNhES8HzGovmFHgFMx0X3e9tMaREmqJng=", 1392706964), var1);
      }
   }

   public static void getMouseOverPre(Object var0) {
      try {
         Recovered_0.beforeMouseOver(Minecraft.getMinecraft());
      } catch (Throwable var2) {
         fail(S.d("/W3I7scws7fwuR8g7fhTtSHmEMTrAbWPixyjUOX+", 912633721), var2);
      }
   }

   public static void getMouseOverPost(Object var0) {
      try {
         Recovered_0.afterMouseOver(Minecraft.getMinecraft());
      } catch (Throwable var6) {
         fail(S.d("K1zVjI4/iQixDhs4ETRiOF6m3Af1uIpJbovo1Z+xgw8=", 644869454), var6);
      }

      try {
         Recovered_1a.afterMouseOver(Minecraft.getMinecraft());
      } catch (Throwable var5) {
         fail(S.d("Ex+dwdSgHCMm2lDchoo/WnGgnDsi8KswTiljfoBa5qU=", -1456967734), var5);
      }

      if (!mouseOverAnchorWorks && !inRenderTick) {
         Minecraft var1 = Minecraft.getMinecraft();

         try {
            Recovered_14.afterMouseOver(var1);
         } catch (Throwable var4) {
            fail(S.d("Y13eeWKh/7jj+skYwnpssYZQz3+KrD0tCLPooIpSLZ4=", -1175965273), var4);
         }

         try {
            g.steerPlacement(var1);
         } catch (Throwable var3) {
            fail(S.d("oUdkkTt+S2IFPyqo3z7iiIDWQ/nN+Bpf3uP87CIyGEs=", 945787855), var3);
         }
      }
   }

   public static void fastMineBeforeClickBlock(Object var0) {
      try {
         Recovered_17.beforeClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("PZjRL+tqDynhY7c414Z0bp8SbjmTSu0+IFfa9ZCO0JOViTQIsV+vGu+fwp2tr7T2", -1450843746), var2);
      }
   }

   public static void fastMineAfterClickBlock(Object var0) {
      try {
         Recovered_17.afterClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("NAw3PCta1573PE959XbovUCsL2nnDAxbkH1cXvtEKbXix08Fae9E6dntqMRJgg==", 606487279), var2);
      }
   }

   public static void playerSpPreUpdate(Object var0) {
      try {
         EntityPlayerSP var1 = (EntityPlayerSP)var0;
         if (var1.worldObj.isBlockLoaded(new BlockPos(var1.posX, 0.0, var1.posZ))) {
            v.onPreUpdate();
         }

         RotationManager.get().noteUpdate(var1.ridingEntity != null);
      } catch (Throwable var2) {
         fail(S.d("tbjQfxRmnssd1uCLnNmWVGTqXJnxmoaGdbAxAP5w4KRYtA==", 1352515556), var2);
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
               var1.rotationYaw, var2.getYaw(), var1.moveForward, var1.moveStrafing, var1.movementInput != null && var1.movementInput.sneak
            );
            if (var4 != null) {
               var1.moveForward = var4[0];
               var1.moveStrafing = var4[1];
               var3 = true;
            }
         }

         h.adjustMovement(var1);
         if (var3 && var1.isSprinting() && var1.moveForward < 0.8F && !h.keepsSprint()) {
            var1.setSprinting(false);
         }

         f.adjustMovement(var1);
         Recovered_1h.adjustMovement(var1);
      } catch (Throwable var5) {
         fail(S.d("smC2LzR9x9ik6avzDUd8r9KKNYUBjTUV6KDK8z8hz8cWEYCEspEUQ9pZwtMGuw==", 1334482268), var5);
      }
   }

   public static void beforeMovementPacket(Object var0) {
      try {
         if (RotationManager.get().isLocalPlayer((Entity)var0)) {
            g.beforeMovementPacket();
         }
      } catch (Throwable var2) {
         fail(S.d("8jXprMlhzEWMR8Cuy7/MLbyOYCgv/krwuoUnb2t3wneNF/sYP2tplQ==", -579553286), var2);
      }
   }

   public static void afterWalkingPlayer(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         var1.noteWalkingPlayer();
         g.afterMovementPacket();
         Recovered_6.afterMovementPacket();
         ScriptManager.onPostMotion();
         Recovered_1h.afterMovementPacket();
         var1.endTick();
      } catch (Throwable var2) {
         fail(S.d("fLjulld5FaiePqB1+3BTGBGEUsCLpdjzONJKYMpLG5WPpDJg", 560516989), var2);
      }
   }

   public static float spoofYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         if (!var1.isActive()) {
            return ((EntityPlayerSP)var0).rotationYaw;
         }

         var1.noteRedirected();
         return var1.getYaw();
      } catch (Throwable var2) {
         fail(S.d("CX9zB/HMIpDopt4pwJDeyA==", -3397214), var2);
         return ((Entity)var0).rotationYaw;
      }
   }

   public static float spoofPitch(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         return var1.isActive() ? var1.getPitch() : ((EntityPlayerSP)var0).rotationPitch;
      } catch (Throwable var2) {
         fail(S.d("EYFhVNgwuI51DBW6Zv3svYtIXa8=", -1404761557), var2);
         return ((Entity)var0).rotationPitch;
      }
   }

   public static float moveFlyingYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         Entity var2 = (Entity)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.rotationYaw;
      } catch (Throwable var3) {
         fail(S.d("Kflb+jk9HWgoYsQrkgB9ZwOocdE6kbWnRv4=", -20243489), var3);
         return ((Entity)var0).rotationYaw;
      }
   }

   public static float jumpYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         EntityLivingBase var2 = (EntityLivingBase)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.rotationYaw;
      } catch (Throwable var3) {
         fail(S.d("c+4ibdK+L8Kq3Vx9rE8=", 69161812), var3);
         return ((Entity)var0).rotationYaw;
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
         if (var0 == Minecraft.getMinecraft().thePlayer) {
            Recovered_0.onPreMovement(Minecraft.getMinecraft());
            ServerSprint.beforeMove((EntityPlayerSP)var0);
         }
      } catch (Throwable var2) {
         fail(S.d("gtWg0aHWQddc0g7myu/vjhUt+Jw=", 1894661654), var2);
      }
   }

   public static void movementYawIn(Object var0) {
      try {
         if (var0 == Minecraft.getMinecraft().thePlayer) {
            Recovered_0.onPreMovement(Minecraft.getMinecraft());
            ServerSprint.beforeMove((EntityPlayerSP)var0);
            Mods.beforeMove(var0);
         }

         RotationManager.get().beginMovementYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("MVerfNNtxRHKDNc1KY7Az4IuCUT7Ey+FAnI=", -686317827), var2);
      }
   }

   public static void movementYawOut(Object var0) {
      try {
         RotationManager.get().endMovementYaw((EntityLivingBase)var0);
         Mods.afterMove(var0);
      } catch (Throwable var2) {
         fail(S.d("tpFP+zFbN//DDVUiqgc/pMZM9cpnFUvOUuI+QA==", 1538233613), var2);
      }
   }

   public static void correctMovement() {
      try {
         Minecraft var0 = Minecraft.getMinecraft();
         if (var0.thePlayer != null && var0.thePlayer.movementInput != null) {
            RotationManager.get().noteInputCorrected();

            try {
               Mods.adjustInput(var0.thePlayer.movementInput);
               antipearlFix(var0);
            } finally {
               MovementInput var3 = var0.thePlayer.movementInput;
               h.adjustInput(var3);
               f.adjustInput(var3);
               ScriptManager.adjustInput(var3);
               Recovered_15.adjustInput(var3);
               Recovered_1h.adjustInput(var3);
            }
         }

         if (Recovered_46.isBlockingMovement() && var0.thePlayer != null && var0.thePlayer.movementInput != null) {
            MovementInput var1 = var0.thePlayer.movementInput;
            var1.moveForward = 0.0F;
            var1.moveStrafe = 0.0F;
            var1.jump = false;
            var1.sneak = false;
         }
      } catch (Throwable var7) {
         fail(S.d("aMH3gCysvZIUmMZZNi+4b5UZTI/dn3oBnLHow6ii", 1087481539), var7);
      }
   }

   private static void antipearlFix(Minecraft var0) {
      RotationManager var1 = RotationManager.get();
      if (var1.shouldCorrectInput()) {
         float[] var2 = RotationManager.correctedInput(
            var0.thePlayer.rotationYaw,
            var1.getYaw(),
            var0.thePlayer.movementInput.moveForward,
            var0.thePlayer.movementInput.moveStrafe,
            var0.thePlayer.movementInput.sneak
         );
         if (var2 != null) {
            var0.thePlayer.movementInput.moveForward = var2[0];
            var0.thePlayer.movementInput.moveStrafe = var2[1];
         }
      }
   }

   public static boolean outgoingPacket(Object var0) {
      try {
         Packet var1 = (Packet)var0;
         if (h.deferSend(var1)) {
            return true;
         }

         if (var1 instanceof C03PacketPlayer) {
            C03PacketPlayer var2 = (C03PacketPlayer)var1;
            RotationManager var3 = RotationManager.get();
            boolean var4 = var3.isActive() && !var3.takeBuiltWithOurLook() && (var3.isEngaged() || var3.isPlacing() || g.forcesLook());
            if (var4) {
               Minecraft var5 = Minecraft.getMinecraft();
               if (var5.thePlayer != null) {
                  j.forceNextMovementLook(var3.getYaw(), var3.getPitch(), var5.thePlayer.rotationYaw, var5.thePlayer.rotationPitch);
               }
            }

            if (!var2.getRotating()) {
               if (var4) {
                  var3.recordSent(var3.getYaw(), var3.getPitch(), true);
               }
            } else if (var3.isActive() && PacketRotation.apply(var2, var3.getYaw(), var3.getPitch())) {
               var3.recordSent(var3.getYaw(), var3.getPitch(), true);
            } else {
               var3.recordSent(var2.getYaw(), var2.getPitch(), false);
            }
         }

         TickActions.sent(var1);
         if (ScriptManager.onPacketSent(var1)) {
            return true;
         } else if (Recovered_1h.onPacketSend(var1)) {
            return true;
         } else if (Recovered_1c.onPacketSend(var1)) {
            return true;
         } else {
            h.onQueued(var1);
            if (v.onPacketSend(var1)) {
               return true;
            } else {
               return Recovered_2s.outbound(var1) ? true : Mods.onSend(var1);
            }
         }
      } catch (Throwable var6) {
         fail(S.d("0k1veSLzbDmt3ZiTg6ntmoIVZ0TDIiwCAEe12Q==", -2078631195), var6);
         return false;
      }
   }

   public static void velocityHandled(Object var0) {
      try {
         S12PacketEntityVelocity var1 = (S12PacketEntityVelocity)var0;
         InboundPackets.noteHandled(var1);
         if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            Knockback.onVelocityHandled(var1);
            Recovered_1h.onVelocityHandled(var1);
            v.onVelocityHandled(var1);
            c.onVelocityHandled(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("YMS9xqyonZCxGcuMCbN47mAt6CaI3h9Lq2U/YNrg", 1514317385), var2);
      }
   }

   public static void collected(Object var0) {
      try {
         S0DPacketCollectItem var1 = (S0DPacketCollectItem)var0;
         if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            Recovered_43.onCollect(var1);
            Recovered_45.onCollect(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("K4Y7MIemXeaVkooBbDrlLP7h", -910638026), var2);
      }
   }

   public static void equipment(Object var0) {
      try {
         S04PacketEntityEquipment var1 = (S04PacketEntityEquipment)var0;
         if (Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            Recovered_45.onEquipment(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("R0K6N4lCkb8gY7zuBEeNyI1u", -554971859), var2);
      }
   }

   public static void inboundHandled(Object var0) {
      try {
         InboundPackets.noteHandled((Packet<?>)var0);
         g.noteLagback(var0);
      } catch (Throwable var2) {
         fail(S.d("bGtBWl0wpeh07K6SH5BbVAz7eYHSjmEiAjT3Ag==", 1804835322), var2);
      }
   }

   public static void blockChange(Object var0) {
      try {
         g.noteBlockChange(var0);
      } catch (Throwable var2) {
         fail(S.d("L99f3HtAb6hDIFkmS1INsWNxWn889Q==", -450702461), var2);
      }
   }

   public static boolean inbound(Object var0, Object var1) {
      try {
         return !GameAccess.isClientConnection((NetworkManager)var0) ? false : InboundPackets.intercept((Packet<?>)var1);
      } catch (Throwable var3) {
         fail(S.d("f+Adtt92mX4wOAoRDwA=", -759154958), var3);
         return false;
      }
   }

   public static boolean chat(Object var0) {
      try {
         if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            return false;
         }

         S02PacketChat var1 = (S02PacketChat)var0;
         ClientChatReceivedEvent var2 = Snowy.EVENTS.post(new ClientChatReceivedEvent(var1.getType(), var1.getChatComponent()));
         return var2.isCanceled();
      } catch (Throwable var3) {
         fail(S.d("++tUbmKxOuo=", -169907224), var3);
         return false;
      }
   }

   public static void disconnect() {
      try {
         Snowy.EVENTS.post(new ClientDisconnectEvent());
      } catch (Throwable var1) {
         fail(S.d("/+1Nc2m9tHae4Cuo7DmW1LWiOv8=", 1443350681), var1);
      }
   }

   public static void entityJoin(Object var0, Object var1) {
      try {
         World var2 = (World)var0;
         if (var2.isRemote) {
            Snowy.EVENTS.post(new EntityJoinWorldEvent((Entity)var1, var2));
         }
      } catch (Throwable var3) {
         fail(S.d("msO36UD/AuirTvLynpM54/4gscg=", -753932639), var3);
      }
   }

   public static boolean attack(Object var0, Object var1) {
      try {
         if (v.reduceAttacking()) {
            return false;
         }

         Entity var2 = (Entity)var1;
         return h.onAttack(var2) || v.onAttack(var2);
      } catch (Throwable var3) {
         fail(S.d("DCLxSb1dKM8Ryf/7", -981858571), var3);
         return false;
      }
   }

   public static void digStart(Object var0, Object var1) {
      try {
         PlayerControllerMP var2 = (PlayerControllerMP)var0;
         BlockPos var3 = (BlockPos)var1;
         if (!GameAccess.hittingBlock(var2) || !var3.equals(GameAccess.currentBlock(var2))) {
            n.onDigStart(var3);
         }
      } catch (Throwable var4) {
         fail(S.d("oT0CpLq/Uj9bSRrEAp6g7g==", -760525976), var4);
      }
   }

   public static void digEnd(Object var0) {
      try {
         n.onDigEnd((BlockPos)var0);
      } catch (Throwable var2) {
         fail(S.d("aIqpbN5aGjiWL6KR", 1819950004), var2);
      }
   }

   public static void revealBefore(Object var0) {
      try {
         EntityLivingBase var1 = (EntityLivingBase)var0;
         Recovered_1j.beforeRender(var1);
         ServerRotationRender.beforeRender(var1);
         Recovered_1u.beforeRender(var1);
         Mods.beforeRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("+yno+05G3ahLFVR7B56q872qEzus5cUc", -1736700966), var2);
      }
   }

   public static float srPitch(Object var0) {
      try {
         return ServerRotationRender.pitch((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("VKzFU2tmvSBxVfkgbeQ=", -1668630398), var2);
         return ((EntityLivingBase)var0).rotationPitch;
      }
   }

   public static float srPrevPitch(Object var0) {
      try {
         return ServerRotationRender.prevPitch((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("8nkM/pDGQ+KmZdiSslxtVxjBQfgi9A==", -1393080676), var2);
         return ((EntityLivingBase)var0).prevRotationPitch;
      }
   }

   public static float srHeadYaw(Object var0) {
      try {
         return ServerRotationRender.headYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("JndYufhyNZ6saz+iT24dB8m/", 1886082429), var2);
         return ((EntityLivingBase)var0).rotationYawHead;
      }
   }

   public static float srPrevHeadYaw(Object var0) {
      try {
         return ServerRotationRender.prevHeadYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("pKjmopFX6zv38FFKF3NbjVDUF5tHEROojcE=", 943911856), var2);
         return ((EntityLivingBase)var0).prevRotationYawHead;
      }
   }

   public static float srBodyYaw(Object var0) {
      try {
         return ServerRotationRender.bodyYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("JAxh5DZGtA0URH8tqM61cjcv", -1669854174), var2);
         return ((EntityLivingBase)var0).renderYawOffset;
      }
   }

   public static float srPrevBodyYaw(Object var0) {
      try {
         return ServerRotationRender.prevBodyYaw((EntityLivingBase)var0);
      } catch (Throwable var2) {
         fail(S.d("u2EjPh+AbuF3FtQXhgfi/82NYjaUCohkPPI=", -1393210217), var2);
         return ((EntityLivingBase)var0).prevRenderYawOffset;
      }
   }

   public static boolean hideName(Object var0) {
      try {
         return Mods.hidesName(var0);
      } catch (Throwable var2) {
         fail(S.d("zjHcynxi+e7GbY2bdl8GBA==", 525324348), var2);
         return false;
      }
   }

   public static Object cameraHit(Object var0) {
      try {
         return Recovered_26.cameraHit((MovingObjectPosition)var0);
      } catch (Throwable var2) {
         fail(S.d("YuyD1mWAPyUC8AZ7mHpbInPf", 1686366000), var2);
         return ((MovingObjectPosition)var0).hitVec;
      }
   }

   public static boolean visOpaque() {
      try {
         return Recovered_26.skipOpaque();
      } catch (Throwable var1) {
         fail(S.d("vBygyY2cX/UiULtE3hv4+slt", -446122095), var1);
         return false;
      }
   }

   public static boolean hurtCam() {
      try {
         return Recovered_1v.replace(GameAccess.renderPartialTicks());
      } catch (Throwable var1) {
         fail(S.d("usU+pJhmIjKxNlcZPFA=", 1394497651), var1);
         return false;
      }
   }

   public static void revealAfter(Object var0) {
      try {
         EntityLivingBase var1 = (EntityLivingBase)var0;
         Recovered_1j.afterRender(var1);
         Recovered_1u.afterRender(var1);
         ServerRotationRender.afterRender(var1);
         Mods.afterRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("zE6erNn1+6hB28fwNQVCkLodkap5Qw==", 1659708001), var2);
      }
   }

   public static void screenMouseInput() {
      try {
         int var0 = Mouse.getEventDWheel();
         if (var0 != 0) {
            Recovered_10.onScroll(var0);
         }

         int var1 = Mouse.getEventButton();
         if (var1 >= 0 && Mouse.getEventButtonState()) {
            Recovered_10.onKey(var1 - 100);
         }
      } catch (Throwable var2) {
         fail(S.d("KmnpVGwP9Di00coHe3ClQVsq7k1rNZRv5sZPXws1L2w=", -1303225224), var2);
      }
   }

   public static void screenKeyboardInput() {
      try {
         if (Keyboard.getEventKeyState() && !Keyboard.isRepeatEvent()) {
            Recovered_10.onKey(Keyboard.getEventKey());
         }
      } catch (Throwable var1) {
         fail(S.d("5Fr1n/cXjQow4OnHXpfWvhp6K6gV9rn57kV8KYHqLgG2ScB0FKM=", 2087860729), var1);
      }
   }

   public static String nickText(String var0) {
      try {
         return Recovered_1z.transform(var0);
      } catch (Throwable var2) {
         return var0;
      }
   }

   public static int expLevel(Object var0) {
      try {
         return Recovered_1z.level(((EntityPlayer)var0).experienceLevel);
      } catch (Throwable var2) {
         return ((EntityPlayer)var0).experienceLevel;
      }
   }

   public static float expFill(Object var0) {
      try {
         return Recovered_1z.fill(((EntityPlayer)var0).experience);
      } catch (Throwable var2) {
         return ((EntityPlayer)var0).experience;
      }
   }

   public static Object displayName(Object var0, Object var1) {
      try {
         Object var2 = (IChatComponent)var0;
         EntityPlayer var3 = (EntityPlayer)var1;
         String var4 = AboveNametag.inlineText(var3);
         if (var2 != null && var4 != null) {
            ChatComponentText var5 = new ChatComponentText("");
            var5.appendSibling((IChatComponent)var2);
            var5.appendSibling(new ChatComponentText(var4));
            var2 = var5;
         }

         if (var2 != null && Recovered_27.marksNametag(var3)) {
            ChatComponentText var7 = new ChatComponentText("");
            var7.appendSibling(new ChatComponentText(S.d("wo97JQ==", 317490034)).setChatStyle(new ChatStyle().setColor(EnumChatFormatting.RED)));
            var7.appendSibling((IChatComponent)var2);
            var2 = var7;
         }

         return var2;
      } catch (Throwable var6) {
         fail(S.d("9QhmQ/ZxrFANHozNo6P15HXC7shvwg==", 1343197149), var6);
         return var0;
      }
   }

   public static Object playerName(Object var0, Object var1) {
      try {
         String var2 = (String)var0;
         NetworkPlayerInfo var3 = (NetworkPlayerInfo)var1;
         String var4 = var2;
         if (var3 != null && var3.getGameProfile() != null) {
            String var5 = Recovered_3b.tabStats(var3.getGameProfile().getId());
            if (var5 != null) {
               var4 = var4 + var5;
            }
         }

         return Recovered_27.decorateTab(var3, Recovered_2p.decorate(var3, var4));
      } catch (Throwable var6) {
         fail(S.d("XBelmBCI9lKFu7EA56acV0VWVvM=", 1916587898), var6);
         return var0;
      }
   }

   public static void tabBegin(Object var0) {
      inTab = true;

      try {
         Recovered_2p.tabBegin();
         if (tabFooterSwapped) {
            GameAccess.setTabListFooter(var0, tabServerFooter);
            tabFooterSwapped = false;
         }

         IChatComponent var1 = (IChatComponent)GameAccess.tabListFooter(var0);
         IChatComponent var2 = Recovered_2j.tabFooter(var1);
         if (var2 != null) {
            tabServerFooter = var1;
            GameAccess.setTabListFooter(var0, var2);
            tabFooterSwapped = true;
         }
      } catch (Throwable var3) {
         fail(S.d("fmj2dvFQZsASPFgSsTBFBg==", 1886601058), var3);
      }
   }

   public static void tabText(Object var0, float var1, float var2) {
      if (inTab) {
         try {
            Recovered_2j.onTabText((String)var0, var1, var2);
            Recovered_2p.tabText((String)var0, var1, var2);
         } catch (Throwable var4) {
            fail(S.d("9+nph/OBEZulvyKKB2Q=", -2145282715), var4);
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

         Recovered_2j.drawTabIcons();
         Recovered_2p.tabEnd();
      } catch (Throwable var2) {
         fail(S.d("/fsCwRk9PcSaEsPa", -1484817236), var2);
      }

      inTab = false;
   }

   public static void sidebarStart() {
      try {
         inSidebar = Recovered_2j.wantsSidebar();
         sidebarRectSeen = false;
         if (inSidebar) {
            Recovered_2j.sidebarBegin();
         }
      } catch (Throwable var1) {
         fail(S.d("MQMoStM37DAichzGMPSL0+d0dkBBYfgq", 2036458238), var1);
      }
   }

   public static void sidebarRect(int var0, int var1, int var2, int var3) {
      if (inSidebar) {
         try {
            sidebarRectSeen = true;
            Recovered_2j.onSidebarRect(var0, var1, var2, var3);
         } catch (Throwable var5) {
            fail(S.d("+6UMVviWKX+a3HlZ+geZVk8oyQDENg==", 1533822823), var5);
         }
      }
   }

   public static void sidebarDraw() {
      boolean var0 = inSidebar && sidebarRectSeen;
      inSidebar = false;

      try {
         if (!Recovered_2j.wantsSidebar()) {
            return;
         }

         if (var0) {
            Recovered_2j.sidebarEnd();
            return;
         }

         Minecraft var1 = Minecraft.getMinecraft();
         if (var1.theWorld == null) {
            return;
         }

         Scoreboard var2 = var1.theWorld.getScoreboard();
         ScoreObjective var3 = var2.getObjectiveInDisplaySlot(1);
         if (var3 == null) {
            return;
         }

         FontRenderer var4 = var1.fontRendererObj;
         List var5 = new ArrayList();

         for (Score var7 : var2.getSortedScores(var3)) {
            if (var7.getPlayerName() != null && !var7.getPlayerName().startsWith(S.d("W+w=", -851724463))) {
               var5.add(var7);
            }
         }

         if (var5.size() > 15) {
            var5 = var5.subList(var5.size() - 15, var5.size());
         }

         if (var5.isEmpty()) {
            return;
         }

         int var14 = var4.getStringWidth(var3.getDisplayName());

         for (Score var8 : var5) {
            ScorePlayerTeam var9 = var2.getPlayersTeam(var8.getPlayerName());
            String var10 = ScorePlayerTeam.formatPlayerName(var9, var8.getPlayerName())
               + S.d("cil/+Q==", 1835062454)
               + EnumChatFormatting.RED
               + var8.getScorePoints();
            var14 = Math.max(var14, var4.getStringWidth(var10));
         }

         ScaledResolution var16 = new ScaledResolution(var1);
         int var17 = var5.size();
         int var18 = var16.getScaledHeight() / 2 + var17 * var4.FONT_HEIGHT / 3;
         int var19 = var16.getScaledWidth() - var14 - 3 - 2;
         int var11 = var16.getScaledWidth() - 1;
         int var12 = var18 - var17 * var4.FONT_HEIGHT - var4.FONT_HEIGHT - 1;
         Recovered_2j.sidebarBegin();
         Recovered_2j.onSidebarRect(var19, var12, var11, var18);
         Recovered_2j.sidebarEnd();
      } catch (Throwable var13) {
         fail(S.d("rQ9277QqSknuR7elkGBjI9CSSrkyNg==", -607646227), var13);
      }
   }

   public static Object skin(Object var0) {
      try {
         return Recovered_1z.skin(((NetworkPlayerInfo)var0).getGameProfile());
      } catch (Throwable var2) {
         fail(S.d("jqvDDnfcxE0=", 841974573), var2);
         return null;
      }
   }

   public static Object skinModel(Object var0) {
      try {
         return Recovered_1z.skinModel(((NetworkPlayerInfo)var0).getGameProfile());
      } catch (Throwable var2) {
         fail(S.d("+2evtiM+Ksa5SD1j+ZTAX0Q6", 1873816654), var2);
         return null;
      }
   }

   private static void fail(String var0, Throwable var1) {
      System.err.println(S.d("jIRFSPCZRPL4AFZe5I095ghQZhnlfGNgGZf34g==", -1031758633) + var0 + S.d("DvvUDzdq1ZOqjXHYF0nTZg==", 959207627) + var1);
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
