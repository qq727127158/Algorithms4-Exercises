package base.c1_3;

/**
 * 1.3.4：括号匹配判断（经典题，用栈实现，考察栈的实际应用、边界处理）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class BracketMatch {
    public static void main(String[] args) {
        String s = "([{}])";
        System.out.println(isMatch(s));
    }
    public static boolean isMatch(String s) {
        FixedCapacityStack<Character> stack = new FixedCapacityStack<>(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
                System.out.println("入栈: " + c);
                System.out.println("栈: " + stack);
                System.out.println("---");
                System.out.println();
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (c == ')' && top != '(' || c == ']' && top != '[' || c == '}' && top != '{') {
                    return false;
                }
                System.out.println("匹配: " + top + " " + c);
                System.out.println("栈: " + stack);
                System.out.println("---");
                System.out.println();
            }
        }
        return stack.isEmpty();
    }

}
