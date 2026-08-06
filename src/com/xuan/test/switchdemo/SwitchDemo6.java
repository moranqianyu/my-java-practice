package com.xuan.test.switchdemo;

import java.util.Scanner;

public class SwitchDemo6 {
    public static void main(String[] args) {
         /*
            4. switch和if第三种格式各自的使用场景
            练习：
                根据不同的成绩，输出对应的等级
                A: 90-100
                B: 80-89
                C: 70-79
                D: 60-69
                E: 0-59
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入成绩：");
        int score = sc.nextInt();
        switch(score / 10){
            case 10:
            case 9:
                System.out.println("A");
                break;
            case 8:
                System.out.println("B");
                break;
            case 7:
                System.out.println("C");
                break;
            case 6:
                System.out.println("D");
                break;
            default:
                System.out.println("E");
        }
        if(score >= 90 && score <= 100){
            System.out.println("A");
        }else if(score >= 80 && score <= 89){
            System.out.println("B");
        }else if(score >= 70 && score <= 79){
            System.out.println("C");
        }else if(score >= 60 && score <= 69){
            System.out.println("D");
        }else{
            System.out.println("E");
        }

    }
}
