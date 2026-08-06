package com.xuan.test.loopfor;

import java.util.Scanner;

public class ForDemo7 {
    public static void main(String[] args) {
        /*
            有一组特殊的数字，从第三项开始，每一项都是前两项的数字和，请问第10项的数字是多少？
            0，1，1，2，3，5，8，13，21，34，55，89…

       */
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        System.out.println("请输入两个数字：");
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        for(int i=1;i<=8;i++){
            int sum = num1 + num2;
            System.out.println(sum);
            num1 = num2;
            num2 = sum;
        }
    }
}
