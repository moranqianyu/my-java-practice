package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo9 {
    public static void main(String[] args) {
        // 练习2：键盘录入一个3位数，判断是否能被3整除
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个3位数：");
        int num = sc.nextInt();
        int ge = num % 10;
        int shi = num / 10 % 10;
        int bai = num / 100;
        int sum = ge + shi + bai;
        if (sum % 3 == 0) {
            System.out.println("能被3整除");
        } else {
            System.out.println("不能被3整除");
        }
    }
}
