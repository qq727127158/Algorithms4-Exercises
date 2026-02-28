package base.c1_2;

import java.util.Arrays;

/**
 * 1.2.5：设计Date类的比较方法（考察Comparable接口实现、对象比较）
 *
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public record DateComparable(int year, int month, int day) implements Comparable<DateComparable> {

    public DateComparable {
        // 参数验证
        if (year < 0) {
            throw new IllegalArgumentException("年份不能为负数");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("月份必须在1-12之间");
        }
        if (day < 1 || day > daysInMonth(year, month)) {
            throw new IllegalArgumentException("日期无效");
        }

    }

    // 获取月份天数
    private static int daysInMonth(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return 0;
        }
    }

    // 判断闰年
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 实现Comparable接口
    @Override
    public int compareTo(DateComparable that) {
        if (this.year != that.year) {
            return Integer.compare(this.year, that.year);
        }
        if (this.month != that.month) {
            return Integer.compare(this.month, that.month);
        }
        return Integer.compare(this.day, that.day);
    }

    // 重写toString方法
    @Override
    public String toString() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }

    // 测试方法
    public static void main(String[] args) {
        DateComparable date1 = new DateComparable(2024, 2, 29);
        DateComparable date2 = new DateComparable(2024, 3, 1);
        DateComparable date3 = new DateComparable(2023, 12, 25);

        System.out.println("date1: " + date1);
        System.out.println("date2: " + date2);
        System.out.println("date3: " + date3);

        System.out.println("date1.compareTo(date2): " + date1.compareTo(date2)); // 应该是负数
        System.out.println("date2.compareTo(date1): " + date2.compareTo(date1)); // 应该是正数
        System.out.println("date1.compareTo(date1): " + date1.compareTo(date1)); // 应该是0

        System.out.println("date1.equals(date2): " + date1.equals(date2));
        System.out.println("date1.hashCode(): " + date1.hashCode());
        System.out.println("date2.hashCode(): " + date2.hashCode());

        // 测试排序
        DateComparable[] dates = {date1, date2, date3};
        Arrays.sort(dates);
        System.out.println("\n排序后的日期:");
        for (DateComparable date : dates) {
            System.out.println(date);
        }
    }
}
