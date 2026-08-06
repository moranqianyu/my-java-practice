package com.xuan.test.looploop;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字：");
        int number = sc.nextInt();
        for(int i=1;i<=number;i++){
            for(int j=1;j<=number-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
