package base.c1_1;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 1.1.9
 * @author 727127158@qq.com.com
 * Created on 2026-01-30
 */
public class IntToBinary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个小于256的整数: ");
        if (!scanner.hasNextInt() && scanner.nextInt() > 256) {
            System.out.println("错误：第一个输入不是整数或者大于256");
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        List< Integer> baseList = new ArrayList<>();
        for (int i = 1; i <= 256 ; i*=2) {
            baseList.add(i);
        }
        //从大到小
        baseList = baseList.reversed();
        System.out.println(baseList);
        //使用比较法
        String s = "";
        for (int i = 0; i < baseList.size(); i++) {
            if (n >= baseList.get(i)) {
                s += "1";
            } else {
                s += "0";
            }
        }

        System.out.println(s);
    }
}
