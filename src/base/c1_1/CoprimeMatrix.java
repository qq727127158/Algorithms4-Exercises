package base.c1_1;

/**
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-13
 */
public class CoprimeMatrix {
    public static void main(String[] args) {
        int[][] matrix = coprimeMatrix(5);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    //生成一个互质矩阵
    public static int[][] coprimeMatrix(int n) {
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = gcd(i, j) == 1 ? 1 : 0; // 1 表示互质，0 表示不互质
            }
        }
        return matrix;
    }

    private static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}
