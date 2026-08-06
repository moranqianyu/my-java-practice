package com.xuan.test.infinitialloop;

public class InfiniteLoopDemo1 {
    public static void main(String[] args) {
        /*

            无限循环
                注意：在无限循环的下面，不能写任何其他代码
         */
        /*for(;;){
            System.out.println("hello world");
        }*/
        /*while(true){
            System.out.println("hello world");
        }*/
        do{
            System.out.println("hello world");
        }while(true);
    }
}
