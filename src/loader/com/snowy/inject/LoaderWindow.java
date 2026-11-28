package com.snowy.inject;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/** Rice development injector. Rendering stays independent of Windows look and feel. */
final class LoaderWindow {
   private static final int W = 480, H = 340;
   private static final Color TEXT = new Color(244, 248, 239);
   private static final Color SUB = new Color(177, 190, 174);
   private static final Color MUTED = new Color(120, 139, 121);
   private static final Color CHILI = new Color(207, 233, 157);
   private static final Color GREEN = CHILI;
   private static final Color BAD = new Color(233, 132, 119);
   private static final Color LINE = new Color(207, 233, 157, 34);
   private static final Font FACE = font("/manrope-regular.ttf");
   private static final Font BOLD_FACE = font("/manrope-bold.ttf");

   private static Font font(String resource) {
      try (InputStream in = LoaderWindow.class.getResourceAsStream(resource)) {
         return Font.createFont(Font.TRUETYPE_FONT, in);
      } catch (Exception ex) {
         return new Font(Font.SANS_SERIF, Font.PLAIN, 14);
      }
   }

   static void open() { SwingUtilities.invokeLater(() -> create(null)); }
   static void shot(File output) throws Exception { SwingUtilities.invokeAndWait(() -> create(output)); }

   private static void create(File output) {
      JFrame frame = new JFrame("Rice Injector");
      frame.setUndecorated(true);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setBackground(new Color(0, 0, 0, 0));
      frame.setSize(W, H);
      frame.setIconImage(icon());
      Root root = new Root(frame, output != null);
      frame.setContentPane(root);
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
      root.requestFocusInWindow();
      if (output != null) {
         try {
            BufferedImage image = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            root.printAll(graphics);
            graphics.dispose();
            File parent = output.getAbsoluteFile().getParentFile();
            if (parent != null) parent.mkdirs();
            ImageIO.write(image, "png", output);
            System.out.println("injshot written: " + output);
         } catch (Exception ex) {
            throw new RuntimeException(ex);
         } finally {
            frame.dispose();
         }
      }
   }

   private static BufferedImage icon() {
      BufferedImage image = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
      Graphics2D g = image.createGraphics();
      g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      g.setColor(CHILI); g.fillRoundRect(0, 0, 32, 32, 9, 9);
      g.setColor(new Color(15, 21, 17)); g.setFont(BOLD_FACE.deriveFont(22f));
      g.drawString("R", 8, 24);
      g.dispose();
      return image;
   }

   private static final class Root extends JPanel {
      private static final long serialVersionUID = 1L;
      private final JFrame frame;
      private final List<String> games = new ArrayList<>();
      private final List<String> log = new ArrayList<>();
      private String selected, screen = "main", message = "Select a running Minecraft instance.";
      private String step = "Finding process";
      private String hover = "";
      private float progress;
      private boolean searching;
      private Point drag;

      Root(JFrame frame, boolean screenshot) {
         this.frame = frame;
         setOpaque(false);
         setFocusable(true);
         if (screenshot) {
            games.add("14820");
            selected = "14820";
            String state = System.getProperty("rice.injshot.state", System.getProperty("kimchi.injshot.state", "main"));
            if ("injecting".equals(state) || "injected".equals(state) || "failed".equals(state)) screen = state;
            if ("injecting".equals(screen)) { step = "Loading modules"; progress = 0.34f; }
            if ("failed".equals(screen)) message = "The game closed before Rice could connect.";
         } else {
            search();
         }
         addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) {
               if (e.getY() < 46 && e.getX() < 407) drag = e.getPoint();
            }
            @Override public void mouseClicked(MouseEvent e) { click(hit(e.getX(), e.getY())); }
         });
         addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseMoved(MouseEvent e) {
               String next = hit(e.getX(), e.getY());
               if (!next.equals(hover)) {
                  hover = next;
                  setCursor(Cursor.getPredefinedCursor(next.isEmpty() ? Cursor.DEFAULT_CURSOR : Cursor.HAND_CURSOR));
                  repaint();
               }
            }
            @Override public void mouseDragged(MouseEvent e) {
               if (drag != null) {
                  Point p = frame.getLocation();
                  frame.setLocation(p.x + e.getX() - drag.x, p.y + e.getY() - drag.y);
               }
            }
         });
         addKeyListener(new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) {
               if (e.getKeyCode() == KeyEvent.VK_ESCAPE) frame.dispose();
               else if (e.getKeyCode() == KeyEvent.VK_R) search();
               else if (e.getKeyCode() == KeyEvent.VK_ENTER && "main".equals(screen)) {
                  if (selected == null) search(); else inject();
               }
            }
         });
      }

      private String hit(int x, int y) {
         if (y >= 7 && y < 40 && x >= 447) return "close";
         if (y >= 7 && y < 40 && x >= 414) return "min";
         if ("main".equals(screen)) {
            if (x >= 32 && x < 342 && y >= 183 && y < 243) return "process";
            if (x >= 350 && x < 448 && y >= 191 && y < 237) return "primary";
            if (x >= 368 && x < 448 && y >= 284 && y < 321) return "refresh";
         } else if ("failed".equals(screen) || "injected".equals(screen)) {
            if (x >= 32 && x < 302 && y >= 204 && y < 250) return "primary";
            if (x >= 310 && x < 448 && y >= 204 && y < 250) return "secondary";
         }
         return "";
      }

      private void click(String target) {
         if ("close".equals(target)) { frame.dispose(); return; }
         if ("min".equals(target)) { frame.setState(JFrame.ICONIFIED); return; }
         if ("main".equals(screen)) {
            if ("process".equals(target)) { if (games.isEmpty()) search(); else showGames(); }
            else if ("primary".equals(target)) { if (selected == null) search(); else inject(); }
            else if ("refresh".equals(target)) search();
         } else if ("failed".equals(screen)) {
            if ("primary".equals(target)) { screen = "main"; search(); }
            else if ("secondary".equals(target)) showLog();
         } else if ("injected".equals(screen)) {
            if ("primary".equals(target)) frame.dispose();
            else if ("secondary".equals(target)) { screen = "main"; search(); }
         }
      }

      private void showGames() {
         JPopupMenu menu = new JPopupMenu();
         menu.setBackground(new Color(26, 34, 28));
         menu.setBorder(BorderFactory.createLineBorder(new Color(61, 77, 64)));
         for (String pid : games) {
            JMenuItem item = new JMenuItem("javaw.exe  ·  " + pid);
            item.setFont(FACE.deriveFont(14f));
            item.setForeground(TEXT);
            item.setBackground(new Color(26, 34, 28));
            item.setOpaque(true);
            item.setPreferredSize(new Dimension(308, 35));
            item.addActionListener(e -> { selected = pid; repaint(); });
            menu.add(item);
         }
         menu.show(this, 32, 243);
      }

      private void search() {
         if (searching) return;
         searching = true;
         message = "Searching for Minecraft 1.8.9...";
         repaint();
         new SwingWorker<List<String>, Void>() {
            @Override protected List<String> doInBackground() throws Exception {
               return MinecraftFinder.find(line -> {});
            }
            @Override protected void done() {
               searching = false;
               try {
                  games.clear();
                  games.addAll(get());
                  selected = games.isEmpty() ? null : games.get(0);
                  message = games.isEmpty() ? "Start Minecraft 1.8.9, then refresh." : "Select a running Minecraft instance.";
               } catch (Exception ex) {
                  games.clear(); selected = null;
                  message = "Could not find the game. Try refreshing.";
               }
               repaint();
            }
         }.execute();
      }

      private void inject() {
         final String pid = selected, nonce = SnowyLoader.newNonce();
         screen = "injecting";
         step = "Finding process";
         progress = 0.05f;
         log.clear();
         repaint();
         new SwingWorker<String, Object[]>() {
            @Override protected String doInBackground() throws Exception {
               InjectWatch watch = new InjectWatch(nonce);
               SnowyLoader.run(new String[]{"--pid", pid, "--nonce", nonce}, line -> {
                  if (line != null) synchronized (log) { log.add(line); }
               });
               String result = watch.follow((fraction, what) -> publish(new Object[]{fraction, what}));
               if (result == null) throw new IllegalStateException("Rice did not confirm the connection. Check the game and try again.");
               return result;
            }
            @Override protected void process(List<Object[]> chunks) {
               Object[] last = chunks.get(chunks.size() - 1);
               progress = (Float) last[0];
               step = String.valueOf(last[1]);
               repaint();
            }
            @Override protected void done() {
               try { get(); progress = 1f; screen = "injected"; }
               catch (Exception ex) {
                  Throwable cause = ex instanceof ExecutionException && ex.getCause() != null ? ex.getCause() : ex;
                  message = cause.getMessage() == null ? cause.getClass().getSimpleName() : cause.getMessage();
                  screen = "failed";
                  synchronized (log) { log.add("ERROR: " + message); }
               }
               repaint();
            }
         }.execute();
      }

      private void showLog() {
         JTextArea area = new JTextArea();
         area.setEditable(false);
         area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
         area.setBackground(new Color(15, 21, 17));
         area.setForeground(TEXT);
         area.setCaretColor(CHILI);
         synchronized (log) { area.setText(String.join("\n", log).replace("[Snowy]", "[Rice]")); }
         JScrollPane pane = new JScrollPane(area);
         pane.setPreferredSize(new Dimension(620, 320));
         JOptionPane.showMessageDialog(frame, pane, "Rice connection log", JOptionPane.PLAIN_MESSAGE);
      }

      private void text(Graphics2D g, String value, int x, int baseline, float size, int weight, Color color) {
         g.setFont((weight == Font.BOLD ? BOLD_FACE : FACE).deriveFont(size));
         g.setColor(color);
         g.drawString(value, x, baseline);
      }

      private void stroke(Graphics2D g, Color color) {
         g.setColor(color);
         g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
      }

      private void button(Graphics2D g, int x, int y, int width, String label, boolean primary, String target) {
         boolean active = target.equals(hover);
         if (primary) {
            g.setColor(active ? new Color(226, 247, 185) : CHILI);
         } else {
            g.setColor(active ? new Color(42, 55, 44) : new Color(28, 38, 31));
         }
         g.fillRoundRect(x, y, width, 46, 11, 11);
         if (!primary) {
            g.setColor(new Color(75, 96, 78));
            g.drawRoundRect(x, y, width - 1, 45, 11, 11);
         }
         g.setFont(BOLD_FACE.deriveFont(14f));
         g.setColor(primary ? new Color(15, 21, 17) : TEXT);
         int wordWidth = g.getFontMetrics().stringWidth(label);
         g.drawString(label, x + (width - wordWidth) / 2, y + 29);
      }

      private void badge(Graphics2D g, int x, int y, Color accent, String shape) {
         g.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 22));
         g.fillRoundRect(x, y, 36, 36, 10, 10);
         g.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 51));
         g.drawRoundRect(x, y, 35, 35, 10, 10);
         stroke(g, accent);
         if ("monitor".equals(shape)) {
            g.drawRoundRect(x + 10, y + 10, 16, 12, 2, 2);
            g.drawLine(x + 18, y + 22, x + 18, y + 26);
            g.drawLine(x + 14, y + 26, x + 22, y + 26);
         } else if ("check".equals(shape)) {
            g.drawLine(x + 10, y + 18, x + 15, y + 23);
            g.drawLine(x + 15, y + 23, x + 26, y + 12);
         } else if ("bolt".equals(shape)) {
            g.drawLine(x + 19, y + 8, x + 11, y + 20);
            g.drawLine(x + 11, y + 20, x + 19, y + 20);
            g.drawLine(x + 19, y + 20, x + 16, y + 28);
            g.drawLine(x + 16, y + 28, x + 26, y + 15);
         } else {
            g.drawOval(x + 10, y + 10, 16, 16);
            g.drawLine(x + 18, y + 14, x + 18, y + 19);
            g.fillOval(x + 17, y + 22, 2, 2);
         }
      }

      private void background(Graphics2D g) {
         g.setClip(new RoundRectangle2D.Float(0, 0, W, H, 18, 18));
         g.setColor(new Color(15, 21, 17)); g.fillRect(0, 0, W, H);
         g.setPaint(new RadialGradientPaint(new Point2D.Float(450, 30), 340,
               new float[]{0f, 1f}, new Color[]{new Color(82, 111, 74, 55), new Color(0, 0, 0, 0)}));
         g.fillRect(0, 0, W, H);
         g.setColor(LINE); g.drawLine(0, 46, W, 46);
         g.setClip(null);
         g.setColor(new Color(74, 91, 75)); g.drawRoundRect(0, 0, W - 1, H - 1, 18, 18);
      }

      private void titlebar(Graphics2D g) {
         g.setColor(CHILI);
         g.fillRoundRect(16, 10, 27, 27, 8, 8);
         text(g, "R", 23, 30, 17f, Font.BOLD, new Color(15, 21, 17));
         text(g, "Rice", 52, 30, 17f, Font.BOLD, TEXT);
         g.setColor(new Color(207, 233, 157, 20)); g.fillRoundRect(109, 13, 98, 21, 10, 10);
         text(g, "DEV · 1.8.9", 120, 27, 10f, Font.BOLD, CHILI);
         if ("min".equals(hover)) { g.setColor(new Color(42, 55, 44)); g.fillRoundRect(415, 7, 31, 32, 8, 8); }
         if ("close".equals(hover)) { g.setColor(new Color(90, 44, 40)); g.fillRoundRect(447, 7, 31, 32, 8, 8); }
         stroke(g, MUTED);
         g.drawLine(426, 23, 436, 23);
         g.drawLine(458, 18, 467, 27); g.drawLine(467, 18, 458, 27);
      }

      private void footer(Graphics2D g, String left, Color dot) {
         g.setColor(LINE); g.drawLine(32, 273, 448, 273);
         g.setColor(dot); g.fillOval(32, 296, 6, 6);
         text(g, left, 46, 304, 12f, Font.PLAIN, SUB);
      }

      private void drawMain(Graphics2D g) {
         text(g, "MINECRAFT 1.8.9", 32, 95, 11f, Font.BOLD, CHILI);
         text(g, "Pick your game", 32, 131, 23f, Font.BOLD, TEXT);
         text(g, message, 32, 156, 13f, Font.PLAIN, SUB);
         boolean active = "process".equals(hover);
         g.setColor(active ? new Color(34, 46, 37) : new Color(26, 34, 28));
         g.fillRoundRect(32, 183, 310, 60, 11, 11);
         g.setColor(active ? new Color(113, 147, 111) : new Color(61, 77, 64));
         g.drawRoundRect(32, 183, 309, 59, 11, 11);
         text(g, "TARGET PROCESS", 48, 203, 10f, Font.BOLD, MUTED);
         text(g, selected == null ? "No game detected" : "javaw.exe  ·  " + selected,
               48, 228, 15f, Font.PLAIN, selected == null ? SUB : TEXT);
         stroke(g, MUTED); g.drawLine(316, 211, 322, 217); g.drawLine(322, 217, 328, 211);
         button(g, 350, 191, 98, selected == null ? "Refresh" : "Connect", true, "primary");
         footer(g, "Ready for Minecraft 1.8.9", GREEN);
         if ("refresh".equals(hover)) {
            g.setColor(new Color(34, 46, 37)); g.fillRoundRect(366, 284, 82, 32, 8, 8);
         }
         stroke(g, SUB);
         g.drawArc(370, 292, 13, 13, 35, 285);
         g.drawLine(381, 292, 384, 293);
         g.drawLine(381, 292, 380, 296);
         text(g, "Refresh", 389, 303, 12f, Font.PLAIN, SUB);
      }

      private void drawInjecting(Graphics2D g) {
         text(g, "CONNECTING TO GAME", 32, 95, 11f, Font.BOLD, CHILI);
         text(g, "Starting Rice", 32, 131, 23f, Font.BOLD, TEXT);
         text(g, "javaw.exe  ·  " + selected, 32, 156, 13f, Font.PLAIN, SUB);
         g.setColor(new Color(38, 51, 40)); g.fillRoundRect(32, 192, 416, 7, 7, 7);
         int filled = Math.max(7, Math.min(416, Math.round(416 * progress)));
         g.setColor(CHILI);
         g.fillRoundRect(32, 192, filled, 7, 7, 7);
         text(g, step, 32, 228, 13f, Font.PLAIN, SUB);
         String percent = Math.round(progress * 100) + "%";
         g.setFont(FACE.deriveFont(Font.BOLD, 12f));
         text(g, percent, 448 - g.getFontMetrics().stringWidth(percent), 228, 12f, Font.BOLD, TEXT);
         footer(g, "Keep Minecraft open during injection", CHILI);
      }

      private void drawResult(Graphics2D g, boolean success) {
         Color accent = success ? GREEN : BAD;
         text(g, success ? "INJECTION COMPLETE" : "ATTACHMENT FAILED", 32, 95, 11f, Font.BOLD, accent);
         text(g, success ? "Rice is ready" : "Couldn't connect", 32, 131, 23f, Font.BOLD, TEXT);
         String detail = success ? "Open Rice with your saved bind or /rice in game." : message;
         g.setFont(FACE.deriveFont(13f));
         if (g.getFontMetrics().stringWidth(detail) > 416) {
            int end = detail.length();
            while (end > 1 && g.getFontMetrics().stringWidth(detail.substring(0, end) + "…") > 416) end--;
            detail = detail.substring(0, end) + "…";
         }
         text(g, detail, 32, 158, 13f, Font.PLAIN, SUB);
         button(g, 32, 204, 270, success ? "Done" : "Try again", true, "primary");
         button(g, 310, 204, 138, success ? "Back to games" : "View log", false, "secondary");
         footer(g, success ? "Connected to Minecraft 1.8.9" : "View the log for details", accent);
      }

      @Override protected void paintComponent(Graphics raw) {
         Graphics2D g = (Graphics2D) raw.create();
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         background(g);
         titlebar(g);
         if ("main".equals(screen)) drawMain(g);
         else if ("injecting".equals(screen)) drawInjecting(g);
         else drawResult(g, "injected".equals(screen));
         g.dispose();
      }
   }
}
