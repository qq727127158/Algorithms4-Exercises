package base.c1_2;

import java.awt.geom.Point2D;

/**
 * 1.2.3 编写一个 Interval2D 的用例，从命令行接受参数 N、min 和 max。生成 N 个随机的 2D 间隔，其宽
 * 和高均匀地分布在单位正方形中的 min 和 max 之间。用 StdDraw 画出它们并打印出相交的间隔对
 * 的数量以及有包含关系的间隔对数量。
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-13
 */
public class Interval2D {

    public Interval2D(Point2D lo, Point2D hi) {
        this.lo = lo;
        this.hi = hi;
    }

    private final Point2D lo;
    private final Point2D hi;

    public boolean contains(Point2D p) {
        // 使用 getX() 和 getY() 方法替代直接访问 x 和 y 字段
        return lo.getX() <= p.getX() && p.getX() <= hi.getX() && 
               lo.getY() <= p.getY() && p.getY() <= hi.getY();
    }

    public boolean intersects(Interval2D that) {
        // 使用 getX() 和 getY() 方法
        if (this.lo.getX() > that.hi.getX()) return false;
        if (this.hi.getX() < that.lo.getX()) return false;
        if (this.lo.getY() > that.hi.getY()) return false;
        if (this.hi.getY() < that.lo.getY()) return false;
        return true;
    }

    public void draw() {
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(0.005);
        // 绘制矩形的四条边，使用 getX() 和 getY() 方法
        StdDraw.line(lo.getX(), lo.getY(), lo.getX(), hi.getY());  // 左边
        StdDraw.line(lo.getX(), lo.getY(), hi.getX(), lo.getY());  // 下边
        StdDraw.line(hi.getX(), lo.getY(), hi.getX(), hi.getY());  // 右边
        StdDraw.line(lo.getX(), hi.getY(), hi.getX(), hi.getY());  // 上边
    }


    public static void main(String[] args) {
        // 参数检查和默认值处理
        int N = 10;  // 默认生成10个间隔
        double min = 0.1;  // 默认最小值
        double max = 0.9;  // 默认最大值
        
        // 如果提供了命令行参数，则使用参数值
        if (args.length >= 1) {
            try {
                N = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("警告: N参数格式错误，使用默认值10");
            }
        }
        
        if (args.length >= 2) {
            try {
                min = Double.parseDouble(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("警告: min参数格式错误，使用默认值0.1");
            }
        }
        
        if (args.length >= 3) {
            try {
                max = Double.parseDouble(args[2]);
            } catch (NumberFormatException e) {
                System.err.println("警告: max参数格式错误，使用默认值0.9");
            }
        }
        
        // 参数验证
        if (N <= 0) {
            System.err.println("错误: N必须大于0");
            return;
        }
        
        if (min < 0 || max > 1 || min >= max) {
            System.err.println("错误: min和max必须在[0,1]范围内，且min < max");
            return;
        }
        
        System.out.println("生成 " + N + " 个2D间隔，范围: [" + min + ", " + max + "]");
        
        Interval2D[] intervals = new Interval2D[N];
        int intersectCount = 0;
        int containCount = 0;
        
        // 生成随机间隔
        for (int i = 0; i < N; i++) {
            double xlo, xhi, ylo, yhi;
            do {
                xlo = min + Math.random() * (max - min);
                xhi = min + Math.random() * (max - min);
            } while (xlo >= xhi);
            
            do {
                ylo = min + Math.random() * (max - min);
                yhi = min + Math.random() * (max - min);
            } while (ylo >= yhi);
            
            intervals[i] = new Interval2D(new Point2D.Double(xlo, ylo), new Point2D.Double(xhi, yhi));
        }
        
        // 检查相交和包含关系
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (intervals[i].intersects(intervals[j])) {
                    intersectCount++;
                    // 检查包含关系
                    Point2D p1 = new Point2D.Double(intervals[i].lo.getX(), intervals[i].lo.getY());
                    Point2D p2 = new Point2D.Double(intervals[i].hi.getX(), intervals[i].hi.getY());
                    Point2D p3 = new Point2D.Double(intervals[j].lo.getX(), intervals[j].lo.getY());
                    Point2D p4 = new Point2D.Double(intervals[j].hi.getX(), intervals[j].hi.getY());
                    
                    if (intervals[i].contains(p3) && intervals[i].contains(p4)) {
                        containCount++;
                    } else if (intervals[j].contains(p1) && intervals[j].contains(p2)) {
                        containCount++;
                    }
                }
            }
        }
        
        // 绘制所有间隔
        for (int i = 0; i < N; i++) {
            intervals[i].draw();
        }
        
        // 显示结果
        System.out.println("相交的间隔对数量: " + intersectCount);
        System.out.println("有包含关系的间隔对数量: " + containCount);
        
        // 显示图形
        StdDraw.show();
    }


}
