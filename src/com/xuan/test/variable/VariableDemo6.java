package com.xuan.test.variable;
//确定scanner的位置
import java.util.Scanner;

public class VariableDemo6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //干活
        int num= sc.nextInt();
        System.out.println("num="+num);
        double num2= sc.nextDouble();
        System.out.println("num2="+num2);
        String name= sc.next();
        System.out.println("name="+name);
        boolean flag= sc.nextBoolean();
        System.out.println("flag="+flag);
        char ch= sc.next().charAt(0);
        System.out.println("ch="+ch);
        sc.close();

    }
}
