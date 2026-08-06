package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int second = sc.nextInt();
        int hour = second/3600;
        int minute = (second-hour*3600)/60;
        int second2 = second-hour*3600-minute*60;
        System.out.println(hour+":"+minute+":"+second2);
    }
}
