package base.c1_2;

/**
 * 1.2.1
 * 设计Point类表示平面点，实现距离计算、比较等方法（考察类的设计、成员方法）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-13
 */
public class Point {

    private double x;
    private double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double distanceTo(Point that) {
        double dx = this.x - that.x;
        double dy = this.y - that.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Point that = (Point) obj;
        return this.x == that.x && this.y == that.y;
        /*
        Point that = (Point) obj;
        return Double.compare(this.x, that.x) == 0 && Double.compare(this.y, that.y) == 0;
        */

    }
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
    public static void main(String[] args) {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(3.0, 4.0);
        System.out.println(p1.distanceTo(p2));
    }
}
