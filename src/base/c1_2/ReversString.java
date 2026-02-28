package base.c1_2;

/**
 * 递归反转字符串（考察递归、字符串不可变特性，Java 中用char[]实现）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class ReversString {
    public static void main(String[] args) {
        String s = "hello world";
        char[] a = s.toCharArray();
        reverse(a, 0, a.length - 1);
        System.out.println(a);
    }
    public static void reverse(char[] a, int lo, int hi) {
        if (lo >= hi) return;
        char temp = a[lo];
        a[lo] = a[hi];
        a[hi] = temp;
        reverse(a, lo + 1, hi - 1);
    }
}
