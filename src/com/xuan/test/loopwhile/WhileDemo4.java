package com.xuan.test.loopwhile;

public class WhileDemo4 {
    public static void main(String[] args) {
        /*
           需求：世界最高山峰珠穆朗玛峰高度是：8848.86米=8848860毫米，
                假如我有一张足够大的纸，它的厚度是0.1毫米。
                请问：该纸张折叠多少次，可以折成珠穆朗玛峰的高度？

           分析：
                1. 纸张折叠：paper * 2
                2. while 条件判断语句 paper < 8848860
        */
        double paperhigh = 0.1;
        int count = 0;
        while (paperhigh < 8848860) {
            paperhigh *= 2;
            count++;
        }
        System.out.println("折叠了" + count + "次，可以折成珠穆朗玛峰的高度");

    }
}
