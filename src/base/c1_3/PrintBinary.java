package base.c1_3;

/**
 * 1.3.5：用栈打印二进制（考察栈的后进先出，使用比较法）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class PrintBinary {

    public static void printBinary(int n) {
        FixedCapacityStack<Integer> stack = new FixedCapacityStack<>(32);
        while (n != 0) {
            stack.push(n % 2);
            n /= 2;
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            System.out.print(" ");
            System.out.println();
            System.out.println("栈: " + stack);
            System.out.println("栈大小: " + stack.size());
            System.out.println();
        }
    }
    public static void main(String[] args) {
        printBinary(10);
    }

}
