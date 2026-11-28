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

public final class Recovered_10 {
   public static final String CAT = S.d("MpvmCX3Wi188Phv4p4EJ/w==", 2038731364);
   private static final String NAME = S.d("6H67Y7ToOWVPdu8+TReY3ZX5", 21250358);
   public static final String NONE = S.d("4DSBz2YU+jw=", -1685467841);
   public static final String CANCEL = S.d("hjnBLpmXPrLoyyxZ", -1894864297);
   public static final String DELAY = S.d("Y8Z9ek0UUYMuqg==", -1255308814);
   public static final String SILENT = S.d("sGTO6FE2WMUgJHMc", 1864753129);
   public static final String LEGIT = S.d("zvv0x7/L/26rzg==", -940872643);
   public static final String SWAP = S.d("bt9OvMAbbwk=", -651159160);
   public static final String BLUETOOTH = S.d("cTLX+jjGXNk4osB/vJYuNSD2", -695156900);
   private static Recovered_10 instance;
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
   private Recovered_10.Operation operation;
   private Recovered_10.MiningState lastState = Recovered_10.MiningState.IDLE;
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

   public Recovered_10(Configuration var1) {
      instance = this;
      Claims.register(this, 1000, new Claims.Holder() {
         @Override
         public boolean holds(Claims.Resource var1) {
            return var1 != Claims.Resource.CLICKS && Recovered_10.this.enabled.getBoolean() && Recovered_10.this.targetBed != null;
         }
      });
      this.enabled = var1.get(
         S.d("PAsZo5SfYuYCUF/iJF/SgQ==", -1768028145),
         S.d("BtuM2e55VFFntE7rB/s=", -856807720),
         false,
         S.d("D3RghC1sGnNhHXLuPRPGu7xFkPymkAz4kU5DSmC3KPyZgtUwkjDxTFmMMpNywOcDVQARNpzwUpOgldhSZeOxe3o9HZUsH3upKw5G+b31zVyGxHvPEPU=", 422049887)
      );
      var1.getCategory(S.d("/Y6WqImiN1VfcBmhe4o09g==", -80606309)).remove(S.d("gzu/TlEh1TkESxuB8gy8TLppC5tfA2Or", -759306961));
      this.range = var1.get(
         S.d("uEkDfqkZEwZQB8KKKDOIlg==", -2133068919),
         S.d("ogRQT0AtNJ5DUw==", 828350068),
         4.5,
         S.d("Zlz8Escf84xPJu3DcacHf4hrhLeOb7H0wYE0mUEow5mnTq0XOTZ17+u5E/qZFw4lZTZitQ==", 772529204),
         3.0,
         6.0
      );
      Property var2 = var1.getCategory(S.d("t1d4xJikQ71/73C3D6mEqA==", 2129326951)).get(S.d("yr/13I5pO7YwZw==", -3429505));
      double var3 = 1.0;
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         var3 = 1.0 / (1.0 - 0.3 * var2.getInt(0) / 100.0);
         var1.getCategory(S.d("FWeJ0tpBr2EQCZNQs9MQqQ==", -1343390699)).remove(S.d("+AB+AIOgX4Geow==", -1554766540));
      }

      this.speed = var1.get(
         S.d("pK+HEjtQWWjgFc9iJHRGuw==", -848557267),
         S.d("wgdW7zT/SFcKbA==", 731494120),
         1.0,
         S.d("oDiXLQG9pQ60TKOSHYVCAd2mrTqyz9Pq8k62+qmvSGCgIIOTwkG4DV7R9WnGdA==", -1352771281),
         1.0,
         3.0
      );
      if (var2 != null && var2.getType() == Property.Type.INTEGER) {
         this.speed.set(Math.round(var3 * 100.0) / 100.0);
      }

      this.ignoreVelocity = var1.get(
         S.d("7Xp3TdGVesqMdRfMHiMFZA==", 311351336),
         S.d("2+MPUqHwJj8uY+Dt6FrOHFzpJUN+6u9M/UjhJCgZ", -1816919454),
         S.d("Vc/a81BtHtM=", 545996859),
         S.d(
            "QfSEafySjwLSamQ+ZZ+zfJH2vN7IwdXfOYHHutknC91Zq1650Ur7xaSg05Hi0yqOhqbKXi86/myvVzKLJjV+iyKnGdpvupAGGQe+xyC7KYImMVPqNLsu+ciu6E8Y3NeCnza1rK/oybKZ2Jps9/uaTpP/UZIbh4kprjQQhiYhf6UHTOr5R7W3o5+I9y8CsFaXySZXiMYjDAZMtsfktxlzJnzm76SE2DnWZq4LYsSc20yKTNTdVwbF3eU0mU5Wzx6NEeFbAJIlw/P199p3O6nfTHtwaME5J7Hu93Q3mdqUHoE5Eo7+KQGdK5tH5211QhdT",
            -431467717
         ),
         new String[]{S.d("KbpMcdk2UYI=", 84314110), S.d("2gKOi8s7wSie2z0r", 1295592223), S.d("Qod4G3r1AcfURA==", -610056787)}
      );
      this.surroundings = var1.get(
         S.d("FJbsdVYIGxG21z3/r7ZBYg==", -1776188511),
         S.d("BundSR2NV1fyJFpKKhaYKz2lgC8n/WW3", 2094995858),
         true,
         S.d("kSLjaxFQpjdtyTj5mlWfgD4UaWrhGGcGFqEqo+ME3Oa4Jbcdee0vKhT7Dur9xOg2jT4QU+o5t+3PJaA5YUcZrZxj7ZGE1MN90D2C79oid1oAzg==", 696220339)
      );
      this.toolCheck = var1.get(
         S.d("DavpVDFsGW6Ds9BLvQEfCQ==", -1011692054),
         S.d("kjvxWNOHIkyxr/tL3GUlZaPe51E=", 611330139),
         true,
         S.d(
            "tGFbS5xGJuhwq9uvYpp6oU8Enng2RL3j4deQSDncJtGEA8G5ocoeGogxahS9mmAVLaowYqZ4cXSeP8nV1/CbQHMlhSTXtYVX74v/N02HXABvWj/cwQ+6UITTOkZcv8xdzJibG7OehzY=",
            575302024
         )
      );
      this.whitelist = var1.get(
         S.d("b/88iZlYHPp1KNc0QBDiTg==", 1341103340),
         S.d("QTV9m3T/helwGEnumcopQi0B", -2115292159),
         true,
         S.d("tcyAxVJFDeaDhljAeqSUSZppUWHWsFj/NJqS2FHoSJ3xz9uzU0nmm60zukmqLojLDpEnhg==", 1581396697)
      );
      var1.getCategory(S.d("XB+88K5wu8vKyM8xHXXoEw==", -637469861)).remove(S.d("Qalje7/YD8p1nw==", 485848981));
      this.blockZapper = var1.get(
         S.d("QEk73igz1+AyUfn4Q0/iLg==", 666156703),
         S.d("+q3HSzsxT0OfasG8ylkBeYcLsIac+2bI", -598449884),
         false,
         S.d("kx/f1qWE2J+9g5pLGWirh6cRB4iEEdZ703Wj3kRkxs2eAFLe0s7RSUHg4sc9lrLWnl9nNyTGJpQxZWJqyYq7f4xtHkusAXLFVooI8ttE5Doftw==", -273807946)
      );
      this.moveFix = var1.get(
         S.d("BUdS3MROUFjXwAEsKF3+gQ==", 2055529024),
         S.d("mNhBj1bsXbk8ljgjQGznqA==", 2096821887),
         S.d("nmfQ9V3myHRTaF9G", 976176454),
         S.d(
            "jWJhvKb7rmjclI+MnhakimiIA+BCRGilqEtV76Ol+ZcY8ua2JtBSLhigOsr3NFnZNoGFFDEVZ2jy6NaijQ22WfS2N9JJrGZ66tVYDQifqyRudo2HqkuYHR9whiIJ2MqIFsyqwc/T5aJh9tLM+aKEQ7Kzh4fNVGd4VO3oEuTRw/jRppkhTK8QkXbBkXqTykhYybI2aXCm4i3t3e1TQL311LVPR0N8OSq8XvSff4fLZZHE3XQ4Emr6gyfP",
            706703362
         ),
         new String[]{S.d("DYyRDieqIIU=", -1295280571), S.d("fhGBbTLxqffI+ju+", 1329819680)}
      );
      Property var5 = var1.getCategory(S.d("cdW4+KevJ0T9F5yIxA0NNg==", 1174593256)).get(S.d("dMz+Okr8J1z1/J6NRgxvHM3TtaAf3g==", 1392481600));
      Property var6 = var1.getCategory(S.d("nfJK9s/0yL8pOQIoCUFmng==", -1832674550)).get(S.d("enjnZaNiT0gblgpCTvb0j0luLUmwmiNhwVE=", 2113600697));
      boolean var7 = var5 == null || var5.getType() != Property.Type.STRING || !S.d("OLadsq2cyNI=", 1349495611).equals(var5.getString());
      boolean var8 = var6 == null || var6.getType() != Property.Type.STRING || !S.d("d/ERZw2BQz8=", 837279768).equals(var6.getString());
      if (var5 != null && var5.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("aua9Azq/1hmpci25tTGvdQ==", 1137291908)).remove(S.d("CuhC+0NxwDFB3K3ILMUNZSb/4TKpoA==", 1185969770));
      }

      if (var6 != null && var6.getType() == Property.Type.STRING) {
         var1.getCategory(S.d("tOKVIoHZXMaVjUhpRk27gw==", -856273125)).remove(S.d("cbqCgP5ovslrraEw2naNaixBa1SwhGKaxGQ=", 1073255472));
      }

      this.showTarget = var1.get(
         S.d("f7B4LIPTIVvRwIhAN+sqNw==", -1819309572),
         S.d("O7yXQe2L71wS19xFUm7+J63QDng/Kg==", 1806932915),
         var7,
         S.d("azu4ONTvi/bmKREWwBAiEtLAOToI/6rMwx6j51anbXcYCdbfFIS3hg8aNKAWELzpeqE12Cyi9+Z3yXvBOtjV/g==", 1672822642)
      );
      this.showProgress = var1.get(
         S.d("WiNh7DCeOtqRt9QGOfQD3g==", -1894557503),
         S.d("X1l0ntEiih06k+unAc2Z8wmH7NWzfazUUcI=", 419017494),
         var8,
         S.d("pxGLzjoOMb8zWetL2UUI90ZNKTZH/fau3tRYrTCyAIJdWcHfseiSNaClxibE3nDpMFVnC7icoJelAP0r/5Duc3l/gVsQAA==", 1543613993)
      );
      Property var9 = var1.getCategory(S.d("R4VgKtFujgfOxR/57Osi2A==", -307360806)).get(S.d("mSnR3xL2Yv774SBjlSPBPkWC0++NYkKAegLOkA==", 2073778280));
      boolean var10 = var9 != null && var9.getType() == Property.Type.BOOLEAN && var9.getBoolean();
      if (var9 != null && var9.getType() == Property.Type.BOOLEAN) {
         var1.getCategory(S.d("TyQk53SUnBEJ2jsDP1h2zQ==", -1359632114)).remove(S.d("eTXF80R2PEQK9LrFYLoOxl1b0yZd8Uxjd9Op5g==", -1680816026));
      }

      Property var11 = var1.getCategory(S.d("oFAJblJDamphDlbbRAh19g==", -62771322)).get(S.d("to7olapqS/I=", -898168263));
      if (var11 != null
         && var11.getType() == Property.Type.STRING
         && !S.d("34nlDuCXd6FmVg==", -1940625851).equals(var11.getString())
         && !S.d("xHNveME9elU=", -1666834623).equals(var11.getString())) {
         if (S.d("bULezm0jZDDpPx1ntq952JAU", 221351009).equals(var11.getString())) {
            var10 = true;
         }

         var11.set(S.d("sKhXUT07GrcmLA==", 742193178));
      }

      this.mode = var1.get(
         S.d("wnp0I2WX5XvT5XIiU4W5vQ==", 91901436),
         S.d("brcMuhzOQi8=", -1175281090),
         S.d("/I/xCAy7FvPwFw==", 1415771255),
         S.d(
            "GK6RvWkZuh/xNG7jpec6dphaHPObHpA67rMJ/wvwBHU/51eujeUZC5DxhQdUM6KsePqKVIQxJN4GPwUvmoFwCF1nadp8sO0K1gMTEKAKY+VAhpPad8PPoZiBpATQH1yMvP3dilUkMG3ZB5DjXEdu0Fs0ltg01jZ5nvh6Nk9HgY0Qt0pF4OX0zKzPi9CnGemmq98vTVEMPUZsoTu58230INwplLGD2ltqay6b1q390MRSxSi3aXUSDp+boYXM8lmhKsm0EzepkZt9DO4HW/SEQMA1+cTZ4zaT",
            -1288300979
         ),
         new String[]{S.d("k1rHSi5YZFr5Ng==", -92443042), S.d("1Z92yFCgUhE=", -1628131512)}
      );
      this.bluetoothNuke = var1.get(
         S.d("5GIjBpEOQZ4uDEJQ+X0K2g==", -1503566444),
         S.d("45tH0AnRdeU9xtcQkA6W3r610OjzR3jH+/cdlw==", 1635090510),
         var10,
         S.d(
            "3MfeX5gWOCcM4yqJ0C43xqAXkUB5QFAKTIfiTYNYpLvK3QCyLDspRKjXXURCKzEgPBDH3N1+TtdUl0bNIBMdUm18pfMFWPmNoAeMcXXKvFhuI8c5HLrSi8MnErFvtssWOkOkkWw+opRtbMc7MdLHAVd2hEb3I7J1RZGg8xa/ILBtCthLrVWCiKXJBNhhSw==",
            -1772659005
         )
      );
      InboundPackets.watch(new InboundPackets.Watcher() {
         @Override
         public void seen(Packet<?> var1) {
            if (var1 instanceof S08PacketPlayerPosLook && Recovered_10.this.waitingForStart) {
               Recovered_10.this.waitingForStart = false;
               Recovered_10.this.whitelistIn = 20;
            }
         }
      });
      InboundPackets.filter(
         new InboundPackets.Filter() {
            @Override
            public boolean drop(Packet<?> var1) {
               Minecraft var2x = Minecraft.func_71410_x();
               return Recovered_10.this.enabled.getBoolean()
                  && Recovered_10.this.targetBed != null
                  && S.d("jaZOpNGtV5HPyNxS", -777209352).equals(Recovered_10.this.ignoreVelocity.getString())
                  && var1 instanceof S12PacketEntityVelocity
                  && var2x.field_71439_g != null
                  && ((S12PacketEntityVelocity)var1).func_149412_c() == var2x.field_71439_g.func_145782_y()
                  && ((S12PacketEntityVelocity)var1).func_149410_e() > 0;
            }
         }
      );
      InboundPackets.watch(
         new InboundPackets.Watcher() {
            @Override
            public void seen(Packet<?> var1) {
               Minecraft var2 = Minecraft.func_71410_x();
               if (Recovered_10.this.enabled.getBoolean()
                  && Recovered_10.this.targetBed != null
                  && S.d("kDEoJ9NzVdvILg==", -794183179).equals(Recovered_10.this.ignoreVelocity.getString())
                  && Recovered_10.this.delayHold == null
                  && var2.field_71439_g != null) {
                  boolean var3 = var1 instanceof S12PacketEntityVelocity
                        && ((S12PacketEntityVelocity)var1).func_149412_c() == var2.field_71439_g.func_145782_y()
                        && ((S12PacketEntityVelocity)var1).func_149410_e() > 0
                     || var1 instanceof S27PacketExplosion
                        && (
                           ((S27PacketExplosion)var1).func_149149_c() != 0.0F
                              || ((S27PacketExplosion)var1).func_149144_d() != 0.0F
                              || ((S27PacketExplosion)var1).func_149147_e() != 0.0F
                        );
                  if (var3) {
                     Recovered_10.this.delayHold = InboundPackets.hold(S.d("9gcdpixC6DAb5JLcd5z71mDD", 1372787063), new InboundPackets.Rule() {
                        @Override
                        public boolean matches(Packet<?> var1) {
                           if (var1 instanceof S00PacketKeepAlive) {
                              return false;
                           }

                           if (!(var1 instanceof S19PacketEntityStatus)) {
                              return true;
                           }

                           Minecraft var2x = Minecraft.func_71410_x();
                           S19PacketEntityStatus var3x = (S19PacketEntityStatus)var1;
                           return var2x.field_71441_e != null && var3x.func_149161_a(var2x.field_71441_e) == var2x.field_71439_g && var3x.func_149160_c() == 2;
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
      return !this.isBluetooth() && S.d("V9IT0d5y+6Y=", 1532284317).equals(this.mode.getString());
   }

   public static String bluetoothState() {
      Recovered_10 var0 = instance;
      if (var0 == null) {
         return S.d("BHWh/Lc3RJY=", -74966);
      }

      Recovered_10.Operation var1 = var0.operation;
      return (
            var1 == null
               ? S.d("9maqq3EDxZk=", 1743695582)
               : var1.state
                  + S.d("hu8=", 1382039090)
                  + var1.pos
                  + S.d("yGE=", 2027856905)
                  + Math.round(var1.withTool() * 100.0F)
                  + S.d("MS9puuaD1AA=", 53992055)
                  + var1.elapsed
         )
         + S.d("llRN4GCTChg07WWk2dQJ8Q==", 745569119)
         + var0.lastState
         + S.d("A+g=", -258173400)
         + var0.lastReason
         + S.d("pD8=", -1927897514);
   }

   private void startOperation(Minecraft var1, BlockPos var2, EnumFacing var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      IBlockState var5 = var1.field_71441_e.func_180495_p(var2);
      int var6 = toolSlot(var4, var5.func_177230_c());
      ItemStack var7 = var4.field_71071_by.func_70301_a(var6);
      boolean var8 = S.d("KoTOwNZWulI=", -2055136025).equals(this.mode.getString());
      int var9 = var4.field_71071_by.field_70461_c;
      if (var8 && var6 >= 0 && var6 <= 8 && var9 != var6) {
         var4.field_71071_by.field_70461_c = var6;
      }

      syncHeldItem(var1);
      var1.func_147114_u().func_147297_a(new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, var2, var3));
      var4.func_71038_i();
      var1.func_147114_u().func_147297_a(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, var2, var3));
      if (var8 && var4.field_71071_by.field_70461_c != var9) {
         var4.field_71071_by.field_70461_c = var9;
         syncHeldItem(var1);
      }

      Recovered_10.Operation var10 = new Recovered_10.Operation(
         var2,
         var1.field_71441_e,
         var4.field_71093_bK,
         var5.func_177230_c(),
         var7 == null ? null : var7.func_77973_b(),
         var6,
         var5.func_177230_c() instanceof BlockBed
      );
      var10.toolRate = breakDelta(var1, var5, var2, var6, var4.field_70122_E);
      var10.reached = !var8 && var4.field_71071_by.field_70461_c != var6 ? 0.0F : var10.toolRate;
      this.operation = var10;
      this.lastState = Recovered_10.MiningState.MINING;
      this.lastReason = S.d("xbEEUL2JHKORcRV+npY=", 1945928802);
      this.engaged = false;
      this.targetBed = null;
      if (var8) {
         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private boolean tickOperation(Minecraft var1) {
      Recovered_10.Operation var2 = this.operation;
      if (var2 == null) {
         return false;
      }

      EntityPlayerSP var3 = var1.field_71439_g;
      boolean var4 = var3.func_175149_v() || var3.field_71075_bZ.field_75101_c && !var3.field_71075_bZ.field_75098_d;
      if (!this.enabled.getBoolean() || !this.isBluetooth() || !var3.func_70089_S() || var4) {
         this.endOperation(
            var1,
            Recovered_10.MiningState.INVALIDATED,
            var3.func_70089_S() && !var4 ? S.d("s80EG5Y9InkNp7S9gi1nyI57pgh0mIQZ", 398468503) : S.d("kPw2XuIWq2w=", -931138046)
         );
         return false;
      }

      if (var1.field_71441_e != var2.world || var3.field_71093_bK != var2.dimension) {
         this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("Hwho3Dz1kClTpbNqaSZkJnCohdEQ+tDKt6o=", -1705313098));
         return false;
      }

      if (!var1.field_71441_e.func_175667_e(var2.pos)) {
         this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("0itVE8/SDYmW2OQJt+sbcl37TIGYi+88hBabCk/Ldvu6ZA8F6BxCBtvP+o6fMA==", -1235761282));
         return false;
      }

      Block var5 = var1.field_71441_e.func_180495_p(var2.pos).func_177230_c();
      if (var5.func_149688_o() == Material.field_151579_a) {
         boolean var11 = var2.reached >= 0.7F;
         this.endOperation(
            var1,
            var11 ? Recovered_10.MiningState.COMPLETED : Recovered_10.MiningState.INVALIDATED,
            var11 ? S.d("GzsS+uMVERx7OljB", 2036586545) : S.d("bD+bV/7zPG0=", -1569844686)
         );
         if (var2.bed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         return false;
      } else {
         if (var5 != var2.block) {
            this.endOperation(var1, Recovered_10.MiningState.INVALIDATED, S.d("Lbs6qdi5mf5JcYR90lQ=", -459503655));
            return false;
         }

         var2.elapsed++;
         if (S.d("861ZhLYo3lw=", 1344963683).equals(this.mode.getString())) {
            var2.state = Recovered_10.MiningState.MINING;
            float var6 = var2.toolRate * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var6);
            if (var6 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_10.MiningState.INVALIDATED, S.d("cvgo6JGHx6LqiPv+vbPrdnp5OmMXNVPG/4Jp7+yJLOV687qFmzWIkKBjLtcHS+Brogcdz+hzy3E=", 2114809317)
               );
               return false;
            }
         } else {
            ItemStack var10 = var3.func_70694_bm();
            boolean var7 = (var10 == null ? null : var10.func_77973_b()) == var2.tool;
            float var8 = var5.func_180647_a(var3, var1.field_71441_e, var2.pos);
            if (var7) {
               var2.toolRate = var8;
            }

            var2.state = var7 ? Recovered_10.MiningState.MINING : Recovered_10.MiningState.PAUSED;
            float var9 = var8 * (var2.elapsed + 1);
            var2.reached = Math.max(var2.reached, var9);
            if (var7 && var9 >= 1.0F && ++var2.overdue > 20) {
               this.failedPos = var2.pos;
               this.failedAt = System.currentTimeMillis();
               this.endOperation(
                  var1, Recovered_10.MiningState.INVALIDATED, S.d("xKCOh8RDPRK2NYTulrKpka7JcJMqUoMC/uUUewCSuIfTCtUAPDByRvnikUIqg22kokCSKY9R/tM=", -562597146)
               );
               return false;
            }
         }

         var1.field_71441_e.func_175715_c(var3.func_145782_y(), var2.pos, (int)(var2.withTool() * 10.0F) - 1);
         return true;
      }
   }

   private void endOperation(Minecraft var1, Recovered_10.MiningState var2, String var3) {
      Recovered_10.Operation var4 = this.operation;
      this.operation = null;
      this.lastState = var2;
      this.lastReason = var3;
      if (var4 != null) {
         if (var1.field_71441_e != null && var1.field_71439_g != null) {
            var1.field_71441_e.func_175715_c(var1.field_71439_g.func_145782_y(), var4.pos, -1);
            if (var1.field_71439_g.field_71071_by.field_70461_c != var4.toolSlot) {
               this.savedSlot = -1;
            }
         }
      }
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      if (this.operation != null) {
         this.operation = null;
         this.lastState = Recovered_10.MiningState.INVALIDATED;
         this.lastReason = S.d("svoBXwU8o4ZxCpv/isa5NQ8T3jIkNUn1Z8k=", 329407774);
      }

      this.swapPos = null;
   }

   private void tickSwap(Minecraft var1, BlockPos var2, EnumFacing var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      IBlockState var5 = var1.field_71441_e.func_180495_p(var2);
      int var6 = toolSlot(var4, var5.func_177230_c());
      this.ourSlot = var6;
      if (!var2.equals(this.swapPos)) {
         this.swapPos = var2;
         this.swapFace = var3;
         this.swapProgress = 0.0F;
         this.swapWithTool(var1, var6, new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, var2, var3));
      }

      this.swapProgress = this.swapProgress + breakDelta(var1, var5, var2, var6, var4.field_70122_E) * times(var4);
      var1.field_71452_i.func_180532_a(var2, var3);
      if (this.swapProgress >= 1.0F) {
         this.swapWithTool(var1, var6, new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, var2, var3));
         Block var7 = var5.func_177230_c();
         if (var7.func_149688_o() != Material.field_151579_a) {
            var1.field_71441_e.func_175718_b(2001, var2, Block.func_176210_f(var5));
            var1.field_71441_e.func_175698_g(var2);
         }

         if (var7 instanceof BlockBed) {
            this.lastBedBrokenAt = System.currentTimeMillis();
         }

         this.swapPos = null;
         this.targetBed = null;
      }
   }

   private void swapWithTool(Minecraft var1, int var2, Packet<?> var3) {
      EntityPlayerSP var4 = var1.field_71439_g;
      int var5 = var4.field_71071_by.field_70461_c;
      if (var2 >= 0 && var2 <= 8 && var5 != var2) {
         var4.field_71071_by.field_70461_c = var2;
         syncHeldItem(var1);
      }

      var4.func_71038_i();
      var1.func_147114_u().func_147297_a(var3);
      if (var4.field_71071_by.field_70461_c != var5) {
         var4.field_71071_by.field_70461_c = var5;
         syncHeldItem(var1);
      }
   }

   private boolean ownsRotation() {
      if (!this.enabled.getBoolean()) {
         return false;
      }

      Minecraft var1 = Minecraft.func_71410_x();
      return this.engaged || var1.field_71439_g != null && this.aimedTick == var1.field_71439_g.field_70173_aa;
   }

   public static boolean blocksLeftClick() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.ownsRotation();
   }

   public static boolean blocksRightClick() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.ownsRotation() && !var0.heldUse;
   }

   public static boolean isDigging() {
      Recovered_10 var0 = instance;
      return var0 != null && var0.engaged && !var0.heldUse;
   }

   public static float times(EntityPlayerSP var0) {
      Recovered_10 var1 = instance;
      return var1 != null && !Recovered_14.decidesSpeed(var0) ? (float)var1.speed.getDouble(1.0) : Recovered_14.fatigueSpeed(var0);
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         Minecraft var2 = Minecraft.func_71410_x();
         if (var2.field_71439_g != null && var2.field_71441_e != null) {
            if (this.whitelistIn > 0 && --this.whitelistIn == 0) {
               this.noteOwnBeds(var2);
            }

            if (!this.tickOperation(var2)) {
               EntityPlayerSP var3 = var2.field_71439_g;
               if (this.enabled.getBoolean()
                  && !var3.field_70128_L
                  && var3.field_71075_bZ.field_75099_e
                  && !var3.field_71075_bZ.field_75098_d
                  && var2.field_71462_r == null) {
                  if (this.targetBed != null && (var2.field_71441_e.func_175623_d(this.targetBed) || !this.withinReach(this.targetBed, var3))) {
                     if (this.isBed && var2.field_71441_e.func_175623_d(this.targetBed)) {
                        this.lastBedBrokenAt = System.currentTimeMillis();
                     }

                     this.targetBed = null;
                  }

                  if (this.targetBed != null && !this.isBed) {
                     BlockPos var4 = this.findTarget(var2);
                     if (var4 != null && var2.field_71441_e.func_180495_p(var4).func_177230_c() instanceof BlockBed) {
                        this.targetBed = null;
                     }
                  }

                  if (this.targetBed == null && System.currentTimeMillis() - this.lastBedBrokenAt >= 500L) {
                     this.targetBed = this.findTarget(var2);
                     this.isBed = this.targetBed != null && var2.field_71441_e.func_180495_p(this.targetBed).func_177230_c() instanceof BlockBed;
                  }

                  if (this.targetBed == null) {
                     this.stop(var2);
                     this.releaseDelay();
                  } else {
                     int var7 = this.blockZapper.getBoolean() ? zapperSlot(var3) : -1;
                     int var5 = var7 >= 0 ? var7 : toolSlot(var3, var2.field_71441_e.func_180495_p(this.targetBed).func_177230_c());
                     this.ourSlot = var5;
                     if (!S.d("INv6LP5d9ho=", -2966226).equals(this.mode.getString()) || var7 >= 0) {
                        boolean var6 = this.savedSlot == -1;
                        if (var6) {
                           this.savedSlot = var3.field_71071_by.field_70461_c;
                        }

                        if (!this.isBluetooth() || var6) {
                           var3.field_71071_by.field_70461_c = var5;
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
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g && this.enabled.getBoolean() && this.targetBed != null) {
         EntityPlayerSP var3 = var2.field_71439_g;
         if (this.isSwap() && this.swapPos != null && this.swapPos.equals(this.targetBed)) {
            IBlockState var4 = var2.field_71441_e.func_180495_p(this.targetBed);
            float var5 = breakDelta(var2, var4, this.targetBed, toolSlot(var3, var4.func_177230_c()), var3.field_70122_E) * times(var3);
            if (var5 <= 0.0F || 1.0F - this.swapProgress > var5 * 4.0F) {
               return;
            }
         }

         Vec3 var15 = var3.func_174824_e(1.0F);
         Vec3 var16 = nearestPoint(targetBox(var2, this.targetBed), var15);
         double var6 = var16.field_72450_a - var15.field_72450_a;
         double var8 = var16.field_72448_b - var15.field_72448_b;
         double var10 = var16.field_72449_c - var15.field_72449_c;
         float var12 = RotationManager.get().getSentYaw();
         float var13 = var12 + MathHelper.func_76142_g((float)Math.toDegrees(Math.atan2(var10, var6)) - 90.0F - var12);
         float var14 = MathHelper.func_76131_a((float)(-Math.toDegrees(Math.atan2(var8, Math.sqrt(var6 * var6 + var10 * var10)))), -90.0F, 90.0F);
         if (RotationManager.get().aim(this, 1000, var13, var14, S.d("zuYQvWcc02dWYWgz", -1349806423).equals(this.moveFix.getString()))) {
            this.aimedTick = var3.field_70173_aa;
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      Recovered_10 var1 = instance;
      if (var1 != null) {
         var1.engaged = false;
         EntityPlayerSP var2 = var0.field_71439_g;
         BlockPos var3 = var1.targetBed;
         MovingObjectPosition var4 = null;
         if (var1.enabled.getBoolean()
            && var3 != null
            && var2 != null
            && var0.field_71441_e != null
            && var0.field_71462_r == null
            && RotationManager.get().sentBy(var1)) {
            Vec3 var5 = var2.func_174824_e(1.0F);
            Vec3 var6 = var5.func_178787_e(look(RotationManager.get().getSentYaw(), RotationManager.get().getSentPitch(), var1.range.getDouble(4.5)));
            MovingObjectPosition var7 = targetBox(var0, var3).func_72327_a(var5, var6);
            if (var7 != null) {
               var4 = new MovingObjectPosition(var7.field_72307_f, var7.field_178784_b, var3);
            }
         }

         boolean var8 = var2 != null && var1.blockZapper.getBoolean() && isZapper(var2.func_70694_bm());
         if (var1.isSwap()
            && !var8
            && var1.enabled.getBoolean()
            && var2 != null
            && var0.field_71441_e != null
            && var0.field_71462_r == null
            && var3 != null
            && var3.equals(var1.swapPos)) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var1.swapFace);
         } else if (var4 == null) {
            var1.letGoKeys(var0);
         } else if (var1.isBluetooth() && !var8) {
            var1.letGoKeys(var0);
            if (var1.operation == null) {
               var1.startOperation(var0, var3, var4.field_178784_b);
            }
         } else if (var1.isSwap() && !var8) {
            var1.letGoKeys(var0);
            var1.tickSwap(var0, var3, var4.field_178784_b);
         } else {
            var1.engaged = true;
            var0.field_71476_x = var4;
            var0.field_147125_j = null;
            boolean var9 = var1.blockZapper.getBoolean() && isZapper(var2.func_70694_bm());
            KeyBinding.func_74510_a(var0.field_71474_y.field_74312_F.func_151463_i(), !var9);
            KeyBinding.func_74510_a(var0.field_71474_y.field_74313_G.func_151463_i(), var9);
            var1.heldAttack = !var9;
            var1.heldUse = var9;
         }
      }
   }

   private void letGoKeys(Minecraft var1) {
      if (this.heldAttack) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74312_F.func_151463_i(), GameSettings.func_100015_a(var1.field_71474_y.field_74312_F));
      }

      if (this.heldUse) {
         KeyBinding.func_74510_a(var1.field_71474_y.field_74313_G.func_151463_i(), GameSettings.func_100015_a(var1.field_71474_y.field_74313_G));
      }

      this.heldAttack = false;
      this.heldUse = false;
   }

   private void stop(Minecraft var1) {
      this.engaged = false;
      this.letGoKeys(var1);
      if (this.targetBed != null && var1.field_71441_e != null && var1.field_71439_g != null) {
         var1.field_71441_e.func_175715_c(var1.field_71439_g.func_145782_y(), this.targetBed, -1);
      }

      this.targetBed = null;
      this.isBed = false;
      this.swapPos = null;
      this.restoreSlot(var1);
   }

   private static Vec3 look(float var0, float var1, double var2) {
      float var4 = MathHelper.func_76134_b(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var5 = MathHelper.func_76126_a(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = -MathHelper.func_76134_b(-var1 * (float) (Math.PI / 180.0));
      float var7 = MathHelper.func_76126_a(-var1 * (float) (Math.PI / 180.0));
      return new Vec3(var5 * var6 * var2, var7 * var2, var4 * var6 * var2);
   }

   private static AxisAlignedBB targetBox(Minecraft var0, BlockPos var1) {
      IBlockState var2 = var0.field_71441_e.func_180495_p(var1);
      var2.func_177230_c().func_180654_a(var0.field_71441_e, var1);
      AxisAlignedBB var3 = var2.func_177230_c().func_180646_a(var0.field_71441_e, var1);
      return var3 != null ? var3 : new AxisAlignedBB(var1, var1.func_177982_a(1, 1, 1));
   }

   private static Vec3 nearestPoint(AxisAlignedBB var0, Vec3 var1) {
      return new Vec3(
         Math.max(var0.field_72340_a, Math.min(var1.field_72450_a, var0.field_72336_d)),
         Math.max(var0.field_72338_b, Math.min(var1.field_72448_b, var0.field_72337_e)),
         Math.max(var0.field_72339_c, Math.min(var1.field_72449_c, var0.field_72334_f))
      );
   }

   private static boolean isZapper(ItemStack var0) {
      return var0 != null
         && var0.func_77973_b() == Items.field_179562_cC
         && var0.func_82837_s()
         && S.d("77P+tqUfwvgiYxHImWwf7zBav59jKtAS", 659528558).equals(EnumChatFormatting.func_110646_a(var0.func_82833_r()).trim());
   }

   private static int zapperSlot(EntityPlayerSP var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (isZapper(var0.field_71071_by.func_70301_a(var1))) {
            return var1;
         }
      }

      return -1;
   }

   @SubscribeEvent
   public void onChat(ClientChatReceivedEvent var1) {
      String var2 = var1.message.func_150254_d();
      if (var2.contains(
            S.d("gzS86M6s0nD5hG5wbYqk1WXzc6khfG7bLJesPx2THGURyXheaTDDMFuuSY0Rp/g4/LnXrjxo6M+dZNRRddrc06nxZA0Ci46pz31h3E6U7exdqNk35IJ2yjg2Wa8=", 1437317009)
         )
         || var2.contains(
            S.d(
               "nIK1harGi6ualEPOTIOEuionjhefSTnSHaI3dhd29yFSjIrix0MyaYDDNtLSys37Vixo1q7yfItruKFcS9bMrnMRE4ly0kQJFArjm6dCHDGs0A3C/MGe8JvJtkjh4Pum4Kk=",
               1735256061
            )
         )) {
         this.waitingForStart = true;
      }
   }

   private void noteOwnBeds(Minecraft var1) {
      this.bedWhitelist.clear();
      int var2 = MathHelper.func_76128_c(var1.field_71439_g.field_70165_t);
      int var3 = MathHelper.func_76128_c(var1.field_71439_g.field_70163_u + var1.field_71439_g.func_70047_e());
      int var4 = MathHelper.func_76128_c(var1.field_71439_g.field_70161_v);

      for (int var5 = var2 - 25; var5 <= var2 + 25; var5++) {
         for (int var6 = var3 - 25; var6 <= var3 + 25; var6++) {
            for (int var7 = var4 - 25; var7 <= var4 + 25; var7++) {
               BlockPos var8 = new BlockPos(var5, var6, var7);
               if (var1.field_71441_e.func_180495_p(var8).func_177230_c() instanceof BlockBed) {
                  this.bedWhitelist.add(var8);
               }
            }
         }
      }
   }

   private BlockPos findTarget(Minecraft var1) {
      EntityPlayerSP var2 = var1.field_71439_g;
      final double var3 = var2.field_70165_t;
      final double var5 = var2.field_70163_u + var2.func_70047_e();
      final double var7 = var2.field_70161_v;
      ArrayList var9 = new ArrayList();
      int var10 = MathHelper.func_76128_c(var3);
      int var11 = MathHelper.func_76128_c(var5);
      int var12 = MathHelper.func_76128_c(var7);

      for (int var13 = var10 - 6; var13 <= var10 + 6; var13++) {
         for (int var14 = var11 - 6; var14 <= var11 + 6; var14++) {
            for (int var15 = var12 - 6; var15 <= var12 + 6; var15++) {
               BlockPos var16 = new BlockPos(var13, var14, var15);
               if ((!this.whitelist.getBoolean() || !this.bedWhitelist.contains(var16))
                  && (!var16.equals(this.failedPos) || System.currentTimeMillis() - this.failedAt >= 3000L)
                  && var1.field_71441_e.func_180495_p(var16).func_177230_c() instanceof BlockBed
                  && var16.func_177957_d(var3, var5, var7) < this.range.getDouble(4.5) * this.range.getDouble(4.5)) {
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
            return Double.compare(var1.func_177957_d(var3, var5, var7), var2x.func_177957_d(var3, var5, var7));
         }
      });

      for (BlockPos var18 : var9) {
         if (this.surroundings.getBoolean()) {
            BlockPos var19 = this.guardingBlock(var1, var18);
            if (var19 != null) {
               if (this.toolCheck.getBoolean() && !hasProperTool(var2, var1.field_71441_e.func_180495_p(var19).func_177230_c())) {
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
      IBlockState var3 = var1.field_71441_e.func_180495_p(var2);
      if (!(var3.func_177230_c() instanceof BlockBed)) {
         return null;
      }

      ArrayList var4 = new ArrayList();
      EnumPartType var5 = (EnumPartType)var3.func_177229_b(BlockBed.field_176472_a);
      EnumFacing var6 = (EnumFacing)var3.func_177229_b(BlockBed.field_176387_N);

      for (BlockPos var8 : Arrays.asList(var2, var2.func_177972_a(var5 == EnumPartType.HEAD ? var6.func_176734_d() : var6))) {
         for (EnumFacing var10 : Arrays.asList(EnumFacing.UP, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST)) {
            Block var11 = var1.field_71441_e.func_180495_p(var8.func_177972_a(var10)).func_177230_c();
            if (replaceable(var11)) {
               return null;
            }

            if (!(var11 instanceof BlockBed)) {
               var4.add(var8.func_177972_a(var10));
            }
         }
      }

      if (var4.isEmpty()) {
         return null;
      }

      EntityPlayerSP var14 = var1.field_71439_g;
      final double var15 = var14.field_70165_t;
      final double var16 = var14.field_70163_u + var14.func_70047_e();
      final double var12 = var14.field_70161_v;
      Collections.sort(var4, new Comparator<BlockPos>() {
         public int compare(BlockPos var1x, BlockPos var2x) {
            int var3x = Float.compare(Recovered_10.this.strength(var1, var2x), Recovered_10.this.strength(var1, var1x));
            return var3x != 0 ? var3x : Double.compare(var1x.func_177957_d(var15, var16, var12), var2x.func_177957_d(var15, var16, var12));
         }
      });
      return (BlockPos)var4.get(0);
   }

   private static boolean replaceable(Block var0) {
      return !var0.func_149688_o().func_76222_j() ? false : !(var0 instanceof BlockSnow) || var0.func_149669_A() <= 0.125;
   }

   private static boolean hasProperTool(EntityPlayerSP var0, Block var1) {
      Material var2 = var1.func_149688_o();
      if (var2 != Material.field_151573_f && var2 != Material.field_151574_g && var2 != Material.field_151576_e) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.field_71071_by.func_70301_a(var3);
         if (var4 != null && var4.func_77973_b() instanceof ItemPickaxe) {
            return true;
         }
      }

      return false;
   }

   private float strength(Minecraft var1, BlockPos var2) {
      IBlockState var3 = var1.field_71441_e.func_180495_p(var2);
      return breakDelta(var1, var3, var2, toolSlot(var1.field_71439_g, var3.func_177230_c()), var1.field_71439_g.field_70122_E);
   }

   private static float breakDelta(Minecraft var0, IBlockState var1, BlockPos var2, int var3, boolean var4) {
      Block var5 = var1.func_177230_c();
      float var6 = var5.func_176195_g(var0.field_71441_e, var2);
      return var6 < 0.0F ? 0.0F : digSpeed(var0, var1, var3, var4) / var6 / (canHarvest(var0, var5, var3) ? 30.0F : 100.0F);
   }

   private static boolean canHarvest(Minecraft var0, Block var1, int var2) {
      if (var1.func_149688_o().func_76229_l()) {
         return true;
      }

      ItemStack var3 = var0.field_71439_g.field_71071_by.func_70301_a(var2);
      return var3 != null && var3.func_150998_b(var1);
   }

   private static float digSpeed(Minecraft var0, IBlockState var1, int var2, boolean var3) {
      EntityPlayerSP var4 = var0.field_71439_g;
      ItemStack var5 = var4.field_71071_by.func_70301_a(var2);
      float var6 = var5 == null ? 1.0F : var5.func_77973_b().getDigSpeed(var5, var1);
      if (var6 > 1.0F) {
         int var7 = EnchantmentHelper.func_77506_a(Enchantment.field_77349_p.field_77352_x, var5);
         if (var7 > 0) {
            var6 += var7 * var7 + 1;
         }
      }

      if (var4.func_70644_a(Potion.field_76422_e)) {
         var6 *= 1.0F + (var4.func_70660_b(Potion.field_76422_e).func_76458_c() + 1) * 0.2F;
      }

      if (var4.func_70644_a(Potion.field_76419_f)) {
         switch (var4.func_70660_b(Potion.field_76419_f).func_76458_c()) {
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

         var6 *= Recovered_14.fatigueSpeed(var4);
      }

      if (var4.func_70055_a(Material.field_151586_h) && !EnchantmentHelper.func_77510_g(var4)) {
         var6 /= 5.0F;
      }

      if (!var3) {
         var6 /= 5.0F;
      }

      return var6;
   }

   private static int toolSlot(EntityPlayerSP var0, Block var1) {
      int var2 = var0.field_71071_by.field_70461_c;
      float var3 = toolEfficiency(var0.field_71071_by.func_70301_a(var2), var1);

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var0.field_71071_by.func_70301_a(var4);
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

      float var2 = !var0.func_150998_b(var1) && var0.func_77973_b() instanceof ItemPickaxe ? 1.0F : var0.func_150997_a(var1);
      if (var0.func_77973_b() instanceof ItemTool && var2 > 1.0F) {
         int var3 = EnchantmentHelper.func_77506_a(Enchantment.field_77349_p.field_77352_x, var0);
         if (var3 > 0) {
            var2 += var3 * var3 + 1;
         }
      }

      return var2;
   }

   private float progress(Minecraft var1) {
      BlockPos var2 = this.targetBed;
      if (var2 != null && var1.field_71442_b != null) {
         return GameAccess.hittingBlock(var1.field_71442_b) && var2.equals(GameAccess.currentBlock(var1.field_71442_b))
            ? Math.min(1.0F, GameAccess.blockDamage(var1.field_71442_b))
            : 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean withinReach(BlockPos var1, EntityPlayerSP var2) {
      double var3 = this.range.getDouble(4.5);
      return var1.func_177957_d(var2.field_70165_t, var2.field_70163_u + var2.func_70047_e(), var2.field_70161_v) < var3 * var3;
   }

   private void restoreSlot(Minecraft var1) {
      if (this.savedSlot != -1) {
         if (var1.field_71439_g != null && var1.field_71439_g.field_71071_by.field_70461_c == this.ourSlot) {
            var1.field_71439_g.field_71071_by.field_70461_c = this.savedSlot;
            syncHeldItem(var1);
         }

         this.savedSlot = -1;
         this.ourSlot = -1;
      }
   }

   private static void syncHeldItem(Minecraft var0) {
      if (var0.field_71439_g.field_71071_by.field_70461_c != GameAccess.currentPlayerItem(var0.field_71442_b)) {
         var0.field_71439_g.func_71034_by();
      }

      GameAccess.syncHeldItem(var0.field_71442_b);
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
      Minecraft var2 = Minecraft.func_71410_x();
      Recovered_10.Operation var3 = this.operation;
      if (var1.type == RenderGameOverlayEvent.ElementType.ALL
         && this.enabled.getBoolean()
         && var2.field_71439_g != null
         && (this.targetBed != null || var3 != null)
         && this.showProgress.getBoolean()
         && !var2.field_71474_y.field_74330_P) {
         if (var3 != null) {
            float var6 = Math.min(1.0F, var3.reached);
            ProgressBar.draw(
               var1.resolution,
               S.d("adb98tGsdXcUyR+OMD0HV2ujdAg=", -653162886)
                  + (int)(var6 * 100.0F)
                  + S.d("a9o=", 1831907357)
                  + (var3.state == Recovered_10.MiningState.PAUSED ? S.d("Pr8YMvyT4hGvAztiQOQ=", -395162590) : ""),
               var6
            );
         } else if (this.swapPos != null) {
            float var5 = Math.min(1.0F, this.swapProgress);
            ProgressBar.draw(var1.resolution, S.d("0hGzoDw0i+QLwJVNhT8sSqI2OQY=", -1714182714) + (int)(var5 * 100.0F) + S.d("RNU=", -1314306656), var5);
         } else {
            float var4 = this.progress(var2);
            ProgressBar.draw(var1.resolution, S.d("R0ktrQqXOP615qSJErYjAzozpHM=", 592755515) + (int)(var4 * 100.0F) + S.d("YtU=", 1655692676), var4);
         }
      }
   }

   @SubscribeEvent
   public void onRenderWorld(RenderWorldLastEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      Recovered_10.Operation var3 = this.operation;
      BlockPos var4 = var3 != null ? var3.pos : this.targetBed;
      if (this.enabled.getBoolean() && var4 != null && var2.field_71441_e != null && !var2.field_71441_e.func_175623_d(var4)) {
         if (this.showTarget.getBoolean()) {
            boolean var5 = var3 != null ? var3.bed : this.isBed;
            boolean var6 = var3 != null || this.engaged || this.swapPos != null;
            int var7 = var6 ? -53200 : themeColour(var3 != null ? var3.withTool() : this.progress(var2));
            float var8 = (var7 >> 16 & 0xFF) / 255.0F;
            float var9 = (var7 >> 8 & 0xFF) / 255.0F;
            float var10 = (var7 & 0xFF) / 255.0F;
            double var11 = var5 ? 0.5625 : 1.0;
            double var13 = var2.func_175598_ae().field_78730_l;
            double var15 = var2.func_175598_ae().field_78731_m;
            double var17 = var2.func_175598_ae().field_78728_n;
            AxisAlignedBB var19 = new AxisAlignedBB(
               var4.func_177958_n() - var13,
               var4.func_177956_o() - var15,
               var4.func_177952_p() - var17,
               var4.func_177958_n() + 1 - var13,
               var4.func_177956_o() + var11 - var15,
               var4.func_177952_p() + 1 - var17
            );
            GlStateManager.func_179094_E();
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179097_i();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179129_p();
            GlStateManager.func_179131_c(var8, var9, var10, 0.25F);
            Tessellator var20 = Tessellator.func_178181_a();
            WorldRenderer var21 = var20.func_178180_c();
            var21.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            double[][] var22 = new double[][]{
               {
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72334_f,
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72334_f
               },
               {
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72339_c,
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72334_f,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72334_f,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72339_c
               },
               {
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72339_c,
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72339_c
               },
               {
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72334_f,
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72334_f,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72334_f,
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72334_f
               },
               {
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72339_c,
                     var19.field_72340_a,
                     var19.field_72338_b,
                     var19.field_72334_f,
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72334_f,
                     var19.field_72340_a,
                     var19.field_72337_e,
                     var19.field_72339_c
               },
               {
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72339_c,
                     var19.field_72336_d,
                     var19.field_72337_e,
                     var19.field_72334_f,
                     var19.field_72336_d,
                     var19.field_72338_b,
                     var19.field_72334_f
               }
            };

            for (double[] var26 : var22) {
               for (byte var27 = 0; var27 < 12; var27 += 3) {
                  var21.func_181662_b(var26[var27], var26[var27 + 1], var26[var27 + 2]).func_181675_d();
               }
            }

            var20.func_78381_a();
            GlStateManager.func_179131_c(var8, var9, var10, 0.9F);
            GL11.glLineWidth(1.5F);
            RenderGlobal.func_181561_a(var19);
            GL11.glLineWidth(1.0F);
            GlStateManager.func_179089_o();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179126_j();
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
            GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.func_179121_F();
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
      Recovered_10.MiningState state = Recovered_10.MiningState.MINING;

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
