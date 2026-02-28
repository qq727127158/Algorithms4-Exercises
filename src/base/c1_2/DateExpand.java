package base.c1_2;

/**
 * 1.2.13：拓展Date类，添加解析字符串日期、格式化输出方法（考察字符串处理、日期逻辑）
 * @author wangbowen086@chinasoftinc.com
 * Created on 2026-02-25
 */
public class DateExpand {
    private int year;
    private int month;
    private int day;
    public DateExpand(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    public static DateExpand parse(String s) {
        String[] parts = s.split("-");
        return new DateExpand(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }

    public String format() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }

    public static void main(String[] args) {
        DateExpand date = DateExpand.parse("2024-02-29");
        System.out.println(date.format());
    }

}
