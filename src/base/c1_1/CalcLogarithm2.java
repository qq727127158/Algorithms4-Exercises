package base.c1_1;

/**
 *  1.1.20 ln(n!) n的阶乘值
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class CalcLogarithm2 {
    public static void main(String[] args) {
        System.out.println(factorialRecursion(5));
    }

    /**
     * 递归计算N的阶乘
     * @param N 非负整数（建议N≤1000，避免栈溢出）
     * @return N!的结果
     */
    public static long factorialRecursion(int N) {
        if (N < 0) {
           return 0;
        }
        // 递归终止条件：0!和1!都返回1
        if (N == 0 || N == 1) {
            return 1;
        }
        // 递归公式：N! = N × (N-1)!
        return N * factorialRecursion(N - 1);
    }
}
