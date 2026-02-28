package base.c1_2;

/**
 * 1.2.2 编写一个 Interval1D 的用例，从命令行接受一个整数 N。从标准输入中读取 N 个间隔（每个间隔
 * 由一对 double 值定义）并打印出所有相交的间隔对
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-13
 */
public class Interval1D {
    private final double lo;
    private final double hi;

    public static void main(String[] args) {
        int N = Integer.parseInt(args[0]);
        Interval1D[] intervals = new Interval1D[N];
        for (int i = 0; i < N; i++) {
            double lo = Double.parseDouble(args[i * 2 + 1]);
            double hi = Double.parseDouble(args[i * 2 + 2]);
            intervals[i] = new Interval1D(lo, hi);
        }
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (intervals[i].intersects(intervals[j])) {
                    System.out.println(intervals[i] + " " + intervals[j]);
                }
            }
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(intervals[i]);
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(intervals[i].length());
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(intervals[i].union(intervals[i]));
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(intervals[i].intersection(intervals[i]));
        }
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.println(intervals[i].contains(intervals[i].lo));
        }
    }


    public Interval1D(double lo, double hi) {
        if (lo > hi) throw new IllegalArgumentException("Invaild interval");
        this.lo = lo;
        this.hi = hi;
    }
    public double length() {
        return this.hi - this.lo;
    }
    public boolean contains(double x) {
        return (this.lo <= x) && (x <= this.hi);
    }
    public boolean intersects(Interval1D that) {
        if (this.hi < that.lo) return false;
        if (this.lo > that.hi) return false;
        return true;
    }
    public Interval1D union(Interval1D that) {
        double lo = Math.min(this.lo, that.lo);
        double hi = Math.max(this.hi, that.hi);
        return new Interval1D(lo, hi);
    }
    public Interval1D intersection(Interval1D that) {
        double lo = Math.max(this.lo, that.lo);
        double hi = Math.min(this.hi, that.hi);
        if (lo > hi) return new Interval1D(
                Double.NaN, Double.NaN
        );
        return new Interval1D(lo, hi);
    }
}
