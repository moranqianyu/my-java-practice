package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo13 {
    public static void main(String[] args) {
        // 寻找7的有缘数，定义一个两位整数，只要该数字包含7或者是7的倍数，就是7的有缘数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个两位数：");
        int number = sc.nextInt();
        int ge = number % 10;
        int shi = number / 10;
        if (ge == 7 || shi == 7 || number % 7 == 0) {
            System.out.println("7的有缘数");
        } else {
            System.out.println("7的ucky");
        }

    }
}
