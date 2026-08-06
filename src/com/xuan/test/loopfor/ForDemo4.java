package com.xuan.test.loopfor;

public class ForDemo4 {
    /*
              需求：在实际开发中，如果要获取一个范围中的每一个数据时，就会用到循环。
              要求：求 1 ~ 5 之间的和
              循环的开始条件：1
              循环的结束条件：5
              重复执行的代码：累加
     */
    public static void main(String[] args) {
        int sum = 0;
        for(int i=1;i<=5;i++){
            sum += i;
        }
        System.out.println(sum);
    }
}
