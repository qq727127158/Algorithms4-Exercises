package base.c1_1;

import java.util.Arrays;

/**
 * 1.1.15
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class ArrayStats {
    public static void main(String[] args) {
        int[] arr = generateRandomArray(10);
        System.out.println("arr = " + Arrays.toString(arr));
        //统计数组中各个数字出现的次数
        int[] count = new int[10];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                System.out.println(i + "出现了" + count[i] + "次");
            }
        }

        System.out.println("count = " + Arrays.toString(count));
    }

    //生成一个n长度的随机数组
    public static int[] generateRandomArray(int n){
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int)(Math.random() * 10);
        }
        return arr;
    }
}
