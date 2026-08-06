package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a= sc.nextInt();
        int b=a%10;
        System.out.println("个位"+b);
        a/=10;
        b=a%10;
        System.out.println("十位"+b);
        a/=10;
        b=a%10;
        System.out.println("百位"+b);


    }
}
