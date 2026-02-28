package base.c1_3;

/**
 * 1.3.6：将队列中的元素逆序（用栈实现，考察栈和队列的结合使用）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class RevertSortByQueue {

    FixedCapacityStack<Integer> stack = new FixedCapacityStack<>(10);
    FixedCapacityQueue<Integer> queue = new FixedCapacityQueue<>(10);
    
    /**
     * 正确的队列逆序实现
     * 使用栈作为中间容器来实现队列元素的逆序
     */
    public void revert() {
        System.out.println("开始逆序操作...");
        System.out.println("原始队列: ");
        printQueueStatus();
        
        // 第一步：将队列中所有元素转移到栈中
        System.out.println("\n--- 步骤1：队列 → 栈 ---");
        while (!queue.isEmpty()) {
            Integer item = queue.dequeue();
            stack.push(item);
            System.out.println("转移元素: " + item + " (队列→栈)");
            System.out.println("  当前栈: " + getStackContent());
        }
        
        // 第二步：将栈中元素转移回队列（此时顺序已逆序）
        System.out.println("\n--- 步骤2：栈 → 队列 ---");
        while (!stack.isEmpty()) {
            Integer item = stack.pop();
            queue.enqueue(item);
            System.out.println("转移元素: " + item + " (栈→队列)");
            System.out.println("  当前队列: " + getQueueContent());
        }
        
        System.out.println("\n--- 逆序完成 ---");
        System.out.println("最终队列: ");
        printQueueStatus();
    }
    
    /**
     * 打印队列状态
     */
    public void printQueueStatus() {
        System.out.print("队列内容: [");
        FixedCapacityQueue<Integer> tempQueue = new FixedCapacityQueue<>(10);
        boolean first = true;
        
        // 复制队列内容用于显示
        while (!queue.isEmpty()) {
            Integer item = queue.dequeue();
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(item);
            tempQueue.enqueue(item);
            first = false;
        }
        
        // 恢复原队列
        while (!tempQueue.isEmpty()) {
            queue.enqueue(tempQueue.dequeue());
        }
        
        System.out.println("] 大小: " + queue.size());
    }
    
    /**
     * 获取栈内容字符串
     */
    private String getStackContent() {
        if (stack.isEmpty()) return "[]";
        
        FixedCapacityStack<Integer> tempStack = new FixedCapacityStack<>(10);
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        
        while (!stack.isEmpty()) {
            Integer item = stack.pop();
            if (!first) sb.append(", ");
            sb.append(item);
            tempStack.push(item);
            first = false;
        }
        
        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }
        
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * 获取队列内容字符串
     */
    private String getQueueContent() {
        if (queue.isEmpty()) return "[]";
        
        FixedCapacityQueue<Integer> tempQueue = new FixedCapacityQueue<>(10);
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        
        while (!queue.isEmpty()) {
            Integer item = queue.dequeue();
            if (!first) sb.append(", ");
            sb.append(item);
            tempQueue.enqueue(item);
            first = false;
        }
        
        while (!tempQueue.isEmpty()) {
            queue.enqueue(tempQueue.dequeue());
        }
        
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 队列逆序演示 ===\n");
        
        RevertSortByQueue reverser = new RevertSortByQueue();
        
        // 添加测试数据
        System.out.println("添加测试数据:");
        int[] testData = {1, 2, 3, 4, 5};
        for (int item : testData) {
            reverser.queue.enqueue(item);
            System.out.println("入队: " + item);
        }
        
        System.out.println("\n" + "=".repeat(40));
        
        // 执行逆序操作
        reverser.revert();
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("验证结果 - 依次出队:");
        while (!reverser.queue.isEmpty()) {
            System.out.println("出队元素: " + reverser.queue.dequeue());
        }
        
        // 测试边界情况
        System.out.println("\n=== 边界情况测试 ===");
        RevertSortByQueue emptyReverser = new RevertSortByQueue();
        System.out.println("空队列逆序:");
        emptyReverser.revert();
        
        System.out.println("\n单元素队列逆序:");
        RevertSortByQueue singleReverser = new RevertSortByQueue();
        singleReverser.queue.enqueue(42);
        singleReverser.revert();
    }
}
