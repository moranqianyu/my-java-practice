package com.xuan.test.looploop;

public class Test4 {
    public static void main(String[] args) {
        // 外循环：控制图形的行数
        for (int i = 1; i <= 3; i++) {

            // 内循环：控制每一行打印多少个*
            for (int j = i; j <= 2; j++) {
                System.out.print(" ");
            }


            // 内循环：平行四边形
            for (int j = 1; j <= 2 * i + 1; j++) {   //  3 5 7
                System.out.print("*");
            }

            System.out.println();

        }
    }
}
