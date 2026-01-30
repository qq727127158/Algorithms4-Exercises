package base.c1_1;

/**
 * 1.1.11
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class BoolVisual {
    public static void main(String[] args) {

       boolean[][] arr = new boolean[10][10];
       // 随机填满二维数组
       for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr[i].length; j++) {
               arr[i][j] = Math.random() < 0.5;
           }
       }

       //打印替换true为* false为空格
       for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr[i].length; j++) {
               System.out.print(arr[i][j] ? "*" : " ");
           }
           System.out.println();
       }

    }
}
