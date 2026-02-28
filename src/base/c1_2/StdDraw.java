package base.c1_2;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * 简化版的 StdDraw 实现，用于算法第四版练习
 * 提供基本的绘图功能
 */
public class StdDraw {
    
    // 颜色常量
    public static final Color BLACK = Color.BLACK;
    public static final Color BLUE = Color.BLUE;
    public static final Color CYAN = Color.CYAN;
    public static final Color DARK_GRAY = Color.DARK_GRAY;
    public static final Color GRAY = Color.GRAY;
    public static final Color GREEN = Color.GREEN;
    public static final Color LIGHT_GRAY = Color.LIGHT_GRAY;
    public static final Color MAGENTA = Color.MAGENTA;
    public static final Color ORANGE = Color.ORANGE;
    public static final Color PINK = Color.PINK;
    public static final Color RED = Color.RED;
    public static final Color WHITE = Color.WHITE;
    public static final Color YELLOW = Color.YELLOW;
    
    private static JFrame frame;
    private static DrawPanel panel;
    private static Color penColor = BLACK;
    private static double penRadius = 0.005;
    
    // 初始化绘图窗口
    static {
        frame = new JFrame("StdDraw");
        panel = new DrawPanel();
        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
    /**
     * 设置画笔颜色
     */
    public static void setPenColor(Color color) {
        penColor = color;
    }
    
    /**
     * 设置画笔粗细
     */
    public static void setPenRadius(double radius) {
        penRadius = radius;
    }
    
    /**
     * 绘制线段
     */
    public static void line(double x0, double y0, double x1, double y1) {
        panel.drawLine(x0, y0, x1, y1, penColor, penRadius);
    }
    
    /**
     * 绘制点
     */
    public static void point(double x, double y) {
        panel.drawPoint(x, y, penColor, penRadius);
    }
    
    /**
     * 显示绘制内容
     */
    public static void show() {
        panel.repaint();
    }
    
    /**
     * 清空画布
     */
    public static void clear() {
        panel.clear();
    }
    
    /**
     * 清空画布并设置背景色
     */
    public static void clear(Color color) {
        panel.clear(color);
    }
    
    // 内部绘图面板类
    private static class DrawPanel extends JPanel {
        private Graphics2D g2d;
        private Image image;
        
        public DrawPanel() {
            setBackground(Color.WHITE);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image != null) {
                g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
            }
        }
        
        public void drawLine(double x0, double y0, double x1, double y1, Color color, double radius) {
            if (image == null) {
                image = createImage(getWidth(), getHeight());
                g2d = (Graphics2D) image.getGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            }
            
            g2d.setColor(color);
            g2d.setStroke(new BasicStroke((float)(radius * getWidth())));
            
            int x0Pixel = (int) (x0 * getWidth());
            int y0Pixel = getHeight() - (int) (y0 * getHeight());
            int x1Pixel = (int) (x1 * getWidth());
            int y1Pixel = getHeight() - (int) (y1 * getHeight());
            
            g2d.drawLine(x0Pixel, y0Pixel, x1Pixel, y1Pixel);
            repaint();
        }
        
        public void drawPoint(double x, double y, Color color, double radius) {
            if (image == null) {
                image = createImage(getWidth(), getHeight());
                g2d = (Graphics2D) image.getGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            }
            
            g2d.setColor(color);
            int xPixel = (int) (x * getWidth());
            int yPixel = getHeight() - (int) (y * getHeight());
            int size = (int) (radius * getWidth() * 10);
            
            g2d.fillOval(xPixel - size/2, yPixel - size/2, size, size);
            repaint();
        }
        
        public void clear() {
            clear(Color.WHITE);
        }
        
        public void clear(Color color) {
            if (image != null) {
                Graphics2D g = (Graphics2D) image.getGraphics();
                g.setColor(color);
                g.fillRect(0, 0, getWidth(), getHeight());
                repaint();
            }
        }
    }
}
