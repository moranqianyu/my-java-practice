package com.xuan.test.ifdemo;

import java.util.Scanner;

public class IfDemo5 {
    public static void main(String[] args) {
        /*
               需求：定义一个小数表示考试成绩
               判断学生的考试成绩，如果大于等于60分输出通过，否则不通过。


         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生的考试成绩：");
        double score = sc.nextDouble();
        if(score >= 60){
            System.out.println("通过");
        }else{
            System.out.println("未通过");
        }

    }
}
