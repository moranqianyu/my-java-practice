package com.xuan.test.arr;

import java.util.Scanner;

public class ArrayDemo4 {
    public static void main(String[] args) {
        /*
            数组的动态初始化：
               需求：键盘录入5个的整数，存入数组当中，并进行遍历

            动态初始化的格式:
                数据类型[] 数组名 = new 数据类型[数组的长度];

            一个循环,一个判断,只做一件事情
       */
        Scanner sc = new Scanner(System.in);
        int [] arr = new int [5];
        for(int i=0;i<arr.length;i++){
            System.out.println("请输入第"+(i+1)+"个数字：");
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
