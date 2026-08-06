package com.xuan.test.ifdemo;

import java.util.Scanner;

public class IfDemo7 {
    public static void main(String[] args) {
        /*
               需求：很多App都有不同的优惠券
               假设，现在有以下优惠券
                    全场商品满10减8
                    全场商品满50减30
                    全场商品满100减50
                    全场商品满200减90

                    会员卡：全场8折
                请问：会员卡和优惠券不能同时使用，最优惠的价格是多少？

         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入商品价格：");
        int price = sc.nextInt();
        double discountPrice = 0;
        if(price >0) {
            if(price >= 200)
                discountPrice = price - 90;
                else if(price >= 100)
                    discountPrice = price - 50;
                    else if(price >= 50)
                        discountPrice = price - 30;
                        else if(price >= 10)
                            discountPrice = price - 8;
                        else
                            discountPrice = price;


        }else{
            System.out.println("价格输入有误");
        }
        double memberPrice = price * 0.8;
        if(memberPrice < discountPrice)
            discountPrice = memberPrice;
        System.out.println("最优惠的价格是：" + discountPrice);
    }
}
