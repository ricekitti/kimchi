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
               var2.keyField.setText(S.d("x2fX+Xp2kbh+23oALAu9jVSAZRpN9kQNQS12O5IEQN6NpctZf2YTYXdP/Pw1Tm3JvaofRJd62PuXtg==", -155023177));
               var2.revalidate();
               var2.repaint();
               BufferedImage var3 = new BufferedImage(540, 360, 2);
               Graphics2D var4 = var3.createGraphics();
               var2.printAll(var4);
               var4.dispose();
               var0.getParentFile().mkdirs();
               ImageIO.write(var3, S.d("CKBBv0mS", 212796475), var0);
               var1x.dispose();
               System.out.println(S.d("AFmwKiBEMlIdUhan2z5GOJvlojUR4uhyLvnGCatw8VBdCQ==", 1369622049) + var0);
            } catch (Exception var5) {
               var5.printStackTrace();
            }
         }
      });
   }

   private static void build() {
      Image var0 = loadIcon();
      JFrame var1 = new JFrame(S.d("3hUzR0J4SVJ77ExWkB7p08/oC1cd7Q4Y6b5djdUW", -627291466));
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
         return ImageIO.read(LoaderWindow.class.getResourceAsStream(S.d("YMdOOfAQMVwGqk7B+EBKN71abnY3Of33YfOJEQOl", 1125933556)));
      } catch (Throwable var1) {
         return null;
      }
   }

   private static String version() {
      try {
         return S.d("UiVq3kvgRlfVgsbGIj8=", 1662228673);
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
      private String label = S.d("qcd0lkv2eQJ5Vaq4zse9yDhHK3/DqsUuHHpPvFD0", -946069910);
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
            var2.setFont(new Font(S.d("2VP5X2M4glsxw0kcDCIbSw==", 3116365), 0, 13));
            String var5 = S.d("Mt5DmSClukkD1weeeVF4BXoIDOl3y03RF1jPS/i559/QoxvA+mStVs6nDoSa7JyxYVgunFFwCaRZI6bkQG5tt0SVz2w=", -1612706663);
            var2.drawString(var5, 16, var4 / 2 + 5);
         } else {
            var2.setColor(LoaderWindow.ACCENT);
            var2.fillOval(16, var4 / 2 - 5, 10, 10);
            var2.setColor(LoaderWindow.TEXT);
            var2.setFont(new Font(S.d("MWMiqlXFG0T73mSuA6cK9w==", -323261880), 1, 16));
            var2.drawString(
               this.label.contains(S.d("veagdAgdpGoHGQ==", -841035597)) ? this.label : this.label + S.d("/899jbk1m67xcaWz5STvpA==", 1234414151),
               36,
               var4 / 2 - 2
            );
            var2.setColor(LoaderWindow.MUTED);
            var2.setFont(new Font(S.d("N8kdhY+4h6QpVhrOENXbzg==", -1971513771), 0, 12));
            var2.drawString(
               S.d("f4fCc2gNpVY=", -1986229302) + this.pid + S.d("K0I+XlU/AFTjGlhTKSHvL4uvSuSIRnYiZwRYRT3PMAekrF72B8RvmA==", -1239264347), 36, var4 / 2 + 15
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
         var2.setFont(new Font(S.d("6TE0EbRy326h9p0b+MLpDQ==", 1868167635), 1, 15));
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
      private final LoaderWindow.PillButton activateBtn = new LoaderWindow.PillButton(S.d("XjmT3sFH41Mq4tSZMl+a2Q==", 1809031345));
      private final JTextField keyField = new JTextField();
      private boolean licenseMode;
      private boolean nameMode;
      private String machineId = "";
      private String status = S.d("x1k3X587LzADYFpwESTQHj2FOrMayxC5pQ56ewJBwZZ4HGVbbqA=", 1325644065);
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
         this.keyField.setFont(new Font(S.d("jCfibbuMmgAuwYS8XW2BoA==", 1966139110), 0, 16));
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
         this.status = S.d("4ZCp+s3KxFY3CjeGrVgq/Y1Gv5XhhkUNYXp5LGbt0+r58/+DzqI=", -496588989);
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
         this.status = S.d("Kk7Gqw3g0QCQTyJBeL2FyULvQUfMkLaD/Y1Mv7bSPgZA6f/GBnJP8N/Y38c2/wqbg57jkq5BdSm9thLMlEl/Mjea5dAVqtsw9wWgHV8Opd7rHGh+", 74166698);
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void afterLicensed() {
         this.busy = true;
         this.status = S.d("7/bRi/ETtmE+ZKRAUntvpG6BuP9BmuRxH+a2lbyyQumwnVQu8yQqP9zLGCdv/1r8bgrCpEB+KAU=", -1698301946);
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
         this.activateBtn.setText(S.d("MwoK/TuuHe6z1D1VmNEuKQKt", 1737900446));
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = S.d(
            "+ul7WasUE6TuQ5AfGSIzgvRmZeZmPLha19QQ4pDYnNL9SKAZscDmnCxAMUNdpv5MediJY1MfF9kBagZL887lghPQKbBgKu/h+J3VOjDSoL/P/ZvUMdl1AK0FRcZOyy+9VaYNwg==", 1561404983
         );
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void saveName() {
         if (!this.busy && this.nameMode) {
            final String var1 = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (!SnowyName.VALID.matcher(var1).matches()) {
               this.status = S.d("JjdWraYDEBUpSx5mct02ALE0YZtA0a6wGU7DVdnQvxbAEQtJ9eaJC3A6RxwehWXubIg=", -1663675676);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("3r3RSwUFleAB22HOm+ESxuq6", 919454359);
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
                           var1x = new SnowyName.Result(null, S.d("x8dc7qyIOfppURV7", 1995921053));
                        }

                        if (var1x.error == null) {
                           Root.this.activateBtn.setText(S.d("QeiL0hM+1qGApk72zTSqGg==", 967811101));
                           Root.this.enterInjectMode();
                           Root.this.detect();
                        } else {
                           Root.this.activateBtn.setEnabledBtn(true);
                           Root.this.status = S.d("FkOaJvsUdG8bYrir0YfGp3rY47w=", 528116405).equals(var1x.error)
                              ? S.d("cWTMVVVZi6+rYZq9B4IIDMardJKkgL9jBelTdueGWFQcHvl10ALp0eZQ14pcgU+TCVe1qUhLloD0ukYPG3PMrQ==", -169377349)
                              : S.d("UZbsIBp6JGx8sdqpF/w/nN5uWjQ3YNsg05hcpnDo", 630810928) + var1x.error;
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
               this.status = S.d("q5HFAeORTdZ0inWBUm/YlnezqNpthsFSEYSchbgLKj5yrGsPT8OOj8kMqMBrCLHMGd74fiVI", -659300836);
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = S.d("SwXpvvlXh2a1sb6xF6EbUYUQtVZyJ9drumc=", -840997916);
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
                              "P2sgKplzFvnWRcPLYfiITGZyHSGdtnfWApDCMYC478ToL0BiH54+ZLzCcP6D4qOjB5ftpPOv9u4TUa12UpQp75wBz4p6kz+lnq/mVDQ+nzdMCJwG8DJth/TIDMJLoQwx+9cbvGXLxGzIujoZuPWx5FYTkxZ3QTJpjwwy2g==",
                              -1660575991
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
         Font var6 = new Font(S.d("ml5FcjPSRqdSVBZHR3FR8Q==", -1844707583), 1, 36);
         Font var7 = new Font(S.d("kojUMd5iMsREJCdVz3IJWA==", 1993700822), 0, 16);
         var2.setFont(var6);
         int var8 = var2.getFontMetrics().stringWidth(S.d("F0jYACSHYAGhT8QT", -1154488477));
         var2.setFont(var7);
         String var9 = S.d("g5s=", -1296626533) + LoaderWindow.version();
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
            var2.drawString(S.d("wCVGSpXMpm6qloly", -856684208), var13 + var18[0], var4 + var18[1]);
         }

         var2.setPaint(new GradientPaint(var13, 0.0F, Color.WHITE, var13 + var8, 0.0F, new Color(9425151)));
         var2.drawString(S.d("k+Cmncg4d1nNh9zE", -1635028583), var13, var4);
         var2.setFont(var7);
         var2.setColor(new Color(191, 217, 242, 220));
         var2.drawString(var9, var13 + var8 + 10, var4 - 4);
         var2.setFont(new Font(S.d("pJ1NGrfa2NENWJMU8kJazQ==", -284024415), 0, 13));
         var2.setColor(LoaderWindow.MUTED);
         int var20 = var2.getFontMetrics().stringWidth(this.status);
         var2.drawString(this.status, var3 - var20 / 2, 124);
         if (this.licenseMode && this.machineId != null && !this.machineId.isEmpty()) {
            var2.setFont(new Font(S.d("j8EV6qdbtPL2Ax53XLo1RA==", -429432968), 0, 11));
            var2.setColor(new Color(110, 128, 158));
            String var21 = S.d("HKhNuCyGUMq5rPCm3Ctr2iGE0t6DK8Km", -1228860335) + this.machineId;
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
         this.status = S.d("v8A4YQwXnllSjA9n6iUGyG43GKPtOsQw6xnUFtPdWfdbvIH3Bij5Cu9Hx/mTMAkA", -1180752187);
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
                           "qwoI1EbAn/C4X4QEzMC9B02udDePL7kSM3d6Tmm4f6T+YJEB8og4X1mVkrccDA5DP3Gnnfdl8JIgz0HLDlx8h656qeUVf3YmIFjXaJUbbVQJGLF7ZIQoJBojAxX+b02LbpyzxxyhGI2P5mDH5c1XpomQ",
                           1833722187
                        );
                     } else {
                        Root.this.card.set(var1[0], var1[1], false);
                        Root.this.status = S.d("CWrJEvAe80GrO3oxEz3i9Hq1DWBRQbjJG+swrNAFbzo3hLJI4ZMk6i8A1lWR71Nh4dHBPrzowALzbcD/LO1cifJZuVIomXgA40s=", 1830668705);
                     }
                  } catch (Exception var2) {
                     Root.this.card.set(null, null, true);
                     Root.this.status = S.d("tj0aliqr3ui1RR+OfwHiLpmsC59MBds/uky5Vj0KQ/CPw3Rh+Kn5GjxZ7vrqqybGHNglmDo/mqjTcj26PNYJ850TpJxHMK2A77I=", 2019126139);
                  }

                  Root.this.repaint();
               }
            })
            .execute();
      }

      private static String clientName(String var0) {
         try {
            String var1 = System.getenv(S.d("4PbQpae80E2K8jZRcapwrh4O0XY=", 705015368))
               + S.d(
                  "ou09KUx1hDdtMOd76QHyYtIzblXYJZ5uExSeD2g4WO7YOZPRuwqIAjIHDhWxoqJTU+JPCi9uUJsMCW7qAw8DPyooJJifmVoVBWPp+k/x07QicMJ7pBnZ8UWUsvFEZg==",
                  -1542321741
               );
            Process var2 = new ProcessBuilder(
                  var1,
                  S.d("6Th6Lzqefa0jksq5vBmNrHtePqs=", -348394377),
                  S.d("Qbir7Fy9pH1BMkk6u+aOHw==", 1775523004),
                  S.d(
                        "PqdvgzlOMaSyLmzzve4rhx4eFImjAJvJ0mTHofRxGiX85Xw4iGrj2/LC60thbJLr9FogTkF1MjZrvJLVR7W7vPT/jgcfO4ACYecGR2jlbDmK47hmsSh9SkTbsWYquKTbJWiLFg==",
                        1034972797
                     )
                     + Long.parseLong(var0.trim())
                     + S.d("3UHT3kbDRHnTjMV/0spYYL77yRYZ/rT7qsv1Nw==", 1760944949)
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
            String var7 = var3.toString(S.d("+GRWHgGmOP0PvQ==", -1312109777)).toLowerCase(Locale.ROOT);
            if (var7.contains(S.d("QtSnFihwsNoIBqAK6cGGpHag", 906504723))
               || var7.contains(S.d("OSH0bz0UtMNF5HQE9F6YOBdp", -1774999626))
               || var7.contains(S.d("usjOgSqPNA8vQp/llrU=", 1682989166))
               || var7.contains(S.d("qH3ZJyP3VT2ynKyHSyc=", -197704159))
               || var7.contains(S.d("Kh95mig/QV6TwZhO9sWG7Umx", -73712504))) {
               return S.d("vP83xZl7wh1ZnpRKuZ1Ukz/x", -436220259);
            }

            if (var7.contains(S.d("HjGOmBeY6ckXE02Cb2M=", -1425814171)) || var7.contains(S.d("w5LlVPAH7YzEKD1+jUUTRg==", 1677029045))) {
               return S.d("FOwVrOkmm6VP3GGU4LPBGyAZQJ8HVxIFxPbrvA==", -747729869);
            }

            if (var7.contains(S.d("Yq8PvhGcSFL6NQ==", 39820347))) {
               return S.d("MXwP+ZM5IhE8pASPQj0l9cDOBVlMByD+", -922900976);
            }

            if (var7.contains(S.d("Oqq+f8mo4Fcqsy3x8tt0og==", -1685920296))
               && (var7.contains(S.d("OqTxrt1/3gLEEg==", -472840710)) || var7.contains(S.d("wFMrpWpu", -2084777646)))) {
               return S.d("pK6oP9R4gxQW3RxhvNAwj/amuTgZySMca/9sHa0eCfM=", -1640390683);
            }

            if (var7.contains(S.d("uyQ7yCqcr6l52w==", 532473855)) || var7.contains(S.d("MvpUYoSC", -862045879))) {
               return S.d("F2XeJt6vB+YSPw==", -1881079);
            }

            if (var7.contains(S.d("RN1kbeWaa52c0AmU47UlyA==", -1645004624))) {
               return S.d("kExGQb1KmziluDyxI9HTbw==", 1371313515);
            }
         } catch (Throwable var6) {
         }

         return S.d("zJEub8/GGHK475GHA/ofMsiZA2+40YysduVLYO3Q", 564540675);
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
               this.status = S.d("R9ZZH3B1E/0KjQoYsykTVwWh238VAvC8/wV0rmXmN7unr4Bn+9E=", -1045605426) + var1 + S.d("LoueT/Hh", 2103500455);
               this.repaint();
               (new SwingWorker<String, Object[]>() {
                     private volatile String last = "";

                     protected String doInBackground() throws Exception {
                        SnowyLoader.run(
                           new String[]{S.d("LBl/dSe1hdD9HQ==", 1860856944), var1, S.d("Lp+qtYoVJC/GXNFkg+4=", 1843438211), var2}, new Consumer<String>() {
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
                        Root.this.status = var2x[1] + S.d("PhMa9iYFIgw=", 763370987) + Math.round(var3x * 100.0F) + S.d("/CA=", -862889657);
                        Root.this.repaint();
                     }

                     @Override
                     protected void done() {
                        try {
                           String var1x = this.get();
                           Root.this.bar.setProgress(1.0F);
                           Root.this.startCloseCountdown(var1x == null ? S.d("xAve02TFDiEpdRcK/upnBKKUMdsVSoRunsgzuzsn2/E=", -354589006) : var1x);
                        } catch (ExecutionException var3x) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Throwable var2x = var3x.getCause() == null ? var3x : var3x.getCause();
                           Root.this.status = S.d("bHqqtV7meX/oaYQ3A8zqsA==", -552204858)
                              + (var2x.getMessage() == null ? var2x.getClass().getSimpleName() : var2x.getMessage());
                           Root.this.repaint();
                        } catch (Exception var4) {
                           Root.this.busy = false;
                           Root.this.bar.stop();
                           Root.this.status = this.last.isEmpty() ? S.d("x5DLEpoQiKz1SIpa0sc=", 1044799295) : this.last;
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
         this.status = var1 + S.d("es/okELTtKV/48ETV8lssMuSodFh22GBcO+lgA==", 1157167791) + var2[0] + S.d("ebJG7Mcf4IMU2S+tJbfX6w==", 2088878003);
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
                     + S.d("kTBsQjbo26/D/NlgXUp4j5uI85SzZdcmy9aORQ==", 505449761)
                     + var2[0]
                     + S.d("mPh7qydpGJ394zQ18B0=", -1450801833)
                     + (var2[0] == 1 ? "" : S.d("PAk=", 615532481));
                  Root.this.repaint();
               }
            }
         );
         var3.start();
      }
   }
}
