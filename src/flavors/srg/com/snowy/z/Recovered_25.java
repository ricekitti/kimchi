package com.snowy.z;

import com.snowy.auth.S;
import com.snowy.config.ConfigCategory;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.rotation.RotationManager;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import com.snowy.util.Weapons;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Mouse;

public final class Recovered_25 {
   public static final String CAT = S.d("qDQ73AQteqNBWiGtzkOVDhWJ", 1581221872);
   public static final String REGULAR = S.d("ZylDZ7A3nb9F34lLjmo=", -897127964);
   public static final String SILENT = S.d("gd4O+T9GybKzZ0Ar", 869078019);
   public static final String LOCK_ON = S.d("87dbBmxuzT6WiamA", 1415366083);
   public static final String DELAY = S.d("LksoYOogkWSFKg==", 1702289754);
   public static final String HURT_TIME = S.d("7SbEkhpSt7P9D8JATphqjXIo", 268991730);
   public static final String DISTANCE = S.d("drTRqpATPx2pQ9Mgp8jpEQ==", 1629487494);
   public static final String HEALTH = S.d("t/FzEpV4fTjfAIn7", 1333043980);
   public static final String ANGLE = S.d("AZs17pXY", 541002077);
   public static final String WALL_ON = S.d("sLdpRg==", -1176847145);
   public static final String WALL_OFF = S.d("tCR9u1D3", -1867279715);
   public static final String WALL_VISIBLE = S.d("lm8lYJfGCVYL55UDe6vxGFKwStzioBoZM/esjw==", 942827494);
   private static final double MELEE_REACH = 3.0;
   private static Recovered_25 instance;
   private final Property enabled;
   private final Property mode;
   private final Property prediction;
   private final Property range;
   private final Property fov;
   private final Property speed;
   private final Property randomization;
   private final Property sort;
   private final Property switchMode;
   private final Property switchDelay;
   private final Property multipointH;
   private final Property multipointV;
   private final Property holdingWeapon;
   private final Property requireLeftClick;
   private final Property ignoreTeammates;
   private final Property behindWall;
   private final Property lockOnVertical;
   private final Property requireMouseMoved;
   private final Property disableOnBlockBreak;
   private final Property silverfish;
   private final Property ironGolem;
   private final Random rng = new Random();
   private final Recovered_25.Smooth pitchDamping = new Recovered_25.Smooth(40.0F, 120.0F, 5.0);
   private final Recovered_25.Smooth pitchNoise = new Recovered_25.Smooth(-1.0F, 1.0F, 1.0);
   private final Recovered_25.Smooth yawFactor = new Recovered_25.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_25.Smooth pitchFactor = new Recovered_25.Smooth(0.9F, 1.1F, 1.0);
   private final Recovered_25.Smooth globalFactor = new Recovered_25.Smooth(0.95F, 1.05F, 60.0);
   private final Recovered_25.Smooth noiseX = new Recovered_25.Smooth(-1.0F, 1.0F, 1.2);
   private final Recovered_25.Smooth noiseY = new Recovered_25.Smooth(-1.0F, 1.0F, 1.4);
   private final Recovered_25.Smooth noiseZ = new Recovered_25.Smooth(-1.0F, 1.0F, 1.1);
   private int graceTicks;
   private float viewYawAfter;
   private float viewPitchAfter;
   private boolean viewKnown;
   private int turnedTick = Integer.MIN_VALUE;
   private EntityLivingBase target;
   private long lockedAt;
   private int tickCount;
   private int updatedTick = -1;
   private float ownYaw;
   private float ownPitch;
   private int ownTick = -100;
   private static final float MAX_TICK_TURN = 170.0F;
   private static final int DEFAULT_SPEED = 5;
   private static boolean silentApplied;
   private static float savedYaw;
   private static float savedPitch;
   private static float savedPrevYaw;
   private static float savedPrevPitch;
   private int aimPointTick = -1;
   private EntityLivingBase aimPointTarget;
   private Vec3 aimPointCached;

   public Recovered_25(Configuration var1) {
      instance = this;
      this.enabled = var1.get(
         S.d("rkBSRNQmIYTQ7DN/Rddztco6", -975180832),
         S.d("28dR3eLOpMlJEXiM58s=", -282658956),
         false,
         S.d("KiURRg0cQKTLD7qhcbNCvTaY9/yXzGbENpw6iBzuYUdvGNCBHcVV669ZidwlZlyPV/YX2hapXx7L3zhjKDNI1Jt3EMzbGZqH", -1099316461)
      );
      this.mode = var1.get(
         S.d("CFpjkf46yqwkD8xNUUXbPpMh", -1812681089),
         S.d("yvs7uwVCzXg=", -1064608536),
         S.d("ppYGWsuoPQYEVHzAHvc=", -929829535),
         S.d(
            "MKWaRhgK29zxlzO1VvcBbmh7V1WyprhEm4U0qcBNwqXuMOlZeaOW5QSMdN37WwPW8VztEvdvIwnxTOO9W/SS7rCyvEX1aEVjfe4tx69NtwCmHKEH8cuqi1zDnCQTWZRpemISgjcJmQciawMYrN/qz7JlszGhqtxYOtfHplYLJSepVM1IKHh6BAkdnVXYCdC5+I1rDKlWWtIjmElOHiJLtAL9R5XRjuXyCSpdsc6UGLrGQCebSwnnMNT9m6rynj31ilbLvxIw3n0tMwZOkWQEoHZ5G1/nJyn6ckIh6yuTHXX2qd9Omfh0fnMSwMM3FDsruv/Ti/l3MsdWZ4jtGPobVFvY7NV8WU1Qw3c=",
            410785535
         ),
         new String[]{S.d("SmSHNkg2Rhs5Y1MFDco=", 1788870827), S.d("pB6C/KHwn8PNLkTC", 1633781028), S.d("63F3/6ReFMGri++/", -204853739)}
      );
      if (S.d("0FwrxvnFS+Qm5iEy", -1803766999).equals(this.mode.getString())) {
         this.mode.set(S.d("1BvXCDnpzJTfjElNwoM=", 1792931600));
      }

      this.prediction = var1.get(
         S.d("qpgwGI44Z6glvbdjWVByTjX2", -1786211693),
         S.d("vMtq4woQNO716S9f0YXmLoFRY5w=", 21363892),
         50,
         S.d(
            "gCcekvSwklD0J+QhOAyOweVRRoAf98O9hlIQOqLxXk85+vDYdmzO28FQ7fXrwdLa1AoBZk72Tp32MjLW/J4W6UzZVTQArOTQOXbDLE1Bi5w3UIVercUBU03q8iRH4VmjpFTokD4+q5i4fg==",
            568974926
         ),
         0,
         100
      );
      this.range = var1.get(
         S.d("deja8k01Htipe2b4qojPJRNK", 25233449),
         S.d("qS3YYE5SXnCleA==", 290746057),
         4.0,
         S.d("U3yYFZzrbk9GgSdEzVYtCSFt1+72xSGZo5HZcytxrZhdN+tjvdnZqwOTh4NwGdR/OVksxxPRUuIiSg==", -1637726794),
         3.0,
         6.0
      );
      this.fov = var1.get(
         S.d("H/pcW1vF1EDIfcQ2sSMx1j84", -1855995106),
         S.d("PzmZUtK0", 763649560),
         90,
         S.d("oM0pXuh3Wi1mCrodJ/59mUfdvJ2OKQ/mN3l6xjlka8svjLOwcQhSbpm3kSeJiAoS9rYYhIwn5WIqu/vU/yj1O0ynxUNO0s9AYBzGvMHJHBdHXnvmBq29pQ==", 2141911098),
         0,
         360
      );
      this.speed = var1.get(
         S.d("jfxYW2Bl0phbvbZttFGZJedf", -1859643175),
         S.d("IMC7T2dnZ1BE5Q==", 947950880),
         5,
         S.d(
            "im5kAvOwZfMlEi70VlEo2e7eccV0nabQuN8LGFRM54Qn7jm1bSpKEH5uWzRKJ6x1POnF0HeERGJes/AUbHAYP6W9x4SEnQahLNgLC2MYt+RElocu7ClCK7GEv4UZBpRxma8RJ6w4Rr5T01FfenbXrJFFbBeimERk",
            778593207
         ),
         1,
         30
      );
      this.lockOnVertical = var1.get(
         S.d("ROI78z0gK8iK4gaG5+PV0Pad", 1285295032),
         S.d("FWUVi9vhBXn9ZU1XmRN2bfusqGT0d+yHWd4muaPoHOo=", -783856040),
         false,
         S.d("SvrPvy+aVh2G0pPQNT6QCIeC7NgouBi9Cu+vXVWa4zMgLrOeReuSriB2Bw6sBtPedzCw4I6MwpjoQJWF", 1546624978)
      );
      this.requireMouseMoved = var1.get(
         S.d("9HVq6FNzAcdGpXQ7gTnibBNO", -64844052),
         S.d("tsPRAdbLOU810c7vYzq5VN8awoJby5lNQWds5PZek0oTW+Qio1M=", -2085477830),
         false,
         S.d(
            "7XEE32QtMHJ/PFU69z3RnHfQ7Z8paXKJzM4TGtrrKku1OwXQBa+BmehT8AJ7Q09NADp46WXCv56EAmrJT/XLP9I0bXRg+VR3WOV1OXkyRDyBAbMexJJFO1GGhkPzxKgPAhlW5a04aFJnE0X/lGeEsgnGiIAh/6FSFto=",
            114805597
         )
      );
      this.disableOnBlockBreak = var1.get(
         S.d("u5Y1jY5lFXCNkpN2qGLDIw9z", 2135663635),
         S.d("b55oYTix2l4OTOpwGE8ylSembczAj3L0wIjTmBwrtahJnzqZ7kqRXWMzvS4=", 210697280),
         true,
         S.d("u71o3XHbg/6heV0V1BNiUBx9xS7UJj4QuGMjUOWGgB4EPYbA7YbQld6pI0Rgec8zjFHPGmv75vrqbCdt8N0=", -1215789346)
      );
      if (this.speed.getInt(5) > 30) {
         this.speed.set(5);
      }

      this.randomization = var1.get(
         S.d("+9rJar4s0lZVrS5ARgmBgqoU", 1569069491),
         S.d("kZP1B2pBA3rSiZBCs30SGtRdjQL44Z6I4/E=", 1323771845),
         50,
         S.d("6QHXSbqYGBI33fETZe5PfqVJr0MT1EoJK5DWZxstjBsjQy8GxAvscGnNfOZP4oTbL9CbV64ulvdyQsPytB9peIVyG4kY2JqXYHVky9xUK98=", 573026226),
         0,
         100
      );
      this.sort = var1.get(
         S.d("sY1xvCA8sFf2UOtaX+UciFmJ", 1166043440),
         S.d("A4GcUnIRb+Q=", -708491585),
         S.d("a7sV7C4lIbpIY8gmQZAUZg==", 600021934),
         S.d(
            "9r7FwBXgKz1hyI54Jt6P9IayAJINLlhUVcGn3GdWjACDA9k+ilLlivmm/FnU7pWs+S35qtD8P9VFQXH0RVfqkqpKxqYcdeCxH0gdi404vTJdt5erPveVoFR0860vuAsmlckCc91AqqtBxepJ5xPpuH1sMlXfSPTHRBjn9SEWYXTl5QjPx3wuGyrvuuyGzEUQ9lOVgOtIkpZcShhezTexs2Lv54yO0F7NLRymp1Wil/aQhfFw2fm9FUUY5Dd23ygMm9xvAaMRkQW0YtvdRKzEUt4vF/gFtBi7sUOntYCQcR0+xkYUyTVFxHptJxvBIBdOm8DPRPHYJeiqwqTOZZh45lOjl8yJUpSy/5PYkK2GLqy3XQJJjU+l1wrzMfhKy4wCnmXDbcw9KmwqzEtuN9N8MsachULWMw==",
            -1213296951
         ),
         new String[]{
            S.d("EAzQWBHR1vwBu0P7yilzfA==", -968994900),
            S.d("mm2R42z6q4sbWqRO", -389333584),
            S.d("oZHw/W5S", -843154530),
            S.d("cIaQUBvXcnZyo5wDhGqKLalw", -2118883352)
         }
      );
      this.switchMode = var1.get(
         S.d("eDehrKd+MRkDzWWEYteyTEQO", 506310273),
         S.d("gMewRVMIJ6nUlicZ", -1094971147),
         S.d("C87LXIw6K0sz+A==", -684864297),
         S.d(
            "2ts2HMz8/xlh/2Ts6Shi8Zr5N+oYQFqqxYB8+5h8Q50evFKjrYgJuRUlGKw4LZmvUaU4S+PukBUdGXM+IiZkWYMujt3f1WufWiKru/fKb2u0ZjJqca4u9TqjMhzS7Q8daIra3fYBqxD3GiDCE8JcCt/bE7TuLIyE0baWL+CaYHkaGtluqs87JxyI3pNiza3hnrBe4dkAmfba3GvFIfj1o83o6VH5KLgnre3lNkHIy1vXnk7oETWB1UztN6Fd5lD8zqaq8FxX",
            1924700901
         ),
         new String[]{S.d("9Z6ODZxbsAfpxA==", 1893770903), S.d("AVeZTynQKLmcMrrPlze+j5v5", 1673258735)}
      );
      this.switchDelay = var1.get(
         S.d("Qkez+tykpya5EPmseimONf1b", -2045010264),
         S.d("XLjPs3qeowlB5qp4EZf9m5bdlcfGbsWI", -2042480933),
         300,
         S.d("keYZDpDiVel2iCyKJnZjA0Lk6Wa2o5ET2GFcJfRhVn7LgC6mljzfblaC92aPRI3Uo6OYZDTSnxOCxphsSF0=", -2097270573),
         0,
         2000
      );
      this.multipointH = var1.get(
         S.d("2eDDXvP3rgkiDUwmxGT3g2a1", 1340505576),
         S.d("lpsfxV6Hd/FBX52FffNhNsq4dEg=", 1579577691),
         60,
         S.d(
            "R5XXNYLD+mqvKGtLVC7bCpvc9z5tOEaxxyIgA06hwayPeoxJDqj45s+lkz9tcogQ9PBfGkJHSXSSdtVIEq2BC6/ulhFQnXf8gTdfIkzc7tHn7dj/lva+Udr99xdxFAHy3laH3oICq9Oao/C06RWU735Ev8WgMA==",
            1007460671
         ),
         0,
         100
      );
      this.multipointV = var1.get(
         S.d("7mf+mN2rOoQ1RxdJzIQzqFHR", -1462683239),
         S.d("e5ph1mKAH65Cm3CFGpw5d/LbEu5PkwDGt2OTsXmBj/+Mrw==", 1655077698),
         70,
         S.d("glSaRdS98z2u34oL1jQEd1nzaFM3aBW6zb45kVCmIbsdzenb3k5y4g2NgTAQE0CA9F2DnGapRAEXEtVQGoyKuKIc1xK7BU0gIGBd+lB+2dY=", -1312381104),
         0,
         100
      );
      this.holdingWeapon = var1.get(
         S.d("x+8vMNFwhVsmJaFe5Cs4Ot82", 1534007857),
         S.d("qAuAYkO0HbYpgwvwPF0F1pzTucHw80SAelN6WA==", -810585966),
         true,
         S.d("ZhsnepzWH7DBdmokC3SJj1K/szx3N3DcOnhU762o0+m2R4yW4OpnYSp+LdyupjXxczEAq7+7XUxO68iGl70WtgFIpA1TspgnkqbIi7ZryOCHKHIV0C6CdlQr1dw=", -1026164237)
      );
      this.requireLeftClick = var1.get(
         S.d("+JmSokUGROQ/MVzlrEYpj7J2", 991388777),
         S.d("wm7O7kpLmLzc+cLUAiI4E5lRp26ioAT1", 566735380),
         true,
         S.d("sKXlYDaMwC2bKORUgnsYMYSxikqAZJVMQHuMUVv5PyahGK7/T/eMJfBKvWBqzY6W4EgoNJuafNqW2Z0twPg=", 378982574)
      );
      this.ignoreTeammates = var1.get(
         S.d("DOSolRoJZABeaAVZbfuyUJBi", 1035275312),
         S.d("9+SWg/mNhU5xtDCK0DM0LE7lQhtUguY454254QbUbxY=", -1388085335),
         true,
         S.d("ZJMMAel8EJzfkzg6gol/pV3QVNobb4KCRxtfYWERcl5wd7QjYDyG0RPm", 170361952)
      );
      this.behindWall = var1.get(
         S.d("+rUhJ0/yn8bCIr/wnWQsv80a", -1563614100),
         S.d("XLlJj/Vh4SXqkav4agqpUlf/PUnDJA==", 106570856),
         S.d("ZQHe7HiV905lh9nfdHoVGIBFQFD2NBvM9HN3Wg==", -1902286057),
         S.d(
            "VFI8BoGOKgHoI3NiXyO+nUsNXyAbFarrdBfa2WBG+PhDtv9JA3nW2wT2VnN8WRweHXOHYAYBrBJNExuNNPTYUvjT6tQnhKEBvBGqfPlRFZiok7lAfnzJtNNg92dsO6qm90aTKeERq47jBJPtHmfaXKS7a20rqjKt02EdxAv5XbsJ106tSF81/HP9AHVpSJn43gEYylJAdKfsJfFeT2+ytcnuljStH2EDTsBhvK9yFN8=",
            -1576580170
         ),
         new String[]{S.d("x7FIZw==", 1211959896), S.d("A8jJ9sTh", -1727293069), S.d("HiA0DiezPxm5comT0/XvTZ/4UtJ6WJEHbUKVXw==", 1785935336)}
      );
      this.silverfish = var1.get(
         S.d("niFv4IFVnaP/uWrxMQB6en4C", 1806213940),
         S.d("oUqMc55psmb/FsEbYKof/ru5uhQ=", 1593851349),
         false,
         S.d(
            "EijaT4wjDnFLnk7W4KFEBTpOcJWrFnlo8Fr2UtPa8b++S1Scd+mf08o3fXtEblLxE7v5BtfncmPSvNXxt+lYEmdpePYbcOwQXg6eT/j5wIZKcEmKVfi2QM0I4gkjH1iC0CAp5hB/mreZVzq8ITixMmxGZEih612Hk468RgM5DvkZyiRl5WdGxGdRmF6OUjUiWazkbA==",
            -248464885
         )
      );
      this.ironGolem = var1.get(
         S.d("R5J9TqNxq2xaUrDA5xmzmZng", -417461028),
         S.d("H8tXB7L3RcyU4i2ksj1PF3XcB5oVtg==", 1144621322),
         false,
         S.d(
            "dVSJgli53TCQm4NlvagKqd6PfSV4qF60fDAw2UzOCb4uRC96PP6Kzu2zNGqIJnt8NcItPBpR5Afqe/ew6BfKsIRmc+L69XltNmJuL8RvJPoCguYVSnzU5hFsn99hD62nnI5786XMFCOLxkAZ0G2/oLZuaMalStkJ/Oqpl6YpMoW3hg5AjVb4Gc/FyBT8zy82JvY+ilrzrnJP38d9/7lHm4mCLcG8bA==",
            -532731876
         )
      );
      ConfigCategory var2 = var1.getCategory(S.d("UDmPGfMTc2WdJyfPa47sfKSo", -662953094));
      var2.remove(S.d("lL4uXBGVmkEWWAfvbMx/V6SjorJCXl+oR04Vr9V6azkAWF2F", -1965105945));
      var2.remove(S.d("PlmvU5aDjw/HI12T9NKuImabjKpbhca8cdhN1Y3cQQ4=", -1760233907));
      var2.remove(S.d("woHI/mtkulD7a8ZEFYU=", 277478788));
   }

   public static boolean hasTarget() {
      return instance != null && instance.enabled.getBoolean() && instance.target != null;
   }

   public static EntityPlayer target() {
      return hasTarget() && instance.target instanceof EntityPlayer ? (EntityPlayer)instance.target : null;
   }

   public static EntityLivingBase targetEntity() {
      return hasTarget() ? instance.target : null;
   }

   public Property enabledProp() {
      return this.enabled;
   }

   public Property modeProp() {
      return this.mode;
   }

   public Property predictionProp() {
      return this.prediction;
   }

   public Property rangeProp() {
      return this.range;
   }

   public Property fovProp() {
      return this.fov;
   }

   public Property speedProp() {
      return this.speed;
   }

   public Property randomizationProp() {
      return this.randomization;
   }

   public Property sortProp() {
      return this.sort;
   }

   public Property switchModeProp() {
      return this.switchMode;
   }

   public Property switchDelayProp() {
      return this.switchDelay;
   }

   public Property multipointHProp() {
      return this.multipointH;
   }

   public Property multipointVProp() {
      return this.multipointV;
   }

   public Property holdingWeaponProp() {
      return this.holdingWeapon;
   }

   public Property requireLeftClickProp() {
      return this.requireLeftClick;
   }

   public Property ignoreTeammatesProp() {
      return this.ignoreTeammates;
   }

   public Property behindWallProp() {
      return this.behindWall;
   }

   public Property silverfishProp() {
      return this.silverfish;
   }

   public Property ironGolemProp() {
      return this.ironGolem;
   }

   public Property lockOnVerticalProp() {
      return this.lockOnVertical;
   }

   public Property requireMouseMovedProp() {
      return this.requireMouseMoved;
   }

   public Property disableOnBlockBreakProp() {
      return this.disableOnBlockBreak;
   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent var1) {
      if (var1.phase == TickEvent.Phase.START) {
         this.tickCount++;
      }
   }

   @SubscribeEvent
   public void onPlayerTick(TickEvent.PlayerTickEvent var1) {
      Minecraft var2 = Minecraft.func_71410_x();
      if (var1.phase == TickEvent.Phase.START && var1.player == var2.field_71439_g) {
         this.update(var2);
      }
   }

   private void update(Minecraft var1) {
      if (this.updatedTick != this.tickCount) {
         this.updatedTick = this.tickCount;
         if (this.enabled.getBoolean() && var1.field_71441_e != null && var1.field_71439_g != null && var1.field_71462_r == null) {
            EntityPlayerSP var2 = var1.field_71439_g;
            double var3 = this.range.getDouble(4.0);
            boolean var5 = Mouse.isButtonDown(0);
            if (this.requireLeftClick.getBoolean()) {
               if (!var5) {
                  this.graceTicks = 1 + this.rng.nextInt(2);
                  this.clear();
                  return;
               }

               String var6 = this.mode.getString();
               if (this.graceTicks > 0 && S.d("25SbGpymPJleQZ5gknE=", 1910001557).equals(var6)) {
                  this.graceTicks--;
                  this.clear();
                  return;
               }
            }

            if (this.disableOnBlockBreak.getBoolean() && var5 && var1.field_71476_x != null && var1.field_71476_x.field_72313_a == MovingObjectType.BLOCK) {
               this.clear();
            } else if (this.holdingWeapon.getBoolean() && !holdingWeapon(var2)) {
               this.clear();
            } else {
               this.target = this.selectTarget(var1, var2, var3);
               if (this.target != null && S.d("71FbC3KQliet8YIy", -552600556).equals(this.mode.getString())) {
                  RotationManager var20 = RotationManager.get();
                  if (var20.sentBy(this)) {
                     this.ownYaw = var20.getSentYaw();
                     this.ownPitch = var20.getSentPitch();
                     this.ownTick = this.tickCount;
                  }

                  boolean var7 = this.tickCount - this.ownTick <= 2 && f.sentLastTick();
                  float var8 = var7 ? this.ownYaw : var20.getSentYaw();
                  float var9 = var7 ? this.ownPitch : var20.getSentPitch();
                  Vec3 var10 = var2.func_174824_e(1.0F);
                  Vec3 var11 = this.bestAimPoint(var1, var2, this.target);
                  float[] var12 = anglesTo(var10, var11);
                  var12[1] = holdPitch(var10, this.target, var11, var9, var12[1]);
                  float[] var13 = this.manualDelta(var2);
                  float var14 = var2.field_70177_z + MathHelper.func_76142_g(var12[0] - var2.field_70177_z);
                  float var15 = var8 + MathHelper.func_76131_a(var14 - var8, -170.0F, 170.0F);
                  float[] var16 = this.stepRotation(var8, var9, var15, var12[1], var13[0], var13[1]);
                  float var17 = var1.field_71474_y.field_74341_c;
                  float var18 = quantize(var16[0], var8, var17, true);
                  float var19 = clampPitch(quantize(var16[1], var9, var17, false));
                  var20.aim(this, 50, var18, var19, true);
                  this.noteView(var2);
               }
            }
         } else {
            this.clear();
         }
      }
   }

   public static void onPreMovement(Minecraft var0) {
      Recovered_25 var1 = instance;
      if (var1 != null
         && var1.enabled.getBoolean()
         && var1.target != null
         && var0.field_71439_g != null
         && var0.field_71441_e != null
         && var0.field_71462_r == null
         && !S.d("JVq5kd0S+fRm1kQX", 1641324555).equals(var1.mode.getString())) {
         EntityPlayerSP var2 = var0.field_71439_g;
         if (var2.field_70173_aa != var1.turnedTick) {
            var1.turnedTick = var2.field_70173_aa;
            Vec3 var3 = var2.func_174824_e(1.0F);
            Vec3 var4 = var1.bestAimPoint(var0, var2, var1.target);
            float[] var5 = anglesTo(var3, var4);
            var5[1] = holdPitch(var3, var1.target, var4, var2.field_70125_A, var5[1]);
            float[] var6 = var1.manualDelta(var2);
            float[] var7 = var1.stepRotation(var2.field_70177_z, var2.field_70125_A, var5[0], var5[1], var6[0], var6[1]);
            float var8 = var0.field_71474_y.field_74341_c;
            var2.field_70177_z = quantize(var7[0], var2.field_70177_z, var8, true);
            var2.field_70125_A = clampPitch(quantize(var7[1], var2.field_70125_A, var8, false));
            var1.noteView(var2);
         }
      }
   }

   private static float holdPitch(Vec3 var0, EntityLivingBase var1, Vec3 var2, float var3, float var4) {
      double var5 = var2.field_72450_a - var0.field_72450_a;
      double var7 = var2.field_72449_c - var0.field_72449_c;
      double var9 = Math.sqrt(var5 * var5 + var7 * var7);
      if (var9 < 0.5) {
         return var4;
      }

      AxisAlignedBB var11 = var1.func_174813_aQ();
      float var12 = (float)(-Math.toDegrees(Math.atan2(var11.field_72337_e - 0.15 - var0.field_72448_b, var9)));
      float var13 = (float)(-Math.toDegrees(Math.atan2(var11.field_72338_b + 0.15 - var0.field_72448_b, var9)));
      return var3 >= var12 && var3 <= var13 ? var3 : var4;
   }

   private float[] manualDelta(EntityPlayerSP var1) {
      return !this.viewKnown
         ? new float[]{0.0F, 0.0F}
         : new float[]{MathHelper.func_76142_g(var1.field_70177_z - this.viewYawAfter), var1.field_70125_A - this.viewPitchAfter};
   }

   private void noteView(EntityPlayerSP var1) {
      this.viewYawAfter = var1.field_70177_z;
      this.viewPitchAfter = var1.field_70125_A;
      this.viewKnown = true;
   }

   private void clear() {
      this.target = null;
      this.viewKnown = false;
   }

   private static boolean holdingWeapon(EntityPlayerSP var0) {
      ItemStack var1 = var0.func_70694_bm();
      return Weapons.isWeapon(var1);
   }

   public static boolean isSteering() {
      return silentApplied;
   }

   public static void beforeMouseOver(Minecraft var0) {
      if (!silentApplied) {
         Recovered_25 var1 = instance;
         if (var1 != null && var0.field_71439_g != null && var0.field_71441_e != null) {
            if (var1.target == null && Mouse.isButtonDown(0)) {
               var1.updatedTick = -1;
            }

            var1.update(var0);
            if (var1.target != null && var1.enabled.getBoolean() && S.d("SGuvzD0HOr47vtOp", -2058360061).equals(var1.mode.getString())) {
               EntityPlayerSP var2 = var0.field_71439_g;
               if (!(var2.func_70032_d(var1.target) > var1.range.getDouble(4.0) + 0.5)) {
                  RotationManager var3 = RotationManager.get();
                  boolean var4 = var3.isOwner(var1);
                  float var5 = var4 ? var3.getYaw() : var3.getSentYaw();
                  float var6 = clampPitch(var4 ? var3.getPitch() : var3.getSentPitch());
                  savedYaw = var2.field_70177_z;
                  savedPitch = var2.field_70125_A;
                  savedPrevYaw = var2.field_70126_B;
                  savedPrevPitch = var2.field_70127_C;
                  var2.field_70177_z = var5;
                  var2.field_70126_B = var5;
                  var2.field_70125_A = var6;
                  var2.field_70127_C = var6;
                  silentApplied = true;
               }
            }
         }
      }
   }

   public static void afterMouseOver(Minecraft var0) {
      if (silentApplied && var0.field_71439_g != null) {
         var0.field_71439_g.field_70177_z = savedYaw;
         var0.field_71439_g.field_70125_A = savedPitch;
         var0.field_71439_g.field_70126_B = savedPrevYaw;
         var0.field_71439_g.field_70127_C = savedPrevPitch;
         silentApplied = false;
      }
   }

   public static boolean handleSilentClick(Minecraft var0) {
      return false;
   }

   private float[] stepRotation(float var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = this.mode.getString();
      boolean var8 = S.d("fvrcjNJOllasI0Tt", 230329832).equals(var7);
      float var9 = this.randomization.getInt(50) / 100.0F;
      float var10 = MathHelper.func_76142_g(var3 - var1);
      float var11 = var4 - var2;
      if (!var8) {
         var11 *= Math.max(0.0F, 1.0F - Math.abs(var10) / vary(this.pitchDamping.sample(), 80.0F, var9));
      }

      if (var8) {
         if (!this.lockOnVertical.getBoolean()) {
            var11 = 0.0F;
         }
      } else {
         float var12 = this.speed.getInt(5);
         if (S.d("mk4iEU58xX8b8KcJ", 927857830).equals(var7)) {
            var12 = Math.max(5.0F, var12);
         }

         float var13 = vary(this.globalFactor.sample(), 1.0F, var9);
         float var14 = vary(this.yawFactor.sample(), 1.0F, var9) * (var12 / 2.0F) * (var12 / 2.0F) * var13;
         float var15 = vary(this.pitchFactor.sample(), 1.0F, var9) * (var12 / 2.0F) * (var12 / 2.0F) * var13;
         float var16 = 0.05F;
         var10 *= 1.0F - (float)Math.exp(-var14 * var16);
         var11 *= 1.0F - (float)Math.exp(-var15 * var16);
         var11 += this.pitchNoise.sample() * 0.1F * Math.abs(var10) * var9;
      }

      if (this.requireMouseMoved.getBoolean()) {
         if (var10 != 0.0F && Math.abs(var5) < Math.abs(var10)) {
            var10 *= Math.abs(var5) / Math.abs(var10);
         }

         if (var11 != 0.0F && Math.abs(var6) < Math.abs(var11)) {
            var11 *= Math.abs(var6) / Math.abs(var11);
         }
      }

      return new float[]{var1 + var10, var2 + var11};
   }

   private static float vary(float var0, float var1, float var2) {
      return var1 + (var0 - var1) * var2;
   }

   private static float quantize(float var0, float var1, float var2, boolean var3) {
      float var4 = var3 ? var1 + MathHelper.func_76142_g(var0 - var1) : var0;
      float var5 = var2 * 0.6F + 0.2F;
      double var6 = var5 * var5 * var5 * 1.2;
      return var6 <= 0.0 ? var4 : var1 + (float)(Math.round((var4 - var1) / var6) * var6);
   }

   private static float clampPitch(float var0) {
      return MathHelper.func_76131_a(var0, -90.0F, 90.0F);
   }

   private EntityLivingBase selectTarget(Minecraft var1, EntityPlayerSP var2, double var3) {
      ArrayList var5 = new ArrayList();
      Object var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Object var10 : var1.field_71441_e.field_73010_i) {
         EntityPlayer var11 = (EntityPlayer)var10;
         if (this.valid(var1, var2, var11, var3)) {
            double var12 = var2.func_70032_d(var11);
            if (var12 < var7) {
               var7 = var12;
               var6 = var11;
            }

            if (inReach(var2, var11)) {
               var5.add(var11);
            }
         }
      }

      if (this.silverfish.getBoolean() || this.ironGolem.getBoolean()) {
         for (Object var16 : var1.field_71441_e.field_72996_f) {
            if (this.silverfish.getBoolean() && var16 instanceof EntitySilverfish || this.ironGolem.getBoolean() && var16 instanceof EntityIronGolem) {
               EntityLivingBase var19 = (EntityLivingBase)var16;
               if (this.valid(var1, var2, var19, var3)) {
                  double var22 = var2.func_70032_d(var19);
                  if (var22 < var7) {
                     var7 = var22;
                     var6 = var19;
                  }

                  if (inReach(var2, var19)) {
                     var5.add(var19);
                  }
               }
            }
         }
      }

      if (var5.size() < 2) {
         if (var6 != this.target) {
            this.lockedAt = System.currentTimeMillis();
         }

         return (EntityLivingBase)var6;
      } else {
         boolean var15 = this.target != null && var5.contains(this.target);
         if (S.d("D2uhzFWB9Pe8LCckDNc2Ppj7", -1953155682).equals(this.switchMode.getString())) {
            if (var15 && this.hurtableNow(var1, this.target)) {
               return this.target;
            }

            ArrayList var18 = new ArrayList();

            for (EntityLivingBase var23 : var5) {
               if (this.hurtableNow(var1, var23)) {
                  var18.add(var23);
               }
            }

            if (!var18.isEmpty()) {
               EntityLivingBase var21 = this.sortBest(var1, var2, var18);
               if (var21 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var21;
            } else {
               return var15 ? this.target : this.sortBest(var1, var2, var5);
            }
         } else {
            EntityLivingBase var17 = this.sortBest(var1, var2, var5);
            if (!var15 || var17 != this.target && System.currentTimeMillis() - this.lockedAt >= this.switchDelay.getInt(300)) {
               if (var17 != this.target) {
                  this.lockedAt = System.currentTimeMillis();
               }

               return var17;
            } else {
               return this.target;
            }
         }
      }
   }

   private static boolean inReach(EntityPlayerSP var0, EntityLivingBase var1) {
      AxisAlignedBB var2 = var1.func_174813_aQ();
      Vec3 var3 = var0.func_174824_e(1.0F);
      double var4 = clamp(var3.field_72450_a, var2.field_72340_a, var2.field_72336_d) - var3.field_72450_a;
      double var6 = clamp(var3.field_72448_b, var2.field_72338_b, var2.field_72337_e) - var3.field_72448_b;
      double var8 = clamp(var3.field_72449_c, var2.field_72339_c, var2.field_72334_f) - var3.field_72449_c;
      return var4 * var4 + var6 * var6 + var8 * var8 <= 9.0;
   }

   private boolean hurtableNow(Minecraft var1, EntityLivingBase var2) {
      return var2.field_70737_aN * 50.0 - pingMs(var1) - 50.0 <= 0.0;
   }

   private static double pingMs(Minecraft var0) {
      if (var0.func_147114_u() != null && var0.field_71439_g != null) {
         NetworkPlayerInfo var1 = var0.func_147114_u().func_175102_a(var0.field_71439_g.func_110124_au());
         return var1 != null && var1.func_178853_c() >= 0 ? Math.min(1000.0, var1.func_178853_c()) : 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean valid(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3, double var4) {
      if (var3 != null && var3 != var2 && !var3.field_70128_L && !(var3.func_110143_aJ() <= 0.0F)) {
         if (var3 instanceof EntityPlayer) {
            if (Bots.isBot(var1, (EntityPlayer)var3)) {
               return false;
            }

            if (this.ignoreTeammates.getBoolean() && Teams.isTeammate(var1, (EntityPlayer)var3)) {
               return false;
            }
         } else if (!Teams.isEnemyMob(var1, var3)) {
            return false;
         }

         if (var2.func_70032_d(var3) > var4) {
            return false;
         } else {
            float[] var6 = anglesTo(var2.func_174824_e(1.0F), bodyPoint(var2, var3, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v));
            if (Math.abs(MathHelper.func_76142_g(var6[0] - var2.field_70177_z)) > this.fov.getInt(90) / 2.0F) {
               return false;
            } else {
               String var7 = this.behindWall.getString();
               if (S.d("M4LVzw==", -362997772).equals(var7)) {
                  return true;
               } else {
                  return S.d("tt9K3jZ8", 252697650).equals(var7)
                     ? clearLine(var1, var2.func_174824_e(1.0F), this.multipoint(var2, var3, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v))
                     : nearestVisiblePoint(var1, var2, var3, var3.field_70165_t, var3.field_70163_u, var3.field_70161_v) != null;
               }
            }
         }
      } else {
         return false;
      }
   }

   private EntityLivingBase sortBest(Minecraft var1, EntityPlayerSP var2, List<EntityLivingBase> var3) {
      String var4 = this.sort.getString();
      EntityLivingBase var5 = null;
      double var6 = Double.MAX_VALUE;
      double var8 = Double.MAX_VALUE;

      for (EntityLivingBase var11 : var3) {
         double var12 = var2.func_70032_d(var11);
         double var14;
         if (S.d("Hi3bnO6Xm86ieEyK", 397938304).equals(var4)) {
            var14 = var11.func_110143_aJ();
         } else if (S.d("N4Ku9k1Q", -972050363).equals(var4)) {
            float[] var16 = anglesTo(var2.func_174824_e(1.0F), bodyPoint(var2, var11, var11.field_70165_t, var11.field_70163_u, var11.field_70161_v));
            var14 = Math.abs(MathHelper.func_76142_g(var16[0] - var2.field_70177_z));
         } else if (S.d("8HKBVZClb4P0KApZXeDLCHQG", 1267761178).equals(var4)) {
            var14 = var11.field_70172_ad;
         } else {
            var14 = var12;
         }

         if (var14 < var6 || var14 == var6 && var12 < var8) {
            var5 = var11;
            var6 = var14;
            var8 = var12;
         }
      }

      return var5;
   }

   private Vec3 bestAimPoint(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3) {
      int var4 = var2.field_70173_aa;
      if (var4 == this.aimPointTick && var3 == this.aimPointTarget && this.aimPointCached != null) {
         return this.aimPointCached;
      }

      Vec3 var5 = this.computeAimPoint(var1, var2, var3);
      this.aimPointTick = var4;
      this.aimPointTarget = var3;
      this.aimPointCached = var5;
      return var5;
   }

   private Vec3 computeAimPoint(Minecraft var1, EntityPlayerSP var2, EntityLivingBase var3) {
      double var4 = this.prediction.getInt(50) / 100.0;
      double var6 = var3.field_70165_t + (var3.field_70118_ct / 32.0 - var3.field_70165_t) * var4;
      double var8 = var3.field_70163_u + (var3.field_70117_cu / 32.0 - var3.field_70163_u) * var4;
      double var10 = var3.field_70161_v + (var3.field_70116_cv / 32.0 - var3.field_70161_v) * var4;
      Vec3 var12 = this.multipoint(var2, var3, var6, var8, var10);
      String var13 = this.behindWall.getString();
      if (S.d("aWriNA==", 591024659).equals(var13) || S.d("yBR579nD", 478843590).equals(var13)) {
         return var12;
      }

      if (clearLine(var1, var2.func_174824_e(1.0F), var12)) {
         return var12;
      }

      Vec3 var14 = nearestVisiblePoint(var1, var2, var3, var6, var8, var10);
      return var14 != null ? var14 : var12;
   }

   private static Vec3 nearestVisiblePoint(Minecraft var0, EntityPlayerSP var1, EntityLivingBase var2, double var3, double var5, double var7) {
      Vec3 var9 = var1.func_174824_e(1.0F);
      double var10 = var2.field_70130_N * 0.5;
      double[] var12 = new double[]{var3 - var10, var3, var3 + var10};
      double[] var13 = new double[]{var5 + 0.1, var5 + var2.field_70131_O * 0.5, var5 + var2.field_70131_O - 0.1};
      double[] var14 = new double[]{var7 - var10, var7, var7 + var10};
      Vec3 var15 = null;
      double var16 = Double.MAX_VALUE;

      for (double var21 : var12) {
         for (double var26 : var13) {
            for (double var31 : var14) {
               Vec3 var33 = new Vec3(var21, var26, var31);
               if (clearLine(var0, var9, var33)) {
                  double var34 = var9.func_72436_e(var33);
                  if (var34 < var16) {
                     var16 = var34;
                     var15 = var33;
                  }
               }
            }
         }
      }

      return var15;
   }

   private static boolean clearLine(Minecraft var0, Vec3 var1, Vec3 var2) {
      return var0.field_71441_e.func_147447_a(var1, var2, false, true, false) == null;
   }

   private Vec3 multipoint(EntityPlayerSP var1, EntityLivingBase var2, double var3, double var5, double var7) {
      Vec3 var9 = var1.func_174824_e(1.0F);
      double var10 = var2.field_70130_N * 0.5;
      double var12 = clamp(var9.field_72450_a, var3 - var10, var3 + var10);
      double var14 = clamp(var9.field_72449_c, var7 - var10, var7 + var10);
      double var16 = clamp(var9.field_72448_b, var5 + 0.1, var5 + var2.field_70131_O - 0.1);
      double var18 = this.multipointH.getInt(60) / 100.0;
      double var20 = this.multipointV.getInt(70) / 100.0;
      double var22 = var9.func_72438_d(new Vec3(var12, var16, var14));
      if (var22 < 3.5) {
         var18 *= var22 / 3.5;
      }

      double var24 = var5 + var2.func_70047_e();
      double var26 = var3 + (var12 - var3) * var18;
      double var28 = var7 + (var14 - var7) * var18;
      double var30 = var24 + (var16 - var24) * var20;
      double var32 = this.randomization.getInt(50) / 100.0 * 0.25 * (var22 < 3.5 ? 0.1 + 0.9 * var22 / 3.5 : 1.0);
      return new Vec3(var26 + this.noiseX.sample() * var32, var30 + this.noiseY.sample() * var32, var28 + this.noiseZ.sample() * var32);
   }

   private static Vec3 bodyPoint(EntityPlayerSP var0, EntityLivingBase var1, double var2, double var4, double var6) {
      double var8 = var0.field_70163_u + var0.func_70047_e();
      double var10 = Math.max(var4 + 0.1, Math.min(var8, var4 + var1.field_70131_O - 0.1));
      return new Vec3(var2, var10, var6);
   }

   private static double clamp(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static float[] anglesTo(Vec3 var0, Vec3 var1) {
      double var2 = var1.field_72450_a - var0.field_72450_a;
      double var4 = var1.field_72448_b - var0.field_72448_b;
      double var6 = var1.field_72449_c - var0.field_72449_c;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new float[]{var10, var11};
   }

   private static final class Smooth {
      private final float low;
      private final float high;
      private final long durationMs;
      private final Random random = new Random();
      private float from;
      private float to;
      private long start = -1L;

      Smooth(float var1, float var2, double var3) {
         this.low = var1;
         this.high = var2;
         this.durationMs = Math.max(1L, (long)(var3 * 1000.0));
      }

      float sample() {
         long var1 = System.currentTimeMillis();
         if (this.start < 0L) {
            this.from = this.pick();
            this.to = this.pick();
            this.start = var1;
         }

         float var3 = (float)(var1 - this.start) / (float)this.durationMs;
         if (var3 >= 1.0F) {
            this.from = this.to;
            this.to = this.pick();
            this.start = var1;
            var3 = 0.0F;
         }

         float var4 = var3 * var3 * (3.0F - 2.0F * var3);
         return this.from + (this.to - this.from) * var4;
      }

      private float pick() {
         return this.low + this.random.nextFloat() * (this.high - this.low);
      }
   }
}
