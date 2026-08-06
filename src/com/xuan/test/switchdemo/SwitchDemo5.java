package com.xuan.test.switchdemo;

import java.util.Scanner;

public class SwitchDemo5 {
    public static void main(String[] args) {
        /*
            3. switch新特性: JDK12预览版  JDK14正式版
               一、箭头标签
               二、case后面可以写多个值
               三、switch可以有运行结果
               四、yield关键字
        */
        int number = 8;
        String name = switch (number) {
            case 1, 2, 3, 4, 5 -> "一";
            case 6, 7, 8 -> "二";
            case 9, 10, 11 -> "三";
            default -> "没有这个星期";
        };
        System.out.println(name);
        // 练习：
        //      利用switch模拟计算器 + - * /
        Scanner sc = new Scanner(System.in);
        int a=10;
        int b=5;
        System.out.println("请选择运算符号：");
        String operator = "*";
        int result = switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0;
        };

        System.out.println(result);
    }
}
