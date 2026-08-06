package com.xuan.test.method;

import java.util.Random;

public class MethodDemo2 {
    public static void main(String[] args) {
        int arr[]=new int [10];
        Random random=new Random();
        for (int i = 0; i < arr.length; i++) {
            int num= random.nextInt(100)+1;
            if(!contains(num,arr)){
                arr[i]=num;

            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static boolean contains(int num,int arr[]){
        for(int i=0;i<arr.length;i++){
            if(arr[ i]==num){
                return  true;
            }
        }return  false;
    }
}
