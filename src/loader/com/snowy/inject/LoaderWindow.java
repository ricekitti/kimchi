package com.snowy.inject;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.imageio.ImageIO;
import javax.swing.*;

/** Development injector styled after the supplied Kimchi HTML. */
final class LoaderWindow {
   private static final int W = 480, H = 340;
   private static final Color TEXT = new Color(239, 233, 222), SUB = new Color(180, 172, 161);
   private static final Color MUTED = new Color(138, 132, 122), RED = new Color(255, 90, 60);
   private static final Color GREEN = new Color(76, 195, 138), LINE = new Color(255, 255, 255, 24);
   private static final Font FACE = loadFont("/space-grotesk.ttf");
   private static final Font MARK = loadFont("/noto-sans-kr-subset.ttf");

   private static Font loadFont(String resource) {
      try (java.io.InputStream in = LoaderWindow.class.getResourceAsStream(resource)) {
         return Font.createFont(Font.TRUETYPE_FONT, in);
      } catch (Exception e) {
         return new Font("SansSerif", Font.PLAIN, 14);
      }
   }

   static void open() { SwingUtilities.invokeLater(() -> create(false, null)); }
   static void shot(File out) throws Exception { SwingUtilities.invokeAndWait(() -> create(true, out)); }

   private static void create(boolean shot, File out) {
      JFrame frame = new JFrame("Kimchi Dev Injector");
      frame.setUndecorated(true);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setBackground(new Color(0, 0, 0, 0));
      frame.setSize(W, H);
      Root root = new Root(frame, shot);
      frame.setContentPane(root);
      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
      if (shot) {
         try {
            BufferedImage image = new BufferedImage(W, H, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = image.createGraphics();
            root.printAll(g);
            g.dispose();
            File parent = out.getAbsoluteFile().getParentFile();
            if (parent != null) parent.mkdirs();
            ImageIO.write(image, "png", out);
            System.out.println("injshot written: " + out);
         } catch (Exception e) { throw new RuntimeException(e); }
         finally { frame.dispose(); }
      }
   }

   private static final class Root extends JPanel {
      private final JFrame frame;
      private final List<String> games = new ArrayList<>();
      private final List<String> log = new ArrayList<>();
      private String selected, screen = "main", message = "Start Minecraft first, then inject";
      private String step = "Finding process";
      private float progress;
      private boolean searching;
      private Point drag;

      Root(JFrame frame, boolean shot) {
         this.frame = frame;
         setOpaque(false);
         if (shot) { games.add("14820"); selected = "14820"; } else search();
         addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { drag = e.getPoint(); }
            @Override public void mouseClicked(MouseEvent e) { click(e.getX(), e.getY()); }
         });
         addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseDragged(MouseEvent e) {
               if (drag != null && drag.y < 40) {
                  Point p = frame.getLocation();
                  frame.setLocation(p.x + e.getX() - drag.x, p.y + e.getY() - drag.y);
               }
            }
         });
      }

      private void click(int x, int y) {
         if (y < 40 && x >= 452) { frame.dispose(); return; }
         if (y < 40 && x >= 420) { frame.setState(JFrame.ICONIFIED); return; }
         if ("main".equals(screen)) {
            if (y >= 184 && y <= 228 && x >= 32 && x <= 357) {
               if (games.isEmpty()) search(); else showGames();
            } else if (y >= 184 && y <= 228 && x >= 365 && x <= 448) {
               if (selected == null) search(); else inject();
            } else if (y >= 244 && x >= 365) search();
         } else if ("failed".equals(screen) && y >= 201 && y <= 248) {
            if (x < 343) { screen = "main"; search(); } else showLog();
         } else if ("injected".equals(screen) && y >= 201 && y <= 248) {
            if (x < 343) frame.dispose(); else { screen = "main"; search(); }
         }
      }

      private void showGames() {
         JPopupMenu menu = new JPopupMenu();
         for (String pid : games) {
            JMenuItem item = new JMenuItem("javaw.exe · " + pid);
            item.addActionListener(e -> { selected = pid; repaint(); });
            menu.add(item);
         }
         menu.show(this, 32, 228);
      }

      private void search() {
         if (searching) return;
         searching = true;
         message = "Looking for Minecraft...";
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
                  message = games.isEmpty() ? "Start Minecraft 1.8.9, then refresh" : "Start Minecraft first, then inject";
               } catch (Exception e) {
                  games.clear(); selected = null;
                  message = "Could not find a game. Click Refresh to retry.";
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
               return watch.follow((fraction, what) -> publish(new Object[]{fraction, what}));
            }
            @Override protected void process(List<Object[]> chunks) {
               Object[] last = chunks.get(chunks.size() - 1);
               progress = (Float) last[0];
               step = String.valueOf(last[1]);
               repaint();
            }
            @Override protected void done() {
               try { get(); progress = 1f; screen = "injected"; }
               catch (Exception e) {
                  Throwable cause = e instanceof ExecutionException && e.getCause() != null ? e.getCause() : e;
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
         synchronized (log) { area.setText(String.join("\n", log).replace("[Snowy]", "[Kimchi]")); }
         JScrollPane pane = new JScrollPane(area);
         pane.setPreferredSize(new Dimension(600, 300));
         JOptionPane.showMessageDialog(frame, pane, "Kimchi injection log", JOptionPane.PLAIN_MESSAGE);
      }

      private void label(Graphics2D g, String s, int x, int y, int size, boolean bold, Color color) {
         g.setFont(("김".equals(s) ? MARK : FACE).deriveFont(bold ? Font.BOLD : Font.PLAIN, (float) size));
         g.setColor(color);
         g.drawString(s, x, y);
      }

      private void button(Graphics2D g, int x, int y, int w, String text, boolean primary) {
         g.setColor(primary ? RED : new Color(255, 255, 255, 12));
         g.fillRoundRect(x, y, w, 44, 10, 10);
         if (!primary) { g.setColor(LINE); g.drawRoundRect(x, y, w - 1, 43, 10, 10); }
         g.setFont(FACE.deriveFont(Font.BOLD, 14f));
         int width = g.getFontMetrics().stringWidth(text);
         g.setColor(primary ? new Color(25, 11, 8) : TEXT);
         g.drawString(text, x + (w - width) / 2, y + 28);
      }

      @Override protected void paintComponent(Graphics raw) {
         Graphics2D g = (Graphics2D) raw.create();
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         g.setPaint(new GradientPaint(0, 0, new Color(12, 8, 7), W, H, new Color(53, 12, 7)));
         g.fillRoundRect(0, 0, W, H, 16, 16);
         g.setColor(LINE); g.drawRoundRect(0, 0, W - 1, H - 1, 16, 16);
         g.setColor(new Color(8, 6, 5, 155)); g.fillRect(1, 1, W - 2, 39);
         g.setColor(LINE); g.drawLine(0, 40, W, 40);
         label(g, "김", 17, 27, 16, true, RED);
         label(g, "Kimchi", 36, 26, 14, true, TEXT);
         g.setColor(LINE); g.drawLine(101, 10, 101, 30);
         g.setColor("failed".equals(screen) ? new Color(245, 75, 84) : "injecting".equals(screen) ? new Color(255, 177, 76) : GREEN);
         g.fillOval(116, 18, 6, 6);
         label(g, "injecting".equals(screen) ? "Injecting" : "failed".equals(screen) ? "Failed" : "injected".equals(screen) ? "Injected" : "Dev build", 128, 27, 12, false, MUTED);
         label(g, "−", 424, 27, 18, false, MUTED);
         label(g, "×", 454, 27, 18, false, MUTED);
         g.setColor(new Color(255, 255, 255, 8)); g.fillRoundRect(32, 126, 40, 40, 12, 12);
         g.setColor(LINE); g.drawRoundRect(32, 126, 39, 39, 12, 12);
         g.setColor("failed".equals(screen) ? RED : "injected".equals(screen) ? GREEN : SUB);
         g.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
         if ("main".equals(screen)) {
            g.drawRoundRect(46, 138, 13, 10, 2, 2);
            g.drawLine(52, 148, 52, 152);
            g.drawLine(49, 152, 56, 152);
         } else if ("injected".equals(screen)) {
            g.drawLine(45, 146, 50, 151); g.drawLine(50, 151, 59, 141);
         } else if ("injecting".equals(screen)) {
            g.drawLine(53, 136, 47, 147); g.drawLine(47, 147, 54, 147);
            g.drawLine(54, 147, 51, 156); g.drawLine(51, 156, 60, 144);
         } else {
            g.drawLine(52, 139, 45, 152); g.drawLine(52, 139, 60, 152);
            g.drawLine(45, 152, 60, 152); g.drawLine(52, 144, 52, 148);
         }
         if ("main".equals(screen)) {
            label(g, "Pick your game", 88, 148, 20, true, TEXT);
            label(g, searching ? "Looking for Minecraft..." : message, 88, 170, 14, false, SUB);
            g.setColor(new Color(255, 255, 255, 12)); g.fillRoundRect(32, 184, 325, 44, 10, 10);
            g.setColor(LINE); g.drawRoundRect(32, 184, 324, 43, 10, 10);
            label(g, selected == null ? "No Minecraft found" : "javaw.exe · " + selected, 48, 212, 14, false, TEXT);
            g.setColor(MUTED);
            g.drawLine(337, 204, 341, 208); g.drawLine(341, 208, 345, 204);
            button(g, 365, 184, 83, selected == null ? "Refresh" : "Inject", true);
            label(g, "Development build · no license required", 32, 263, 12, false, MUTED);
            label(g, "Refresh", 402, 263, 12, false, SUB);
         } else if ("injecting".equals(screen)) {
            label(g, "Injecting", 88, 148, 20, true, TEXT);
            label(g, "javaw.exe · " + selected, 88, 170, 14, false, SUB);
            g.setColor(new Color(255, 255, 255, 35)); g.fillRoundRect(32, 209, 416, 4, 4, 4);
            g.setColor(RED); g.fillRoundRect(32, 209, Math.max(4, (int)(416 * progress)), 4, 4, 4);
            label(g, step, 32, 235, 13, false, SUB);
            label(g, Math.round(progress * 100) + "%", 418, 235, 12, false, MUTED);
         } else if ("injected".equals(screen)) {
            label(g, "Injected", 88, 148, 20, true, TEXT);
            label(g, "Press Right Shift in game to open the menu", 88, 170, 14, false, SUB);
            button(g, 32, 201, 311, "Close launcher", true);
            button(g, 351, 201, 97, "Back", false);
         } else {
            label(g, "Couldn't inject", 88, 148, 20, true, TEXT);
            String shortMessage = message.length() > 48 ? message.substring(0, 45) + "..." : message;
            label(g, shortMessage, 88, 170, 14, false, SUB);
            button(g, 32, 201, 311, "Retry", true);
            button(g, 351, 201, 97, "View log", false);
            label(g, "See log for details", 32, 271, 12, false, MUTED);
         }
         g.dispose();
      }
   }
}
