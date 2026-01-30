package base.c1_1;


import java.util.Scanner;

/**
 * 1.1.22
 * @author 727127158@qq.com.com
 * Created on 2026-01-30
 */
public class BinarySearch {
    public static void main(String[] args) {
        //测试二分查找
        int a [] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个整数: ");
        if (!scanner.hasNextInt()) {
            System.out.println("错误：第一个输入不是整数");
            scanner.close();
            return;
        }
        int key = scanner.nextInt();
        System.out.println();
        System.out.println(rank(key, a));
    }

    // 在二分查找中添加递归深度打印
    public static int rank(int key, int[] a) {
        return rank(key, a, 0, a.length - 1, 0);
    }

    private static int rank(int key, int[] a, int lo, int hi, int depth) {
        if (lo > hi) {
            return -1;
        }
        int mid = lo + (hi - lo) / 2;

        if (key < a[mid]) {
            System.out.println("递归深度为：" + (depth + 1));
            return rank(key, a, lo, mid - 1, depth + 1);
        } else if (key > a[mid]) {
            System.out.println("递归深度为：" + (depth + 1));
            return rank(key, a, mid + 1, hi, depth + 1);
        } else {
            return mid;
        }
    }


}
