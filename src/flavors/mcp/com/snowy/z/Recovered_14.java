package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.ClientChatReceivedEvent;
import com.snowy.core.event.RenderGameOverlayEvent;
import com.snowy.core.event.RenderWorldLastEvent;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.ProgressBar;
import com.snowy.gui.Theme;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Claims;
import com.snowy.util.GameAccess;
import com.snowy.util.Gradient;
import com.snowy.util.InboundPackets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockBed.EnumPartType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;

public final class Recovered_14 {
   public static final String CAT = S.d("YlzOllNnGNGqOhJyN9aarQ==", 28250582);
   private static final String NAME = S.d("cBwvzK9ULYxOVsAdJKwic0mu", 1298747787);
   public static final String NONE = S.d("dYeImoQ5XA0=", -535214255);
   public static final String CANCEL = S.d("EeMi/ayT8eSsj4tu", 1162607370);
   public static final String DELAY = S.d("/Cvo35WvTWVxFQ==", -730958515);
   public static final String SILENT = S.d("Cc/FYyNgXgVJrcG+", 1148516494);
   public static final String LEGIT = S.d("718ERglm6lg23A==", 1931341022);
   public static final String SWAP = S.d("NzlJBJ/n0HY=", 1532285343);
   public static final String BLUETOOTH = S.d("4dE2sbuTxh9le1gzaOyhZr4j", -1607574942);
   private static Recovered_14 instance;
   private final Property enabled;
   private final Property range;
   private final Property speed;
   private final Property ignoreVelocity;
   private final Property surroundings;
   private final Property toolCheck;
   private final Property whitelist;
   private final Property blockZapper;
   private final Property moveFix;
   private final Property showTarget;
   private final Property showProgress;
   private final Property mode;
   private final Property bluetoothNuke;
   private BlockPos swapPos;
   private EnumFacing swapFace;
   private float swapProgress;
   private Recovered_14.Operation operation;
   private Recovered_14.MiningState lastState = Recovered_14.MiningState.IDLE;
   private String lastReason = "";
   private final List<BlockPos> bedWhitelist = Collections.synchronizedList(new ArrayList<>());
   private volatile BlockPos targetBed;
   private boolean isBed;
   private int savedSlot = -1;
   private int ourSlot = -1;
   private BlockPos failedPos;
   private long failedAt;
   private static final long FAILED_COOLDOWN_MS = 3000L;
   private int aimedTick = Integer.MIN_VALUE;
   private boolean engaged;
   private boolean heldAttack;
   private boolean heldUse;
   private volatile boolean waitingForStart;
   private volatile int whitelistIn;
   private long lastBedBrokenAt;
   private volatile InboundPackets.Hold delayHold;

   public Recovered_14(Configuration var1) {
      instance = this;
      Claims.register(this, 1000, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 != Claims.Resource.CLICKS && Recovered_14.this.enabled.getBoolean() && Recovered_14.this.targetBed != null;
         }
      });
      this.enabled = var1.get(
         S.d("UEwVAZYTEv8sZF/WFwdHbQ==", -915900202),
         S.d("WJX+8pG5h0RN/LeQqA0=", -512243445),
         false,
         S.d("aLqjqeKSBLKqPLIEfkQlsBHBpt/KanfmBYck3aSLMeRH1NRqK7tWeDafpA5sVUuLf2wNRHT9qyVzd3TR4/wnAvFBl8fnoE0vf9s/0pAMfRTVYyOYoy4=", 2083637437)
      );
      var1.getCategory(S.d("Z15TW880toRZrt8AOw+oew==", 1636582698)).remove(S.d("hjHFLQUNLPjJkyCS9WcK0iwJmGZdC7+H", 34178860));
      this.range = var1.get(
         S.d("qggV+qX9q6LMwcsgaJMT9w==", -443299263),
         S.d("1zmWaEHDcBh/aw==", 107062671),
         4.5,
         S.d("3eV2CCs5p9B3Kbyb+0KrJ/Igyr6HWMiXZdTS4QYLqd+3DbUM+BMtyGILa08BZ65emp9TEw==", -637782545),
         3.0,
         6.0
      );
      Property var2 = var1.getCategory(S.d("f0rqrRF21a+aGQP2nIWShw==", 386025937)).get(S.d("zKdX/cFLlAXNlQ==", -1822636263));
      double var3 = 1.0;
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         var3 = 1.0 / (1.0 - 0.3 * var2.getInt(0) / 100.0);
         var1.getCategory(S.d("PaSPg3KaTBqzWjCCcFd2kw==", -1599759690)).remove(S.d("XTbeMX8J/e2O5w==", -811732303));
      }

      this.speed = var1.get(
         S.d("2BW4plBlcaFWDE5+/qdVuw==", -1347017292),
         S.d("RDoytx/4gCnRuQ==", 961234682),
         1.0,
         S.d("XGUC8PTbzvYmSEPJt0gvjaQifMj/22fiJPUABwhJcHzjeFdzCKUR/3+AeDVVeQ==", 513601892),
         1.0,
         3.0
      );
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         this.speed.set(Math.round(var3 * 100.0) / 100.0);
      }

      this.ignoreVelocity = var1.get(
         S.d("EXD6kEg3nEk8D4xxVEOV7A==", 1754690912),
         S.d("3m+hFsobhG+gEwDXM0kysETGJW8kEzdx2yw5FRYi", 1092331526),
         S.d("Lu3opKHikwM=", -161173982),
         S.d(
            "Z7EpsZLKLXXofvBz5BdjZbwXzi7JBy9NwGpNxUXXKMOdrYZTW1dXqDqUO/KSMnjg+hP944OqbmMh0DQZbzf6OxMGPPx0Lahi5YioqDrS6lFKMutXcxbC+F48p5nVAimu9b8P9dQ4ythrxxMdjQY7eBvnfx4thiZbmeMGOy55OVEGAcvzZugl1IBWeh4gr3k1fpDB/eOHzGTk+3/bcYawm176bRyitg6pKUPYnyHpKTW7fbZXdvzWknFy9CXwesSSz2xnlRcqcxhtLY+FKv75xZoAIHtE5zm1IVXpd8av+IRTcYymMsTvntw/XF9Luo0B",
            -1444087895
         ),
         new String[]{S.d("85/LaoTHYX8=", -794173863), S.d("4uBU1QIa/T7YHzcQ", 195682811), S.d("86Uu1Tz1zpvq5A==", -1452447710)}
      );
      this.surroundings = var1.get(
         S.d("1qOpfX7+zaMlFrpCF2sdRA==", 1739672527),
         S.d("W5j8LuXrzesnHZKh6fZ8wS5QAaDpPCPD", -973642245),
         true,
         S.d("r4TggSrDOwAyNcgML+IhNFiSXymHtt5Ik/7+8dKL2cts3eL1Jl1DolHXVHy7kS4ykevzKfVfPJZ+fpUM3L2WNimm8vZq99mG5KyoAclJd+5jbg==", -287753007)
      );
      this.toolCheck = var1.get(
         S.d("L9WxChQUDzxKGSN8t2fVhA==", -1460746867),
         S.d("eqTptlm47WfNsY/C5UylDVOWb3c=", -1843725817),
         true,
         S.d(
            "tEUgXzFPa1Y6HEDg0NJ+Q0Ir8bzm+aWqB/Ly8Pica8kNOxAzV/cJ2tBvwCi653YpeNaaB8fx8zZZwtuyJ/YMS2nwbdSi70Ypu9is/x+UhBOkGPq2UEm5Ayfs1YMjNULa01P+NwALQPw=",
            25842554
         )
      );
      this.whitelist = var1.get(
         S.d("N8IyqzdGBVIl+MBBwELoqA==", -1878062575),
         S.d("I0oZei0jxHkmfaGuVe3iWx6l", -271548180),
         true,
         S.d("i62D8GibYuUDsb2VcjARbymjysGxIMd4DpS9xAuo9EJvd3CfSOBR5DPv5syNnK8Lem56gw==", -1942925244)
      );
      var1.getCategory(S.d("NxPbNgT9iNIl7D0wCpfVhg==", -318567182)).remove(S.d("UMYgCcn/4yNmQw==", -1032104940));
      this.blockZapper = var1.get(
         S.d("MAK5KmQTO7ET3N7aQiYxHg==", 1372659444),
         S.d("VoxdrOC35EknQYmSP6DkjiFxAPSR0wO4", 661752934),
         false,
         S.d("v90N23LxGoN5RDPNxeUCYUaUG+mufWi2F/MSfm2TbWQfQcDV7B86zs1IF1ipm4pr7fSqhnwkbDrhnc9cc2uRGMUJg4JdvqBKYF+gxcUVklzJvQ==", 2134414527)
      );
      this.moveFix = var1.get(
         S.d("D7pQQBtEcmEKqhhJafX9zg==", -270224696),
         S.d("yYMN0drGanwWOmZucPgL3Q==", 1478991354),
         S.d("ENntNvhn/AFQI8J3", 792250523),
         S.d(
            "gt3LXPP9/5kITvdhXUj7aysWx8U2s5eS4YVe1TYbAReWlXdrJXDRE0btCuMch1/WmV2DihtsHBO0KVFuliqR9Pfjjbc849WYX1Sh2diMfcQW1NzUNLOo+YP0re5oQeR0bHAshOeD/Ubl13W6t3nKaMfEsWNdgFfZXT7NqvxV07Fz9KdweOBLojWteizg8E6EPWfoVrk0fkGF3mIWYzZFSb4M8X1gM/YxJeVPp3X+POgJNqb+rD5YVXT2",
            1726220299
         ),
         new String[]{S.d("bAnDbAJg+Y4=", 1607870643), S.d("ceTKyR/QP/lbh/g5", -62117722)}
      );
      Property var5 = var1.getCategory(S.d("Lc7yliUa8dHRUAw/tVdhhQ==", 381012482)).get(S.d("xhccAUFjAXvZ/FA7306E20rmoNsxIQ==", 292352679));
      Property var6 = var1.getCategory(S.d("DaT5HCm02I24eM8Hwld9Zw==", -815838152)).get(S.d("a2aJSSmrKMVmbhhvW1vKxk7yLh/Y89cOdmM=", -326320153));
      boolean var7 = var5 == null || var5.getType() != Property.Type.STRING || !S.d("A60Lw3F+5SQ=", 30840208).equals(var5.getString());
      boolean var8 = var6 == null || var6.getType() != Property.Type.STRING || !S.d("7IS9D/dbA8s=", -435778530).equals(var6.getString());
      if (var5 != null && var5.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("6HIKIuhSY7yS8ON8kwK1Og==", -2015936231)).remove(S.d("dxHJmQsWD9cv9L1NZJig5vESWvzdrg==", -420605914));
      }

      if (var6 != null && var6.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("BBGJvH6YIlLK6n6Ao1MIBA==", 444591927)).remove(S.d("d3oDDq2vp/wKaqgHqwdoYG8GDPqXbmN2cC8=", -675597817));
      }

      this.showTarget = var1.get(
         S.d("Dq6l6Df7vTzdTTvugDf5VQ==", 2065122877),
         S.d("b/bks4rnV4DFfN/b6/OK/qjnoFBKYw==", 36169149),
         var7,
         S.d("r979RFyp8G9N4+JxUReohd+kZnCXZ8GYbpSAqhLsPcOH83LnElEOlYgEVe1m/ySzf87TH9GN0kwmbDWP0p+ZZg==", 1738221380)
      );
      this.showProgress = var1.get(
         S.d("W2Eg5Xbaq0KYPDp5MrAEyQ==", 1829024667),
         S.d("La3gA6ykILfpnziHa78JgmgtKwtJYGk3M1M=", 1470749618),
         var8,
         S.d("FYAx6KtecziPNZ3AKCt9G/H2vz/9akAMBHT2iNmimbZOkTIpNomAPo5/q2oPDFh1lxus//dG0NOfb3u4LUZOCPEAa2TZ7g==", 630191274)
      );
      Property var9 = var1.getCategory(S.d("usHhgFy8uiHlLaFjWxcN8Q==", -43460088)).get(S.d("sNFLBbWl+QCZsilksqzk7zAZbQ0TwHTl2lOkoQ==", -1905966458));
      boolean var10 = var9 != null && var9.getType() == Property.Type.BOOLEAN && var9.getBoolean();
      if (var9 != null && var9.getType() == Property.Type.BOOLEAN) {
         var1.getCategory(S.d("kv1QJN9QR8qj5Gjj7ZuPxg==", -1011366668)).remove(S.d("Pe1wHslqcKgL4i818yqs3qMVcSHcvV+3ae2zSw==", 515696511));
      }

      Property var11 = var1.getCategory(S.d("MmTyPdQeEXfDRugqP0Yw+w==", 340624826)).get(S.d("7wY60VYhGsE=", -262267647));
      if (var11 != null
         && var11.getType() == Property.Type.STRING
         && !S.d("Z8NdCFxS1AYYEQ==", 978086767).equals(var11.getString())
         && !S.d("rIHCoI/j80A=", -1848186467).equals(var11.getString())) {
         if (S.d("pvoH/JhkTYam50gPgPh5yjnV", 926358171).equals(var11.getString())) {
            var10 = true;
         }

         var11.set(S.d("KqD36z7YKccaIQ==", 761152800));
      }

      this.mode = var1.get(
         S.d("lUSsVkrDi5LhBs9lE+xgqw==", 1746888002),
         S.d("pmKsR98SY3k=", -1087758175),
         S.d("deb4H6GqAPe5Gw==", -1962350245),
         S.d(
            "wf1tV7F/4mUUDJ67Cm9yDdChDz5DYo/q5Bhu475QrNwPYrAMJIuvvz7Zqf/oQl8D1RbzoV/5qx4oDHDIHSlMpnZeeTC3nd5EFrAq3xqW4EMFqchBfJw0HcoAxtNBAR4Si/3wwom3gA9sbb9Chhp3gV5OHFJ/YrBm0Yss9I2lKcqig2tN4ESdkiNDZ8o2q4ZmKbaYYsY93Yu6iFPFvrdh7uWc5pqQoQw0WQkN0yv5qZiKcrip4w9A4IgADJMIjN4mY0ROMUSAaFaaeEGCivDegQBjU0mBFSB5",
            -1558914712
         ),
         new String[]{S.d("K2eWT7xL0qBXUA==", 1672029253), S.d("8JBtCmnaGhg=", -924661475)}
      );
      this.bluetoothNuke = var1.get(
         S.d("jr/dyT7t9PfaQje/vUV/Bg==", 258839483),
         S.d("RoyPJEqxuUnC4km6x4VA/NdNixwON8ssPGMjjA==", -1187519836),
         var10,
         S.d(
            "IJ3mAo7klq/OjjQ/VND+gvMoZIFRKZAKtIYT2jURyLgruzRFq39uUC3clNwuq9tkfiMnuZQbK9B4PbWEqybhbeJyS2fNX+jY5u2jQi4F5vaOArJP4tJVe6qJkPoLD1Sppcjbfs4iy8BgUxE5SYJTo1hNOCT65tItjS2Uz3R9x4CuqKd2FS8KoLC6vVtkKw==",
            69538125
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (var1 instanceof S08PacketPlayerPosLook && Recovered_14.this.waitingForStart) {
               Recovered_14.this.waitingForStart = false;
               Recovered_14.this.whitelistIn = 20;
            }
         }
      });
      InboundPackets.filter(
         new InboundPackets.Filter() {
            @Override
            public boolean drop(Packet<?> var1) {
               Minecraft var2x = Minecraft.getMinecraft();
               return Recovered_14.this.enabled.getBoolean()
                  && Recovered_14.this.targetBed != null
                  && S.d("0fI31uDLRoWrQ4i3", 1207914802).equals(Recovered_14.this.ignoreVelocity.getString())
                  && var1 instanceof S12PacketEntityVelocity
                  && var2x.thePlayer != null
                  && ((S12PacketEntityVelocity)var1).getEntityID() == var2x.thePlayer.getEntityId()
                  && ((S12PacketEntityVelocity)var1).getMotionY() > 0;
            }
         }
      );
      InboundPackets.watch(
         new InboundPackets.Watcher() {
            @Override
            public void seen(Packet<?> var1) {
               Minecraft var2 = Minecraft.getMinecraft();
               if (Recovered_14.this.enabled.getBoolean()
                  && Recovered_14.this.targetBed != null
                  && S.d("ihkVdlpXCF35mA==", -1615556224).equals(Recovered_14.this.ignoreVelocity.getString())
                  && Recovered_14.this.delayHold == null
                  && var2.thePlayer != null) {
                  boolean var3 = var1 instanceof S12PacketEntityVelocity
                        && ((S12PacketEntityVelocity)var1).getEntityID() == var2.thePlayer.getEntityId()
                        && ((S12PacketEntityVelocity)var1).getMotionY() > 0
                     || var1 instanceof S27PacketExplosion
                        && (
                           ((S27PacketExplosion)var1).func_149149_c() != 0.0F
                              || ((S27PacketExplosion)var1).func_149144_d() != 0.0F
                              || ((S27PacketExplosion)var1).func_149147_e() != 0.0F
                        );
                  if (var3) {
                     Recovered_14.this.delayHold = InboundPackets.hold(S.d("7iht1WaeUZoOddp+Wkke0a0a", 1000313212), new InboundPackets.Rule() {
                        @Override
                        public boolean matches(Packet<?> var1) {
                           if (var1 instanceof S00PacketKeepAlive) {
                              return false;
                           }

                           if (!(var1 instanceof S19PacketEntityStatus)) {
                              return true;
                           }

                           Minecraft var2x = Minecraft.getMinecraft();
                           S19PacketEntityStatus var3x = (S19PacketEntityStatus)var1;
                           return var2x.theWorld != null && var3x.getEntity(var2x.theWorld) == var2x.thePlayer && var3x.getOpCode() == 2;
                        }
                     });
                  }
               }
            }
         }
      );
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property ignoreVelocityProp() {
      return this.ignoreVelocity;
   }

   public Property surroundingsProp() {
      return this.surroundings;
   }

   public Property toolCheckProp() {
      return this.toolCheck;
   }

   public Property whitelistProp() {
      return this.whitelist;
   }

   public Property blockZapperProp() {
      return this.blockZapper;
   }

   public Property moveFixProp() {
      return this.moveFix;
   }

   public Property showTargetProp() {
      return this.showTarget;
   }

   public Property showProgressProp() {
      return this.showProgress;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property bluetoothNukeProp() {
      return this.bluetoothNuke;
   }

   public boolean isBluetooth() {
      return this.bluetoothNuke.getBoolean();
   }

   private boolean isSwap() {
      return !this.isBluetooth() && S.d("HJRVXjfxNXA=", -1105073526).equals(this.mode.getString());
   }

   public static String bluetoothState() {
      Recovered_14 var0 = instance;
      if (var0 == null) {
         return S.d("jxZRRHguUxo=", 1833231219);
      }

      Recovered_14.Operation var1 = var0.operation;
      return (
            var1 == null
               ? S.d("yc+ARf5O5v0=", 1200204536)
               : var1.state
                  + S.d("ZcQ=", -1132226642)
                  + var1.pos
                  + S.d("dM0=", 1611978365)
                  + Math.round(var1.withTool() * 100.0F)
                  + S.d("ldhcjZwVNBQ=", 1507699541)
                  + var1.elapsed
         )
         + S.d("9iXQz/KYBJ1cSOklPLPyMw==", -1695288778)
         + var0.lastState
         + S.d("ARU=", 1316152576)
         + var0.lastReason
         + S.d("CDU=", -106371303);
   }

   private void startOperation(Minecraft var1, BlockPos var2, EnumFacing var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      IBlockState var5 = var1.theWorld.getBlockState(var2);
      int var6 = toolSlot(var4, var5.getBlock());
      ItemStack var7 = var4.inventory.getStackInSlot(var6);
      boolean var8 = S.d("OPrGwlPil+Y=", 378148529).equals(this.mode.getString());
      int var9 = var4.inventory.currentItem;
      if (var8 && var6 >= 0 && var6 <= 8 && var9 != var6) {
         var4.inventory.currentItem = var6;
      }

      syncHeldItem(var1);
      var1.getNetHandler().addToSendQueue(new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, var2, var3));
      var4.swingItem();
      var1.getNetHandler().addToSendQueue(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, var2, var3));
      if (var8 && var4.inventory.currentItem != var9) {
         var4.inventory.currentItem = var9;
         syncHeldItem(var1);
      }

      Recovered_14.Operation var10 = new Recovered_14.Operation(
         var2, var1.theWorld, var4.dimension, var5.getBlock(), var7 == null ? null : var7.getItem(), var6, var5.getBlock() instanceof BlockBed
      );
      var10.toolRate = breakDelta(var1, var5, var2, var6, var4.onGround);
      var10.reached = !var8 && var4.inventory.currentItem != var6 ? 0.0F : var10.toolRate;
      this.operation = var10;
      this.lastState = Recovered_14.MiningState.MINING;
      this.lastReason = S.d("MHY6+1BlcGia4NFLrgU=", -281963664);
      this.engaged = false;
      this.targetBed = null;
      if (var8) {
         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private boolean tickOperation(Minecraft var1) {
      Recovered_14.Operation var2 = this.operation;
      if (var2 == null) {
         return false;
      }

      EntityPlayerSP var3 = var1.thePlayer;
      boolean var4 = var3.isSpectator() || var3.capabilities.allowFlying && !var3.capabilities.isCreativeMode;
      if (!this.enabled.getBoolean() || !this.isBluetooth() || !var3.isEntityAlive() || var4) {
         this.endOperation(
            var1,
            Recovered_14.MiningState.INVALIDATED,
            var3.isEntityAlive() && !var4 ? S.d("gQk1TqozEFTiUbQuqDffF0rwhskLpJSO", -20094682) : S.d("lwLBXEUFBBA=", 236466372)
         );
         return false;
      }

      if (var1.theWorld != var2.world || var3.dimension != var2.dimension) {
         this.endOperation(var1, Recovered_14.MiningState.INVALIDATED, S.d("2PfyUQ1Ll960cP/Bh66zrlgkO6FrOr4PWP4=", 337578747));
         return false;
      }

      if (!var1.theWorld.isBlockLoaded(var2.pos)) {
         this.endOperation(var1, Recovered_14.MiningState.INVALIDATED, S.d("awKF5H8B2gME2opa3wM6y2PpOO0fXWE7KvksfEolVPr3DQsHwH5loCJc0EnM8g==", -1191940147));
         return false;
      }

      Block var5 = var1.theWorld.getBlockState(var2.pos).getBlock();
      if (var5.getMaterial() == Material.air) {
         boolean var11 = var2.reached >= 0.7F;
         this.endOperation(
            var1,
            var11 ? Recovered_14.MiningState.COMPLETED : Recovered_14.MiningState.INVALIDATED,
            var11 ? S.d("NHBtD4fCx4CsOfOw", -1943461237) : S.d("U2izAAzTVxo=", 1562581789)
         );
         if (var2.bed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         return false;
      } else {
         if (var5 != var2.block) {
            this.endOperation(var1, Recovered_14.MiningState.INVALIDATED, S.d("SXxqViHryKII40go7YU=", 399867819));
            return false;
         }

         var2.elapsed++;
         if (S.d("3GwnjXDQQgU=", -1929465184).equals(this.mode.getString())) {
            var2.state = Recovered_14.MiningState.MINING;
            float var6 = var2.toolRate * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var6);
            if (var6 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_14.MiningState.INVALIDATED, S.d("fO8/Zn3kbtFBn2A1yN7N2VpuYn+wkOS04xNt9FgdJ1s3oh5Lh5jJET7yCVG0pHltOeKRPQDBeaU=", 1647567535)
               );
               return false;
            }
         } else {
            ItemStack var10 = var3.getHeldItem();
            boolean var7 = (var10 == null ? null : var10.getItem()) == var2.tool;
            float var8 = var5.getPlayerRelativeBlockHardness(var3, var1.theWorld, var2.pos);
            if (var7) {
               var2.toolRate = var8;
            }

            var2.state = var7 ? Recovered_14.MiningState.MINING : Recovered_14.MiningState.PAUSED;
            float var9 = var8 * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var9);
            if (var7 && var9 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_14.MiningState.INVALIDATED, S.d("11shwKXFmnbfGWrsKeXlmoDZ3H5mSdJVDp1jhaVVl0fLHzeULmaakgpYJwk9JAM9vh9GAuXOc9g=", 1083577645)
               );
               return false;
            }
         }

         var1.theWorld.sendBlockBreakProgress(var3.getEntityId(), var2.pos, (int)(var2.withTool() * 10.0F) - 1);
         return true;
      }
   }

   private void endOperation(Minecraft var1, Recovered_14.MiningState var2, String var3) {
      Recovered_14.Operation var4 = this.operation;
      this.operation = null;
      this.lastState = var2;
      this.lastReason = var3;
      if (var4 != null) {
         if (var1.theWorld != null && var1.thePlayer != null) {
            var1.theWorld.sendBlockBreakProgress(var1.thePlayer.getEntityId(), var4.pos, -1);
            if (var1.thePlayer.inventory.currentItem != var4.toolSlot) {
               this.savedSlot = -1;
            }
         }
      }
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      if (this.operation != null) {
         this.operation = null;
         this.lastState = Recovered_14.MiningState.INVALIDATED;
         this.lastReason = S.d("3dYYGrD3dFEjdP+Rt1IUrEjUX6ueAiqzJUk=", 1695477860);
      }

      this.swapPos = null;
   }

   private void tickSwap(Minecraft var1, BlockPos var2, EnumFacing var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      IBlockState var5 = var1.theWorld.getBlockState(var2);
      int var6 = toolSlot(var4, var5.getBlock());
      this.ourSlot = var6;
      if (!var2.equals(this.swapPos)) {
         this.swapPos = var2;
         this.swapFace = var3;
         this.swapProgress = 0.0F;
         this.swapWithTool(var1, var6, new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, var2, var3));
      }

      this.swapProgress = this.swapProgress + breakDelta(var1, var5, var2, var6, var4.onGround) * times(var4);
      var1.effectRenderer.addBlockHitEffects(var2, var3);
      if (this.swapProgress >= 1.0F) {
         this.swapWithTool(var1, var6, new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, var2, var3));
         Block var7 = var5.getBlock();
         if (var7.getMaterial() != Material.air) {
            var1.theWorld.playAuxSFX(2001, var2, Block.getStateId(var5));
            var1.theWorld.setBlockToAir(var2);
         }

         if (var7 instanceof BlockBed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         this.swapPos = null;
         this.targetBed = null;
      }
   }

   private void swapWithTool(Minecraft var1, int var2, Packet<?> var3) {
      EntityPlayerSP var4 = var1.thePlayer;
      int var5 = var4.inventory.currentItem;
      if (var2 >= 0 && var2 <= 8 && var5 != var2) {
         var4.inventory.currentItem = var2;
         syncHeldItem(var1);
      }

      var4.swingItem();
      var1.getNetHandler().addToSendQueue(var3);
      if (var4.inventory.currentItem != var5) {
         var4.inventory.currentItem = var5;
         syncHeldItem(var1);
      }
   }

   private boolean ownsRotation() {
      if (!this.enabled.getBoolean()) {
         return false;
      }

      Minecraft var1 = Minecraft.getMinecraft();
      return this.engaged || var1.thePlayer != null && this.aimedTick == var1.thePlayer.ticksExisted;
   }

   public static boolean blocksLeftClick() {
      Recovered_14 var0 = instance;
      return var0 != null && var0.ownsRotation();
   }

   public static boolean blocksRightClick() {
      Recovered_14 var0 = instance;
      return var0 != null && var0.ownsRotation() && !var0.heldUse;
   }

   public static boolean isDigging() {
      Recovered_14 var0 = instance;
      return var0 != null && var0.engaged && !var0.heldUse;
   }

   public static float times(EntityPlayerSP var0) {
      Recovered_14 var1 = instance;
      return var1 != null && !n.decidesSpeed(var0) ? (float)var1.speed.getDouble(1.0) : n.fatigueSpeed(var0);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.getMinecraft();
         if (var2.thePlayer != null && var2.theWorld != null) {
            if (this.whitelistIn > 0 && --this.whitelistIn == 0) {
               this.noteOwnBeds(var2);
            }

            if (!this.tickOperation(var2)) {
               EntityPlayerSP var3 = var2.thePlayer;
               if (this.enabled.getBoolean() && !var3.isDead && var3.capabilities.allowEdit && !var3.capabilities.isCreativeMode && var2.currentScreen == null) {
                  if (this.targetBed != null && (var2.theWorld.isAirBlock(this.targetBed) || !this.withinReach(this.targetBed, var3))) {
                     if (this.isBed && var2.theWorld.isAirBlock(this.targetBed)) {
                        this.lastBedBrokenAt = System.currentTimeMillis();
                     }

                     this.targetBed = null;
                  }

                  if (this.targetBed != null && !this.isBed) {
                     BlockPos var4 = this.findTarget(var2);
                     if (var4 != null && var2.theWorld.getBlockState(var4).getBlock() instanceof BlockBed) {
                        this.targetBed = null;
                     }
                  }

                  if (this.targetBed == null && System.currentTimeMillis() - this.lastBedBrokenAt >= 500L) {
                     this.targetBed = this.findTarget(var2);
                     this.isBed = this.targetBed != null && var2.theWorld.getBlockState(this.targetBed).getBlock() instanceof BlockBed;
                  }

                  if (this.targetBed == null) {
                     this.stop(var2);
                     this.releaseDelay();
                  } else {
                     int var7 = this.blockZapper.getBoolean() ? zapperSlot(var3) : -1;
                     int var5 = var7 >= 0 ? var7 : toolSlot(var3, var2.theWorld.getBlockState(this.targetBed).getBlock());
                     this.ourSlot = var5;
                     if (!S.d("rJOHNe0gSD8=", -662453578).equals(this.mode.getString()) || var7 >= 0) {
                        boolean var6 = this.savedSlot == -1;
                        if (var6) {
                           this.savedSlot = var3.inventory.currentItem;
                        }

                        if (!this.isBluetooth() || var6) {
                           var3.inventory.currentItem = var5;
                        }
                     }
                  }
               } else {
                  this.stop(var2);
                  this.releaseDelay();
               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.thePlayer && this.enabled.getBoolean() && this.targetBed != null) {
         EntityPlayerSP var3 = var2.thePlayer;
         if (this.isSwap() && this.swapPos != null && this.swapPos.equals(this.targetBed)) {
            IBlockState var4 = var2.theWorld.getBlockState(this.targetBed);
            float var5 = breakDelta(var2, var4, this.targetBed, toolSlot(var3, var4.getBlock()), var3.onGround) * times(var3);
            if (var5 <= 0.0F || 1.0F - this.swapProgress > var5 * 4.0F) {
               return;
            }
         }

         Vec3 var15 = var3.getPositionEyes(1.0F);
         Vec3 var16 = nearestPoint(targetBox(var2, this.targetBed), var15);
         double var6 = var16.xCoord - var15.xCoord;
         double var8 = var16.yCoord - var15.yCoord;
         double var10 = var16.zCoord - var15.zCoord;
         float var12 = RotationManager.get().getSentYaw();
         float var13 = var12 + MathHelper.wrapAngleTo180_float((float)Math.toDegrees(Math.atan2(var10, var6)) - 90.0F - var12);
         float var14 = MathHelper.clamp_float((float)(-Math.toDegrees(Math.atan2(var8, Math.sqrt(var6 * var6 + var10 * var10)))), -90.0F, 90.0F);
         if (RotationManager.get().aim(this, 1000, var13, var14, S.d("j3lQl1AbmtRunYGu", -2059716895).equals(this.moveFix.getString()))) {
            this.aimedTick = var3.ticksExisted;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_14 var1 = instance;
      if (var1 != null) {
         var1.engaged = false;
         EntityPlayerSP var2 = var0.thePlayer;
         BlockPos var3 = var1.targetBed;
         MovingObjectPosition var4 = null;
         if (var1.enabled.getBoolean()
            && var3 != null
            && var2 != null
            && var0.theWorld != null
            && var0.currentScreen == null
            && RotationManager.get().sentBy(var1)) {
            Vec3 var5 = var2.getPositionEyes(1.0F);
            Vec3 var6 = var5.add(look(RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch(), var1.range.getDouble(4.5)));
            MovingObjectPosition var7 = targetBox(var0, var3).calculateIntercept(var5, var6);
            if (var7 != null) {
               var4 = new MovingObjectPosition(var7.hitVec, var7.sideHit, var3);
            }
         }

         boolean var8 = var2 != null && var1.blockZapper.getBoolean() && isZapper(var2.getHeldItem());
         if (var1.isSwap()
            && !var8
            && var1.enabled.getBoolean()
            && var2 != null
            && var0.theWorld != null
            && var0.currentScreen == null
            && var3 != null
            && var3.equals(var1.swapPos)) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var1.swapFace);
         } else if (var4 == null) {
            var1.letGoKeys(var0);
         } else if (var1.isBluetooth() && !var8) {
            var1.letGoKeys(var0);
            if (var1.operation == null) {
               var1.startOperation(var0, var3, var4.sideHit);
            }
         } else if (var1.isSwap() && !var8) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var4.sideHit);
         } else {
            var1.engaged = true;
            var0.objectMouseOver = var4;
            var0.pointedEntity = null;
            boolean var9 = var1.blockZapper.getBoolean() && isZapper(var2.getHeldItem());
            KeyBinding.setKeyBindState(var0.gameSettings.keyBindAttack.getKeyCode(), !var9);
            KeyBinding.setKeyBindState(var0.gameSettings.keyBindUseItem.getKeyCode(), var9);
            var1.heldAttack = !var9;
            var1.heldUse = var9;
         }
      }
   }

   private void letGoKeys(Minecraft var1) {
      if (this.heldAttack) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindAttack.getKeyCode(), GameSettings.isKeyDown(var1.gameSettings.keyBindAttack));
      }

      if (this.heldUse) {
         KeyBinding.setKeyBindState(var1.gameSettings.keyBindUseItem.getKeyCode(), GameSettings.isKeyDown(var1.gameSettings.keyBindUseItem));
      }

      this.heldAttack = false;
      this.heldUse = false;
   }

   private void stop(Minecraft var1) {
      this.engaged = false;
      this.letGoKeys(var1);
      if (this.targetBed != null && var1.theWorld != null && var1.thePlayer != null) {
         var1.theWorld.sendBlockBreakProgress(var1.thePlayer.getEntityId(), this.targetBed, -1);
      }

      this.targetBed = null;
      this.isBed = false;
      this.swapPos = null;
      this.restoreSlot(var1);
   }

   private static Vec3 look(float var0, float var1, double var2) {
      float var4 = MathHelper.cos(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.sin(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.cos(-var1 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.sin(-var1 * (float) (Math.PI / 180.0));
      return new Vec3(var5 * var6 * var2, var7 * var2, var4 * var6 * var2);
   }

   private static AxisAlignedBB targetBox(Minecraft var0, BlockPos var1) {
      IBlockState var2 = var0.theWorld.getBlockState(var1);
      var2.getBlock().setBlockBoundsBasedOnState(var0.theWorld, var1);
      AxisAlignedBB var3 = var2.getBlock().getSelectedBoundingBox(var0.theWorld, var1);
      return var3 != null ? var3 : new AxisAlignedBB(var1, var1.add(1, 1, 1));
   }

   private static Vec3 nearestPoint(AxisAlignedBB var0, Vec3 var1) {
      return new Vec3(
         Math.max(var0.minX, Math.min(var1.xCoord, var0.maxX)),
         Math.max(var0.minY, Math.min(var1.yCoord, var0.maxY)),
         Math.max(var0.minZ, Math.min(var1.zCoord, var0.maxZ))
      );
   }

   private static boolean isZapper(ItemStack var0) {
      return var0 != null
         && var0.getItem() == Items.prismarine_shard
         && var0.hasDisplayName()
         && S.d("y88wM8K3jZx7O+bs5jGaMnibLgxgOXZk", -1527129892).equals(EnumChatFormatting.getTextWithoutFormattingCodes(var0.getDisplayName()).trim());
   }

   private static int zapperSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isZapper(var0.inventory.getStackInSlot(var1))) {
            return var1;
         }
      }

      return -1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      String var2 = var1.message.getFormattedText();
      if (var2.contains(
            S.d("IY5t77w30S+Yq4uQ0V+57kWtBLsmqKtGzLO2VRUnaOsxZfFftUuW294vTdcgp5eZteQV6HUsq+9CP2TvJaVe4+mPb+/SKPNeNohTi5DGNxNvZVKDUqwOMm4wv6w=", -1007923880)
         )
         || var2.contains(
            S.d(
               "o0+F2aBetmZTOGGyzrInh9RPdtjDjoOzo/per9E4RmIEp81SmgyA15KeFcYtk13yxdOF8uIqPL17wy1HCOQSh5lI8fkI2l0mx2Bxj2JYGS0cEplsHzQL4QM2ET4BJK8+F3w=",
               -1617529617
            )
         )) {
         this.waitingForStart = true;
      }
   }

   private void noteOwnBeds(Minecraft var1) {
      this.bedWhitelist.clear();
      int var2 = MathHelper.floor_double(var1.thePlayer.posX);
      int var3 = MathHelper.floor_double(var1.thePlayer.posY + var1.thePlayer.getEyeHeight());
      int var4 = MathHelper.floor_double(var1.thePlayer.posZ);

      for (int var5 = var2 - 25; var5 <= var2 + 25; var5++) {
         for (int var6 = var3 - 25; var6 <= var3 + 25; var6++) {
            for (int var7 = var4 - 25; var7 <= var4 + 25; var7++) {
               BlockPos var8 = new BlockPos(var5, var6, var7);
               if (var1.theWorld.getBlockState(var8).getBlock() instanceof BlockBed) {
                  this.bedWhitelist.add(var8);
               }
            }
         }
      }
   }

   private BlockPos findTarget(Minecraft var1) {
      EntityPlayerSP var2 = var1.thePlayer;
      final double var3 = var2.posX;
      final double var5 = var2.posY + var2.getEyeHeight();
      final double var7 = var2.posZ;
      ArrayList var9 = new ArrayList();
      int var10 = MathHelper.floor_double(var3);
      int var11 = MathHelper.floor_double(var5);
      int var12 = MathHelper.floor_double(var7);

      for (int var13 = var10 - 6; var13 <= var10 + 6; var13++) {
         for (int var14 = var11 - 6; var14 <= var11 + 6; var14++) {
            for (int var15 = var12 - 6; var15 <= var12 + 6; var15++) {
               BlockPos var16 = new BlockPos(var13, var14, var15);
               if ((!this.whitelist.getBoolean() || !this.bedWhitelist.contains(var16))
                  && (!var16.equals(this.failedPos) || System.currentTimeMillis() - this.failedAt >= 3000L)
                  && var1.theWorld.getBlockState(var16).getBlock() instanceof BlockBed
                  && var16.distanceSqToCenter(var3, var5, var7) < this.range.getDouble(4.5) * this.range.getDouble(4.5)) {
                  var9.add(var16);
               }
            }
         }
      }

      if (var9.isEmpty()) {
         return null;
      }

      Collections.sort(var9, new Comparator<BlockPos>() {
         public int compare(BlockPos var1, BlockPos var2x) {
            return Double.compare(var1.distanceSqToCenter(var3, var5, var7), var2x.distanceSqToCenter(var3, var5, var7));
         }
      });

      for (BlockPos var18 : var9) {
         if (this.surroundings.getBoolean()) {
            BlockPos var19 = this.guardingBlock(var1, var18);
            if (var19 != null) {
               if (this.toolCheck.getBoolean() && !hasProperTool(var2, var1.theWorld.getBlockState(var19).getBlock())) {
                  continue;
               }

               return var19;
            }
         }

         return var18;
      }

      return null;
   }

   private BlockPos guardingBlock(final Minecraft var1, BlockPos var2) {
      IBlockState var3 = var1.theWorld.getBlockState(var2);
      if (!(var3.getBlock() instanceof BlockBed)) {
         return null;
      }

      ArrayList var4 = new ArrayList();
      EnumPartType var5 = (EnumPartType)var3.getValue(BlockBed.PART);
      EnumFacing var6 = (EnumFacing)var3.getValue(BlockBed.FACING);

      for (BlockPos var8 : Arrays.asList(var2, var2.offset(var5 == EnumPartType.HEAD ? var6.getOpposite() : var6))) {
         for (EnumFacing var10 : Arrays.asList(EnumFacing.UP, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST)) {
            Block var11 = var1.theWorld.getBlockState(var8.offset(var10)).getBlock();
            if (replaceable(var11)) {
               return null;
            }

            if (!(var11 instanceof BlockBed)) {
               var4.add(var8.offset(var10));
            }
         }
      }

      if (var4.isEmpty()) {
         return null;
      }

      EntityPlayerSP var14 = var1.thePlayer;
      final double var15 = var14.posX;
      final double var16 = var14.posY + var14.getEyeHeight();
      final double var12 = var14.posZ;
      Collections.sort(var4, new Comparator<BlockPos>() {
         public int compare(BlockPos var1x, BlockPos var2x) {
            int var3x = Float.compare(Recovered_14.this.strength(var1, var2x), Recovered_14.this.strength(var1, var1x));
            return var3x != 0 ? var3x : Double.compare(var1x.distanceSqToCenter(var15, var16, var12), var2x.distanceSqToCenter(var15, var16, var12));
         }
      });
      return (BlockPos)var4.get(0);
   }

   private static boolean replaceable(Block var0) {
      return !var0.getMaterial().isReplaceable() ? false : !(var0 instanceof BlockSnow) || var0.getBlockBoundsMaxY() <= 0.125;
   }

   private static boolean hasProperTool(EntityPlayerSP var0, Block var1) {
      Material var2 = var1.getMaterial();
      if (var2 != Material.iron && var2 != Material.anvil && var2 != Material.rock) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.inventory.getStackInSlot(var3);
         if (var4 != null && var4.getItem() instanceof ItemPickaxe) {
            return true;
         }
      }

      return false;
   }

   private float strength(Minecraft var1, BlockPos var2) {
      IBlockState var3 = var1.theWorld.getBlockState(var2);
      return breakDelta(var1, var3, var2, toolSlot(var1.thePlayer, var3.getBlock()), var1.thePlayer.onGround);
   }

   private static float breakDelta(Minecraft var0, IBlockState var1, BlockPos var2, int var3, boolean var4) {
      Block var5 = var1.getBlock();
      float var6 = var5.getBlockHardness(var0.theWorld, var2);
      return var6 < 0.0F ? 0.0F : digSpeed(var0, var1, var3, var4) / var6 / (canHarvest(var0, var5, var3) ? 30.0F : 100.0F);
   }

   private static boolean canHarvest(Minecraft var0, Block var1, int var2) {
      if (var1.getMaterial().isToolNotRequired()) {
         return true;
      }

      ItemStack var3 = var0.thePlayer.inventory.getStackInSlot(var2);
      return var3 != null && var3.canHarvestBlock(var1);
   }

   private static float digSpeed(Minecraft var0, IBlockState var1, int var2, boolean var3) {
      EntityPlayerSP var4 = var0.thePlayer;
      ItemStack var5 = var4.inventory.getStackInSlot(var2);
      float var6 = var5 == null ? 1.0F : var5.getItem().getDigSpeed(var5, var1);
      if (var6 > 1.0F) {
         int var7 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, var5);
         if (var7 > 0) {
            var6 += var7 * var7 + 1;
         }
      }

      if (var4.isPotionActive(Potion.digSpeed)) {
         var6 *= 1.0F + (var4.getActivePotionEffect(Potion.digSpeed).getAmplifier() + 1) * 0.2F;
      }

      if (var4.isPotionActive(Potion.digSlowdown)) {
         switch (var4.getActivePotionEffect(Potion.digSlowdown).getAmplifier()) {
            case 0:
               var6 *= 0.3F;
               break;
            case 1:
               var6 *= 0.09F;
               break;
            case 2:
               var6 *= 0.0027F;
               break;
            default:
               var6 *= 8.1E-4F;
         }

         var6 *= n.fatigueSpeed(var4);
      }

      if (var4.isInsideOfMaterial(Material.water) && !EnchantmentHelper.getAquaAffinityModifier(var4)) {
         var6 /= 5.0F;
      }

      if (!var3) {
         var6 /= 5.0F;
      }

      return var6;
   }

   private static int toolSlot(EntityPlayerSP var0, Block var1) {
      int var2 = var0.inventory.currentItem;
      float var3 = toolEfficiency(var0.inventory.getStackInSlot(var2), var1);

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var0.inventory.getStackInSlot(var4);
         if (var5 != null) {
            float var6 = toolEfficiency(var5, var1);
            if (var6 > var3) {
               var2 = var4;
               var3 = var6;
            }
         }
      }

      return var2;
   }

   private static float toolEfficiency(ItemStack var0, Block var1) {
      if (var0 == null) {
         return 1.0F;
      }

      float var2 = !var0.canHarvestBlock(var1) && var0.getItem() instanceof ItemPickaxe ? 1.0F : var0.getStrVsBlock(var1);
      if (var0.getItem() instanceof ItemTool && var2 > 1.0F) {
         int var3 = EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private float progress(Minecraft var1) {
      BlockPos var2 = this.targetBed;
      if (var2 != null && var1.playerController != null) {
         return GameAccess.hittingBlock(var1.playerController) && var2.equals(GameAccess.currentBlock(var1.playerController))
            ? Math.min(1.0F, GameAccess.blockDamage(var1.playerController))
            : 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean withinReach(BlockPos var1, EntityPlayerSP var2) {
      double var3 = this.range.getDouble(4.5);
      return var1.distanceSqToCenter(var2.posX, var2.posY + var2.getEyeHeight(), var2.posZ) < var3 * var3;
   }

   private void restoreSlot(Minecraft var1) {
      if (this.savedSlot != -1) {
         if (var1.thePlayer != null && var1.thePlayer.inventory.currentItem == this.ourSlot) {
            var1.thePlayer.inventory.currentItem = this.savedSlot;
            syncHeldItem(var1);
         }

         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private static void syncHeldItem(Minecraft var0) {
      if (var0.thePlayer.inventory.currentItem != GameAccess.currentPlayerItem(var0.playerController)) {
         var0.thePlayer.stopUsingItem();
      }

      GameAccess.syncHeldItem(var0.playerController);
   }

   private void releaseDelay() {
      InboundPackets.Hold var1 = this.delayHold;
      this.delayHold = null;
      if (var1 != null) {
         var1.release();
      }
   }

   private static int themeColour(float var0) {
      Theme.refresh();
      int[] var1 = Theme.stops();
      return 0xFF000000 | Gradient.at(var1, Math.max(0.0F, Math.min(1.0F, var0))) & 16777215;
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent.Post var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      Recovered_14.Operation var3 = this.operation;
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.thePlayer != null
         && (this.targetBed != null || var3 != null)
         && this.showProgress.getBoolean()
         && !var2.gameSettings.showDebugInfo) {
         if (var3 != null) {
            float var6 = Math.min(1.0F, var3.reached);
            ProgressBar.draw(
               var1.resolution,
               S.d("g3AZc9vPkTBMKIOQZ0YiInybjEU=", -1594289843)
                  + (int)(var6 * 100.0F)
                  + S.d("1GM=", 2051010981)
                  + (var3.state == Recovered_14.MiningState.PAUSED ? S.d("btoHAfXhe4X6aPcwBbk=", -1044836886) : ""),
               var6
            );
         } else if (this.swapPos != null) {
            float var5 = Math.min(1.0F, this.swapProgress);
            ProgressBar.draw(var1.resolution, S.d("SgLSxGNuQF+j2vdQKC+Zfl1zDak=", -2068884465) + (int)(var5 * 100.0F) + S.d("Fb0=", -256324039), var5);
         } else {
            float var4 = this.progress(var2);
            ProgressBar.draw(var1.resolution, S.d("W9YR2RfzAPFcIUzEHzBXG0RVa9M=", 136608397) + (int)(var4 * 100.0F) + S.d("2wk=", 606226836), var4);
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      Recovered_14.Operation var3 = this.operation;
      BlockPos var4 = var3 != null ? var3.pos : this.targetBed;
      if (this.enabled.getBoolean() && var4 != null && var2.theWorld != null && !var2.theWorld.isAirBlock(var4)) {
         if (this.showTarget.getBoolean()) {
            boolean var5 = var3 != null ? var3.bed : this.isBed;
            boolean var6 = var3 != null || this.engaged || this.swapPos != null;
            int var7 = var6 ? -53200 : themeColour(var3 != null ? var3.withTool() : this.progress(var2));
            float var8 = (var7 >> 16 & 0xFF) / 255.0F;
            float var9 = (var7 >> 8 & 0xFF) / 255.0F;
            float var10 = (var7 & 0xFF) / 255.0F;
            double var11 = var5 ? 0.5625 : 1.0;
            double var13 = var2.getRenderManager().viewerPosX;
            double var15 = var2.getRenderManager().viewerPosY;
            double var17 = var2.getRenderManager().viewerPosZ;
            AxisAlignedBB var19 = new AxisAlignedBB(
               var4.getX() - var13, var4.getY() - var15, var4.getZ() - var17, var4.getX() + 1 - var13, var4.getY() + var11 - var15, var4.getZ() + 1 - var17
            );
            GlStateManager.pushMatrix();
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.disableDepth();
            GlStateManager.depthMask(false);
            GlStateManager.disableCull();
            GlStateManager.color(var8, var9, var10, 0.25F);
            Tessellator var20 = Tessellator.getInstance();
            WorldRenderer var21 = var20.getWorldRenderer();
            var21.begin(7, DefaultVertexFormats.POSITION);
            double[][] var22 = new double[][]{
               {var19.minX, var19.minY, var19.minZ, var19.maxX, var19.minY, var19.minZ, var19.maxX, var19.minY, var19.maxZ, var19.minX, var19.minY, var19.maxZ},
               {var19.minX, var19.maxY, var19.minZ, var19.minX, var19.maxY, var19.maxZ, var19.maxX, var19.maxY, var19.maxZ, var19.maxX, var19.maxY, var19.minZ},
               {var19.minX, var19.minY, var19.minZ, var19.minX, var19.maxY, var19.minZ, var19.maxX, var19.maxY, var19.minZ, var19.maxX, var19.minY, var19.minZ},
               {var19.minX, var19.minY, var19.maxZ, var19.maxX, var19.minY, var19.maxZ, var19.maxX, var19.maxY, var19.maxZ, var19.minX, var19.maxY, var19.maxZ},
               {var19.minX, var19.minY, var19.minZ, var19.minX, var19.minY, var19.maxZ, var19.minX, var19.maxY, var19.maxZ, var19.minX, var19.maxY, var19.minZ},
               {var19.maxX, var19.minY, var19.minZ, var19.maxX, var19.maxY, var19.minZ, var19.maxX, var19.maxY, var19.maxZ, var19.maxX, var19.minY, var19.maxZ}
            };

            for (double[] var26 : var22) {
               for (byte var27 = 0; var27 < 12; var27 += 3) {
                  var21.pos(var26[var27], var26[var27 + 1], var26[var27 + 2]).endVertex();
               }
            }

            var20.draw();
            GlStateManager.color(var8, var9, var10, 0.9F);
            GL11.glLineWidth(1.5F);
            RenderGlobal.drawSelectionBoundingBox(var19);
            GL11.glLineWidth(1.0F);
            GlStateManager.enableCull();
            GlStateManager.depthMask(true);
            GlStateManager.enableDepth();
            GlStateManager.disableBlend();
            GlStateManager.enableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
         }
      }
   }

   public enum MiningState {
      IDLE,
      MINING,
      PAUSED,
      COMPLETED,
      INVALIDATED;
   }

   private static final class Operation {
      final BlockPos pos;
      final World world;
      final int dimension;
      final Block block;
      final Item tool;
      final int toolSlot;
      final boolean bed;
      int elapsed;
      float toolRate;
      float reached;
      int overdue;
      Recovered_14.MiningState state = Recovered_14.MiningState.MINING;

      Operation(BlockPos var1, World var2, int var3, Block var4, Item var5, int var6, boolean var7) {
         this.pos = var1;
         this.world = var2;
         this.dimension = var3;
         this.block = var4;
         this.tool = var5;
         this.toolSlot = var6;
         this.bed = var7;
      }

      float withTool() {
         return Math.min(1.0F, this.toolRate * (this.elapsed + 1));
      }
   }
}
