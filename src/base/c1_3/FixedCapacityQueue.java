package base.c1_3;

/**
 * 使用两个栈实现的固定容量队列
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class FixedCapacityQueue<Item> {
    private FixedCapacityStack<Item> stack1;  // 用于入队
    private FixedCapacityStack<Item> stack2;  // 用于出队
    private int capacity;
    
    public FixedCapacityQueue(int cap) {
        this.capacity = cap;
        stack1 = new FixedCapacityStack<>(cap);
        stack2 = new FixedCapacityStack<>(cap);
    }
    
    /**
     * 判断队列是否为空
     * @return true表示队列为空，false表示队列非空
     */
    public boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }
    
    /**
     * 获取队列中元素个数
     * @return 队列中元素个数
     */
    public int size() {
        return stack1.size() + stack2.size();
    }
    
    /**
     * 获取队列容量
     * @return 队列最大容量
     */
    public int capacity() {
        return capacity;
    }
    
    /**
     * 入队操作
     * @param item 要入队的元素
     * @return true表示入队成功，false表示队列已满
     */
    public boolean enqueue(Item item) {
        // 如果队列已满
        if (size() == capacity) {
            System.err.println("队列已满，无法入队: " + item);
            return false;
        }
        
        // 直接入栈1
        stack1.push(item);
        System.out.println("入队: " + item + " (队列大小: " + size() + ")");
        return true;
    }
    
    /**
     * 出队操作
     * @return 队首元素，如果队列为空则返回null
     */
    public Item dequeue() {
        // 如果队列为空
        if (isEmpty()) {
            System.err.println("队列为空，无法出队");
            return null;
        }
        
        // 如果栈2为空，将栈1的所有元素转移到栈2
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        
        Item item = stack2.pop();
        System.out.println("出队: " + item + " (队列大小: " + size() + ")");
        return item;
    }
    
    /**
     * 查看队首元素但不出队
     * @return 队首元素，如果队列为空则返回null
     */
    public Item peek() {
        if (isEmpty()) {
            System.err.println("队列为空");
            return null;
        }
        
        // 如果栈2为空，将栈1的所有元素转移到栈2
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        
        return stack2.peek();
    }
    
    /**
     * 清空队列
     */
    public void clear() {
        stack1.clear();
        stack2.clear();
        System.out.println("队列已清空");
    }
    
    /**
     * 打印队列状态
     */
    public void printStatus() {
        System.out.println("队列状态:");
        System.out.println("  栈1(入队): " + getStackContent(stack1));
        System.out.println("  栈2(出队): " + getStackContent(stack2));
        System.out.println("  总大小: " + size() + "/" + capacity);
        System.out.println();
    }
    
    /**
     * 获取栈的内容字符串
     */
    private String getStackContent(FixedCapacityStack<Item> stack) {
        if (stack.isEmpty()) {
            return "[]";
        }
        
        // 临时栈用于遍历
        FixedCapacityStack<Item> tempStack = new FixedCapacityStack<>(capacity);
        StringBuilder content = new StringBuilder("[");
        
        // 将原栈内容复制到临时栈
        while (!stack.isEmpty()) {
            Item item = stack.pop();
            tempStack.push(item);
        }
        
        // 从临时栈恢复原栈并构建显示字符串
        boolean first = true;
        while (!tempStack.isEmpty()) {
            Item item = tempStack.pop();
            if (!first) {
                content.append(", ");
            }
            content.append(item);
            stack.push(item);
            first = false;
        }
        
        content.append("]");
        return content.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 基于双栈的队列实现演示 ===\n");
        
        FixedCapacityQueue<String> queue = new FixedCapacityQueue<>(5);
        
        System.out.println("--- 入队操作 ---");
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.printStatus();
        
        System.out.println("--- 出队操作 ---");
        System.out.println("出队元素: " + queue.dequeue());
        queue.printStatus();
        
        System.out.println("--- 继续入队 ---");
        queue.enqueue("D");
        queue.enqueue("E");
        queue.printStatus();
        
        System.out.println("--- 连续出队 ---");
        while (!queue.isEmpty()) {
            System.out.println("出队元素: " + queue.dequeue());
        }
        queue.printStatus();
        
        System.out.println("--- 边界情况测试 ---");
        FixedCapacityQueue<Integer> intQueue = new FixedCapacityQueue<>(3);
        System.out.println("空队列出队: " + intQueue.dequeue());
        intQueue.enqueue(1);
        intQueue.enqueue(2);
        intQueue.enqueue(3);
        System.out.println("满队列入队: " + intQueue.enqueue(4));
        intQueue.printStatus();
        
        System.out.println("--- peek操作测试 ---");
        System.out.println("队首元素: " + intQueue.peek());
        intQueue.printStatus();
        
        intQueue.clear();
        intQueue.printStatus();
    }
}
