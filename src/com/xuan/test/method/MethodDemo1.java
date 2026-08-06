package com.xuan.test.method;

public class MethodDemo1 {
    public static void main(String[] args) {
        int add=getsum(10,20);
        System.out.println(add);
        System.out.println(getsum(10,20));
    }
    public static int getsum(int a, int b) {
        int sum = a + b;
        return sum;
    }
}
