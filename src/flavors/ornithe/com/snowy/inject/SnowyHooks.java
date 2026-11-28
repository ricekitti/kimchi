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
import com.snowy.z.Recovered_12;
import com.snowy.z.Recovered_14;
import com.snowy.z.Recovered_15;
import com.snowy.z.Recovered_19;
import com.snowy.z.Recovered_1c;
import com.snowy.z.Recovered_1e;
import com.snowy.z.Recovered_1h;
import com.snowy.z.Recovered_1n;
import com.snowy.z.Recovered_1r;
import com.snowy.z.Recovered_1y;
import com.snowy.z.Recovered_22;
import com.snowy.z.Recovered_27;
import com.snowy.z.Recovered_28;
import com.snowy.z.Recovered_2g;
import com.snowy.z.Recovered_2i;
import com.snowy.z.Recovered_2p;
import com.snowy.z.Recovered_2t;
import com.snowy.z.Recovered_2u;
import com.snowy.z.Recovered_35;
import com.snowy.z.Recovered_37;
import com.snowy.z.Recovered_3a;
import com.snowy.z.Recovered_3e;
import com.snowy.z.Recovered_3y;
import com.snowy.z.Recovered_4;
import com.snowy.z.Recovered_40;
import com.snowy.z.Recovered_41;
import com.snowy.z.Recovered_42;
import com.snowy.z.Recovered_46;
import com.snowy.z.c;
import com.snowy.z.e;
import com.snowy.z.t;
import com.snowy.z.u;
import com.snowy.z.v;
import com.snowy.z.x;
import com.snowy.z.z;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.unmapped.C_03562565;
import net.minecraft.unmapped.C_05587068;
import net.minecraft.unmapped.C_12356698;
import net.minecraft.unmapped.C_20099658;
import net.minecraft.unmapped.C_21829382;
import net.minecraft.unmapped.C_23014920;
import net.minecraft.unmapped.C_24654288;
import net.minecraft.unmapped.C_25287165;
import net.minecraft.unmapped.C_27971442;
import net.minecraft.unmapped.C_30593188;
import net.minecraft.unmapped.C_32594356;
import net.minecraft.unmapped.C_34267874;
import net.minecraft.unmapped.C_34399650;
import net.minecraft.unmapped.C_37925375;
import net.minecraft.unmapped.C_40996800;
import net.minecraft.unmapped.C_42232651;
import net.minecraft.unmapped.C_43718703;
import net.minecraft.unmapped.C_47185453;
import net.minecraft.unmapped.C_49122968;
import net.minecraft.unmapped.C_50927867;
import net.minecraft.unmapped.C_54206210;
import net.minecraft.unmapped.C_57778754;
import net.minecraft.unmapped.C_64041439;
import net.minecraft.unmapped.C_69136080;
import net.minecraft.unmapped.C_70193960;
import net.minecraft.unmapped.C_73166169;
import net.minecraft.unmapped.C_74425583;
import net.minecraft.unmapped.C_87711245;
import net.minecraft.unmapped.C_95231345;
import net.minecraft.unmapped.C_97147141;
import net.minecraft.unmapped.C_97595263;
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
   private static C_95231345 tabServerFooter;
   private static boolean tabFooterSwapped;
   private static boolean inSidebar;
   private static boolean sidebarRectSeen;

   private SnowyHooks() {
   }

   public static void start(Object var0) {
      try {
         SnowyLunar.start((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("8uESn+vodvhT6Q==", 622047732), var2);
      }
   }

   public static void clientTickStart() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.START));
      } catch (Throwable var1) {
         fail(S.d("P8JWi01ZEVTLMKlIt9fmjOJ4QH74NNSaVTXFJCrU", 116254051), var1);
      }
   }

   public static void clientTickEnd() {
      try {
         Snowy.EVENTS.post(new TickEvent.ClientTickEvent(TickEvent.Phase.END));
      } catch (Throwable var1) {
         fail(S.d("T0UJSR+SDUR9Scr5QzUcD+Bqj4XHt4nVmk0=", 1429361568), var1);
      }
   }

   public static void keyInput() {
      try {
         Snowy.EVENTS.post(new InputEvent.KeyInputEvent());
      } catch (Throwable var1) {
         fail(S.d("O2WB25E0qA5w1X2Os9MsAA==", 72661654), var1);
      }
   }

   public static void renderTickStart() {
      renderTickAnchorWorks = true;
      inRenderTick = true;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("lcVX3TZlzd+GtrcVaSPntNYsSA75p6lrPRHiF16e", -2045704286), var1);
      }
   }

   public static void renderTickEnd() {
      inRenderTick = false;

      try {
         Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
      } catch (Throwable var1) {
         fail(S.d("LFez2GqwmLkZ8n5v52Dy8FCYbZbIPnVUdqo=", 1086340026), var1);
      }
   }

   public static void renderTickStartDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = true;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.START, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("doT6o3prQDkLIJkgl/oTl5ZIrMTbjXWYHcdAjAB6WpIwNk3ixpxjRkjv", 1710450250), var1);
         }
      }
   }

   public static void renderTickEndDirect() {
      if (!renderTickAnchorWorks) {
         inRenderTick = false;

         try {
            Snowy.EVENTS.post(new TickEvent.RenderTickEvent(TickEvent.Phase.END, GameAccess.renderPartialTicks()));
         } catch (Throwable var1) {
            fail(S.d("jVCowJyZvqPQtWeGX/6IsG+9rz5ESnCqP/SIrAYXJBe4QEoIm8M=", 1352715459), var1);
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
         fail(S.d("R114WbF/SCOdrXQsrAYucOFBi6E5dh1Iqbm23iHB", 1356400671), var6);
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
         var0 = has(S.d("RHJxaVfl+YUyXnSkvDo0TnwGyg78zUc5aZ4zKWjlCBnwabPl0DIM8xgFJim1zJMKtsN8TlW+zMheFcgd5dzq18J/8Hy2K1a39zISIuL5gtMGmOzf", -957931460))
            && !has(S.d("JlhWDWiFyeValeuZkJ+lSdf9Gvflg+5KJxi1LTD8SNJOh3yEu4uPOE9Hvz947eort5FBJMyBXNaw5kjZTy59fVUcHEEnE3s1", -873383942))
            && !has(S.d("AGGb4YgZSQPNmk9kk6GfMhCbA045ypvFMNvoVEvdrW/2DhsJKq344nu8R3rGheUzBnVvo2K9pphUOvwZyyMNTmLdCrU=", 1068077553));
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
            Snowy.EVENTS.post(new WorldEvent.Load((C_34399650)var0));
         }
      } catch (Throwable var2) {
         fail(S.d("0Sk4sZrMAUge2XoE4SvV648l", 2065694659), var2);
      }
   }

   public static void playerTickStart(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.START, (C_40996800)var0));
      } catch (Throwable var2) {
         fail(S.d("BAaTS/JB/WTLNMO7DgJEG1V8YnNeN68Pz4M7wgGG", 493678989), var2);
      }
   }

   public static void playerTickEnd(Object var0) {
      try {
         Snowy.EVENTS.post(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, (C_40996800)var0));
      } catch (Throwable var2) {
         fail(S.d("QMjBtKk2fX1BNPBvldIXtzFKQ7MZPk/sPGM=", -1467220343), var2);
      }
   }

   public static boolean command(Object var0) {
      try {
         return SnowyLunar.onChatSent((String)var0);
      } catch (Throwable var2) {
         fail(S.d("VKyYSfjTFf5aZsErBYE=", 766888629), var2);
         return false;
      }
   }

   public static void screenDrawn() {
      try {
         Minecraft var0 = Minecraft.m_20213497();
         if (var0.f_70816363 == null) {
            return;
         }

         C_43718703 var1 = new C_43718703(var0);
         int var2 = Mouse.getX() * var1.m_39119333() / var0.f_31800787;
         int var3 = var1.m_16103615() - Mouse.getY() * var1.m_16103615() / var0.f_74192110 - 1;
         Snowy.EVENTS.post(new GuiScreenEvent.DrawScreenEvent.Post(var0.f_70816363, var2, var3, GameAccess.renderPartialTicks()));
      } catch (Throwable var4) {
         fail(S.d("jQSaKyFcRZSRrfu4BMkkLx4uOk5hXw==", 2080635600), var4);
      }
   }

   public static void overlayStart() {
      try {
         Recovered_1h.beginHud();
         postOverlayPre();
      } catch (Throwable var1) {
         fail(S.d("KUxBUOJucv+uzVaR1BSm5ZxVkp2VgmeN", -233044119), var1);
      }
   }

   public static void postOverlayPre() {
      Minecraft var0 = Minecraft.m_20213497();
      var0.f_19113424.m_21822970();
      C_37925375.m_94088189();
      OVERLAY_PRE_GUARD.begin();

      try {
         C_43718703 var1 = new C_43718703(var0);
         WorldOverlay.inHud(GameAccess.renderPartialTicks(), var1);
         Snowy.EVENTS.post(new RenderGameOverlayEvent.Pre(GameAccess.renderPartialTicks(), var1, RenderGameOverlayEvent.ElementType.ALL));
      } finally {
         OVERLAY_PRE_GUARD.end();
      }
   }

   public static void overlay() {
      try {
         Recovered_1h.endHud();
         ProgressBar.newFrame();
         OVERLAY_GUARD.begin();

         try {
            Snowy.EVENTS
               .post(
                  new RenderGameOverlayEvent.Post(
                     GameAccess.renderPartialTicks(), new C_43718703(Minecraft.m_20213497()), RenderGameOverlayEvent.ElementType.ALL
                  )
               );
         } finally {
            OVERLAY_GUARD.end();
         }
      } catch (Throwable var4) {
         fail(S.d("lwj4SilSmMp1IXQBq8I=", 1754980920), var4);
      }
   }

   public static boolean clickMouse() {
      try {
         Recovered_40.beforeClick(Minecraft.m_20213497());
         if (Recovered_22.handleSilentClick(Minecraft.m_20213497())) {
            return true;
         }

         if (Mods.holdsAttackClick()) {
            return true;
         }

         if (c.blocksLeftClick()) {
            return true;
         }

         if (z.blocksLeftClick()) {
            return true;
         }

         if (RotationManager.get().isEngaged()) {
            return true;
         }

         e.noteClick();
         Recovered_35.onAttackClick();
         if (InputLock.locked()) {
            return true;
         }

         Recovered_35.onInteract();
         Recovered_1r.onInteract();
         return false;
      } catch (Throwable var1) {
         fail(S.d("xV5QBlCsde79GTnkc7O5QtL52us=", -667137360), var1);
         return false;
      }
   }

   public static boolean rightClickMouse() {
      try {
         if (Recovered_42.cancelPlaceWhileMining()) {
            return true;
         } else {
            Recovered_42.before();
            c.steerPlacement(Minecraft.m_20213497());
            if (c.holdsClicks()) {
               c.noteRightClickBlocked(S.d("y5X+Xtd96GAXty+vvZi/HVhSMtA=", 792489978));
               return true;
            } else if (z.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("H/UsiQSFC/bQeNcbUfhH5g==", 1420616921));
               return true;
            } else if (Recovered_2t.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("YrppD2zNysU2PQzACU+8u68r", -1860037171));
               return true;
            } else if (Mods.holdsUseClick()) {
               c.noteRightClickBlocked(S.d("fOHyMbP0b2KMGdlBUcAuae4lBwjmXTYkDgo=", -1706256420));
               return true;
            } else if (InputLock.locked()) {
               c.noteRightClickBlocked(S.d("5EeSRrrBQ/4nss3G/hi790iD", 1178308392));
               return true;
            } else if (x.blocksRightClick()) {
               c.noteRightClickBlocked(S.d("/vdFRqOUEEQ=", 1667815841));
               return true;
            } else {
               Recovered_35.onInteract();
               Recovered_1r.onInteract();
               if (RotationManager.get().isEngaged()) {
                  c.noteRightClickBlocked(S.d("5vcZdstTvnnYWE0fglUi5TxbQ9dhLgF0nJXbbv+7", -862991102));
                  return true;
               } else {
                  c.noteUserRightClick();
                  return false;
               }
            }
         }
      } catch (Throwable var1) {
         fail(S.d("C78+7GYw0yMTW3lLqNC2R1fN2tVyfJCJwevLjESE", -1324242135), var1);
         return false;
      }
   }

   public static void afterRightClick() {
      try {
         Recovered_42.after();
         Recovered_3y.afterPlacement();
      } catch (Throwable var1) {
         fail(S.d("oamebxtsE5U/+m/GZ6skntDxqzrD77KPZ8UUDq51", -850446212), var1);
      }
   }

   public static boolean holdMining() {
      try {
         return RotationManager.get().isEngaged() || InputLock.locked();
      } catch (Throwable var1) {
         fail(S.d("2BmuIkh/IXDclj+lMCeGbSXjTR0=", -942618884), var1);
         return false;
      }
   }

   public static void afterMouseOver(Object var0) {
      mouseOverAnchorWorks = true;

      try {
         z.afterMouseOver((Minecraft)var0);
      } catch (Throwable var4) {
         fail(S.d("4gRLD7oNJl37USL6KrLRTgPmtQVm7C32Zvq1hA==", 1080538399), var4);
      }

      try {
         Recovered_3e.afterMouseOver((Minecraft)var0);
      } catch (Throwable var3) {
         fail(S.d("KVYymEMOdFqjkWylofKVnt+Q2id+qTUdbyCXFw==", 862430792), var3);
      }

      try {
         c.steerPlacement((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("fSjs8MTfxqfIjSZ8TjEBbdBICZnX7lJyGR3jpA==", -1892950127), var2);
      }
   }

   public static void firstPersonStart() {
      try {
         Recovered_2t.beforeFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("sPnrYcyZ6pRgNudAYwj+N57O0FwhpWhbsa0cIOLAETE=", 1537145738), var1);
      }
   }

   public static void firstPersonEnd() {
      try {
         Recovered_2t.afterFirstPerson();
      } catch (Throwable var1) {
         fail(S.d("p9EQ+YxQ03ggLjZWwi1Rlu/WnEVKMwoXrys9rg==", -677719067), var1);
      }
   }

   public static boolean containerClick(Object var0, Object var1, int var2, int var3, int var4) {
      try {
         if (Recovered_19.onClick((C_87711245)var0, var2, var3, var4)) {
            return true;
         }

         Recovered_3a.beforeManualClick();
         Recovered_1y.onClick((C_12356698)var1);
         return false;
      } catch (Throwable var6) {
         fail(S.d("1ytVHdkSrpEQsYeXiimbMcZwUtkTLymXv8B5PA==", -575237435), var6);
         return false;
      }
   }

   public static void guiContainerFrame(Object var0) {
      C_87711245 var1 = (C_87711245)var0;

      try {
         Recovered_40.inventoryFrame(var1, GameAccess.hoveredSlot(var1));
      } catch (Throwable var5) {
         fail(S.d("dgu9+oBNjow3TtI8okAqXgtHdsxjIGX/j10LdxO2hwjxvA==", -416555261), var5);
      }

      try {
         Recovered_3a.onFrame(var1);
      } catch (Throwable var4) {
         fail(S.d("GsTjwGNsmedxNjDdoSzQggS5HKiBjW3UGe4aVdMtKihAsQ==", 141974153), var4);
      }

      try {
         Recovered_10.onFrame(var1);
      } catch (Throwable var3) {
         fail(S.d("CmAXTxI/8QhqLNT29n9IS9ElFqhvNuERs0NI1rOid3LA0A==", 423882926), var3);
      }
   }

   public static void containerClicked() {
      try {
         Recovered_3a.afterManualClick();
      } catch (Throwable var1) {
         fail(S.d("/Ot6w2h+BgwKXVPuMNVI3nD7kBCjy4LeZQYzfFwxE+0=", -338592165), var1);
      }
   }

   public static void getMouseOverPre(Object var0) {
      try {
         Recovered_22.beforeMouseOver(Minecraft.m_20213497());
      } catch (Throwable var2) {
         fail(S.d("El2pLMPj8IhPVbBxfPEf4EmP3AQzIRk4jchE7Own", -298713037), var2);
      }
   }

   public static void getMouseOverPost(Object var0) {
      try {
         Recovered_22.afterMouseOver(Minecraft.m_20213497());
      } catch (Throwable var6) {
         fail(S.d("p+yXndIkDqQdafssbl2SdGuC4hOqIHxPMT42ZkN0n3A=", -1962917309), var6);
      }

      try {
         Recovered_3e.afterMouseOver(Minecraft.m_20213497());
      } catch (Throwable var5) {
         fail(S.d("U3zoV5tKPoZ1zEHJX5HuH+YjkCb0banmMPhhfd7Odd0=", 610200529), var5);
      }

      if (!mouseOverAnchorWorks && !inRenderTick) {
         Minecraft var1 = Minecraft.m_20213497();

         try {
            z.afterMouseOver(var1);
         } catch (Throwable var4) {
            fail(S.d("zbiQfvYCcQZQDklZT8JZv46Aq8CJv0XYB/lKESIqRzk=", 1186629763), var4);
         }

         try {
            c.steerPlacement(var1);
         } catch (Throwable var3) {
            fail(S.d("61UjNZJL5C1INk3dFWxKMnr1kbVV3cRMR+r+HU5vw9k=", -138003637), var3);
         }
      }
   }

   public static void fastMineBeforeClickBlock(Object var0) {
      try {
         Recovered_37.beforeClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("2V5AzaJNM07eLNfFiRrQivSakqty+BilMPFZ+AcZGjNKJY2JSSsroVgR6cxI69KC", 140371399), var2);
      }
   }

   public static void fastMineAfterClickBlock(Object var0) {
      try {
         Recovered_37.afterClickBlock((Minecraft)var0);
      } catch (Throwable var2) {
         fail(S.d("JkHAyFoajUL3zol3BXDzCp5BP4uh8oW7MtT2/gHyrIvQrvlIvysbjDOuCzTbUw==", -241981365), var2);
      }
   }

   public static void playerSpPreUpdate(Object var0) {
      try {
         C_57778754 var1 = (C_57778754)var0;
         if (var1.f_94306729.m_09893682(new C_32594356(var1.f_78826675, 0.0, var1.f_97691941))) {
            Recovered_1c.onPreUpdate();
         }

         RotationManager.get().noteUpdate(var1.f_03824457 != null);
      } catch (Throwable var2) {
         fail(S.d("MznDwZroRRQS9E9HczLaSYvMMB89bkTeigBbQqQ0i0X5LA==", 1898034510), var2);
      }
   }

   public static void fallbackInputCorrection(Object var0) {
      try {
         C_57778754 var1 = (C_57778754)var0;
         RotationManager var2 = RotationManager.get();
         if (!var2.isLocalPlayer(var1) || var2.takeInputCorrected()) {
            return;
         }

         boolean var3 = false;
         if (var2.shouldCorrectInput()) {
            float[] var4 = RotationManager.correctedInput(
               var1.f_80130373, var2.getYaw(), var1.f_21699669, var1.f_33223369, var1.f_92990329 != null && var1.f_92990329.f_28813338
            );
            if (var4 != null) {
               var1.f_21699669 = var4[0];
               var1.f_33223369 = var4[1];
               var3 = true;
            }
         }

         e.adjustMovement(var1);
         if (var3 && var1.m_27780286() && var1.f_21699669 < 0.8F && !e.keepsSprint()) {
            var1.m_48388745(false);
         }

         Recovered_35.adjustMovement(var1);
         Recovered_2g.adjustMovement(var1);
      } catch (Throwable var5) {
         fail(S.d("OD9lZ70hOU2X06vIm4ZiShW46eXAAEKw4ZCjoCh+FTqJAr06BoD0BWLN6XpDvg==", 1760555903), var5);
      }
   }

   public static void beforeMovementPacket(Object var0) {
      try {
         if (RotationManager.get().isLocalPlayer((C_42232651)var0)) {
            c.beforeMovementPacket();
         }
      } catch (Throwable var2) {
         fail(S.d("eS2bPt8mOc9+7+9DJfdRg+5wv7/Ux2dzPFOvR5zZLyzcfYPtZLEHKw==", 568921563), var2);
      }
   }

   public static void afterWalkingPlayer(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         var1.noteWalkingPlayer();
         c.afterMovementPacket();
         Recovered_12.afterMovementPacket();
         ScriptManager.onPostMotion();
         Recovered_2g.afterMovementPacket();
         var1.endTick();
      } catch (Throwable var2) {
         fail(S.d("TD0gllWqdWnLAid2pmFZXBrpfeFGYJwTr8HKz3un9icDQJOD", 1653828507), var2);
      }
   }

   public static float spoofYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         if (!var1.isActive()) {
            return ((C_57778754)var0).f_80130373;
         }

         var1.noteRedirected();
         return var1.getYaw();
      } catch (Throwable var2) {
         fail(S.d("9CiAK0HEkwFDYvtCohNUfg==", 343775604), var2);
         return ((C_42232651)var0).f_80130373;
      }
   }

   public static float spoofPitch(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         return var1.isActive() ? var1.getPitch() : ((C_57778754)var0).f_03549461;
      } catch (Throwable var2) {
         fail(S.d("eWZGoG0pHssSl+4MsUMoYztDRoQ=", -255773802), var2);
         return ((C_42232651)var0).f_03549461;
      }
   }

   public static float moveFlyingYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         C_42232651 var2 = (C_42232651)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.f_80130373;
      } catch (Throwable var3) {
         fail(S.d("nmTcmXVDMioyqq4ZxHskt3xzr0jSNrMawuU=", 1653306672), var3);
         return ((C_42232651)var0).f_80130373;
      }
   }

   public static float jumpYaw(Object var0) {
      try {
         RotationManager var1 = RotationManager.get();
         C_74425583 var2 = (C_74425583)var0;
         return var1.shouldFixMovement() && var1.isLocalPlayer(var2) ? var1.getYaw() : var2.f_80130373;
      } catch (Throwable var3) {
         fail(S.d("FZDt3uUMXluL3wAfqKU=", 1695668204), var3);
         return ((C_42232651)var0).f_80130373;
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
         if (var0 == Minecraft.m_20213497().f_28396371) {
            Recovered_22.onPreMovement(Minecraft.m_20213497());
            ServerSprint.beforeMove((C_57778754)var0);
         }
      } catch (Throwable var2) {
         fail(S.d("Nh2ZqFDc+Li/+SDoPyw2r7P0vrE=", 1727673259), var2);
      }
   }

   public static void movementYawIn(Object var0) {
      try {
         if (var0 == Minecraft.m_20213497().f_28396371) {
            Recovered_22.onPreMovement(Minecraft.m_20213497());
            ServerSprint.beforeMove((C_57778754)var0);
            Mods.beforeMove(var0);
         }

         RotationManager.get().beginMovementYaw((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("AvZ7L/9+cjYzSAlluz2KjuDOzyANJSQ74GI=", -1212502360), var2);
      }
   }

   public static void movementYawOut(Object var0) {
      try {
         RotationManager.get().endMovementYaw((C_74425583)var0);
         Mods.afterMove(var0);
      } catch (Throwable var2) {
         fail(S.d("UopgXg/cijCvShGp5ckXX/c8pJME/I3r43Z3PA==", -239914025), var2);
      }
   }

   public static void correctMovement() {
      try {
         Minecraft var0 = Minecraft.m_20213497();
         if (var0.f_28396371 != null && var0.f_28396371.f_92990329 != null) {
            RotationManager.get().noteInputCorrected();

            try {
               Mods.adjustInput(var0.f_28396371.f_92990329);
               antipearlFix(var0);
            } finally {
               C_54206210 var3 = var0.f_28396371.f_92990329;
               e.adjustInput(var3);
               Recovered_35.adjustInput(var3);
               ScriptManager.adjustInput(var3);
               Recovered_2u.adjustInput(var3);
               Recovered_2g.adjustInput(var3);
            }
         }

         if (Recovered_15.isBlockingMovement() && var0.f_28396371 != null && var0.f_28396371.f_92990329 != null) {
            C_54206210 var1 = var0.f_28396371.f_92990329;
            var1.f_81168741 = 0.0F;
            var1.f_54482307 = 0.0F;
            var1.f_92317429 = false;
            var1.f_28813338 = false;
         }
      } catch (Throwable var7) {
         fail(S.d("bPY1E70QOJmoHc1MUCWCb+d7a7vMlooH/h95cCm4", 1683022969), var7);
      }
   }

   private static void antipearlFix(Minecraft var0) {
      RotationManager var1 = RotationManager.get();
      if (var1.shouldCorrectInput()) {
         float[] var2 = RotationManager.correctedInput(
            var0.f_28396371.f_80130373,
            var1.getYaw(),
            var0.f_28396371.f_92990329.f_81168741,
            var0.f_28396371.f_92990329.f_54482307,
            var0.f_28396371.f_92990329.f_28813338
         );
         if (var2 != null) {
            var0.f_28396371.f_92990329.f_81168741 = var2[0];
            var0.f_28396371.f_92990329.f_54482307 = var2[1];
         }
      }
   }

   public static boolean outgoingPacket(Object var0) {
      try {
         C_03562565 var1 = (C_03562565)var0;
         if (e.deferSend(var1)) {
            return true;
         }

         if (var1 instanceof C_20099658) {
            C_20099658 var2 = (C_20099658)var1;
            RotationManager var3 = RotationManager.get();
            boolean var4 = var3.isActive() && !var3.takeBuiltWithOurLook() && (var3.isEngaged() || var3.isPlacing() || c.forcesLook());
            if (var4) {
               Minecraft var5 = Minecraft.m_20213497();
               if (var5.f_28396371 != null) {
                  u.forceNextMovementLook(var3.getYaw(), var3.getPitch(), var5.f_28396371.f_80130373, var5.f_28396371.f_03549461);
               }
            }

            if (!var2.m_03809661()) {
               if (var4) {
                  var3.recordSent(var3.getYaw(), var3.getPitch(), true);
               }
            } else if (var3.isActive() && PacketRotation.apply(var2, var3.getYaw(), var3.getPitch())) {
               var3.recordSent(var3.getYaw(), var3.getPitch(), true);
            } else {
               var3.recordSent(var2.m_37512315(), var2.m_64854918(), false);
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
            e.onQueued(var1);
            if (Recovered_1c.onPacketSend(var1)) {
               return true;
            } else {
               return Recovered_4.outbound(var1) ? true : Mods.onSend(var1);
            }
         }
      } catch (Throwable var6) {
         fail(S.d("YeVb2UGv24ZXwGsR2GA7JmIcDLUMR2PnztqTSw==", -110393539), var6);
         return false;
      }
   }

   public static void velocityHandled(Object var0) {
      try {
         C_27971442 var1 = (C_27971442)var0;
         InboundPackets.noteHandled(var1);
         if (Minecraft.m_20213497().m_33616981()) {
            Knockback.onVelocityHandled(var1);
            Recovered_2g.onVelocityHandled(var1);
            Recovered_1c.onVelocityHandled(var1);
            Recovered_2t.onVelocityHandled(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("dHlgjabus84UR+0shD7dZ/6xHy4uaVCW9kPySK46", -546797271), var2);
      }
   }

   public static void collected(Object var0) {
      try {
         C_70193960 var1 = (C_70193960)var0;
         if (Minecraft.m_20213497().m_33616981()) {
            Recovered_2p.onCollect(var1);
            Recovered_1e.onCollect(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("UNpxWSUoDuGFQMxOkNOON4G/", -1923224077), var2);
      }
   }

   public static void equipment(Object var0) {
      try {
         C_21829382 var1 = (C_21829382)var0;
         if (Minecraft.m_20213497().m_33616981()) {
            Recovered_1e.onEquipment(var1);
         }
      } catch (Throwable var2) {
         fail(S.d("iCVGe9EPPPufGZx+ETwY6nkY", -238454740), var2);
      }
   }

   public static void inboundHandled(Object var0) {
      try {
         InboundPackets.noteHandled((C_03562565<?>)var0);
         c.noteLagback(var0);
      } catch (Throwable var2) {
         fail(S.d("z3DPCQ0Wi+RSSRFgVhdqsxu8Fu36QXYCsaHXfA==", -919155756), var2);
      }
   }

   public static void blockChange(Object var0) {
      try {
         c.noteBlockChange(var0);
      } catch (Throwable var2) {
         fail(S.d("YFjN4TrSAkUHTPSupE6r1kVLOc1uRA==", -1827394011), var2);
      }
   }

   public static boolean inbound(Object var0, Object var1) {
      try {
         return !GameAccess.isClientConnection((C_05587068)var0) ? false : InboundPackets.intercept((C_03562565<?>)var1);
      } catch (Throwable var3) {
         fail(S.d("K9NvCT+22Sm5ljnhhHE=", -31737424), var3);
         return false;
      }
   }

   public static boolean chat(Object var0) {
      try {
         if (!Minecraft.m_20213497().m_33616981()) {
            return false;
         }

         C_47185453 var1 = (C_47185453)var0;
         ClientChatReceivedEvent var2 = Snowy.EVENTS.post(new ClientChatReceivedEvent(var1.m_75486485(), var1.m_02570234()));
         return var2.isCanceled();
      } catch (Throwable var3) {
         fail(S.d("m1ahipKRDvY=", 1508936328), var3);
         return false;
      }
   }

   public static void disconnect() {
      try {
         Snowy.EVENTS.post(new ClientDisconnectEvent());
      } catch (Throwable var1) {
         fail(S.d("nxRApUsFwFZ+F63q4gsjlzx6IlE=", -1107409256), var1);
      }
   }

   public static void entityJoin(Object var0, Object var1) {
      try {
         C_64041439 var2 = (C_64041439)var0;
         if (var2.f_50876584) {
            Snowy.EVENTS.post(new EntityJoinWorldEvent((C_42232651)var1, var2));
         }
      } catch (Throwable var3) {
         fail(S.d("mMcUqSEC57/xZH32ap2x8BgJkZU=", 1701295309), var3);
      }
   }

   public static boolean attack(Object var0, Object var1) {
      try {
         if (Recovered_1c.reduceAttacking()) {
            return false;
         }

         C_42232651 var2 = (C_42232651)var1;
         return e.onAttack(var2) || Recovered_1c.onAttack(var2);
      } catch (Throwable var3) {
         fail(S.d("yM/pY7YC3byQIUEE", -796528525), var3);
         return false;
      }
   }

   public static void digStart(Object var0, Object var1) {
      try {
         C_34267874 var2 = (C_34267874)var0;
         C_32594356 var3 = (C_32594356)var1;
         if (!GameAccess.hittingBlock(var2) || !var3.equals(GameAccess.currentBlock(var2))) {
            Recovered_14.onDigStart(var3);
         }
      } catch (Throwable var4) {
         fail(S.d("wE1oW75Jt5Ian7rE0t7bbw==", 1337126601), var4);
      }
   }

   public static void digEnd(Object var0) {
      try {
         Recovered_14.onDigEnd((C_32594356)var0);
      } catch (Throwable var2) {
         fail(S.d("BIRqa1juVMzG4kY5", 1661542523), var2);
      }
   }

   public static void revealBefore(Object var0) {
      try {
         C_74425583 var1 = (C_74425583)var0;
         Recovered_28.beforeRender(var1);
         ServerRotationRender.beforeRender(var1);
         t.beforeRender(var1);
         Mods.beforeRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("ncidY05D5GiTyc7lZWe6oWWFe3ic93jJ", -106718671), var2);
      }
   }

   public static float srPitch(Object var0) {
      try {
         return ServerRotationRender.pitch((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("rlMzVLsvi5aTYAtup1E=", -558538925), var2);
         return ((C_74425583)var0).f_03549461;
      }
   }

   public static float srPrevPitch(Object var0) {
      try {
         return ServerRotationRender.prevPitch((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("YUKaT+JAJ0UfSvSu2rDPWFzjgjYf9g==", -432001718), var2);
         return ((C_74425583)var0).f_45219594;
      }
   }

   public static float srHeadYaw(Object var0) {
      try {
         return ServerRotationRender.headYaw((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("AGG+pjv3YqT2voeQXAy2F9pL", -1574842925), var2);
         return ((C_74425583)var0).f_50412996;
      }
   }

   public static float srPrevHeadYaw(Object var0) {
      try {
         return ServerRotationRender.prevHeadYaw((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("PZUJcT1ypiAbhV+0JAGoCkjbpdXpqhg0ZAQ=", 969921358), var2);
         return ((C_74425583)var0).f_28781883;
      }
   }

   public static float srBodyYaw(Object var0) {
      try {
         return ServerRotationRender.bodyYaw((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("5pXnoQ6opXxptgFk3Y77zSHR", -1928951098), var2);
         return ((C_74425583)var0).f_21972499;
      }
   }

   public static float srPrevBodyYaw(Object var0) {
      try {
         return ServerRotationRender.prevBodyYaw((C_74425583)var0);
      } catch (Throwable var2) {
         fail(S.d("KZD9qjoa4UBQOHXalEevSAFk+Bs9xfC9zFI=", 1197412133), var2);
         return ((C_74425583)var0).f_14416847;
      }
   }

   public static boolean hideName(Object var0) {
      try {
         return Mods.hidesName(var0);
      } catch (Throwable var2) {
         fail(S.d("/DjeHgwsn94RIRnrElOOMQ==", 1312480040), var2);
         return false;
      }
   }

   public static Object cameraHit(Object var0) {
      try {
         return Recovered_27.cameraHit((C_24654288)var0);
      } catch (Throwable var2) {
         fail(S.d("EuqoXtw6RLw8IFpeSnevKcVL", 442334027), var2);
         return ((C_24654288)var0).f_94083482;
      }
   }

   public static boolean visOpaque() {
      try {
         return Recovered_27.skipOpaque();
      } catch (Throwable var1) {
         fail(S.d("o1CoaDXO0kAFwnwtF/k6AQME", -147719777), var1);
         return false;
      }
   }

   public static boolean hurtCam() {
      try {
         return Recovered_1n.replace(GameAccess.renderPartialTicks());
      } catch (Throwable var1) {
         fail(S.d("uMMgy1M3FCeLH6VEc/Y=", 1795997728), var1);
         return false;
      }
   }

   public static void revealAfter(Object var0) {
      try {
         C_74425583 var1 = (C_74425583)var0;
         Recovered_28.afterRender(var1);
         t.afterRender(var1);
         ServerRotationRender.afterRender(var1);
         Mods.afterRenderLiving(var1);
      } catch (Throwable var2) {
         fail(S.d("3GFtOzfgwDFRqmLivu7BeGg0j+Ypwg==", 1087583055), var2);
      }
   }

   public static void screenMouseInput() {
      try {
         int var0 = Mouse.getEventDWheel();
         if (var0 != 0) {
            Recovered_2i.onScroll(var0);
         }

         int var1 = Mouse.getEventButton();
         if (var1 >= 0 && Mouse.getEventButtonState()) {
            Recovered_2i.onKey(var1 - 100);
         }
      } catch (Throwable var2) {
         fail(S.d("9wp+A0BOMlLpS1QFSt8eiC+6zHTEUvNURwDQME9Eqf4=", 658416127), var2);
      }
   }

   public static void screenKeyboardInput() {
      try {
         if (Keyboard.getEventKeyState() && !Keyboard.isRepeatEvent()) {
            Recovered_2i.onKey(Keyboard.getEventKey());
         }
      } catch (Throwable var1) {
         fail(S.d("Hq2SaL13ZrsR/EMizlFZqlOz6+jn3B6fzhtW4ASilgXgkLPSu5E=", 1084865335), var1);
      }
   }

   public static String nickText(String var0) {
      try {
         return Recovered_1h.transform(var0);
      } catch (Throwable var2) {
         return var0;
      }
   }

   public static int expLevel(Object var0) {
      try {
         return Recovered_1h.level(((C_40996800)var0).f_48390255);
      } catch (Throwable var2) {
         return ((C_40996800)var0).f_48390255;
      }
   }

   public static float expFill(Object var0) {
      try {
         return Recovered_1h.fill(((C_40996800)var0).f_61630801);
      } catch (Throwable var2) {
         return ((C_40996800)var0).f_61630801;
      }
   }

   public static Object displayName(Object var0, Object var1) {
      try {
         Object var2 = (C_95231345)var0;
         C_40996800 var3 = (C_40996800)var1;
         String var4 = AboveNametag.inlineText(var3);
         if (var2 != null && var4 != null) {
            C_69136080 var5 = new C_69136080("");
            var5.m_17670681((C_95231345)var2);
            var5.m_17670681(new C_69136080(var4));
            var2 = var5;
         }

         if (var2 != null && Recovered_1.marksNametag(var3)) {
            C_69136080 var7 = new C_69136080("");
            var7.m_17670681(new C_69136080(S.d("RNfuRw==", 634497735)).m_37197707(new C_50927867().m_28212849(C_49122968.f_40250287)));
            var7.m_17670681((C_95231345)var2);
            var2 = var7;
         }

         return var2;
      } catch (Throwable var6) {
         fail(S.d("U4GCm2lJeV4dsrHlmIhRmDz3Jc1rlg==", -619695433), var6);
         return var0;
      }
   }

   public static Object playerName(Object var0, Object var1) {
      try {
         String var2 = (String)var0;
         C_97147141 var3 = (C_97147141)var1;
         String var4 = var2;
         if (var3 != null && var3.m_15269411() != null) {
            String var5 = Recovered_41.tabStats(var3.m_15269411().getId());
            if (var5 != null) {
               var4 = var4 + var5;
            }
         }

         return Recovered_1.decorateTab(var3, v.decorate(var3, var4));
      } catch (Throwable var6) {
         fail(S.d("LO9ZesK0Ha+Ix7hJg+d8jcMASVQ=", -1831993674), var6);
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

         C_95231345 var1 = (C_95231345)GameAccess.tabListFooter(var0);
         C_95231345 var2 = Recovered_46.tabFooter(var1);
         if (var2 != null) {
            tabServerFooter = var1;
            GameAccess.setTabListFooter(var0, var2);
            tabFooterSwapped = true;
         }
      } catch (Throwable var3) {
         fail(S.d("EPvp8Jkq2bAZbHX5NzS11A==", -594764566), var3);
      }
   }

   public static void tabText(Object var0, float var1, float var2) {
      if (inTab) {
         try {
            Recovered_46.onTabText((String)var0, var1, var2);
            v.tabText((String)var0, var1, var2);
         } catch (Throwable var4) {
            fail(S.d("aCpmHosi1FJ0o93v50Q=", 742748884), var4);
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
         fail(S.d("MbXk8ZkhtopsTlYq", -1542120446), var2);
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
         fail(S.d("RHl4Mxr9FoBKKEHOIGmqYl3s2wjXEGAI", 70814517), var1);
      }
   }

   public static void sidebarRect(int var0, int var1, int var2, int var3) {
      if (inSidebar) {
         try {
            sidebarRectSeen = true;
            Recovered_46.onSidebarRect(var0, var1, var2, var3);
         } catch (Throwable var5) {
            fail(S.d("L3Bpzvwrh3+XT11/b5gx33J6xv8uRQ==", -1315781947), var5);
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

         Minecraft var1 = Minecraft.m_20213497();
         if (var1.f_26407825 == null) {
            return;
         }

         C_73166169 var2 = var1.f_26407825.m_63054104();
         C_30593188 var3 = var2.m_63794212(1);
         if (var3 == null) {
            return;
         }

         C_23014920 var4 = var1.f_21497584;
         List var5 = new ArrayList();

         for (C_25287165 var7 : var2.m_58722273(var3)) {
            if (var7.m_94164059() != null && !var7.m_94164059().startsWith(S.d("glo=", -840060457))) {
               var5.add(var7);
            }
         }

         if (var5.size() > 15) {
            var5 = var5.subList(var5.size() - 15, var5.size());
         }

         if (var5.isEmpty()) {
            return;
         }

         int var14 = var4.m_09235706(var3.m_42112106());

         for (C_25287165 var8 : var5) {
            C_97595263 var9 = var2.m_42132668(var8.m_94164059());
            String var10 = C_97595263.m_12027240(var9, var8.m_94164059()) + S.d("7os4/Q==", 377799127) + C_49122968.f_40250287 + var8.m_68168285();
            var14 = Math.max(var14, var4.m_09235706(var10));
         }

         C_43718703 var16 = new C_43718703(var1);
         int var17 = var5.size();
         int var18 = var16.m_16103615() / 2 + var17 * var4.f_30706543 / 3;
         int var19 = var16.m_39119333() - var14 - 3 - 2;
         int var11 = var16.m_39119333() - 1;
         int var12 = var18 - var17 * var4.f_30706543 - var4.f_30706543 - 1;
         Recovered_46.sidebarBegin();
         Recovered_46.onSidebarRect(var19, var12, var11, var18);
         Recovered_46.sidebarEnd();
      } catch (Throwable var13) {
         fail(S.d("VFXbLGesvdaZJO/SNnhRh03wAKYcrA==", -38319366), var13);
      }
   }

   public static Object skin(Object var0) {
      try {
         return Recovered_1h.skin(((C_97147141)var0).m_15269411());
      } catch (Throwable var2) {
         fail(S.d("qay7J38CupY=", 878614397), var2);
         return null;
      }
   }

   public static Object skinModel(Object var0) {
      try {
         return Recovered_1h.skinModel(((C_97147141)var0).m_15269411());
      } catch (Throwable var2) {
         fail(S.d("7VrOVwEzC9oZKsds+ZhwOGFQ", -1371973102), var2);
         return null;
      }
   }

   private static void fail(String var0, Throwable var1) {
      System.err.println(S.d("t4HSh+hBQUQV8nBvZH1+oJQUCp5icpmoO/TFZg==", 546535925) + var0 + S.d("06wmV0ZacnE9L6nVkEg2cg==", -217595193) + var1);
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
