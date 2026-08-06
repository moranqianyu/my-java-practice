package com.xuan.test.variable;

import java.util.Scanner;

public class VariableDemo7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入两个整数:");
        int num1= sc.nextInt();
        System.out.println(num1);
        int num2= sc.nextInt();
        System.out.println(num2);
        System.out.println("两个整数的和为:"+(num1+num2));
    }
}
