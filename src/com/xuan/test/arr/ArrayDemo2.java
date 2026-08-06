package com.xuan.test.arr;

public class ArrayDemo2 {
    public static void main(String[] args) {
         /*
             数组中元素的访问:
               1. 获取数据
               2. 修改数据
        */
        int [] ages = {18,19,20};
        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);
        ages[0]=100;
        System.out.println(ages[0]);
    }
}
