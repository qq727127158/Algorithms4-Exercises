package base.c1_2;

/**
 * 1.2.6：回文变位词判断（考察字符串操作、字符计数，优化空间复杂度）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class PalindromeCase {
    public static boolean isPalindrome(String s) {
        int lo = 0;
        int hi = s.length() - 1;
        while (lo < hi) {
            if (s.charAt(lo) != s.charAt(hi)) {
                return false;
            }
            lo++;
            hi--;
        }
        return true;
    }
    public static boolean isPalindromeCase(String s) {
        int lo = 0;
        int hi = s.length() - 1;
        while (lo < hi) {
            if (!Character.isLetterOrDigit(s.charAt(lo))) {
                lo++;
            } else if (!Character.isLetterOrDigit(s.charAt(hi))) {
                hi--;
            } else {
                if (Character.toLowerCase(s.charAt(lo)) != Character.toLowerCase(s.charAt(hi))) {
                    return false;
                }
                lo++;
                hi--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
        System.out.println(isPalindromeCase(s));
    }
}
