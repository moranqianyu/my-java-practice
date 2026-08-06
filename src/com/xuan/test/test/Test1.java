package com.xuan.test.test;

import java.awt.desktop.PrintFilesEvent;
import java.io.FileOutputStream;
import java.io.PipedOutputStream;

public class Test1 {
    public static void main(String[] args) {
        /*
            给你一个数组 nums 和一个值 val，你需要删除所有数值等于 val 的元素
            举例1：
            输入：nums = [3,2,2,3]    val = 3
            输出：nums = [2,2]  剩余2个元素
            举例1：
            输入：nums = [0,1,2,2,3,0,4,2]    val = 2
            输出：nums = [0,1,4,0,3]  剩余5个元素
       */
        int fast =0;
        int slow =0;
        int nums[]={0,1,2,2,3,0,4,2};
        int value=2;
        while(fast<nums.length){
            if(nums[fast]!=value){
                nums[slow]=nums[fast];
                slow++;
            }
            fast++;
        }
        for(int i=0;i<slow;i++){
            System.out.println(nums[i]);
        }
    }
}
