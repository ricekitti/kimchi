package com.snowy.inject;

import com.snowy.auth.Licensing;
import com.snowy.auth.S;
import com.snowy.auth.SnowyName;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Point2D.Float;
import java.awt.geom.RoundRectangle2D.Double;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;

final class LoaderWindow {
   private static final Color BG = new Color(791590);
   private static final Color CARD = new Color(1385022);
   private static final Color CARD_HI = new Color(1978194);
   private static final Color TEXT = new Color(15397371);
   private static final Color MUTED = new Color(9412798);
   private static final Color ACCENT = new Color(4891632);
   private static final Color ACCENT_HI = new Color(7978742);
   private static final int W = 540;
   private static final int H = 360;
   private static final Color SNOW_PINK = new Color(16757716);

   static void open() {
      SwingUtilities.invokeLater(new Runnable() {
         @Override
         public void run() {
            LoaderWindow.build();
         }
      });
   }

   static void shot(final File var0) throws Exception {
      final Image var1 = loadIcon();
      SwingUtilities.invokeAndWait(new Runnable() {
         @Override
         public void run() {
            try {
               JFrame var1x = new JFrame();
               var1x.setUndecorated(true);
               var1x.setBackground(new Color(0, 0, 0, 0));
               var1x.setSize(540, 360);
               LoaderWindow.Root var2 = new LoaderWindow.Root(var1x, var1, true);
               var1x.setContentPane(var2);
               var1x.setLocation(-20000, -20000);
               var1x.setVisible(true);
               var2.keyField.setText(S.d("5XI4kJzsKutCsvNKCWWtHoOkf6+ZJsT6RSAPCYth2B0U6cjVy/Ab16cq+1lbhHgOeVV44QGSoOevKg==", 897136226));
               var2.revalidate();
               var2.repaint();
               BufferedImage var3 = new BufferedImage(540, 360, 2);
               Graphics2D var4 = var3.createGraphics();
               var2.printAll(var4);
               var4.dispose();
               var0.getParentFile().mkdirs();
               ImageIO.write(var3, S.d("bzkAHD3k", -416623558), var0);
               var1x.dispose();
               System.out.println(S.d("kO1nSWfqe9gvVvdIf5l9B//JYj5WrLNdaJ16wLZal4oQdg==", -1688365421) + var0);
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }
      });
   }

   private static void build() {
      Image var0 = loadIcon();
      JFrame var1 = new JFrame(S.d("t0UfuMNln4KPBBUjwqnpFKNmp61RRV0gAaDoJu3X", -1231003592));
      var1.setUndecorated(true);
      var1.setDefaultCloseOperation(3);
      var1.setBackground(new Color(0, 0, 0, 0));
      if (var0 != null) {
         var1.setIconImage(var0);
      }

      var1.setSize(540, 360);

      try {
         var1.setShape(new Double(0.0, 0.0, 540.0, 360.0, 18.0, 18.0));
      } catch (Throwable var3) {
      }

      var1.setContentPane(new LoaderWindow.Root(var1, var0));
      var1.setLocationRelativeTo(null);
      var1.setVisible(true);
   }

   private static Image loadIcon() {
      try {
         return ImageIO.read(LoaderWindow.class.getResourceAsStream(S.d("/KT9Rv3zcocKGIEKSnlxBsEW0JDfj6p5VP/McdF7", 1915089851)));
      } catch (Throwable var1) {
         return null;
      }
   }

   private static String version() {
      try {
         return S.d("GJ3yAJYrZ1a394AysWo=", 766909086);
      } catch (Throwable var1) {
         return "";
      }
   }

   private static final class Bar extends JComponent {
      private Timer timer;
      private float target;
      private float shown;

      private Bar() {
      }

      void begin() {
         this.target = 0.0F;
         this.shown = 0.0F;
         this.setVisible(true);
         if (this.timer == null) {
            this.timer = new Timer(16, new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent var1) {
                  float var2 = Bar.this.target - Bar.this.shown;
                  Bar.this.shown = Math.abs(var2) < 0.001F ? Bar.this.target : Bar.this.shown + var2 * 0.18F;
                  Bar.this.repaint();
               }
            });
         }

         this.timer.start();
         this.repaint();
      }

      void setProgress(float var1) {
         this.target = Math.max(this.target, Math.min(1.0F, Math.max(0.0F, var1)));
      }

      void stop() {
         if (this.timer != null) {
            this.timer.stop();
         }

         this.setVisible(false);
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var3 = this.getWidth();
         int var4 = this.getHeight();
         var2.setColor(new Color(1581884));
         var2.fillRoundRect(0, 0, var3, var4, var4, var4);
         if (this.shown > 0.0F) {
            int var5 = Math.max(var4, Math.round(var3 * this.shown));
            var2.setColor(LoaderWindow.ACCENT);
            var2.setComposite(AlphaComposite.getInstance(3, 0.9F));
            var2.fillRoundRect(0, 0, Math.min(var3, var5), var4, var4, var4);
         }

         var2.dispose();
      }
   }

   private static final class GameCard extends JComponent {
      private String pid;
      private String label = S.d("ZUSJuiljMlClJVFj5HXqhwtRueIl5XIudZBevCpw", 1407880910);
      private boolean empty = true;
      private boolean hover;
      private Runnable onClick;

      GameCard() {
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               GameCard.this.hover = true;
               GameCard.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               GameCard.this.hover = false;
               GameCard.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent var1) {
               if (GameCard.this.onClick != null) {
                  GameCard.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable var1) {
         this.onClick = var1;
      }

      void set(String var1, String var2, boolean var3) {
         this.pid = var1;
         if (var2 != null) {
            this.label = var2;
         }

         this.empty = var3 || var1 == null;
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         int var3 = this.getWidth();
         int var4 = this.getHeight();
         var2.setColor(this.hover ? LoaderWindow.CARD_HI : LoaderWindow.CARD);
         var2.fillRoundRect(0, 0, var3, var4, 12, 12);
         var2.setColor(this.hover ? LoaderWindow.ACCENT : new Color(2767964));
         var2.setStroke(new BasicStroke(1.0F));
         var2.drawRoundRect(0, 0, var3 - 1, var4 - 1, 12, 12);
         if (this.empty) {
            var2.setColor(LoaderWindow.MUTED);
            var2.setFont(new Font(S.d("aVeh4lkafDKYqceHo8ZuqA==", -317005051), 0, 13));
            String var5 = S.d("ydTo25tVPv7qDr6vsVU01fiWRfOp6mNQejNiun+p7ozeR29t61udfcm2PQC+Udao6VLibBTqGD5BXaUkusyl5CYchoo=", -1678286191);
            var2.drawString(var5, 16, var4 / 2 + 5);
         } else {
            var2.setColor(LoaderWindow.ACCENT);
            var2.fillOval(16, var4 / 2 - 5, 10, 10);
            var2.setColor(LoaderWindow.TEXT);
            var2.setFont(new Font(S.d("i91UolqnyrI0rkdEyoIxyQ==", -1722292491), 1, 16));
            var2.drawString(
               this.label.contains(S.d("XktnLbA8JS/bzQ==", -2071552623)) ? this.label : this.label + S.d("rfHjwUCEL/csWhRBfczh9Q==", 293135595),
               36,
               var4 / 2 - 2
            );
            var2.setColor(LoaderWindow.MUTED);
            var2.setFont(new Font(S.d("z/UQmZCjz2R777nmYk6p+g==", 1089127792), 0, 12));
            var2.drawString(
               S.d("DGuMfZRw7FY=", -91577567) + this.pid + S.d("SmWU15w+KNMtLlMvTl150YjnhrWQkpvJWhYsRb/SvtVpieQHpMsONA==", 166129497), 36, var4 / 2 + 15
            );
         }

         var2.dispose();
      }
   }

   private static final class IconButton extends JComponent {
      private final char glyph;
      private boolean hover;
      private Runnable onClick;

      IconButton(char var1) {
         this.glyph = var1;
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               IconButton.this.hover = true;
               IconButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               IconButton.this.hover = false;
               IconButton.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent var1) {
               if (IconButton.this.onClick != null) {
                  IconButton.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable var1) {
         this.onClick = var1;
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var3 = this.getWidth();
         int var4 = this.getHeight();
         if (this.hover) {
            var2.setColor(this.glyph == 'x' ? new Color(12597547) : new Color(2504015));
            var2.fillRoundRect(0, 0, var3, var4, 8, 8);
         }

         var2.setColor(this.hover ? Color.WHITE : LoaderWindow.MUTED);
         var2.setStroke(new BasicStroke(1.6F));
         byte var5 = 6;
         if (this.glyph == 'x') {
            var2.drawLine(var5, var5, var3 - var5, var4 - var5);
            var2.drawLine(var3 - var5, var5, var5, var4 - var5);
         } else {
            var2.drawLine(var5, var4 / 2, var3 - var5, var4 / 2);
         }

         var2.dispose();
      }
   }

   private static final class PillButton extends JComponent {
      private String text;
      private boolean hover;
      private boolean enabledBtn = true;
      private Runnable onClick;

      PillButton(String var1) {
         this.text = var1;
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               PillButton.this.hover = true;
               PillButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               PillButton.this.hover = false;
               PillButton.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent var1) {
               if (PillButton.this.enabledBtn && PillButton.this.onClick != null) {
                  PillButton.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable var1) {
         this.onClick = var1;
      }

      void setText(String var1) {
         this.text = var1;
         this.repaint();
      }

      void setEnabledBtn(boolean var1) {
         this.enabledBtn = var1;
         this.setCursor(Cursor.getPredefinedCursor(var1 ? 12 : 0));
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         int var3 = this.getWidth();
         int var4 = this.getHeight();
         var2.setColor(!this.enabledBtn ? new Color(1713984) : (this.hover ? LoaderWindow.ACCENT_HI : LoaderWindow.ACCENT));
         var2.fillRoundRect(0, 0, var3, var4, var4, var4);
         var2.setColor(!this.enabledBtn ? LoaderWindow.MUTED : new Color(528927));
         var2.setFont(new Font(S.d("V5SPflzWmZNX2ekCtDsP5g==", -2122867785), 1, 15));
         int var5 = var2.getFontMetrics().stringWidth(this.text);
         int var6 = var2.getFontMetrics().getAscent();
         var2.drawString(this.text, (var3 - var5) / 2, (var4 + var6) / 2 - 2);
         var2.dispose();
      }
   }

   private static final class Root extends JPanel {
      private final JFrame frame;
      private final Image icon;
      private final LoaderWindow.GameCard card = new LoaderWindow.GameCard();
      private final LoaderWindow.Bar bar = new LoaderWindow.Bar();
      private final LoaderWindow.PillButton activateBtn = new LoaderWindow.PillButton(S.d("pPH1peXWhNy463QKh0yGzg==", -510239544));
      private final JTextField keyField = new JTextField();
      private boolean licenseMode;
      private boolean nameMode;
      private String machineId = "";
      private String status = S.d("M4NLCDdSGqyDdt0v/zjlLbTUOGG5Sx2y5+IrM+uf7IeQSHH7pKg=", 2117144535);
      private boolean busy;
      private final boolean shotMode;

      Root(JFrame var1, Image var2) {
         this(var1, var2, false);
      }

      Root(final JFrame var1, Image var2, boolean var3) {
         this.frame = var1;
         this.icon = var2;
         this.shotMode = var3;
         this.setLayout(null);
         this.setBackground(LoaderWindow.BG);
         LoaderWindow.IconButton var4 = new LoaderWindow.IconButton('-');
         LoaderWindow.IconButton var5 = new LoaderWindow.IconButton('x');
         var4.setBounds(486, 12, 20, 20);
         var5.setBounds(510, 12, 20, 20);
         var4.onClick(new Runnable() {
            @Override
            public void run() {
               var1.setState(1);
            }
         });
         var5.onClick(new Runnable() {
            @Override
            public void run() {
               System.exit(0);
            }
         });
         this.add(var4);
         this.add(var5);
         this.card.setBounds(44, 165, 452, 62);
         this.card.onClick(new Runnable() {
            @Override
            public void run() {
               Root.this.inject();
            }
         });
         this.card.setVisible(false);
         this.add(this.card);
         this.keyField.setBounds(44, 168, 452, 40);
         this.keyField.setBackground(LoaderWindow.CARD);
         this.keyField.setForeground(LoaderWindow.TEXT);
         this.keyField.setCaretColor(LoaderWindow.TEXT);
         this.keyField.setSelectionColor(LoaderWindow.ACCENT);
         this.keyField.setFont(new Font(S.d("gHqArs17lafFw09SK2vfXw==", -1428359232), 0, 16));
         this.keyField.setHorizontalAlignment(0);
         this.keyField
            .setBorder(
               BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(2767964), 1, true), BorderFactory.createEmptyBorder(4, 12, 4, 12))
            );
         this.keyField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent var1) {
               if (Root.this.nameMode) {
                  Root.this.saveName();
               } else {
                  Root.this.activate();
               }
            }
         });
         this.keyField.setVisible(false);
         this.add(this.keyField);
         this.activateBtn.setBounds(44, 222, 452, 42);
         this.activateBtn.onClick(new Runnable() {
            @Override
            public void run() {
               if (Root.this.nameMode) {
                  Root.this.saveName();
               } else {
                  Root.this.activate();
               }
            }
         });
         this.activateBtn.setVisible(false);
         this.add(this.activateBtn);
         this.bar.setBounds(44, 306, 452, 7);
         this.bar.setVisible(false);
         this.add(this.bar);
         this.dragging();
         if (var3) {
            this.enterLicenseMode();
         } else {
            this.checkLicence();
         }
      }

      private void checkLicence() {
         this.busy = true;
         this.status = S.d("qUXd3wVx2LRT8t2NejgfUQzEugqcyk9etG5QuPBxGTQ02IfJEI0=", 1829964862);
         this.repaint();
         (new SwingWorker<Boolean, Void>() {
            protected Boolean doInBackground() {
               try {
                  Licensing.enforce(Licensing.defaultGameDir());
               } catch (Throwable var2) {
               }

               return Licensing.ok();
            }

            @Override
            protected void done() {
               Root.this.busy = false;

               boolean var1;
               try {
                  var1 = this.get();
               } catch (Exception var3) {
                  var1 = false;
               }

               if (var1) {
                  Root.this.afterLicensed();
               } else {
                  Root.this.enterLicenseMode();
               }
            }
         }).execute();
      }

      private void enterLicenseMode() {
         this.licenseMode = true;
         this.machineId = Licensing.machineId();
         this.card.setVisible(false);
         this.bar.setVisible(false);
         this.keyField.setVisible(true);
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = S.d("n8TbSSRwaPT21YnADxayuSQVMEEI5bQHrlwIzi0emcvC7ar8u4lhliNzwOzT+7DV5ibJY42oO9BM8pbwOogo600pjKw10/5NoSubjkN48VT50Yr6", -316940371);
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void afterLicensed() {
         this.busy = true;
         this.status = S.d("serc90wHkIHkMuRgt7e9NuT8qWZByj2yIZJW0S5HSevvKFum5c4CNo5/URisV+0j8qOnHUhOR1g=", -1440541660);
         this.repaint();
         (new SwingWorker<SnowyName.Result, Void>() {
            protected SnowyName.Result doInBackground() {
               return SnowyName.get(Licensing.defaultGameDir());
            }

            @Override
            protected void done() {
               Root.this.busy = false;

               SnowyName.Result var1;
               try {
                  var1 = this.get();
               } catch (Exception var3) {
                  var1 = null;
               }

               if (var1 != null && var1.error == null && var1.name == null) {
                  Root.this.enterNameMode();
               } else {
                  Root.this.enterInjectMode();
                  Root.this.detect();
               }
            }
         }).execute();
      }

      private void enterNameMode() {
         this.nameMode = true;
         this.licenseMode = false;
         this.card.setVisible(false);
         this.bar.setVisible(false);
         this.keyField.setText("");
         this.keyField.setVisible(true);
         this.activateBtn.setText(S.d("6EFA0ZvRIfw1it5hAZitpXgD", 1698433410));
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = S.d(
            "SzcZR76Hk8D426SE2pEJ1ljdSB5K8n3MEIdYRxesclYf61c0x2ZHpjOvt7G2zlBOiIrVjQUE+G8gfQf+x2i86NU0iNc20SU6VSrA0OGJQfDHe873Bv02FXjJJNFK2Qw9AloV4Q==", -725735727
         );
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void saveName() {
         if (!this.busy && this.nameMode) {
            final String var1 = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (!SnowyName.VALID.matcher(var1).matches()) {
               this.status = S.d("gNQHoWAkNfVY/VAfn3aJH3iJnURGvoIrtVkQDJbrCQABtJigoVRV1ikbIHXscFLkFck=", 1149259098);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("atbjUSeKB/g20IulBgyEcYpI", -681838381);
               this.repaint();
               (new SwingWorker<SnowyName.Result, Void>() {
                     protected SnowyName.Result doInBackground() {
                        return SnowyName.set(Licensing.defaultGameDir(), var1);
                     }

                     @Override
                     protected void done() {
                        Root.this.busy = false;

                        SnowyName.Result var1x;
                        try {
                           var1x = this.get();
                        } catch (Exception var3) {
                           var1x = new SnowyName.Result(null, S.d("Wy4/S8ipVnOvZgJ7", -626400573));
                        }

                        if (var1x.error == null) {
                           Root.this.activateBtn.setText(S.d("LDpyCZLMQYXFIUUw+LT9nA==", 708055071));
                           Root.this.enterInjectMode();
                           Root.this.detect();
                        } else {
                           Root.this.activateBtn.setEnabledBtn(true);
                           Root.this.status = S.d("s6UmzNjewmM6XJNHgtQTW9P4/EU=", -1820376128).equals(var1x.error)
                              ? S.d("hHQTnZG7//IWr1GHSmzeNZax//pxkr5Q8GVpBx+U8YgwFxP2k29OmbT9558TFCKn8M4PEitdbcfZjJ7Zwnh97g==", -186085588)
                              : S.d("xbGqXchg417Dxo0drA35DKHA4+9o38CeDAKNREIm", -1587905007) + var1x.error;
                           Root.this.repaint();
                        }
                     }
                  })
                  .execute();
            }
         }
      }

      private void enterInjectMode() {
         this.licenseMode = false;
         this.nameMode = false;
         this.keyField.setVisible(false);
         this.activateBtn.setVisible(false);
         this.card.setVisible(true);
         this.repaint();
      }

      private void activate() {
         if (!this.busy && this.licenseMode) {
            final String var1 = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (var1.isEmpty()) {
               this.status = S.d("xXnnhm3JxIV2VhZpTKRsAcoeUHDCN7WkEhYqi7DPQY1dAzxQvq3oyPmy/XC7BMNQrDnhR7ep", -666186113);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("GEw/w9jD9nHbCI8dcwc4kMvwCO5eBdnjcuw=", -1744778209);
               this.repaint();
               (new SwingWorker<Boolean, Void>() {
                     protected Boolean doInBackground() {
                        try {
                           return Licensing.activateWithKey(Licensing.defaultGameDir(), var1);
                        } catch (Throwable var2) {
                           return Boolean.FALSE;
                        }
                     }

                     @Override
                     protected void done() {
                        Root.this.busy = false;

                        boolean var1x;
                        try {
                           var1x = this.get();
                        } catch (Exception var3) {
                           var1x = false;
                        }

                        if (var1x) {
                           Root.this.afterLicensed();
                        } else {
                           Root.this.activateBtn.setEnabledBtn(true);
                           Root.this.status = S.d(
                              "0hjJCBiYNqsLCIUWS+kVk/flWFQ2G6ZzcU1rZWI67MYOAFGN5Wz8kPgEzJiKAjB5ZkHVCdo3Aw24vdZ6guYV9SjgvKgtmxkfmOzzfqnMHqmrbOf62O4uAuUKZna4d0dFslt3frAfNxa52I902RJaF6aFuGUcZfq246DjAQ==",
                              -1173468172
                           );
                           Root.this.repaint();
                        }
                     }
                  })
                  .execute();
            }
         }
      }

      private void dragging() {
         final Point var1 = new Point();
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent var1x) {
               var1.setLocation(var1x.getPoint());
            }
         });
         this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent var1x) {
               Point var2 = Root.this.frame.getLocation();
               Root.this.frame.setLocation(var2.x + var1x.getX() - var1.x, var2.y + var1x.getY() - var1.y);
            }
         });
      }

      @Override
      protected void paintComponent(Graphics var1) {
         super.paintComponent(var1);
         Graphics2D var2 = (Graphics2D)var1.create();
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var2.setColor(LoaderWindow.BG);
         var2.fillRoundRect(0, 0, 540, 360, 18, 18);
         var2.setColor(new Color(2241615));
         var2.setStroke(new BasicStroke(1.0F));
         var2.drawRoundRect(0, 0, 539, 359, 18, 18);
         short var3 = 270;
         byte var4 = 86;
         float var5 = 19.0F;
         Font var6 = new Font(S.d("j6wKheHhtYEWOsIsqX2rpg==", 113303033), 1, 36);
         Font var7 = new Font(S.d("jUQyuIGoDNF46OVefUtkQg==", -238253420), 0, 16);
         var2.setFont(var6);
         int var8 = var2.getFontMetrics().stringWidth(S.d("tcSyutZormo7YNqh", 316176718));
         var2.setFont(var7);
         String var9 = S.d("4p4=", 1946249032) + LoaderWindow.version();
         int var10 = var2.getFontMetrics().stringWidth(var9);
         byte var11 = 16;
         int var12 = Math.round(var5 * 2.0F) + var11 + var8 + 10 + var10;
         int var13 = var3 - var12 / 2;
         float var14 = var4 - 12.0F;
         this.drawFlake(var2, var13 + var5, var14, var5);
         var13 += Math.round(var5 * 2.0F) + var11;
         var2.setFont(var6);
         var2.setColor(new Color(120, 190, 255, 60));

         for (int[] var18 : new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {0, 0}}) {
            var2.drawString(S.d("ah3as7cCgSQqAtJV", -785333414), var13 + var18[0], var4 + var18[1]);
         }

         var2.setPaint(new GradientPaint(var13, 0.0F, Color.WHITE, var13 + var8, 0.0F, new Color(9425151)));
         var2.drawString(S.d("k9PWMS9fluPdOdNK", -1053461878), var13, var4);
         var2.setFont(var7);
         var2.setColor(new Color(191, 217, 242, 220));
         var2.drawString(var9, var13 + var8 + 10, var4 - 4);
         var2.setFont(new Font(S.d("X0voANpkU3k0hY2gQrVVhQ==", 1800407910), 0, 13));
         var2.setColor(LoaderWindow.MUTED);
         int var20 = var2.getFontMetrics().stringWidth(this.status);
         var2.drawString(this.status, var3 - var20 / 2, 124);
         if (this.licenseMode && this.machineId != null && !this.machineId.isEmpty()) {
            var2.setFont(new Font(S.d("KvqyA9TUEZ2rqrtrJPzRqg==", 1333536139), 0, 11));
            var2.setColor(new Color(110, 128, 158));
            String var21 = S.d("EZXr1GczoqnZ0EZ1/Sd9egHajGSk7fx8", -1904757006) + this.machineId;
            int var22 = var2.getFontMetrics().stringWidth(var21);
            var2.drawString(var21, var3 - var22 / 2, 332);
         }

         var2.dispose();
      }

      private void drawFlake(Graphics2D var1, float var2, float var3, float var4) {
         Graphics2D var5 = (Graphics2D)var1.create();
         var5.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var5.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
         float var6 = var4 * 2.1F;
         var5.setPaint(
            new RadialGradientPaint(
               new Float(var2, var3), var6, new float[]{0.0F, 1.0F}, new Color[]{new Color(120, 190, 255, 120), new Color(120, 190, 255, 0)}
            )
         );
         var5.fillOval(Math.round(var2 - var6), Math.round(var3 - var6), Math.round(var6 * 2.0F), Math.round(var6 * 2.0F));

         for (int var7 = 0; var7 < 2; var7++) {
            if (var7 == 0) {
               var5.setColor(new Color(200, 225, 255, 90));
               var5.setStroke(new BasicStroke(var4 * 0.26F, 1, 1));
            } else {
               var5.setColor(Color.WHITE);
               var5.setStroke(new BasicStroke(var4 * 0.14F, 1, 1));
            }

            for (int var8 = 0; var8 < 6; var8++) {
               double var9 = (Math.PI / 2) + var8 * Math.PI / 3.0;
               float var11 = var2 + (float)Math.cos(var9) * var4;
               float var12 = var3 - (float)Math.sin(var9) * var4;
               var5.drawLine(Math.round(var2), Math.round(var3), Math.round(var11), Math.round(var12));

               for (float var16 : new float[]{0.52F, 0.78F}) {
                  float var17 = var2 + (float)Math.cos(var9) * var4 * var16;
                  float var18 = var3 - (float)Math.sin(var9) * var4 * var16;
                  float var19 = var4 * (var16 < 0.6F ? 0.34F : 0.24F);

                  for (byte var20 = -1; var20 <= 1; var20 += 2) {
                     double var21 = var9 + var20 * Math.PI / 3.0;
                     var5.drawLine(
                        Math.round(var17),
                        Math.round(var18),
                        Math.round(var17 + (float)Math.cos(var21) * var19),
                        Math.round(var18 - (float)Math.sin(var21) * var19)
                     );
                  }
               }
            }
         }

         var5.dispose();
      }

      private void detect() {
         this.busy = true;
         this.card.set(null, null, true);
         this.status = S.d("B/quLI7a5N9FdCEDePVQ4dg7tHIF2CGm+e4m9Aj1TFgb3piewp+/IM2ho2QYX7K3", 584140282);
         this.repaint();
         (new SwingWorker<String[], Void>() {
               protected String[] doInBackground() throws Exception {
                  List var1 = MinecraftFinder.find(new Consumer<String>() {
                     public void accept(String var1) {
                     }
                  });
                  if (var1 != null && !var1.isEmpty()) {
                     String var2 = (String)var1.get(0);
                     return new String[]{var2, LoaderWindow.Root.clientName(var2)};
                  } else {
                     return null;
                  }
               }

               @Override
               protected void done() {
                  Root.this.busy = false;

                  try {
                     String[] var1 = this.get();
                     if (var1 == null) {
                        Root.this.card.set(null, null, true);
                        Root.this.status = S.d(
                           "SRZxHmHf2foJl5l9AXysDydLtePQviE1S7Bse4D7zCPpdMDoVJGDAoJeaMggbk0uuwS2eFYvn7o3D9Ej3ucSJxa//Y1iuPlhh7H3G6GHaRxPj2thiaYNhokf5tPl2A9EhsWfPHSbhPkqNb6eXDbcBzHW",
                           1108060288
                        );
                     } else {
                        Root.this.card.set(var1[0], var1[1], false);
                        Root.this.status = S.d("EZmaWzYtGvEcS3f9SWjdRixpXLLp1VssdWpL8xDyc49wC3a28K6bmT95L4RXS2t+FTNEaQyWA27Ub2+LRn/mlF0RRwPBmQ8CPGo=", 78606364);
                     }
                  } catch (Exception var2) {
                     Root.this.card.set(null, null, true);
                     Root.this.status = S.d("FyTRZDOEDNAamxyIxUGbdJlaPrsv03NK/pFqPmdMLqrgUG4367K/ZxtDjxkXmYMZf0S1NUPbiudy0laOQ2C49FMpOUvKjkuXsBM=", 1212065249);
                  }

                  Root.this.repaint();
               }
            })
            .execute();
      }

      private static String clientName(String var0) {
         try {
            String var1 = System.getenv(S.d("zLnSIFeaom+UpdqkBSUDwiR8w94=", 1764539584))
               + S.d(
                  "UAzgSSVV9VTDjgltcVlhIgaemL1JYpuFuN04q1ED9/QQgqdSEuc9YZzkXGiV2HUuUP6Tj3y1PCWNj2ISq5oNqUEfzdP40JCnviBnfWgd4+dr4048F4FmawiEU1+lRA==",
                  -106926304
               );
            Process var2 = new ProcessBuilder(
                  var1,
                  S.d("kRPsIwVwteVomETVm1w1u9SfhbI=", -253959130),
                  S.d("M4Xn1gSNKYaDtz+2UyM3Ag==", 1482906943),
                  S.d(
                        "wsMUbmqPlRxx0EKCJmML28BK7gcO098gMb21lE8l3W4aZG7vkSSkwC1yt1cgfz/RUk+IYarXbhfohiHYdUYpbzJlvbbcGSZzEE3ARVn47R6B+O6HuVZSpQRjRLvgc8rodilBAg==",
                        -2074428997
                     )
                     + Long.parseLong(var0.trim())
                     + S.d("oVkfEeZmaI8YgTWwIyXaid6OllDyAtxAI7qNfQ==", 1460443460)
               )
               .redirectErrorStream(true)
               .start();
            ByteArrayOutputStream var3 = new ByteArrayOutputStream();
            byte[] var4 = new byte[4096];

            int var5;
            while ((var5 = var2.getInputStream().read(var4)) != -1) {
               var3.write(var4, 0, var5);
            }

            var2.waitFor();
            String var7 = var3.toString(S.d("+PhppGk43dX0ZQ==", 1038070473)).toLowerCase(Locale.ROOT);
            if (var7.contains(S.d("or3r2H5CUBhMUhQP0l+kZ6/c", 669558273))
               || var7.contains(S.d("vd2V+QJnvPvLEpnCWkDbDHz7", 1615551294))
               || var7.contains(S.d("29W5f1FKj775sz8UqZk=", -1391843948))
               || var7.contains(S.d("RVKoWt6PMvgKs4qidJw=", -1321978397))
               || var7.contains(S.d("Qh7HDoyV2jRyHS+E0QEdsyby", -515447642))) {
               return S.d("rlBrmM1/qB6aZAluwexg8rbX", -1689109213);
            }

            if (var7.contains(S.d("i17onLptw4bCRZ3Dehw=", -360832354)) || var7.contains(S.d("f33EtTXDQP+b/NObmWgu9g==", -497990988))) {
               return S.d("7CSSH5JbwfqtudYA7LZzz3v3EOSlUb9xkb1Sjw==", -198567673);
            }

            if (var7.contains(S.d("IIBNkApMBu8x5g==", 1951586003))) {
               return S.d("ihYstDuArHWyOLzE04Ra1shvQmDh/H5P", 421953972);
            }

            if (var7.contains(S.d("BnidQHyueX48OVo0JORPhQ==", 236614648))
               && (var7.contains(S.d("GiOMu38aeIei1A==", 117897831)) || var7.contains(S.d("ODX0kLnd", -1357088211)))) {
               return S.d("26ekAlVhXNhDbnMljzJt4voxjNdtHzpUdrKhoW3t4xw=", -235506172);
            }

            if (var7.contains(S.d("or67hMBU8SphGg==", 1041276267)) || var7.contains(S.d("E0oKk9Pl", 607436448))) {
               return S.d("ftJzbsUir065FQ==", -1387471701);
            }

            if (var7.contains(S.d("vQgp7oXNu89INcm5tGXKbw==", -1578028827))) {
               return S.d("VPc21aafGJAjvoFXoSsNeg==", 337081231);
            }
         } catch (Throwable var6) {
         }

         return S.d("mNrb1NZM/r321f8GdgnHMX5La1UgbOMwSsSq9NOe", -1300258658);
      }

      private void inject() {
         if (!this.busy) {
            if (this.card.pid == null) {
               this.detect();
            } else {
               this.busy = true;
               final String var1 = this.card.pid;
               final String var2 = SnowyLoader.newNonce();
               final InjectWatch var3 = new InjectWatch(var2);
               this.bar.begin();
               this.status = S.d("h1Et/nPI9/FUtrwHsrTmZMMWNy8fQ+vvJbWTlnZOIFEeWYC30kI=", 1953468103) + var1 + S.d("tXJ7uNML", 1929613171);
               this.repaint();
               (new SwingWorker<String, Object[]>() {
                     private volatile String last = "";

                     protected String doInBackground() throws Exception {
                        SnowyLoader.run(
                           new String[]{S.d("LASH/hDdZReOfg==", 2045140292), var1, S.d("poNhxidiCq6HzPBwa10=", 298211703), var2}, new Consumer<String>() {
                              public void accept(String var1x) {
                                 if (var1x != null && !var1x.trim().isEmpty()) {
                                    last = var1x.trim();
                                 }
                              }
                           }
                        );
                        return var3.follow(new InjectWatch.Listener() {
                           @Override
                           public void step(float var1x, String var2x) {
                              publish((Object)new Object[]{var1x, var2x});
                           }
                        });
                     }

                     @Override
                     protected void process(List<Object[]> var1x) {
                        Object[] var2x = (Object[])var1x.get(var1x.size() - 1);
                        float var3x = (java.lang.Float)var2x[0];
                        Root.this.bar.setProgress(var3x);
                        Root.this.status = var2x[1] + S.d("U+HbDCBdCRY=", -538812619) + Math.round(var3x * 100.0F) + S.d("BOc=", -639776552);
                        Root.this.repaint();
                     }

                     @Override
                     protected void done() {
                        try {
                           String var1x = this.get();
                           Root.this.bar.setProgress(1.0F);
                           Root.this.startCloseCountdown(var1x == null ? S.d("MeQ3dDSepo1el+ityugnOJgGXYUdWMeXAQ3pMDqSR8g=", 2046372376) : var1x);
                        } catch (ExecutionException var3x) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Throwable var2x = var3x.getCause() == null ? var3x : var3x.getCause();
                           Root.this.status = S.d("kFo9xPQ0VeXF6w2gGlX5EA==", 1348866828)
                              + (var2x.getMessage() == null ? var2x.getClass().getSimpleName() : var2x.getMessage());
                           Root.this.repaint();
                        } catch (Exception var4) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Root.this.status = this.last.isEmpty() ? S.d("MlSuaCMvy5Bdz5IJQ2I=", 1415693463) : this.last;
                           Root.this.repaint();
                        }
                     }
                  })
                  .execute();
            }
         }
      }

      private void startCloseCountdown(final String var1) {
         final int[] var2 = new int[]{5};
         this.status = var1 + S.d("fbjDW2feqAcWsdVy4Gc2RMIJn/6fADZz0lDJbw==", -1652069460) + var2[0] + S.d("HTRCO4yxlmuVXpjC2h9klw==", 1589172753);
         this.repaint();
         Timer var3 = new Timer(1000, null);
         var3.addActionListener(
            new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent var1x) {
                  var2[0]--;
                  if (var2[0] <= 0) {
                     System.exit(0);
                  }

                  Root.this.status = var1
                     + S.d("14MDh8Cu79W6uGnrb0uDL4di4ZlFu+7M47mSsQ==", -1974365520)
                     + var2[0]
                     + S.d("lfzNU89C3mvdgjrwFOM=", 2082807516)
                     + (var2[0] == 1 ? "" : S.d("Hsk=", -1017374314));
                  Root.this.repaint();
               }
            }
         );
         var3.start();
      }
   }
}
