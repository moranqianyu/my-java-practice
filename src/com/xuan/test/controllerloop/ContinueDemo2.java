package com.xuan.test.controllerloop;

public class ContinueDemo2 {
    public static void main(String[] args) {

         /*

            循环打印1~100之间的数字，如果数字包含7或者是7的倍数，输出”过”

            分析：
                包含7 ： 个位 == 7  十位 == 7    17 27 37 47 57 67 77 87 97  70 71 72...
                7的倍数 ： 7 14 21 28 35 42 49 56 63 70 77 84 91 98
        */



        // 1. 循环打印1~100之间的数字
        for (int i = 1; i <= 100; i++) {
            // 2. 找出包含7的数字 或者 7的倍数
            if(i % 10 == 7 || i / 10 % 10 == 7 || i % 7 == 0){
                System.out.println("过");
                continue;
            }
            System.out.println(i);
        }


    }
}
