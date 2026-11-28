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
               var2.keyField.setText(S.d("pvvy9oAIWbgltPoCcM/NgZO4s94Vq3LHT8sf95KZOWxaMB6rfq+1U3r79MTTozuMuISgC6l/bQeAkA==", 432442175));
               var2.revalidate();
               var2.repaint();
               BufferedImage var3 = new BufferedImage(540, 360, 2);
               Graphics2D var4 = var3.createGraphics();
               var2.printAll(var4);
               var4.dispose();
               var0.getParentFile().mkdirs();
               ImageIO.write(var3, S.d("d0gnqjC9", -2067798332), var0);
               var1x.dispose();
               System.out.println(S.d("BYfMDqwNQaPhMGRNKQkXnD+cIMzeSEb0jcgHb6YH5KDveQ==", -1402314195) + var0);
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }
      });
   }

   private static void build() {
      Image var0 = loadIcon();
      JFrame var1 = new JFrame(S.d("i59yfK92ybvuFPwf5z9ZZtV/+NJMudM93dpC1HNv", 1073386856));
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
         return ImageIO.read(LoaderWindow.class.getResourceAsStream(S.d("3sn12+67e2MW47njCVJxkrdHKVHQXzyBLA6Bc+OI", -2082172655)));
      } catch (Throwable var1) {
         return null;
      }
   }

   private static String version() {
      try {
         return S.d("+aNoC7ELWyK4Bq34mtA=", -1215559355);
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
      private String label = S.d("xWVgddXiOhLx8Z4ZZzgukgznqrrP1KHIp7k//4T1", 799915765);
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
            var2.setFont(new Font(S.d("pMto/9/cULZbbipcXpMSPA==", -119833648), 0, 13));
            String var5 = S.d("nG9WV3iy+mdOViB5mCtPRnwMYlwd99ABjDlkmuIehIQPH1U1zgZTIC59+5QQ11SqOO3Ktqf78RntCw7D6bAEUe/zrOU=", -770307517);
            var2.drawString(var5, 16, var4 / 2 + 5);
         } else {
            var2.setColor(LoaderWindow.ACCENT);
            var2.fillOval(16, var4 / 2 - 5, 10, 10);
            var2.setColor(LoaderWindow.TEXT);
            var2.setFont(new Font(S.d("F4C9Lh1iqYOT8Ktt11TfNA==", 578646177), 1, 16));
            var2.drawString(
               this.label.contains(S.d("7vxM0Ubr4iwycA==", 729758438)) ? this.label : this.label + S.d("0FCDsi+biraAHaxWv19n1Q==", -289813907),
               36,
               var4 / 2 - 2
            );
            var2.setColor(LoaderWindow.MUTED);
            var2.setFont(new Font(S.d("9zpDCWhlXvbVsglJp9tmtA==", 1106198160), 0, 12));
            var2.drawString(
               S.d("IqJnQhaXrBU=", 829764413) + this.pid + S.d("9uqj0TavzoZKfPzVqBp/6q5ABuLwu7xZroNTmDrzJqkoHQNxuOss3A==", -196201340), 36, var4 / 2 + 15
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
         var2.setFont(new Font(S.d("giG7fsNiNFoGTUB5h1Mlyg==", -1203521526), 1, 15));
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
      private final LoaderWindow.PillButton activateBtn = new LoaderWindow.PillButton(S.d("y9VXisiYSUUlymVsTZqAKg==", 1514188712));
      private final JTextField keyField = new JTextField();
      private boolean licenseMode;
      private boolean nameMode;
      private String machineId = "";
      private String status = S.d("YUXse5QFL6mCaRh3ZMPdbNkGwPrivZlwEhvT5dZoI9AGf7ghLFs=", -294128835);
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
         this.keyField.setFont(new Font(S.d("ky2K7sgkCGcwwNJPwvTqgA==", 971748919), 0, 16));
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
         this.status = S.d("o2nyzF5EMgdOcd7VEp4KhKMu2KIJb3nrwXNJ7qTcx3KcNQuXHDM=", -619492458);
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
         this.status = S.d("GL4GxWJ1CHqJdBD99dS4yBKtQF77EqeeeoFCUISjBRBC3SwQOC4DOrOzYQh5XpBeh4ZmAdcms6PeP3PVDOZFdB3esDbpUxRh1PgPyGYDALg7xTy0", -540571673);
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void afterLicensed() {
         this.busy = true;
         this.status = S.d("tfWb0yaJz5b/3jjyiubNmrQrP2CJENwkdP55RlwAu7SQgQVGvAU+0r75jVW10gA3r1/l9oJCsH4=", 1493529685);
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
         this.activateBtn.setText(S.d("uG9Ah55p0PPaseOee6RWoh1M", 740672931));
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = S.d(
            "WmvYwaMA3FVWWJAenjqha8wlY2kyaR4Hzymemy+q9INr6yi6QArYkGkv0eDly4g0QAmHCF9ciHVzm4VRz/CwQads2rAyu2QpS3b8gGHAM1IyvAk6tzIOSW1l0D+5RuIdezcv3g==", -80139732
         );
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void saveName() {
         if (!this.busy && this.nameMode) {
            final String var1 = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (!SnowyName.VALID.matcher(var1).matches()) {
               this.status = S.d("cTgcxkuok62dkHUevvnlwMFJCZSJZunXfndFNBjD2QUwgUalSa4B+sLVLLMslMc/n/o=", -1986688180);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("PLAfCQ/UAPW774REQKzTqQ/x", -245561086);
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
                           var1x = new SnowyName.Result(null, S.d("jahFFFO4tg/vxacW", -954584056));
                        }

                        if (var1x.error == null) {
                           Root.this.activateBtn.setText(S.d("058Ir4u2xAP0kIVggUBRtw==", -1462112039));
                           Root.this.enterInjectMode();
                           Root.this.detect();
                        } else {
                           Root.this.activateBtn.setEnabledBtn(true);
                           Root.this.status = S.d("mrDIOQihGknqlfrPy521PwJ2+NA=", 480888987).equals(var1x.error)
                              ? S.d("1qTGhWUy/EgxSZm7DjVZe0+9Pw9PdVtOspJbu5wd9aX0XtWnGO0iSQho8k09PAHDFyg4QACtS78JXV1CovmHhQ==", 1717476417)
                              : S.d("ARVP8BHm0ACOcSUGOxtMbuY8Xxsu4r8L14hggpuu", 499984722) + var1x.error;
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
               this.status = S.d("DWkqnXGCbmkDl4jMZ7MbT8P12QoOhChAXR2irL9eVxpF2vtUuCBPIwjpH3V5cUbGcZH3LFqL", 2088539304);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("ojmpXFKvZ6cV8o6Wy+FtCWckZF9ZwTQDUdw=", -2090751704);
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
                              "kdzu2WfAljTlCHwCNHJaOTgEmjWj6j1fABVwXOWy3bS4J7IKCJ6VgkKTLyh6BNEjIbe0U/LSx8r66C2dIAl2O7j575LvHNPgG3RAJ5VeZ2BJ71mzjLr797lfkks758yOoIWnbmdBBiMQOgvbzAvVq6f6ghiOqqVeEYzyOg==",
                              1718744731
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
         Font var6 = new Font(S.d("X0QFffO9G4Od0p7uxNjhUQ==", -1602977424), 1, 36);
         Font var7 = new Font(S.d("txu/s73jerJYjeaVPRpAzA==", -985409787), 0, 16);
         var2.setFont(var6);
         int var8 = var2.getFontMetrics().stringWidth(S.d("ssIupYIhWJNag1y+", -676299981));
         var2.setFont(var7);
         String var9 = S.d("hDE=", -1963575608) + LoaderWindow.version();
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
            var2.drawString(S.d("nPvHw4TUSH/Njdz0", -167435274), var13 + var18[0], var4 + var18[1]);
         }

         var2.setPaint(new GradientPaint(var13, 0.0F, Color.WHITE, var13 + var8, 0.0F, new Color(9425151)));
         var2.drawString(S.d("ymm7FSzDO2eMYmp5", 1178997971), var13, var4);
         var2.setFont(var7);
         var2.setColor(new Color(191, 217, 242, 220));
         var2.drawString(var9, var13 + var8 + 10, var4 - 4);
         var2.setFont(new Font(S.d("49rm4GdIfYi1R72hrKyBng==", -776498510), 0, 13));
         var2.setColor(LoaderWindow.MUTED);
         int var20 = var2.getFontMetrics().stringWidth(this.status);
         var2.drawString(this.status, var3 - var20 / 2, 124);
         if (this.licenseMode && this.machineId != null && !this.machineId.isEmpty()) {
            var2.setFont(new Font(S.d("ppycAgRC/ehE26PxX+bN0g==", -94026504), 0, 11));
            var2.setColor(new Color(110, 128, 158));
            String var21 = S.d("ihVPteNleWRjSjy2+a7vxWUPjyIAJIgs", 1104923414) + this.machineId;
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
         this.status = S.d("rE35H62CPkbHZmeEL4WaE18H/AzsGmWjNjEvnVgCEuMJy/TyZw7+UaNV+xv6dRd9", 865801677);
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
                           "l+neDWUrYUQ3PPSHEE1nN+XqAKGZdcyXy3nrZcYMSZ0pU+ZoR4EJjETOrvfonwsCy+OcRXAPJoTNRTzYhjOrKHfoZHumiB5Zys1Xp/1qVaarRsgIVw0QaW9XEMFPO+FNFNlHSMT1YPH1/0l7BaaRIc1U",
                           837110519
                        );
                     } else {
                        Root.this.card.set(var1[0], var1[1], false);
                        Root.this.status = S.d("+QNXdwT05vlzj6DQRnhu3keADFSNO3O3XzY3Kcjny9+9bQfl8L9daISLcxOZra+Uf3XLsENxrNlYVFol9w7AWocLOuFBDy3mhRw=", 158491187);
                     }
                  } catch (Exception var2) {
                     Root.this.card.set(null, null, true);
                     Root.this.status = S.d("NBQ6MiV/UApp4YYrkolVYY/8lC90n6iNvagzTONN+xsBxNeRtnXkD1ier49va0SvkQtgHPBxJOf+EGjQ+CEgemf7k+Ah493ZNWU=", 886267318);
                  }

                  Root.this.repaint();
               }
            })
            .execute();
      }

      private static String clientName(String var0) {
         try {
            String var1 = System.getenv(S.d("G6/AvgobX8sTwL83uaEy1/2reC0=", -1229086653))
               + S.d(
                  "BJHfmGRjDjw7ggAEjSuEs0AzZo2BCHHchMjDtOo2YUEKDhR2m5fBAtCPL5vFdtGIS+361ZQO3AzYscJFHM4Qra4K9oG+EvsbzzroFFIMsXy2Z8JGU4chi40r/PXTGg==",
                  -2052762980
               );
            Process var2 = new ProcessBuilder(
                  var1,
                  S.d("X+0eZz+gNBCxuLaCdm8fC9f9TvU=", -149103015),
                  S.d("ubWH2gbs8iN/9TTkzOI7DQ==", 130114995),
                  S.d(
                        "SRVqrIvqB757nKxIP7ReGCFd0SgsXpzuIjpA/xOLrJxpLnNjuN5F/ZfevqiIak1Rag01hMdnTcYg7vFPP55UvLnAgpRP7V0n6pvwfoJmAjfvtJhXWElUrb1aYsnoY4vbumQ8LA==",
                        1580596494
                     )
                     + Long.parseLong(var0.trim())
                     + S.d("oEoyzdl7RKeyzzUOTia6aC72kcjYoHQdpD5neA==", -1781615060)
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
            String var7 = var3.toString(S.d("1V5tSEZsgC3LnA==", -9892447)).toLowerCase(Locale.ROOT);
            if (var7.contains(S.d("lRlLcG1hx0oJmdg95JOc/eh1", -771971238))
               || var7.contains(S.d("yHhEapLGR8yEC6pSLxX4eY07", 1098457326))
               || var7.contains(S.d("79VyUJTzH6zdpK4efeE=", 2079260038))
               || var7.contains(S.d("8fJCnvqz/xiAzPzCXOM=", 1986369132))
               || var7.contains(S.d("VCCB+yIj3fQonmklX5BCegtD", 1346775709))) {
               return S.d("oGV2MG0An/yNSdoE59uaxXSK", -2099399850);
            }

            if (var7.contains(S.d("4BsjkP2aXtdZLJZ3Kdc=", 1175582462)) || var7.contains(S.d("I4OgpwK1j3Ny8lix72Z5fw==", 858593625))) {
               return S.d("PBVxnAOPFG0V+EIrRDgurP8LB67uL7/xAlMOWQ==", 568094097);
            }

            if (var7.contains(S.d("Kvs2Ikm/6YNR/Q==", -1764276622))) {
               return S.d("IgstqBroFJ/v4MmVCcBfYMLcI8FcJVrt", 447330234);
            }

            if (var7.contains(S.d("F+WnUVvj0bTZRr23fM6RIw==", -692468758))
               && (var7.contains(S.d("jYFFUwMnjTPhqA==", -995296004)) || var7.contains(S.d("2neJXxkB", -861724532)))) {
               return S.d("izPFTI7UUx5JY0sU9vsId525R033wo9y7Vu6fvLtUt0=", 121647933);
            }

            if (var7.contains(S.d("0hbxpYb/dGbBJA==", 1881264778)) || var7.contains(S.d("FNjyvuBA", 865560582))) {
               return S.d("va+H+WBAfxJvBQ==", -1716668495);
            }

            if (var7.contains(S.d("8ESEpWhasPKk3IcvD/RB7w==", 2062694464))) {
               return S.d("xkLrSMKUuwi9WFOjlUJDGg==", 227258066);
            }
         } catch (Throwable var6) {
         }

         return S.d("x/NC1SJpU8z3QCkdtZDTnM/aNEVAsuK9Uby2Ccc3", -801162447);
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
               this.status = S.d("+MKL0Z15RmYmTbOLGngZC/4wyeML6qbfxeWr/765I50Rj+hyWJs=", -1067334765) + var1 + S.d("KCLkjH8s", 215803592);
               this.repaint();
               (new SwingWorker<String, Object[]>() {
                     private volatile String last = "";

                     protected String doInBackground() throws Exception {
                        SnowyLoader.run(
                           new String[]{S.d("T97u3yqLw7sweA==", 365284373), var1, S.d("46vPMXYVh9GspeZfzoQ=", -1830751786), var2}, new Consumer<String>() {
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
                        Root.this.status = var2x[1] + S.d("Ki357PiwHVE=", 1835461656) + Math.round(var3x * 100.0F) + S.d("MKI=", -729869716);
                        Root.this.repaint();
                     }

                     @Override
                     protected void done() {
                        try {
                           String var1x = this.get();
                           Root.this.bar.setProgress(1.0F);
                           Root.this.startCloseCountdown(var1x == null ? S.d("3Y2HQM8ry3qJzPYRnAZYbfqJ1AlKlETBowzYYdS+14g=", -1016090084) : var1x);
                        } catch (ExecutionException var3x) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Throwable var2x = var3x.getCause() == null ? var3x : var3x.getCause();
                           Root.this.status = S.d("JKUOzNkEzoaIZvOUdo62Ug==", 1963007540)
                              + (var2x.getMessage() == null ? var2x.getClass().getSimpleName() : var2x.getMessage());
                           Root.this.repaint();
                        } catch (Exception var4) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Root.this.status = this.last.isEmpty() ? S.d("pH6rUfQD3zGs1iQJ260=", 277525932) : this.last;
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
         this.status = var1 + S.d("xCDs264MlfT4745Vq/QN5gFt1Q5kJrJFACtxag==", -1018221049) + var2[0] + S.d("/dFI9mvmQbcD05SFdyVhcw==", 1678653062);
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
                     + S.d("HbvQ0QrWJU9qJz9wYopOAJpZog5d4hx/5yu00Q==", -2103959849)
                     + var2[0]
                     + S.d("m1D5BEjU6lCw0zmVVr0=", 1673497159)
                     + (var2[0] == 1 ? "" : S.d("3NE=", 821689115));
                  Root.this.repaint();
               }
            }
         );
         var3.start();
      }
   }
}
