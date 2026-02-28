package base.c1_1;

import java.util.Arrays;

/**
 * 1.1.15
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class ArraySearch {
    public static void main(String[] args) {
        int[] arr = {0,2,2,3,4,5,5,5,6,6};
        //统计某个数字首次和末次出现的位置
        int[] keys = binarySearch(5, arr);

        System.out.println("keys = " + Arrays.toString(keys));
    }

    //返回首次出现/末次出现的位置
    public static int[] binarySearch(int key, int[] a) {
        int lo = 0;
        int hi = a.length - 1;
        int[] result = new int[2];
        result[0] = -1; // 初始化为-1表示未找到
        result[1] = -1; // 初始化为-1表示未找到

        // 查找首次出现的位置
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (key < a[mid]) {
                hi = mid - 1;
            } else if (key > a[mid]) {
                lo = mid + 1;
            } else {
                result[0] = mid; // 记录首次出现位置
                hi = mid - 1;    // 继续向左查找更早的位置
            }
        }

        // 重置搜索范围，查找末次出现的位置
        lo = 0;
        hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (key < a[mid]) {
                hi = mid - 1;
            } else if (key > a[mid]) {
                lo = mid + 1;
            } else {
                result[1] = mid; // 记录末次出现位置
                lo = mid + 1;    // 继续向右查找更晚的位置
            }
        }
        return result;
    }

}
