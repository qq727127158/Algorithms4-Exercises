package base.c1_1;

import java.util.Scanner;

/**
 * 1.1.3
 * @author 727127158@qq.com.com
 * Created on 2026-01-30
 */
public class ThreeIntEqual {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入三个整数，用空格分隔: ");
        
        if (!scanner.hasNextInt()) {
            System.out.println("错误：第一个输入不是整数");
            scanner.close();
            return;
        }
        int a = scanner.nextInt();
        
        if (!scanner.hasNextInt()) {
            System.out.println("错误：第二个输入不是整数");
            scanner.close();
            return;
        }
        int b = scanner.nextInt();
        
        if (!scanner.hasNextInt()) {
            System.out.println("错误：第三个输入不是整数");
            scanner.close();
            return;
        }
        int c = scanner.nextInt();
        
        scanner.close();
        
        boolean areAllEqual = (a == b) && (b == c);
        System.out.println(areAllEqual);
    }
}
