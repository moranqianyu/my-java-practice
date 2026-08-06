package com.xuan.test.ifdemo;

import java.util.Scanner;

public class IfDemo1 {
    public static void main(String[] args) {
        /*
                定义一个变量表示人的体温，对体温进行判断是否大于等于38度，如果超过打印语音警告

         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入人的体温：");
        double temp = sc.nextDouble();
        if(temp >= 38){
            System.out.println("请自我隔离");
        }
    }
}
