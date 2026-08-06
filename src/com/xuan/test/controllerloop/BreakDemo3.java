package com.xuan.test.controllerloop;

import java.util.Scanner;

public class BreakDemo3 {
    public static void main(String[] args) {
        /*
            键盘录入一个大于等于2的整数，判断是否为质数

            质数：只能被1和自身整除的数 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97
            100:1 100 2 5 10...

            n:
              1 ~ n: 2个
              2 ~ n - 1: 0个
            19：
               2 ~ 18: 0个

            number = 100
            1 100
            2 50
            4 25
            5 20
            10 10

            成对出现的，其中一个数字是小于等于平方根的，另一个数字是大于等于平方根的

            -------------------------10--------------------------------->
        */
        Scanner sc = new Scanner(System.in);
        int number = 0;
        while (true) {
            System.out.println("请输入一个大于等于2的整数：");
            number = sc.nextInt();
            if (number >= 2) {
                break;
            } else {
                System.out.println("当前录入的数字不合法，请重新输入");
            }
        }
        // 2. 判断nunmber记录的数据，是否为一个质数
        int count = 0;
        for (int i = 2; i <= number - 1; i++) { // 100  2 - 99
            if (number % i == 0) {
                count++;
                // 只要找到了一个数字能被number整除，那么number就不是质数，后面的数据就没有必要再判断了
                // System.out.println("不是");
                // 如果在这个范围中我找到了一个能被number整除，
                break;
            }
        }

        // 3. 判断count
        if(count == 0){
            System.out.println(number + "是质数");
        }else{
            System.out.println(number + "不是质数");
        }

    }
}
