package com.snowy.z;

import com.snowy.Snowy;
import com.snowy.auth.S;
import com.snowy.config.Configuration;
import com.snowy.config.Property;
import com.snowy.core.event.SubscribeEvent;
import com.snowy.core.event.TickEvent;
import com.snowy.core.event.WorldEvent;
import com.snowy.gui.HudStyle;
import com.snowy.module.Mod;
import com.snowy.util.BedWarsGame;
import com.snowy.util.Bots;
import com.snowy.util.Teams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

public final class Recovered_2k extends Mod {
   private static final long COOLDOWN_MS = 10000L;
   private static final String PING_NONE = S.d("JSKM6qyZO+o=", -1991470688);
   private static final String PING_IMPORTANT = S.d("xKn7y/EKcliTxrumD3S6Ywzl", 2028008670);
   private static final String PING_ALL = S.d("713Y8n0Q", 1754140242);
   private final Property ping;
   private final Property popup;
   private final Property chainmail;
   private final Property iron;
   private final Property diamond;
   private final List<Recovered_2k.Rule> rules = new ArrayList<>();
   private final Map<String, String> lastHeld = new HashMap<>();
   private final Map<String, Long> toldAt = new HashMap<>();
   private final Map<String, Integer> armour = new HashMap<>();

   public Recovered_2k(Configuration var1) {
      super(
         var1,
         S.d("x9Be+u93oitTRStH1Muh0Q8J6+Zzaw==", -469619256),
         S.d("QwANaoFxnFnkTnmd4R0=", -679390769),
         S.d("7rJcWGwh7qN/YVmOdIvc+6aZZQFAaKrAo9ENQgQ3coq/SJuS6/3MTyZXRG38mOehCsgFRGoSzSi5sKDOCkYQIKg7", 636471018)
      );
      this.partOf(Recovered_2b.master(var1));
      this.ping = this.mode(
         S.d("gmZEZ/5pglOkFQ==", 1981344299),
         S.d("x7oktEvB6PI=", -147018460),
         S.d("WnHT2r8d", -556691552),
         new String[]{S.d("6Sxjy76DVE8=", -884936995), S.d("+xNfdvyCoHINj4mihLwhIihh", -891272788), S.d("4UIfbZ8K", 64104090)},
         S.d(
            "j6mxKe88GRdxjs5s3sBdN3d/0o/7U3MlTHAhn1i74SMJ2RJ8CAWjAomZOCj1usC8EtFiz51r3cWDpMBUbTQGwRfGgxo0wOp7/8jaii7eH3/ltxrhPyax6kOW/GcTmY+XUcxDmaU94exBiVwQQT9c/Nij0A0SCBwNwzl5EJSRKf/SFovxk/tpoWBbq/eCpIEbtRmtBD3NT1K3h7tVo0i2aBp7lPPkXPOmsnQKU9jrvOf7HiSoPjB/Uk2giQJwiQRF6+G35Rqi4jVXp3T+GVrK8PJfocg=",
            906146260
         )
      );
      this.popup = this.bool(
         S.d("vkWSk5EzT1qASQ==", 683484729),
         S.d("eiop4hR2IGOCLQ2ra7XB3TJgwdw=", -1295693202),
         false,
         S.d("MDCbZWrI/oBNp1QaTNn4g6ZCgaQowp6py5pv3FaMVO4XllCYap2Mbq+bto0kSv0ndUE3Rynn6JCDuYq8Z+QC5dZvlZOd83+wMoh+K9udGc4=", -1406579361)
      );
      Property var2 = this.bool(
         S.d("iakLWUdk8b3Itg==", 1885072484),
         S.d("PN3zHig2pzqZV44gmG494tGMQns=", -1234993677),
         true,
         S.d("xwQmLSOlrvdwlXOLmVte6/UGo0phTjeO8QY3sc9i1MeZJPq5SDCN0DEM8B5g7oEK", -2110950629)
      );
      Property var3 = this.bool(
         S.d("1JCs4shhupYfPw==", -852159839),
         S.d("wdG8w0bdolmvWCbH3Ma30Hwg10tum3CAkko=", -1781545500),
         true,
         S.d("iaDBBwHPygx6MrrVJqTo7i0QfVUE42F0ya5eN6VW7YhrU0i9o/T03AW7CcLPaGr90NHmHQ==", -392417609)
      );
      Property var4 = this.bool(
         S.d("HHHYp7GuvMyoig==", -1038790504),
         S.d("6M9fgXJmKxSEaYZPKwA6zg==", 1976501211),
         true,
         S.d("SrGMDXpt0oheLccaR9ApGpacuQBmxNGMHgoYqz0qzXvoJ3NnqXM8Eu/0", 1923463505)
      );
      Property var5 = this.bool(
         S.d("sGp1MYApkgo/aA==", -1686597276),
         S.d("CwtmMq/TSrkKGd3Aywe+EegkLaUxAVZ+Q/ixFO63", -160063642),
         true,
         S.d("6uf8LUdRY4M3X2e5M2pvWubQyTUA8WZ75OOacL3ZA6eRBp1miBFJuqeBZkQJCZVZkWpkX/a6yvs=", 522762858)
      );
      Property var6 = this.bool(
         S.d("xb6D4ZpP6OVU2g==", -1099583475),
         S.d("K4cl/7CJ", -1894405445),
         true,
         S.d("UhU0Uz0J6Pvq0BdxElQl+jSQgVCGzBT2S5lz5t202UfVyMzKrYzLbLtBKR7a8XEHvV++sdI+zjloxM0DcEUG0Er4wg+3619eWILE2+pXSsk=", -5474485)
      );
      Property var7 = this.bool(
         S.d("D74+MdevUgh7zA==", 2116825183), S.d("hfpYlH2Q", -640509914), true, S.d("b0WezbBeqVNsJq+zVkxsTjC6GXlE1TGfzC1s9A==", -353419694)
      );
      Property var8 = this.bool(
         S.d("YhQ5LGfW1grDYg==", -1194093263),
         S.d("DmYrk5wIw0csxZUufdJfFQ==", 1254887061),
         true,
         S.d("DDFHJlcGMzBu/O4ri9Zc0Os/gG5C7QHGbvkSoPfPiW9+eeVodhA=", 605133534)
      );
      Property var9 = this.bool(
         S.d("eHq5jBHQfktsSg==", 2019335374),
         S.d("Fur21VDBKDVZCItxXfBJvvoWqtmYdg==", 806805325),
         true,
         S.d("YVWFeaexr+uKF5UVcRwW10AfDNLlC+u44Yl5Vaj7juzGPjoWTPvZJnJ6qsSew64EKXk=", 12732422)
      );
      Property var10 = this.bool(
         S.d("qmf7ioCWAYVlTA==", 1433384807),
         S.d("uvA32xqP5Li0/SJMG22LrLwqWlE=", 1917821264),
         true,
         S.d("IzsB0vzTJNmSjTRHlgBTXhO4fKEqT5NeP2gQLEqLqtmh9hc9Sc80SfruHu56ZA==", -240351357)
      );
      Property var11 = this.bool(
         S.d("nTCw5yRZO4tnZQ==", 642553434),
         S.d("1iGfQLds1bwJ9kkFU/8=", 632276461),
         true,
         S.d(
            "reHPT22MoAI+nQmG4rYTqPMX2MRy3Lv4qmpU5toX5ov/fhwW5zrkvWlBPgioDuMbOKL8nniQvsONyZxqo3yuJ0xDba6DDYYcNAW/cfB2Cjw0pR03kctTc1bce7+8fCMk2HbQEiI9sQTMG5H2azv5n7XB",
            -1392405969
         )
      );
      Property var12 = this.bool(
         S.d("SxL2OSm30k9Igg==", 2084728840),
         S.d("lp8O6bVSwPTpaYl3N4deRV6kDEkUHfQO", 643541952),
         true,
         S.d("dOjCNyMTdiZV3KyE0A0uzWlJQmWj+EMRUakQJWkg89Rdl91kvg3/i5BHInlNbL8pGak=", 1617372890)
      );
      Property var13 = this.bool(
         S.d("7PoM4ET8aXipdQ==", -1430202136),
         S.d("L37m5yDWrtwm/Ac/+Pjx6Bc9Gi+j43YG", 483046984),
         true,
         S.d("ZTLtpDXcc9/RcKzPPGx2V3c8EqIyrA4RGzz0RNyY3ARalHu2GuECRJ3P9qv3OjB6y1A=", 1839410689)
      );
      Property var14 = this.bool(
         S.d("1Z0VWCtIoMOmvg==", 1859101269),
         S.d("/iZ/epbdYd63JGYepg9O70EF3oSaiBTG", 1590543698),
         true,
         S.d("0YwNrqZxL4Nfe/8hmeIJbWiJsoDji8NyVGP7gjbNNyVARTjY8NGcotPYCRpJYWCN+iY=", 1238075402)
      );
      Property var15 = this.bool(
         S.d("wTXaKx3ZnW8rKw==", -1169830190),
         S.d("cxulBtwuGec9AJ4dtWccu3LtbeIfR33orv2LTpH2", 660159498),
         true,
         S.d("xdoUVmbr1mwbuvdJSLqSYGugQsQYrH/hZ+sfMfjD3x80BUyrj0NZ1w4yLT36JIjoH/cJ6nvElV8=", -1016868843)
      );
      Property var16 = this.bool(
         S.d("RugWiVjf0DvXPw==", -1309366574),
         S.d("pbRKwFUx55LkpSnqpixJggb3PLM7m5homkcQuw==", 2109347177),
         true,
         S.d("0XCgJJvoPOKQJPdA8vTJYxczAvIsqsS8pK/4q7z4+/shZwH+jmijHKtWPI3zLHwlPxXf+kH2", 899612464)
      );
      Property var17 = this.bool(
         S.d("GKRP57S8iyJXig==", -1745874852),
         S.d("VQgRNm8cAM4V/KTC", -1057014394),
         true,
         S.d("p9Dmlt7pBb7DmaZWk9c2I1UDqaMzsa79mAQ1LYiESgQ7GA1KggY=", -1254511278)
      );
      Property var18 = this.bool(
         S.d("YWUcgb7OOfr9Uw==", -972159289),
         S.d("8QYARcrGasoXfs25mNdTzaOcKzfyLJdu", 525129929),
         true,
         S.d("j7tv5irwx1OCjp4iXD/0bb/okePujYUn9kzFVnfb8WR8Hcyi7urXwh2E6Gbu1MeybJo=", 1996680276)
      );
      Property var19 = this.bool(
         S.d("60eH9skEhRNsWg==", -1344909694),
         S.d("3tbttrsFKVMt7Qdap2GuKfbOpj+b0r639RBHWw==", -272742878),
         true,
         S.d(
            "RF8K/8Q1VEqUeoYpaJmgrGOgFtgON8NFSKWB9w5ixfOAYywxReeO11ZMo/MotTrg4CUwKDcgCdu1CKGs/VhBIyBTaMeB/d8YczxHTBNTOMyoz8hmzgTOCSER20TluAUql1Qi1j7m",
            1189457833
         )
      );
      this.chainmail = this.bool(
         S.d("YWBczSnZQB37UQ==", 1270165202),
         S.d("A3CdAZQYA1yQW09oEbSswXCDUlKll0CyaO5ASSQD", 661426860),
         true,
         S.d("Mawy/G/gsazDOev3e65rTc5r24dUqk9nsmf7J0JUG5MLdlw1JQClBmYNt04ZXlQUjGlGBXyu6rk5htT4ogKlVAHwA1gkmI6f6QfRcMxByPWSNTpq", 15783332)
      );
      this.iron = this.bool(
         S.d("490ahwwICAso6Q==", 1847989865),
         S.d("QhzSQDvEv0CQE8nMojSV/UXQBN8=", 381059174),
         true,
         S.d("wF12X/E8zdhe7XmPXb04WTTeXqk43x/j1l6Dshg5HCpBf3PNkyJyqMb5BWQudVrzRcaBICxBrWobDtLKCOX5ZayD45SwWRgyyWo=", -1134670893)
      );
      this.diamond = this.bool(
         S.d("gB0QV5I3eNKaeQ==", -1080047666),
         S.d("8aFXo+1xIn36hm07EAERp/5SXxPoThOvtTE=", -188165049),
         true,
         S.d("NLZRXC+wsrewY6DwhZrQ+s8honK+shT31n3jEng1xUhxCJ6f6CfG1Pgb7k5yuOL0BVO8SLYNi9dL2sPuTROUjkLYslSP4Olf+L+/3dZmA48=", -631053593)
      );
      this.named(
         S.d("pmjLh7r/1MoeYrt+ZQiv3jyAVJda4zhd", 8597536),
         S.d("g3e3IH0TDcJEtTanXFOXiKyMaNgjdR3TuNyFow==", -1949840776),
         true,
         var18,
         S.d("iINc1h6eThX8JxZpdym+X8OupmWkHafk", -1648052148)
      );
      this.named(
         S.d("IB2DciHr3i1EvhbC98YQc71/Z7+h/d+GJRoHyA==", -36590716),
         S.d("wmeYlM3SQhdFPL2tz83eHabhchE7hTx4jNZSJnVWofY=", -1789399308),
         true,
         var16,
         S.d("8s3OBejMW8C4wUVt3Dn4K8dopahJU3GYrhWZDg==", 1288968286)
      );
      this.named(
         S.d("ld8m0pu6e6lljmY9RyjjWWOWe/PdzeNusKEzWr/+", -1091631496),
         S.d("+jAEPgkasooNwNb8KKnPofdk4p/3MwfWxvqd2metPC6F5A==", 1191885284),
         false,
         var19,
         S.d("LGXGp3spga92pswQV0B5vv6JgiQvii43lmVvsiix", -1855913151)
      );
      this.named(
         S.d("0/sQq3zyYkGi6pCp3xit3AAeSFsTxFFoBpwFfnvA/S0pNi7sSy4=", 588873438),
         S.d("FzllajIvAdRqqRxDwrVZFaPj53qmZpVYEy61M7BRy0N16lmS0Zc3fD8q", -1573190593),
         false,
         var19,
         S.d("9ZbqQmtQFbDc9vuTmy8=", 1848999311)
      );
      this.named(
         S.d("tWimCPK76K1LpGqvwJ68l3jCLZM=", 439867157),
         S.d("CeiOas6XTnBrvrJ58H7f/CJkDvdZr2u8", -237667329),
         false,
         var19,
         S.d("LdBJPPP85+mrndnSaljhS5qoeLI=", -1610524620)
      );
      this.named(
         S.d("0Izf2vJ5sBBK9TgOjHDTQuvEduCN+vkoUm4=", -1075286644),
         S.d("Qt6o/PqtbMBtIjzhMTFkXHT0S9kq1zxrMn5CDe0v", 1762528375),
         false,
         var19,
         S.d("etmDjsQhH4JGDRf6vVvwv4wUFCJU9bdgqM4=", 972208309)
      );
      this.named(
         S.d("taa+S/NWskn7D8IC6McbCpKhQMSd5oxpR9T1cg==", 2033266947),
         S.d("NfqasptOUkiyEnhHKZlJ0Oldl+63xhZQXtVaWIsuOko=", 772134474),
         false,
         var19,
         S.d("dedrNtCrNvwdU7s2qZzv2+xMBpg=", -539230346)
      );
      this.named(
         S.d("6pWsDmEY2RmhdOz9pE8nf1yzl3/aubvpZcQCYyd5SdhohfvImLeAJw==", 707027810),
         S.d("8qlB8+xXJkBURA9KutD5aO/f/OYcywOAeKGf+lz1YMUrgdz8u5hMVNTNBuQ=", -1342675035),
         false,
         var19,
         S.d("Cv6WjjBGHsXbdt/3Q5I=", -1107484221)
      );
      this.named(
         S.d("SducFFnwd+BqSCV5ZNvgbyJg70u4fh7TDbc=", 1529664894),
         S.d("mRiWAAYnq71sXfrWnfs/pxA1tUh0B73cVYNW3+gS", -1040306528),
         false,
         var19,
         S.d("Bio982wim+3AZhOTv+FPQlGAJqKNsYTgb0U=", -594603826)
      );
      this.named(
         S.d("pqEloAF6pO1iQj5bHK+VGg==", 924188126), S.d("aRv8BTIwW6CiKLPs/g3IZKpGnKY=", 147566061), false, var19, S.d("y6652HvS7SgYWfD+TPYB5A==", -205064131)
      );
      this.named(
         S.d("8Xae/despZZx7gE6f637qDxlrbdZd1uo/BM+Kg==", -978964056),
         S.d("kkny7hLiFW29YQ3mYk7/UzvchI50d7KaxqCku13jB18=", -1378024172),
         false,
         var19,
         S.d("TiieXBrQf78pOCojNQIN6KqTvb7HeIxZpHchaw==", 331007973)
      );
      this.named(
         S.d("pdb81OBlgzXZoIkcsBRpRha5T+T5It0DFRr/wRtPeUYXyRRvaMLCTgALLlgpu3wlmJTGDlnwtHUg7Q==", -1608491898),
         S.d("LQbnKg9cw1GALcD2hwR6mGKSKSGD3lxNTWycEHQQPq6ofJ8oaQbEXT8ktGSF1MHXHRuU8LKLFSWuxrSG+f0=", -809464890),
         false,
         var19,
         S.d("r1C7Aswuca6RBVo5QuZb+3ugtmFVii8CTPdILd1K2fNkKdNmAwW24jDMxlcUWySG0uuT3eMOFk5ciQ==", 1361038678)
      );
      this.named(S.d("CEx5wGbxqsS68MkJWXU=", -753487517), S.d("wfUyc/ytdkHhwZIB3UkKp+K4", 1736292808), false, var19, S.d("aMxtc8lc9klrvxiYojk=", -810044333));
      this.named(
         S.d("P3QhkfJmDrgb56Id1i6o1w==", 459309358),
         S.d("OrmNQvlt+OeqeKv2Fo1zkXXdFMtN4OI2+UXZHqzRdlc=", -1726688368),
         false,
         var19,
         S.d("oBmIeFRvIcQJrBVn6wmp/A==", -1274451949)
      );
      this.named(
         S.d("dTq2MFtuN/LZV4hVggPEgrDXurnj/A==", -1843467639),
         S.d("J42jPZDtIqCOUmWOJ8+kqhpK+eBYEMwynd4=", -1886951644),
         false,
         var19,
         S.d("xSl6xK9+vCJM+keyO4p2x9ot1D1c1A==", 309194839)
      );
      this.rules
         .add(
            new Recovered_2k.Rule(
               S.d("XEgA5p9IkP1cWUbPEJB9N3x/AFZLMn/lWhuImtA6SYu6HQ==", 591341889),
               S.d("u+30+dD+lQutMNQV66pR/UIROW6hA4GUzugkEe5Rd21yIWboZc8=", 1314414953),
               true,
               var11,
               null,
               S.d("i1Vt2IN5j7Y=", -484770974),
               true
            )
         );
      this.rules
         .add(
            new Recovered_2k.Rule(
               S.d("PE5JpIX0fa6JR9CykmHQTsRXHhTGmQ5U", -2105907913),
               S.d("WMUAQfiVwr11bkqv/tDLhzeHb+ZuD/97gwkHHA==", -177269450),
               true,
               var11,
               null,
               S.d("hBCICVPsocJIoA==", -2008485720),
               true
            )
         );
      this.rules
         .add(
            new Recovered_2k.Rule(
               S.d("qQX8tVj7+6AJTt3nC5I29vU6x+1s+qyClZH/D6xllUwNONtisaQ=", 1101889434),
               S.d("ytesAFHyo4njNxa7cV5k8bb2s12xgkUrrb+jrwwEwQLyPIR6qGJfEb7k", 1179600729),
               true,
               var11,
               null,
               S.d("6F09We4Cqxyvtu2rwyx75XNg9IptVFsV", 1120700008),
               true
            )
         );
      this.item(S.d("vei0q1hEkZkxBU3d5ywCfeHwAe8=", -1847500568), S.d("1+zCw1YzYUlQjaPy9pZmQBUBc1c9mhar", -1497815769), false, var2, Items.iron_sword);
      this.item(
         S.d("Q5FQMfTAnmvzMUXoWG/VvRZADdW4YOV5HlM=", 1988668644), S.d("0hr1fx5X1y5lVUq9Qyvw10ApH4q4ezqBXqbKQ1cM", 232835745), true, var3, Items.diamond_sword
      );
      this.item(S.d("fap3kDpmSMPCriS2Ip3BLw==", 1567868711), S.d("JenmWWva9y8MJFgdETMIEij8C+k=", 51524978), false, var4, Items.fire_charge);
      this.item(
         S.d("d2vzXnVULXLCoFh+Cj8GP1FT6TRGGvoWp9vzNc9e", 1566488464),
         S.d("yzFrk02NsCijC38LlwYlymijM49kVc62aiivDkBDeY9lWA==", -1972265981),
         false,
         var5,
         Items.stick
      );
      this.item(S.d("9x493USM", -968973444), S.d("Xl5TVQo0ukvBhQ==", -2086085481), false, var6, Items.bow);
      this.item(S.d("HfgP9Vov", -1167575943), S.d("JV8B7RfnW2EwjQR89VW4a+aQ", 40347212), false, var7, Item.getItemFromBlock(Blocks.tnt));
      this.item(
         S.d("qjLpeA2sBvZaH15sdpfC+h7qCXtELr4q", -184633601), S.d("oK6mprq37ysU9K23Khj/vboO2gUjpHi5hRZtEw==", 1053456967), false, var12, Items.golden_apple
      );
      this.item(
         S.d("edCsRMltU51HULUOQhDCOTuyR6aRQgxS", -2142837451), S.d("rVZZbSbNeIEbQI1kxwZ+wMfS2PNNu52hYOw88g==", 406953051), false, var13, Items.water_bucket
      );
      this.item(
         S.d("PycPgv/BFHClIVFIL6b4Slid2NmM7l4U", 1576256777), S.d("gNL0vPnWLR81HmC56kTVX0BpgVXFXn5Erhgt4Q==", -710107921), false, var14, Items.golden_pickaxe
      );
      this.item(
         S.d("FsMxx+seaDEgzmFOFUSxJaic+6OJ4VvxIFwGDurR", 933676584),
         S.d("LivctK5Lyqz9+ayJbfns69RuHixNprJgJHfoC4jD6ckpyg==", -194731533),
         false,
         var15,
         Items.diamond_pickaxe
      );
      this.item(S.d("Ii5Lz1Q77wawqDwV", -1009536099), S.d("yWkK7CP4mssIXbVFOQADhg==", -1475736806), false, var17, Items.snowball);
      this.item(S.d("6h9/dpBvjwE=", 1874519574), S.d("3BT/LsPtIpIZod6R", 1751322046), false, var11, Items.milk_bucket);
      this.item(S.d("WR2aeOdEomzyHl6QA7XUAYhxysq5fg==", 585809701), S.d("xCElJdChF9zbHwxtNDqy7vgZtIdHhbn8tW0=", -1589870829), true, var9, Items.ender_pearl);
      this.item(S.d("2NWqSTz9dyx7a17rjbc8VLcZahI=", 1677173497), S.d("O5OPrp5L/rdBAMOPNBcbKx0dfcLGdx9S", -1117861997), true, var10, Items.egg);
      this.item(
         S.d("RA5596bCWPKpJy5pzH4pww==", -799099552), S.d("6/h8e8UhJdoHbiTtLHX/C5V/Vhw=", -540804915), true, var8, Item.getItemFromBlock(Blocks.obsidian)
      );
   }

   private void named(String var1, String var2, boolean var3, Property var4, String var5) {
      this.rules.add(new Recovered_2k.Rule(var1, var2, var3, var4, null, var5, false));
   }

   private void item(String var1, String var2, boolean var3, Property var4, Item var5) {
      this.rules.add(new Recovered_2k.Rule(var1, var2, var3, var4, var5, null, false));
   }

   @Override
   protected void onEnable() {
      this.forget();
   }

   @SubscribeEvent
   public void onWorldLoad(WorldEvent.Load var1) {
      this.forget();
   }

   private void forget() {
      this.lastHeld.clear();
      this.toldAt.clear();
      this.armour.clear();
   }

   @SubscribeEvent
   public void onTick(TickEvent.ClientTickEvent var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      if (var1.phase == TickEvent.Phase.END && this.on() && var2.theWorld != null && var2.thePlayer != null) {
         if (!BedWarsGame.running()) {
            this.forget();
         } else {
            for (EntityPlayer var4 : var2.theWorld.playerEntities) {
               if (var4 != var2.thePlayer && !var4.isDead && !Bots.isBot(var2, var4) && !Teams.isTeammate(var2, var4)) {
                  String var5 = var4.getName();
                  ItemStack var6 = var4.getHeldItem();
                  Recovered_2k.Rule var7 = var6 == null ? null : this.ruleFor(var6);
                  String var8 = this.lastHeld.put(var5, var7 == null ? null : var7.name);
                  if (var7 != null && !var7.name.equals(var8) && var7.toggle.getBoolean()) {
                     Long var9 = this.toldAt.get(var5 + '\u0000' + var7.name);
                     long var10 = System.currentTimeMillis();
                     if (var9 == null || var10 - var9 >= 10000L) {
                        this.toldAt.put(var5 + '\u0000' + var7.name, var10);
                        this.tell(var2, var4, itemText(var7, var6), var7.important);
                     }
                  }

                  int var12 = armourTier(var4.getCurrentArmor(1));
                  Integer var13 = this.armour.get(var5);
                  if (var13 == null || var12 > var13) {
                     this.armour.put(var5, var12);
                     if (var12 > (var13 == null ? 0 : var13) && this.armourOn(var12)) {
                        this.tell(
                           var2,
                           var4,
                           var12 == 3
                              ? S.d("J+JNyWPD5e6UU9B0/O4xIarskMFfRTGnia5r0SI7", 443768852)
                              : (
                                 var12 == 2
                                    ? S.d("6a/PkkCakkXTi3BXhMGLRpUfrmlMe8z4", -1187199237)
                                    : S.d("6o1coe/w+QEyGotpO8NXRZzi6sHkJnK2zPTQeOfjxpByzQ==", 242641818)
                              ),
                           var12 == 3
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private Recovered_2k.Rule ruleFor(ItemStack var1) {
      String var2 = EnumChatFormatting.getTextWithoutFormattingCodes(var1.getDisplayName()).toLowerCase(Locale.ROOT);
      boolean var3 = var1.getItem() instanceof ItemPotion;

      for (Recovered_2k.Rule var5 : this.rules) {
         if (var5.nameHas != null && (var3 || !var5.potion) && var2.contains(var5.nameHas)) {
            return var5;
         }
      }

      for (Recovered_2k.Rule var7 : this.rules) {
         if (var7.item != null && var7.item == var1.getItem()) {
            return var7;
         }
      }

      return null;
   }

   private static String itemText(Recovered_2k.Rule var0, ItemStack var1) {
      if (var1.getItem() == Items.bow && var1.isItemEnchanted()) {
         int var2 = var1.getEnchantmentTagList() == null ? 0 : var1.getEnchantmentTagList().tagCount();
         if (var2 == 1) {
            return S.d("bpu2+gHXUmSEO/0+vCVktH82nviJcw==", 467061255);
         }

         if (var2 >= 2) {
            return S.d("37BOqqjFq+rK45cx6/YX65bFLrk4aw==", -481031865);
         }
      }

      return var0.shown;
   }

   private static int armourTier(ItemStack var0) {
      if (var0 != null && var0.getItem() instanceof ItemArmor) {
         ArmorMaterial var1 = ((ItemArmor)var0.getItem()).getArmorMaterial();
         return var1 == ArmorMaterial.DIAMOND ? 3 : (var1 == ArmorMaterial.IRON ? 2 : (var1 == ArmorMaterial.CHAIN ? 1 : 0));
      } else {
         return 0;
      }
   }

   private boolean armourOn(int var1) {
      return var1 == 3 ? this.diamond.getBoolean() : (var1 == 2 ? this.iron.getBoolean() : var1 == 1 && this.chainmail.getBoolean());
   }

   private void tell(Minecraft var1, EntityPlayer var2, String var3, boolean var4) {
      int var5 = Math.round(var2.getDistanceToEntity(var1.thePlayer));
      String var6 = HudStyle.displayName(var2);
      var1.thePlayer
         .addChatMessage(
            new ChatComponentText(
               S.d("q/V1A0zZkxnORBsVA4nDIw==", 766735857)
                  + var6
                  + S.d("SFbPoMeN7iA2fmRHN7c=", -416947170)
                  + var3
                  + S.d("cpZsOW7U61VhO9w8", -1113341781)
                  + var5
                  + S.d("muB8seJCMRU=", 289470373)
            )
         );
      if (this.popup.getBoolean() && Snowy.instance.getModuleHud() != null) {
         Snowy.instance
            .getModuleHud()
            .pushCard(EnumChatFormatting.getTextWithoutFormattingCodes(var6), var3 + S.d("HxJteDnFf/Y=", -459932695) + var5 + S.d("rV4sLA==", 221435625), false);
      }

      String var7 = this.ping.getString();
      if (S.d("bTiwLQbz", -1432218761).equals(var7) || S.d("71Jr9HlJW/lzMpNqe7KAh2qW", -1841951933).equals(var7) && var4) {
         var1.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation(S.d("vcjWYbunO/8kwWZGjMJKReUt1YU=", 39499027)), 1.0F));
      }
   }

   private static final class Rule {
      final String name;
      final String shown;
      final boolean important;
      final Property toggle;
      final Item item;
      final String nameHas;
      final boolean potion;

      Rule(String var1, String var2, boolean var3, Property var4, Item var5, String var6, boolean var7) {
         this.name = var1;
         this.shown = var2;
         this.important = var3;
         this.toggle = var4;
         this.item = var5;
         this.nameHas = var6;
         this.potion = var7;
      }
   }
}
