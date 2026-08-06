package com.xuan.test.looploop;

public class Test1 {
    public static void main(String[] args) {
        /*
             打印4行5列的 *
             *****
             *****
             *****
             *****

             限定：每次只能输出一个*
        */
        for(int i=1;i<=4;i++){
            for(int j=1;j<=5;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
