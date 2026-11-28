package com.snowy.inject;

import com.snowy.auth.Licensing;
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

   static void shot(final File out) throws Exception {
      final Image icon = loadIcon();
      SwingUtilities.invokeAndWait(new Runnable() {
         @Override
         public void run() {
            try {
               JFrame frame = new JFrame();
               frame.setUndecorated(true);
               frame.setBackground(new Color(0, 0, 0, 0));
               frame.setSize(540, 360);
               LoaderWindow.Root root = new LoaderWindow.Root(frame, icon, true);
               frame.setContentPane(root);
               frame.setLocation(-20000, -20000);
               frame.setVisible(true);
               root.keyField.setText("SNOWY-XXXXX-XXXXX-XXXXX-XXXXX");
               root.revalidate();
               root.repaint();
               BufferedImage bi = new BufferedImage(540, 360, 2);
               Graphics2D g = bi.createGraphics();
               root.printAll(g);
               g.dispose();
               out.getParentFile().mkdirs();
               ImageIO.write(bi, "png", out);
               frame.dispose();
               System.out.println("injshot written: " + out);
            } catch (Exception e) {
               e.printStackTrace();
            }
         }
      });
   }

   private static void build() {
      Image icon = loadIcon();
      JFrame frame = new JFrame("Snowy Injector");
      frame.setUndecorated(true);
      frame.setDefaultCloseOperation(3);
      frame.setBackground(new Color(0, 0, 0, 0));
      if (icon != null) {
         frame.setIconImage(icon);
      }

      frame.setSize(540, 360);

      try {
         frame.setShape(new Double(0.0, 0.0, 540.0, 360.0, 18.0, 18.0));
      } catch (Throwable var3) {
      }

      frame.setContentPane(new LoaderWindow.Root(frame, icon));
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
   }

   private static Image loadIcon() {
      try {
         return ImageIO.read(LoaderWindow.class.getResourceAsStream("/snowy-icon.png"));
      } catch (Throwable ignored) {
         return null;
      }
   }

   private static String version() {
      try {
         return "1.13.56";
      } catch (Throwable ignored) {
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
               public void actionPerformed(ActionEvent e) {
                  float gap = Bar.this.target - Bar.this.shown;
                  Bar.this.shown = Math.abs(gap) < 0.001F ? Bar.this.target : Bar.this.shown + gap * 0.18F;
                  Bar.this.repaint();
               }
            });
         }

         this.timer.start();
         this.repaint();
      }

      void setProgress(float fraction) {
         this.target = Math.max(this.target, Math.min(1.0F, Math.max(0.0F, fraction)));
      }

      void stop() {
         if (this.timer != null) {
            this.timer.stop();
         }

         this.setVisible(false);
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics g) {
         Graphics2D g2 = (Graphics2D)g.create();
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int w = this.getWidth();
         int h = this.getHeight();
         g2.setColor(new Color(1581884));
         g2.fillRoundRect(0, 0, w, h, h, h);
         if (this.shown > 0.0F) {
            int fw = Math.max(h, Math.round(w * this.shown));
            g2.setColor(LoaderWindow.ACCENT);
            g2.setComposite(AlphaComposite.getInstance(3, 0.9F));
            g2.fillRoundRect(0, 0, Math.min(w, fw), h, h, h);
         }

         g2.dispose();
      }
   }

   private static final class GameCard extends JComponent {
      private String pid;
      private String label = "Minecraft 1.8.9";
      private boolean empty = true;
      private boolean hover;
      private Runnable onClick;

      GameCard() {
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
               GameCard.this.hover = true;
               GameCard.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
               GameCard.this.hover = false;
               GameCard.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
               if (GameCard.this.onClick != null) {
                  GameCard.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable r) {
         this.onClick = r;
      }

      void set(String pid, String label, boolean empty) {
         this.pid = pid;
         if (label != null) {
            this.label = label;
         }

         this.empty = empty || pid == null;
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics g) {
         Graphics2D g2 = (Graphics2D)g.create();
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         int w = this.getWidth();
         int h = this.getHeight();
         g2.setColor(this.hover ? LoaderWindow.CARD_HI : LoaderWindow.CARD);
         g2.fillRoundRect(0, 0, w, h, 12, 12);
         g2.setColor(this.hover ? LoaderWindow.ACCENT : new Color(2767964));
         g2.setStroke(new BasicStroke(1.0F));
         g2.drawRoundRect(0, 0, w - 1, h - 1, 12, 12);
         if (this.empty) {
            g2.setColor(LoaderWindow.MUTED);
            g2.setFont(new Font("Segoe UI", 0, 13));
            String t = "No game detected - click to search";
            g2.drawString(t, 16, h / 2 + 5);
         } else {
            g2.setColor(LoaderWindow.ACCENT);
            g2.fillOval(16, h / 2 - 5, 10, 10);
            g2.setColor(LoaderWindow.TEXT);
            g2.setFont(new Font("Segoe UI", 1, 16));
            g2.drawString(this.label.contains("1.8.9") ? this.label : this.label + " (1.8.9)", 36, h / 2 - 2);
            g2.setColor(LoaderWindow.MUTED);
            g2.setFont(new Font("Segoe UI", 0, 12));
            g2.drawString("PID " + this.pid + "  -  click to inject", 36, h / 2 + 15);
         }

         g2.dispose();
      }
   }

   private static final class IconButton extends JComponent {
      private final char glyph;
      private boolean hover;
      private Runnable onClick;

      IconButton(char glyph) {
         this.glyph = glyph;
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
               IconButton.this.hover = true;
               IconButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
               IconButton.this.hover = false;
               IconButton.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
               if (IconButton.this.onClick != null) {
                  IconButton.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable r) {
         this.onClick = r;
      }

      @Override
      protected void paintComponent(Graphics g) {
         Graphics2D g2 = (Graphics2D)g.create();
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int w = this.getWidth();
         int h = this.getHeight();
         if (this.hover) {
            g2.setColor(this.glyph == 'x' ? new Color(12597547) : new Color(2504015));
            g2.fillRoundRect(0, 0, w, h, 8, 8);
         }

         g2.setColor(this.hover ? Color.WHITE : LoaderWindow.MUTED);
         g2.setStroke(new BasicStroke(1.6F));
         int pad = 6;
         if (this.glyph == 'x') {
            g2.drawLine(pad, pad, w - pad, h - pad);
            g2.drawLine(w - pad, pad, pad, h - pad);
         } else {
            g2.drawLine(pad, h / 2, w - pad, h / 2);
         }

         g2.dispose();
      }
   }

   private static final class PillButton extends JComponent {
      private String text;
      private boolean hover;
      private boolean enabledBtn = true;
      private Runnable onClick;

      PillButton(String text) {
         this.text = text;
         this.setCursor(Cursor.getPredefinedCursor(12));
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
               PillButton.this.hover = true;
               PillButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
               PillButton.this.hover = false;
               PillButton.this.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
               if (PillButton.this.enabledBtn && PillButton.this.onClick != null) {
                  PillButton.this.onClick.run();
               }
            }
         });
      }

      void onClick(Runnable r) {
         this.onClick = r;
      }

      void setText(String t) {
         this.text = t;
         this.repaint();
      }

      void setEnabledBtn(boolean b) {
         this.enabledBtn = b;
         this.setCursor(Cursor.getPredefinedCursor(b ? 12 : 0));
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics g) {
         Graphics2D g2 = (Graphics2D)g.create();
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         int w = this.getWidth();
         int h = this.getHeight();
         g2.setColor(!this.enabledBtn ? new Color(1713984) : (this.hover ? LoaderWindow.ACCENT_HI : LoaderWindow.ACCENT));
         g2.fillRoundRect(0, 0, w, h, h, h);
         g2.setColor(!this.enabledBtn ? LoaderWindow.MUTED : new Color(528927));
         g2.setFont(new Font("Segoe UI", 1, 15));
         int tw = g2.getFontMetrics().stringWidth(this.text);
         int asc = g2.getFontMetrics().getAscent();
         g2.drawString(this.text, (w - tw) / 2, (h + asc) / 2 - 2);
         g2.dispose();
      }
   }

   private static final class Root extends JPanel {
      private final JFrame frame;
      private final Image icon;
      private final LoaderWindow.GameCard card = new LoaderWindow.GameCard();
      private final LoaderWindow.Bar bar = new LoaderWindow.Bar();
      private final LoaderWindow.PillButton activateBtn = new LoaderWindow.PillButton("Activate");
      private final JTextField keyField = new JTextField();
      private boolean licenseMode;
      private boolean nameMode;
      private String machineId = "";
      private String status = "Checking licence...";
      private boolean busy;
      private final boolean shotMode;

      Root(JFrame frame, Image icon) {
         this(frame, icon, false);
      }

      Root(final JFrame frame, Image icon, boolean shotMode) {
         this.frame = frame;
         this.icon = icon;
         this.shotMode = shotMode;
         this.setLayout(null);
         this.setBackground(LoaderWindow.BG);
         LoaderWindow.IconButton min = new LoaderWindow.IconButton('-');
         LoaderWindow.IconButton close = new LoaderWindow.IconButton('x');
         min.setBounds(486, 12, 20, 20);
         close.setBounds(510, 12, 20, 20);
         min.onClick(new Runnable() {
            @Override
            public void run() {
               frame.setState(1);
            }
         });
         close.onClick(new Runnable() {
            @Override
            public void run() {
               System.exit(0);
            }
         });
         this.add(min);
         this.add(close);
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
         this.keyField.setFont(new Font("Segoe UI", 0, 16));
         this.keyField.setHorizontalAlignment(0);
         this.keyField
            .setBorder(
               BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(2767964), 1, true), BorderFactory.createEmptyBorder(4, 12, 4, 12))
            );
         this.keyField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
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
         if (shotMode) {
            this.enterLicenseMode();
         } else {
            this.checkLicence();
         }
      }

      private void checkLicence() {
         this.busy = true;
         this.status = "Checking licence...";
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

               boolean ok;
               try {
                  ok = this.get();
               } catch (Exception e) {
                  ok = false;
               }

               if (ok) {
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
         this.status = "Enter your licence key to activate this PC";
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void afterLicensed() {
         this.busy = true;
         this.status = "Checking your Snowy name...";
         this.repaint();
         (new SwingWorker<SnowyName.Result, Void>() {
            protected SnowyName.Result doInBackground() {
               return SnowyName.get(Licensing.defaultGameDir());
            }

            @Override
            protected void done() {
               Root.this.busy = false;

               SnowyName.Result r;
               try {
                  r = this.get();
               } catch (Exception e) {
                  r = null;
               }

               if (r != null && r.error == null && r.name == null) {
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
         this.activateBtn.setText("Save name");
         this.activateBtn.setVisible(true);
         this.activateBtn.setEnabledBtn(true);
         this.status = "Choose your Snowy name - your chat name, set once";
         this.repaint();
         this.keyField.requestFocusInWindow();
      }

      private void saveName() {
         if (!this.busy && this.nameMode) {
            final String name = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (!SnowyName.VALID.matcher(name).matches()) {
               this.status = "3-16 letters, digits or _";
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = "Saving...";
               this.repaint();
               (new SwingWorker<SnowyName.Result, Void>() {
                  protected SnowyName.Result doInBackground() {
                     return SnowyName.set(Licensing.defaultGameDir(), name);
                  }

                  @Override
                  protected void done() {
                     Root.this.busy = false;

                     SnowyName.Result r;
                     try {
                        r = this.get();
                     } catch (Exception e) {
                        r = new SnowyName.Result(null, "failed");
                     }

                     if (r.error == null) {
                        Root.this.activateBtn.setText("Activate");
                        Root.this.enterInjectMode();
                        Root.this.detect();
                     } else {
                        Root.this.activateBtn.setEnabledBtn(true);
                        Root.this.status = "name taken".equals(r.error) ? "That name is taken - try another" : "Couldn't save: " + r.error;
                        Root.this.repaint();
                     }
                  }
               }).execute();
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
            final String key = this.keyField.getText() == null ? "" : this.keyField.getText().trim();
            if (key.isEmpty()) {
               this.status = "Type your licence key first";
               this.repaint();
            } else {
               this.busy = true;
               this.activateBtn.setEnabledBtn(false);
               this.status = "Activating...";
               this.repaint();
               (new SwingWorker<Boolean, Void>() {
                  protected Boolean doInBackground() {
                     try {
                        return Licensing.activateWithKey(Licensing.defaultGameDir(), key);
                     } catch (Throwable t) {
                        return Boolean.FALSE;
                     }
                  }

                  @Override
                  protected void done() {
                     Root.this.busy = false;

                     boolean ok;
                     try {
                        ok = this.get();
                     } catch (Exception e) {
                        ok = false;
                     }

                     if (ok) {
                        Root.this.afterLicensed();
                     } else {
                        Root.this.activateBtn.setEnabledBtn(true);
                        Root.this.status = "That key did not work - wrong, revoked, seat limit, or offline";
                        Root.this.repaint();
                     }
                  }
               }).execute();
            }
         }
      }

      private void dragging() {
         final Point press = new Point();
         this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
               press.setLocation(e.getPoint());
            }
         });
         this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
               Point p = Root.this.frame.getLocation();
               Root.this.frame.setLocation(p.x + e.getX() - press.x, p.y + e.getY() - press.y);
            }
         });
      }

      @Override
      protected void paintComponent(Graphics g) {
         super.paintComponent(g);
         Graphics2D g2 = (Graphics2D)g.create();
         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         g2.setColor(LoaderWindow.BG);
         g2.fillRoundRect(0, 0, 540, 360, 18, 18);
         g2.setColor(new Color(2241615));
         g2.setStroke(new BasicStroke(1.0F));
         g2.drawRoundRect(0, 0, 539, 359, 18, 18);
         int cx = 270;
         int baseline = 86;
         float flakeR = 19.0F;
         Font nameFont = new Font("Segoe UI", 1, 36);
         Font verFont = new Font("Segoe UI", 0, 16);
         g2.setFont(nameFont);
         int nameW = g2.getFontMetrics().stringWidth("Snowy");
         g2.setFont(verFont);
         String ver = "v" + LoaderWindow.version();
         int verW = g2.getFontMetrics().stringWidth(ver);
         int gap = 16;
         int total = Math.round(flakeR * 2.0F) + gap + nameW + 10 + verW;
         int sx = cx - total / 2;
         float flakeCy = baseline - 12.0F;
         this.drawFlake(g2, sx + flakeR, flakeCy, flakeR);
         sx += Math.round(flakeR * 2.0F) + gap;
         g2.setFont(nameFont);
         g2.setColor(new Color(120, 190, 255, 60));

         for (int[] o : new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {0, 0}}) {
            g2.drawString("Snowy", sx + o[0], baseline + o[1]);
         }

         g2.setPaint(new GradientPaint(sx, 0.0F, Color.WHITE, sx + nameW, 0.0F, new Color(9425151)));
         g2.drawString("Snowy", sx, baseline);
         g2.setFont(verFont);
         g2.setColor(new Color(191, 217, 242, 220));
         g2.drawString(ver, sx + nameW + 10, baseline - 4);
         g2.setFont(new Font("Segoe UI", 0, 13));
         g2.setColor(LoaderWindow.MUTED);
         int subW = g2.getFontMetrics().stringWidth(this.status);
         g2.drawString(this.status, cx - subW / 2, 124);
         if (this.licenseMode && this.machineId != null && !this.machineId.isEmpty()) {
            g2.setFont(new Font("Segoe UI", 0, 11));
            g2.setColor(new Color(110, 128, 158));
            String id = "machine id: " + this.machineId;
            int idW = g2.getFontMetrics().stringWidth(id);
            g2.drawString(id, cx - idW / 2, 332);
         }

         g2.dispose();
      }

      private void drawFlake(Graphics2D g2, float cx, float cy, float r) {
         Graphics2D f = (Graphics2D)g2.create();
         f.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         f.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
         float gr = r * 2.1F;
         f.setPaint(
            new RadialGradientPaint(new Float(cx, cy), gr, new float[]{0.0F, 1.0F}, new Color[]{new Color(120, 190, 255, 120), new Color(120, 190, 255, 0)})
         );
         f.fillOval(Math.round(cx - gr), Math.round(cy - gr), Math.round(gr * 2.0F), Math.round(gr * 2.0F));

         for (int pass = 0; pass < 2; pass++) {
            if (pass == 0) {
               f.setColor(new Color(200, 225, 255, 90));
               f.setStroke(new BasicStroke(r * 0.26F, 1, 1));
            } else {
               f.setColor(Color.WHITE);
               f.setStroke(new BasicStroke(r * 0.14F, 1, 1));
            }

            for (int i = 0; i < 6; i++) {
               double a = (Math.PI / 2) + i * Math.PI / 3.0;
               float ex = cx + (float)Math.cos(a) * r;
               float ey = cy - (float)Math.sin(a) * r;
               f.drawLine(Math.round(cx), Math.round(cy), Math.round(ex), Math.round(ey));

               for (float t : new float[]{0.52F, 0.78F}) {
                  float bx = cx + (float)Math.cos(a) * r * t;
                  float by = cy - (float)Math.sin(a) * r * t;
                  float bl = r * (t < 0.6F ? 0.34F : 0.24F);

                  for (int s = -1; s <= 1; s += 2) {
                     double ba = a + s * Math.PI / 3.0;
                     f.drawLine(Math.round(bx), Math.round(by), Math.round(bx + (float)Math.cos(ba) * bl), Math.round(by - (float)Math.sin(ba) * bl));
                  }
               }
            }
         }

         f.dispose();
      }

      private void detect() {
         this.busy = true;
         this.card.set(null, null, true);
         this.status = "Looking for Minecraft...";
         this.repaint();
         (new SwingWorker<String[], Void>() {
            protected String[] doInBackground() throws Exception {
               List<String> pids = MinecraftFinder.find(new Consumer<String>() {
                  public void accept(String line) {
                  }
               });
               if (pids != null && !pids.isEmpty()) {
                  String pid = pids.get(0);
                  return new String[]{pid, LoaderWindow.Root.clientName(pid)};
               } else {
                  return null;
               }
            }

            @Override
            protected void done() {
               Root.this.busy = false;

               try {
                  String[] found = this.get();
                  if (found == null) {
                     Root.this.card.set(null, null, true);
                     Root.this.status = "No Minecraft found - start it, then click to search again";
                  } else {
                     Root.this.card.set(found[0], found[1], false);
                     Root.this.status = "Click the game below to inject Snowy";
                  }
               } catch (Exception e) {
                  Root.this.card.set(null, null, true);
                  Root.this.status = "Could not search - click to try again";
               }

               Root.this.repaint();
            }
         }).execute();
      }

      private static String clientName(String pid) {
         try {
            String ps = System.getenv("SystemRoot") + "\\System32\\WindowsPowerShell\\v1.0\\powershell.exe";
            Process proc = new ProcessBuilder(
                  ps, "-NoProfile", "-Command", "(Get-CimInstance Win32_Process -Filter \"ProcessId=" + Long.parseLong(pid.trim()) + "\").CommandLine"
               )
               .redirectErrorStream(true)
               .start();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];

            int n;
            while ((n = proc.getInputStream().read(buf)) != -1) {
               out.write(buf, 0, n);
            }

            proc.waitFor();
            String cmd = out.toString("UTF-8").toLowerCase(Locale.ROOT);
            if (cmd.contains("oneclient") || cmd.contains("polyfrost") || cmd.contains("ornithe") || cmd.contains("calamus") || cmd.contains("celeritas")) {
               return "OneClient";
            }

            if (cmd.contains("badlion") || cmd.contains("blclient")) {
               return "Badlion Client";
            }

            if (cmd.contains("lunar")) {
               return "Lunar Client";
            }

            if (cmd.contains("optifine") && (cmd.contains("forge") || cmd.contains("fml"))) {
               return "Forge + OptiFine";
            }

            if (cmd.contains("forge") || cmd.contains("fml")) {
               return "Forge";
            }

            if (cmd.contains("optifine")) {
               return "OptiFine";
            }
         } catch (Throwable var6) {
         }

         return "Minecraft 1.8.9";
      }

      private void inject() {
         if (!this.busy) {
            if (this.card.pid == null) {
               this.detect();
            } else {
               this.busy = true;
               final String pid = this.card.pid;
               final String nonce = SnowyLoader.newNonce();
               final InjectWatch watch = new InjectWatch(nonce);
               this.bar.begin();
               this.status = "Injecting into PID " + pid + "...";
               this.repaint();
               (new SwingWorker<String, Object[]>() {
                  private volatile String last = "";

                  protected String doInBackground() throws Exception {
                     SnowyLoader.run(new String[]{"--pid", pid, "--nonce", nonce}, new Consumer<String>() {
                        public void accept(String line) {
                           if (line != null && !line.trim().isEmpty()) {
                              last = line.trim();
                           }
                        }
                     });
                     return watch.follow(new InjectWatch.Listener() {
                        @Override
                        public void step(float fraction, String what) {
                           publish(new Object[]{fraction, what});
                        }
                     });
                  }

                  @Override
                  protected void process(List<Object[]> steps) {
                     Object[] step = steps.get(steps.size() - 1);
                     float fraction = (java.lang.Float)step[0];
                     Root.this.bar.setProgress(fraction);
                     Root.this.status = step[1] + "... " + Math.round(fraction * 100.0F) + "%";
                     Root.this.repaint();
                  }

                  @Override
                  protected void done() {
                     try {
                        String said = this.get();
                        Root.this.bar.setProgress(1.0F);
                        Root.this.startCloseCountdown(said == null ? "Sent to the game" : said);
                     } catch (ExecutionException e) {
                        Root.this.busy = false;
                        Root.this.bar.stop();
                        Throwable c = e.getCause() == null ? e : e.getCause();
                        Root.this.status = "Failed: " + (c.getMessage() == null ? c.getClass().getSimpleName() : c.getMessage());
                        Root.this.repaint();
                     } catch (Exception e) {
                        Root.this.busy = false;
                        Root.this.bar.stop();
                        Root.this.status = this.last.isEmpty() ? "Failed." : this.last;
                        Root.this.repaint();
                     }
                  }
               }).execute();
            }
         }
      }

      private void startCloseCountdown(final String head) {
         final int[] left = new int[]{5};
         this.status = head + " - closing in " + left[0] + " seconds";
         this.repaint();
         Timer timer = new Timer(1000, null);
         timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               left[0]--;
               if (left[0] <= 0) {
                  System.exit(0);
               }

               Root.this.status = head + " - closing in " + left[0] + " second" + (left[0] == 1 ? "" : "s");
               Root.this.repaint();
            }
         });
         timer.start();
      }
   }
}
