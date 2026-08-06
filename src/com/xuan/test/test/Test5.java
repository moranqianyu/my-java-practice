package com.xuan.test.test;

public class Test5 {
    public static void main(String[] args) {
        /*
        给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水
        输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
        输出：6
        解释：下面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）
      */
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int[] leftMax = new int[height.length];
        int temp = height[0];
        for (int i = 0; i < height.length; i++) {
            if(height[i] < temp){
                leftMax[i] = temp;
            }else {
                leftMax[i] = height[i];
                temp = height[i];
            }
        }
        int[] rightMax = new int[height.length];
        temp=height[height.length-1];
        for (int i = height.length-1; i >=0; i--) {
            if(height[i] < temp){
                rightMax[ i] = temp;
            }else {
                rightMax[ i] = height[i];
                temp = height[i];
            }
        }
        int []result = new int[height.length];
        for (int i = 0; i < result.length; i++) {
            if(leftMax[i] < rightMax[i]){
                result[i] = leftMax[i];
            }else{
                result[i] = rightMax[i];
            }
        }
        int sum = 0;
        for (int i = 0; i < result.length; i++) {
            sum += result[i] - height[i];
        }
        System.out.println( sum);
    }

}
