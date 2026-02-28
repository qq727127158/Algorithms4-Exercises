package base.c1_3;

/**
 * 1.3.2：模拟栈的入栈出栈过程，打印结果（考察栈的基本操作，理解栈的后进先出）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class StackINOUTPrint {
    private static class FiexdCapacityStack<Item> {
        private Item[] a;
        private int N;
        public FiexdCapacityStack(int cap) {
            a = (Item[]) new Object[cap];
            N = 0;
        }
        public void push(Item item) {
            System.out.println("入栈: " + item + " (栈顶位置: " + N + ")");
            a[N++] = item;
            printStackState();
        }
        public Item pop() {
            if (isEmpty()) {
                throw new RuntimeException("栈为空，无法出栈");
            }
            Item item = a[--N];
            System.out.println("出栈: " + item + " (栈顶位置: " + N + ")");
            printStackState();
            return item;
        }
        public boolean isEmpty() {
            return N == 0;
        }
        public int size() {
            return N;
        }
        public Item peek() {
            if (isEmpty()) {
                throw new RuntimeException("栈为空");
            }
            return a[N - 1];
        }
        
        // 打印栈的当前状态
        public void printStackState() {
            System.out.print("当前栈状态: [");
            for (int i = 0; i < N; i++) {
                System.out.print(a[i]);
                if (i < N - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("] 栈大小: " + N);
        }

    }

    public static void main(String[] args) {
        System.out.println("=== 栈的入栈出栈过程演示 ===\n");
        
        FiexdCapacityStack<String> s = new FiexdCapacityStack<>(10);
        
        // 入栈过程
        System.out.println("--- 入栈过程 ---");
        s.push("to");
        s.push("be");
        s.push("or");
        s.push("not");
        s.push("to");
        s.push("be");
        
        System.out.println("\n--- 出栈过程 ---");
        // 出栈过程，展示后进先出特性
        while (!s.isEmpty()) {
            String item = s.pop();
            System.out.println("弹出元素: " + item);
        }
        
        System.out.println("\n--- 重新入栈并部分出栈 ---");
        // 重新演示
        s.push("hello");
        s.push("world");
        s.push("java");
        
        System.out.println("\n执行两次出栈操作:");
        s.pop();
        s.pop();
        
        System.out.println("\n最终栈状态:");
        s.printStackState();
        
        // 演示异常情况
        System.out.println("\n--- 异常处理演示 ---");
        try {
            while (!s.isEmpty()) {
                s.pop();
            }
            // 尝试从空栈出栈
            s.pop();
        } catch (RuntimeException e) {
            System.out.println("捕获异常: " + e.getMessage());
        }
    }
}
