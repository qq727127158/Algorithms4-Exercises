package base.c1_1;

/**
 *  1.1.14
 * @author 727127158@qq.com
 * Created on 2026-01-30
 */
public class CalcLogarithm {
    public static void main(String[] args) {
        int n = 8;
        System.out.println(getLog2NMaxValue(n));
    }

    private static int getLog2NMaxValue(int n){
        if(n <= 0){
            return 0;
        }
        int k = 0;
        int temp = n;
        while (temp > 1){
            temp = temp / 2;
            k++;
        }

        return k;
    }
}
