package base.c1_2;

/**
 * 1.2.10：设计Counter计数器类，实现递增、获取值、比较等方法（考察封装、ADT 设计）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class Counter {
    private int count;
    public Counter() {
        count = 0;
    }

    public void increment() {
        count++;
    }
    public int tally() {
        return count;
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
        Counter that = (Counter) obj;
        return this.count == that.count;
    }
    public int compareTo(Counter that) {
        if (this.count < that.count) {
            return -1;
        }
        if (this.count > that.count) {
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        c1.increment();
        c2.increment();
        System.out.println(c1.equals(c2));
        System.out.println(c1.compareTo(c2));
        System.out.println(c1.tally());
        System.out.println(c2.tally());
    }
}
