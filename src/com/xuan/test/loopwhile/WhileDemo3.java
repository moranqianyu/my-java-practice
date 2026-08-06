package com.xuan.test.loopwhile;

public class WhileDemo3 {
    public static void main(String[] args) {
        /*
           练习10：
            假设你在银行投资了100000元，银行给出的复利是1.7%，问多少年后能实现本金翻倍？
            请问：用什么循环呢？代码如何实现？

            for：范围  次数
            while：结束条件
        */
        double money1 = 100000;
        double money2 = 100000;
        int year1 = 0;
        int year2 = 0;
        for(;money1 <= 200000;year1++){
            money1 *= 1.017;
        }
        System.out.println("第" + year1 + "年后，钱翻倍");
        while(money2 <= 200000){
            money2 *= 1.017;
            year2++;
        }
        System.out.println("第" + year2 + "年后，钱翻倍");

    }
}
