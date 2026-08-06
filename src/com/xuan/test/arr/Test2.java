package com.xuan.test.arr;

public class Test2 {
    public static void main(String[] args) {
        /*
            需求：已知数组元素为 {33,5,22,44,55}
            请找出数组中最大值并打印在控制台


            细节1:
                循环的开始条件,如果为0. 请问:对结果有没有影响?
                对结果没有任何影响,只不过,循环多执行一次

            细节2:
                max的初始化值,能不能赋值为0?
                max的初始化值,不能赋值为0
                max记录的值,一定要是数组里面的元素

            课堂练习: 求数组中的最小值

        */
        int [] arr = {33,5,22,44,55};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
