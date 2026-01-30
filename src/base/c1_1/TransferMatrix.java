package base.c1_1;

/**
 *  1.1.13
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class TransferMatrix {
    public static void main(String[] args) {
         //随机生成一个 10*10 的矩阵
        int[][] arr = new int[5][5];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = (int)(Math.random() * 5);
            }
        }
        System.out.println("原始矩阵：");
        printMatrix(arr);

        //矩阵转置
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr[i].length; j++) {
                //行列值交换
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        System.out.println("转置后矩阵：");
        printMatrix(arr);
    }

    private static void printMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
