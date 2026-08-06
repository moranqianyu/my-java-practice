package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo8 {
    public static void main(String[] args) {
        /*
          练习1：键盘录入你和你好基友的身高，比一比谁更高？
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入你的身高：");
        double myHeight = sc.nextDouble();
        System.out.println("请输入你的朋友身高：");
        double friendHeight = sc.nextDouble();
        boolean result = myHeight >= friendHeight;
        System.out.println("我比你高？"+result);
    }
}
