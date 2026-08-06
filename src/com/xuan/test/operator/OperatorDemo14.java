package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo14 {
    public static void main(String[] args) {
        // 利用三元运算符，求两个整数的较大值
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入两个整数：");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int max = num1 > num2 ? num1 : num2;
        System.out.println("两个整数中的较大值为：" + max);
    }
}
