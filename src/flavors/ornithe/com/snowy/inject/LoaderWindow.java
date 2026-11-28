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
               var2.keyField.setText(S.d("DTYydfNWjOAhLpBpPQqRx47lD0Xm5uysr4qW3lQ77Xbq+wbalNuxfthjeU7f4KjZz+TPfU+j3vZilw==", -1508823409));
               var2.revalidate();
               var2.repaint();
               BufferedImage var3 = new BufferedImage(540, 360, 2);
               Graphics2D var4 = var3.createGraphics();
               var2.printAll(var4);
               var4.dispose();
               var0.getParentFile().mkdirs();
               ImageIO.write(var3, S.d("jQmRem3g", -523933280), var0);
               var1x.dispose();
               System.out.println(S.d("xZ2UDen6u6TEOWbEYWhLXK0H93tQLC9ve8Ak6tsCT8fa0w==", 358871373) + var0);
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }
      });
   }

   private static void build() {
      Image var0 = loadIcon();
      JFrame var1 = new JFrame(S.d("HngHvY4TtM/U1s9egHpLckBTkSfQvnPlLuxRL34o", -853660869));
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
         return ImageIO.read(LoaderWindow.class.getResourceAsStream(S.d("ZeGZbKUw52gTQ46oc+UtJvr5jjxbVxu1qpmXIp70", -243943936)));
      } catch (Throwable var1) {
         return null;
      }
   }

   private static String version() {
      try {
         return S.d("eo1z+wu26qPMsQTJgGU=", -222056491);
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
      private String label = S.d("qGaSfuGf8BNCXDCiJ5K0oSZUtAFzLvZZGe2dpZuN", 1407273181);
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
            var2.setFont(new Font(S.d("oTDTBG6yzEMtS9Xltem/GQ==", -902097943), 0, 13));
            String var5 = S.d("oiKJ6nToZBN+Lp6DtCYUVMxHLddI/Is1YuBZXwKtR14p30pbVb8CxEeluboo0zekM7ns4oe8gB5QXCglmoC4h6S8ZE4=", -2001109849);
            var2.drawString(var5, 16, var4 / 2 + 5);
         } else {
            var2.setColor(LoaderWindow.ACCENT);
            var2.fillOval(16, var4 / 2 - 5, 10, 10);
            var2.setColor(LoaderWindow.TEXT);
            var2.setFont(new Font(S.d("y8ZoQKysLR+lZ+zBgqb41g==", 1839543631), 1, 16));
            var2.drawString(
               this.label.contains(S.d("vCpqTc6Dy2YoiQ==", -1995591055)) ? this.label : this.label + S.d("j6BL/WsaE5y+b0ogoWr4pg==", -241455697),
               36,
               var4 / 2 - 2
            );
            var2.setColor(LoaderWindow.MUTED);
            var2.setFont(new Font(S.d("jPCPKNle8bKyaks6rbcOMA==", -207808693), 0, 12));
            var2.drawString(
               S.d("zS/Ac2nVUZs=", 661794060) + this.pid + S.d("7K7hZSngtsqnyK24Hzg7Y8+SInfD7MjWpCJ4H2tIaFVHH4VhRgpenw==", 35824472), 36, var4 / 2 + 15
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
         var2.setFont(new Font(S.d("9SXFrUVDerrRw7/AA2jWlQ==", -2140527814), 1, 15));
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
      private final LoaderWindow.PillButton activateBtn = new LoaderWindow.PillButton(S.d("z8gsWt52CgQrFYO0BJpn8A==", 636994848));
      private final JTextField keyField = new JTextField();
      private boolean licenseMode;
      private boolean nameMode;
      private String machineId = "";
      private String status = S.d("y4aV8uQLwlDiEUx52G9ZuzmlnthmU19/rfF1oai7oYHAgEoYJdc=", -362260625);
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
         this.keyField.setFont(new Font(S.d("Nu2L71pu6fenbSJ/qgDOdw==", -872656733), 0, 16));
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
         this.status = S.d("SPXEXzv5wvs2BZzq3ak0hiHDkblqF4yE7Uov6Cs1s0Xps5z73ow=", -904222539);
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
         this.status = S.d("5LqnZd6BRoumfSOP1uI0LMXf7zXt7vbdwOqIgxXgByjYea80hux73B7GitXAx+DcZPcBlrnFbGzxE8WM6ZxGF/VWwTGjWE57pZZ9bCMvBgAC1k7t", -1699186824);
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void afterLicensed() {
         this.busy = true;
         this.status = S.d("U4mFTDUQX/5SIUNaQa2Ty09dbXvg2KQnBNGU+4l7EkRFodVNaXQYDg0iIjCLNUsGd1cSL2No59o=", 524642677);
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
         this.activateBtn.setText(S.d("jUvwOwpkuAoTfC6L5CcRCNci", 446639515));
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = S.d(
            "st5uF77AFjMk0N1lA+13keaTOL1yQGKVvrPIAm7DhIrGzn+jj9STcm9Uu/o2OiQUfZirq0Mbh0r/aVCwh8WFWrGVdD//I7/9jH1r1Mf1wg8O8kcBa8cQ7/Ere4mHKnqrK0nTEQ==", 718323420
         );
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void saveName() {
         if (!this.busy && this.nameMode) {
            final String var1 = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (!SnowyName.VALID.matcher(var1).matches()) {
               this.status = S.d("bQ96cFviWMd0PhWaHHn6FP4O4BTpZVctfsift/zefND2iV2c94LL+Z+Jswer0kM5cHI=", 629217030);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("SdHGoNo6N0+e9DDoqsoo71Dn", 390892749);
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
                           var1x = new SnowyName.Result(null, S.d("WMOW/0NTX2/79KHj", 501705420));
                        }

                        if (var1x.error == null) {
                           Root.this.activateBtn.setText(S.d("NuM+JqFAjGGiq6iPKCOmKA==", 1785316191));
                           Root.this.enterInjectMode();
                           Root.this.detect();
                        } else {
                           Root.this.activateBtn.setEnabledBtn(true);
                           Root.this.status = S.d("LuIwjZUK47+KX8eK/x7xnGqhHTw=", 2039228657).equals(var1x.error)
                              ? S.d("ZSDT832kaBlto5HXVJRiy2Fc9uvqzuB3l7QVGPPb0HVnLbbAzrENDLJiGL3WYBaoQGeN0DeWH1AiYNFpIFR0Iw==", -1298905421)
                              : S.d("s51avuS1rCZme+mhN8xpSzQUmj8QBDrhDZIwY4NY", -1184621030) + var1x.error;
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
               this.status = S.d("o/3YjcJMWOMoij36XaW/zcYS1whvK+7w2hKXq6KtnYsFvmKTEqqTPoHwfLvF2zEK+6zvX8cl", 242444616);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("lyTTQvGF6sAm/tm/NUjGs4nMyiKJyl7mG38=", -387272595);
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
                              "69QuSPNScEk/89yucy5Rlkq9ruzqpi3ysRyYfQkVDrTBUkgm+USSCNze7IUjrR8jjbnlOjhq5sWJzWTiNQfkUUZVcEitAWfU/BDOQdzigVbIqAdlLaKhU/a8zSBEor9lioVB1E3HUYwLui3NziRLhHeqocISemcSwjryyA==",
                              765627556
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
         Font var6 = new Font(S.d("1K844Nxj9CN1lkHyNaNiVg==", -1814141908), 1, 36);
         Font var7 = new Font(S.d("rTizcPNmHaJHC5hPWlJUgg==", -1744422608), 0, 16);
         var2.setFont(var6);
         int var8 = var2.getFontMetrics().stringWidth(S.d("e7UP/23d0kp+/BcN", 277823662));
         var2.setFont(var7);
         String var9 = S.d("jQI=", -388996589) + LoaderWindow.version();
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
            var2.drawString(S.d("b5z83+p+CaN/wYB/", -877331751), var13 + var18[0], var4 + var18[1]);
         }

         var2.setPaint(new GradientPaint(var13, 0.0F, Color.WHITE, var13 + var8, 0.0F, new Color(9425151)));
         var2.drawString(S.d("zRGcJ6UfwQjgs/ew", -681883395), var13, var4);
         var2.setFont(var7);
         var2.setColor(new Color(191, 217, 242, 220));
         var2.drawString(var9, var13 + var8 + 10, var4 - 4);
         var2.setFont(new Font(S.d("0ELk1D4gFgPBtFLAAdRkcw==", -1700953538), 0, 13));
         var2.setColor(LoaderWindow.MUTED);
         int var20 = var2.getFontMetrics().stringWidth(this.status);
         var2.drawString(this.status, var3 - var20 / 2, 124);
         if (this.licenseMode && this.machineId != null && !this.machineId.isEmpty()) {
            var2.setFont(new Font(S.d("ryzlXjRfUQlefHqDa1SUvg==", 1692702802), 0, 11));
            var2.setColor(new Color(110, 128, 158));
            String var21 = S.d("vD9XZLU9EA8uh1OzNSR4N+PJgyvfcZcs", 272594462) + this.machineId;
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
         this.status = S.d("t/tPnvjXv9B1ExVZrOCd14+WDXgR8z0v6uzrV0Lbm9+CUoCytTimKx6IyvP7h5+m", 1412503355);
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
                           "pVGcpwes3EnWgm+N6Ovn4DyiuZkzRXV/HciviX61Ql6tx0wj9BsJ7CxQmDMClGxL/52k7ksP3rPsxjdCmo19lZyfFQNmKUeqcN7mrx+wBRVzyF5JpJqDANSn9kEnzF77rzBW9rI2lGuFCUBi39uYhQLF",
                           1559856431
                        );
                     } else {
                        Root.this.card.set(var1[0], var1[1], false);
                        Root.this.status = S.d("FYSGxFcXXM5dTBtC0l9UdG5lOg8Na5uQ08k1a39JPgq39ytRrO/dX2xNlOqkYMbIH8M+p8P78eojGEwNiC3/FeyIdKObXB7/NRk=", 941627410);
                     }
                  } catch (Exception var2) {
                     Root.this.card.set(null, null, true);
                     Root.this.status = S.d("I1DoduAK+r/Lf0tCWYRoNbLLUkYFaaCcrYFEvONU4XkhDNjvqMo7TmuLMQbdFLvW7ftRhszoQG6AmUd+gcBQa91yIDdac9tUfPY=", -1020274431);
                  }

                  Root.this.repaint();
               }
            })
            .execute();
      }

      private static String clientName(String var0) {
         try {
            String var1 = System.getenv(S.d("VLFceFZS+e8hmIvwKeg2c9uN+9E=", -671224436))
               + S.d(
                  "GMn+kkrO0LwvBTvpIsgAMkcyG/FCa00lRisQwp2PEdzMq89Pwc/jrwNU4M0ZAfKeNCMh6aq6QMuTx6kgWzCiErfv9yj+d1Ru8ufLHYPYRVGVd+gVWmwxVnoqKFhtyw==",
                  -264671436
               );
            Process var2 = new ProcessBuilder(
                  var1,
                  S.d("DmR/6EV/3FNR/AyW+Nxhs0OMPuU=", -812467967),
                  S.d("QsKQnJmvbo3oGEKC53j4XA==", 748354013),
                  S.d(
                        "a3PGJG6MYdEGjZaa/Ix+fJS28Rou9A1km8l3k8xH289gRG037RJKcFhcpF3afI6A82RA9ctXQ6XYCwaY5omACpoGQpTZR9usVeCGq0tFeOWjHZXqH6HjgFs5fanH7EYX1W3oQQ==",
                        2069846596
                     )
                     + Long.parseLong(var0.trim())
                     + S.d("yCNaPvsISHGj2C7o5uzOjDKKMwK19s/OudL9/w==", 1763846183)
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
            String var7 = var3.toString(S.d("Ns9Um9o4vuRqWQ==", 1876783249)).toLowerCase(Locale.ROOT);
            if (var7.contains(S.d("OMx5xvYgjpVsaWl7WQXD7Z32", -751657912))
               || var7.contains(S.d("0YVDp69Jih1bjaVCRAJXqqe+", 1080089182))
               || var7.contains(S.d("SEmrSYtbFv1YO3y5juc=", -1887866331))
               || var7.contains(S.d("y0uZkUOsMRWKycfCkNQ=", 693445434))
               || var7.contains(S.d("3Ex+CdK7CZRhP/fYQqvY8VJd", -834863597))) {
               return S.d("+R+Z7SC4NGXWwpL6nxnNT3tG", 1608928144);
            }

            if (var7.contains(S.d("W1HFOMxXZ3QTyuwn7oE=", 910266389)) || var7.contains(S.d("s8iOe2iS/epfiTzrk6Of2A==", 638869850))) {
               return S.d("dacdNbXqRjGBBclTuklVWn0M70hCt3j2rE12Kw==", 156899853);
            }

            if (var7.contains(S.d("E8dwy7aTm6SQGg==", -1751118844))) {
               return S.d("tIypeNl2lGQoI4zFnSzCrfWC6b+X8BeR", 313917809);
            }

            if (var7.contains(S.d("CTE6K6FtFCzc44A8hER+IA==", 961735443))
               && (var7.contains(S.d("CYdjrl4e17vI7A==", 31029635)) || var7.contains(S.d("lPYXmNPh", -1056127413)))) {
               return S.d("r8NiG0lUY/gjrCNy7bqCE80tFPjyE7hoKAd16XSzXwg=", 1111265576);
            }

            if (var7.contains(S.d("Ch6H0sMMNSMcRw==", -325460126)) || var7.contains(S.d("2Y/wJHPF", 112080834))) {
               return S.d("+ujZQihiDTVRhA==", -46692208);
            }

            if (var7.contains(S.d("ANX/7RGC9I0RIvZ3n8f24A==", 790490820))) {
               return S.d("cKGrom+zKa7f9rOo4yMTtA==", 555960432);
            }
         } catch (Throwable var6) {
         }

         return S.d("eak/3+ya8Q0jmRTbLvk4VuxSWWT7xRxeAdni7WOP", -73319974);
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
               this.status = S.d("CAEjvxXZJMuXtzRddYxWZvWTrao79N+1zefsDoenTU221cmqMpE=", 1340316432) + var1 + S.d("AsrGYDCj", 1338783183);
               this.repaint();
               (new SwingWorker<String, Object[]>() {
                     private volatile String last = "";

                     protected String doInBackground() throws Exception {
                        SnowyLoader.run(
                           new String[]{S.d("38BQ2sD4916L5w==", 257052374), var1, S.d("/pHFLYkMLpQQFesO/c8=", 598743159), var2}, new Consumer<String>() {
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
                        Root.this.status = var2x[1] + S.d("Q5G44Js2SIU=", 1774224364) + Math.round(var3x * 100.0F) + S.d("AAg=", -1720675331);
                        Root.this.repaint();
                     }

                     @Override
                     protected void done() {
                        try {
                           String var1x = this.get();
                           Root.this.bar.setProgress(1.0F);
                           Root.this.startCloseCountdown(var1x == null ? S.d("NZyWpJvp75BCmv3NvMALha1IUQlWP/dsO+MUSnHlAyQ=", 142702794) : var1x);
                        } catch (ExecutionException var3x) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Throwable var2x = var3x.getCause() == null ? var3x : var3x.getCause();
                           Root.this.status = S.d("2+dQy0Fwgouryy54McTryQ==", 1819350492)
                              + (var2x.getMessage() == null ? var2x.getClass().getSimpleName() : var2x.getMessage());
                           Root.this.repaint();
                        } catch (Exception var4) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Root.this.status = this.last.isEmpty() ? S.d("tzH8bWOQnIVnJ4J2qFg=", -776808527) : this.last;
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
         this.status = var1 + S.d("hIsYSRj5zsnV/JOSnsRwFEmW4bcaq0L1oRWUEw==", 1723177256) + var2[0] + S.d("QXC/cxwm/290y93kG/CUkw==", -1542938971);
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
                     + S.d("939PwXD6AT8aB5gWkk7gQ/SR1CxBRU2L6rySaA==", 443952532)
                     + var2[0]
                     + S.d("WwAXHBISICBu8+leDAI=", -267863177)
                     + (var2[0] == 1 ? "" : S.d("Nyg=", -1386665116));
                  Root.this.repaint();
               }
            }
         );
         var3.start();
      }
   }
}
