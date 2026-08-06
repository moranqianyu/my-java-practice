package com.xuan.test.operator;

import java.util.Scanner;

public class OperatorDemo12 {
    /*
            需求1：
                键盘录入一个四位整数，判断这个数字是否为回文数。
            需求2：
	            寻找7的有缘数，定义一个两位整数，只要该数字包含7或者是7的倍数，就是7的有缘数
         */
    // 键盘录入一个四位整数，判断这个数字是否为回文数\
    public static void main(String[] args) {
        // 1. 键盘录入一个四位整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个四位整数：");
        int number = sc.nextInt();
        // 2. 数字拆分
        int ge = number % 10;
        int shi = number / 10 % 10;
        int bai = number / 100 % 10;
        int qian = number / 1000 % 10;
        System.out.println(ge);
        System.out.println(shi);
        System.out.println(bai);
        System.out.println(qian);
        // 3. 判断是否为回文数
        //   qian == ge  &&  bai == shi
        System.out.println(qian == ge && bai == shi);
    }

}
