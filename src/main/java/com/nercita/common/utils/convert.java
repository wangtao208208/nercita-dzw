package com.nercita.common.utils;

/**
 * 日期转大写
 */
public class convert {

    /**
     * 大写数字
     */

    private static final String[] NUMBERS1 = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};
    private static final String[] NUMBERS = {"0", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十", "十一", "十二"};

    private static final String[] data = {"年", "月", "日"};

    /**
     * 通过 yyyy-MM-dd 得到中文大写格式 yyyy MM dd 日期
     */
    public static synchronized String toChinese(String str) {
        return getSplitDateStr(str);
    }

    /**
     * 分别得到年月日的大写 默认分割符 "-"
     */
    public static String getSplitDateStr(String str) {
        String[] DateStr = str.split("-");
        StringBuffer sb = new StringBuffer();
        if (DateStr.length > 0) {//年
            String ste = DateStr[0];
            if (StringUtils.isNotEmpty(ste)) {
                char[] ar = ste.toCharArray();
                for (int i = 0; i < ar.length; i++) {
                    sb.append(NUMBERS[(ar[i] - '0')]);
                }
            }
            sb.append("年");
        }
        if (DateStr.length > 1) {//月
            String ste = DateStr[1];
            if (StringUtils.isNotEmpty(ste)) {
                int number = Integer.parseInt(ste);
                sb.append(NUMBERS[number]);
            }
            sb.append("月");
        }
        return sb.toString();

    }

    /**
     * 转换数字为大写
     */
    private static String convertNum(String str) {
        return NUMBERS[Integer.valueOf(str)];
    }


    public static void main(String args[]) {
        String ste = "013456789";

        //System.out.println(toChinese("2018-11-02"));
        System.out.println(ste.substring(0, 3));
        System.out.println(ste.substring(3, ste.length()));
    }


}
