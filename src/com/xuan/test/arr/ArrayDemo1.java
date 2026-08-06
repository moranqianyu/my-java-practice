package com.xuan.test.arr;

public class ArrayDemo1 {
    public static void main(String[] args) {
        /*
             数组的静态初始化：
               1. 定义数组存储3位同学的年龄
               2. 定义数组存储5位同学的身高
               3. 定义数组存储3位同学的名字


            静态初始化
                完整格式:
                     数据类型[] 数组名 = new 数据类型[]{元素1, 元素2, 元素3, ..., 元素n};

                简写格式:
                     数据类型[] 数组名 = {元素1, 元素2, 元素3, ..., 元素n};

      */
        int [] ages =new int [] {18,19,20};
        int [] ages1 = {18,19,20};

        double [] heights = new double []{1.65,1.68,1.75};
        double [] heights1 = {1.65,1.68,1.75};

        String [] names = new String []{"张三","李四","王五"};
        String [] names1 = {"张三","李四","王五"};
    }
}
