package com.xuan.test.ifdemo;

import java.util.Scanner;

public class IfDemo6 {
    public static void main(String[] args) {
        /*
               需求：小明在每次订外卖都会在多家平台对比，看谁的优惠力度更大
                已知：
                    饱了么App：全场9折优惠
                    美单App：满30减10元
                请问1：
                    小明买了一吨烧烤50元，在哪家下单更划算
                请问2：
                    如果价格不确定，数据由键盘录入而来呢？

                 细节：
                     变量只在所属的大括号中是有效的
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入价格：");
        double price = sc.nextDouble();

        double bfApp = price * 0.9;
        double mdApp = price >= 30 ? price - 10 : price;
        if(bfApp < mdApp){
            System.out.println("请选择饱了么");
        }else{
            System.out.println("请选择美单");
        }

    }
}
