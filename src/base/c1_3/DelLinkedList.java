package base.c1_3;

/**
 * 1.3.19：删除链表的最后一个节点（考察单向链表的遍历、节点操作）
 * 1.3.20：删除链表的第 k 个节点（考察链表遍历、边界判断，k 的合法性）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-26
 */
public class DelLinkedList {
    public static class Node {
        public int value;
        public Node next;
        public Node(int data) {
            this.value = data;
        }
    }
    
    public static Node delLastNode(Node head) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return null;
        }
        Node pre = head;
        Node cur = head.next;
        while (cur.next != null) {
            pre = cur;
            cur = cur.next;
        }
        pre.next = null;
        return head;
    }

    /**
     * 删除链表的第k个节点（从1开始计数）
     * 使用双指针技术实现
     */
    public static Node delKthNode(Node head, int k) {
        // 边界检查
        if (head == null || k <= 0) {
            System.out.println("无效输入：链表为空或k<=0");
            return head;
        }
        
        // 使用虚拟头节点简化处理
        Node dummy = new Node(0);
        dummy.next = head;
        
        // 双指针：prev指向要删除节点的前一个节点
        Node prev = dummy;
        Node curr = head;
        int count = 1;
        
        // 移动到第k个节点
        while (curr != null && count < k) {
            prev = curr;
            curr = curr.next;
            count++;
        }
        
        // 检查k是否超出链表长度
        if (curr == null) {
            System.out.println("k超出链表长度");
            return dummy.next;
        }
        
        // 删除第k个节点
        System.out.println("删除第" + k + "个节点: " + curr.value);
        prev.next = curr.next;
        
        return dummy.next;
    }
    
    /**
     * 原始实现（用于对比）
     */
    public static Node delKthNodeOriginal(Node head, int k) {
        if (head == null || k <= 0) {
            return head;
        }
        
        // 删除头节点的特殊情况
        if (k == 1) {
            return head.next;
        }
        
        Node curr = head;
        int count = 1;
        
        // 找到第k-1个节点
        while (curr != null && count < k - 1) {
            curr = curr.next;
            count++;
        }
        
        // 检查k是否有效
        if (curr == null || curr.next == null) {
            System.out.println("k超出链表长度");
            return head;
        }
        
        // 删除第k个节点
        System.out.println("删除第" + k + "个节点: " + curr.next.value);
        curr.next = curr.next.next;
        
        return head;
    }
    
    /**
     * 双指针详细演示版本
     */
    public static Node delKthNodeWithDemo(Node head, int k) {
        System.out.println("\n=== 双指针删除第" + k + "个节点演示 ===");
        System.out.print("原链表: ");
        printWithPositions(head);
        
        if (head == null || k <= 0) {
            System.out.println("无效输入");
            return head;
        }
        
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy;
        Node curr = head;
        int position = 1;
        
        System.out.println("目标: 删除第" + k + "个节点");
        System.out.println("步骤1: 定位到第" + k + "个节点");
        
        // 移动到目标位置
        while (curr != null && position < k) {
            System.out.println("当前位置" + position + ": " + curr.value);
            prev = curr;
            curr = curr.next;
            position++;
        }
        
        // 检查边界
        if (curr == null) {
            System.out.println("k=" + k + "超出链表长度(" + (position-1) + ")");
            return dummy.next;
        }
        
        System.out.println("找到第" + k + "个节点: " + curr.value);
        System.out.println("prev指向: " + prev.value);
        
        // 执行删除
        System.out.println("步骤2: 执行删除操作");
        System.out.println("prev.next 从 " + curr.value + " 改为 " + (curr.next != null ? curr.next.value : "null"));
        prev.next = curr.next;
        
        System.out.print("删除后: ");
        printWithPositions(dummy.next);
        
        return dummy.next;
    }

    public static void printLinkedList(Node head) {
        System.out.print("链表: ");
        while (head != null) {
            System.out.print(head.value + " ");
            head = head.next;
        }
        System.out.println();
    }
    
    /**
     * 带位置信息的打印
     */
    private static void printWithPositions(Node head) {
        int pos = 1;
        System.out.print("[");
        while (head != null) {
            System.out.print(pos + ":" + head.value);
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next;
            pos++;
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        System.out.println("=== 链表删除第k个节点演示 ===\n");
        
        // 构建测试链表: 1->2->3->4->5->6
        Node head = new Node(1);
        Node current = head;
        for (int i = 2; i <= 6; i++) {
            current.next = new Node(i);
            current = current.next;
        }
        
        System.out.println("原始链表:");
        printWithPositions(head);
        
        // 测试不同的k值
        int[] testCases = {1, 3, 6, 7, 0};
        
        for (int k : testCases) {
            System.out.println("\n" + "=".repeat(50));
            Node testHead = copyList(head);
            testHead = delKthNodeWithDemo(testHead, k);
        }
        
        // 性能对比测试
        System.out.println("\n" + "=".repeat(50));
        System.out.println("=== 性能对比测试 ===");
        
        // 创建较长的链表进行测试
        Node longList = new Node(1);
        current = longList;
        for (int i = 2; i <= 1000; i++) {
            current.next = new Node(i);
            current = current.next;
        }
        
        long startTime, endTime;
        
        // 测试双指针方法
        startTime = System.nanoTime();
        delKthNode(longList, 500);
        endTime = System.nanoTime();
        System.out.println("双指针方法耗时: " + (endTime - startTime) + " 纳秒");
        
        // 测试原始方法
        Node longList2 = copyList(longList);
        startTime = System.nanoTime();
        delKthNodeOriginal(longList2, 500);
        endTime = System.nanoTime();
        System.out.println("原始方法耗时: " + (endTime - startTime) + " 纳秒");
    }
    
    /**
     * 复制链表（用于测试）
     */
    private static Node copyList(Node head) {
        if (head == null) return null;
        Node dummy = new Node(0);
        Node current = dummy;
        while (head != null) {
            current.next = new Node(head.value);
            current = current.next;
            head = head.next;
        }
        return dummy.next;
    }
}
