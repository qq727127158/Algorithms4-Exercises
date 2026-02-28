package base.c1_3;

/**
 * 1.3.1 实现固定容量的栈（用数组，考察数组实现栈的入栈、出栈、判空，处理栈满 / 栈空）
 * 泛型版本实现
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class FixedCapacityStack<Item> {
    
    private int N;           // 栈中元素个数
    private Item[] a;        // 存储元素的数组
    
    @SuppressWarnings("unchecked")
    public FixedCapacityStack(int cap) {
        // 创建泛型数组需要使用类型转换
        a = (Item[]) new Object[cap];
        N = 0;
    }
    
    /**
     * 判断栈是否为空
     * @return true表示栈为空，false表示栈非空
     */
    public boolean isEmpty() {
        return N == 0;
    }
    
    /**
     * 获取栈中元素个数
     * @return 栈中元素个数
     */
    public int size() {
        return N;
    }
    
    /**
     * 获取栈的容量
     * @return 栈的最大容量
     */
    public int capacity() {
        return a.length;
    }
    
    /**
     * 入栈操作
     * @param item 要入栈的元素
     * @return true表示入栈成功，false表示栈已满
     */
    public boolean push(Item item) {
        if (N == a.length) {
            System.err.println("栈已满，无法入栈: " + item);
            return false;
        }
        a[N++] = item;
        return true;
    }
    
    /**
     * 出栈操作
     * @return 栈顶元素，如果栈为空则返回null
     */
    public Item pop() {
        if (isEmpty()) {
            System.err.println("栈为空，无法出栈");
            return null;
        }
        return a[--N];
    }
    
    /**
     * 查看栈顶元素但不出栈
     * @return 栈顶元素，如果栈为空则返回null
     */
    public Item peek() {
        if (isEmpty()) {
            System.err.println("栈为空");
            return null;
        }
        return a[N - 1];
    }
    
    /**
     * 清空栈
     */
    public void clear() {
        // 将数组元素置为null，帮助垃圾回收
        for (int i = 0; i < N; i++) {
            a[i] = null;
        }
        N = 0;
    }
    
    /**
     * 打印栈的内容
     */
    public void print() {
        System.out.print("栈内容: [");
        for (int i = 0; i < N; i++) {
            System.out.print(a[i]);
            if (i < N - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("] 大小: " + N + "/" + a.length);
    }

    public static void main(String[] args) {
        System.out.println("=== 泛型栈测试 ===\n");
        
        // 测试String类型
        System.out.println("--- String类型 ---");
        FixedCapacityStack<String> stringStack = new FixedCapacityStack<>(5);
        stringStack.push("hello");
        stringStack.push("world");
        stringStack.push("java");
        stringStack.print();
        System.out.println("出栈: " + stringStack.pop());
        System.out.println("栈顶: " + stringStack.peek());
        stringStack.print();
        
        System.out.println();
        
        // 测试Integer类型
        System.out.println("--- Integer类型 ---");
        FixedCapacityStack<Integer> intStack = new FixedCapacityStack<>(3);
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        intStack.push(40); // 这会失败，栈已满
        intStack.print();
        System.out.println("出栈: " + intStack.pop());
        intStack.print();
        
        System.out.println();
        
        // 测试自定义类型
        System.out.println("--- 自定义类型 ---");
        FixedCapacityStack<Point> pointStack = new FixedCapacityStack<>(4);
        pointStack.push(new Point(1, 2));
        pointStack.push(new Point(3, 4));
        pointStack.push(new Point(5, 6));
        pointStack.print();
        System.out.println("出栈: " + pointStack.pop());
        pointStack.print();
        
        // 测试边界情况
        System.out.println("\n--- 边界情况测试 ---");
        FixedCapacityStack<String> testStack = new FixedCapacityStack<>(2);
        System.out.println("空栈出栈: " + testStack.pop());
        testStack.push("first");
        testStack.push("second");
        System.out.println("满栈入栈: " + testStack.push("third"));
        testStack.clear();
        System.out.println("清空后大小: " + testStack.size());
        testStack.print();
    }
    
    // 简单的Point类用于测试
    static class Point {
        private int x, y;
        
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }
}
