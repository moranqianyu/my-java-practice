package com.xuan.test.arr;

import java.util.SortedMap;

public class Work2 {
    public static void main(String[] args) {
        /*
            给定两个正序数组arr1和arr2，请先合并数组，并找出合并之后数组的中位数。
            举例：
            1 2 3 4 5 6 7 8 9       中位数：5
            1 2 3 4 5 6            中位数： （ 3 + 4 ） / 2
        */

        int[] arr1 = {1,3,5,7,9};
        int[] arr2 = {2,4,6,8,10,10,10,10,10};
        int[] arr = mergeArray(arr1, arr2);
        // 下面遍历arr即可
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int[] mergeArray(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int len = len1 + len2;
        int[] arr = new int[len];
        int index1 = 0;
        int index2 = 0;
        for (int i = 0; i < len; i++) {
            if(index1 == len1){
                arr[i] = nums2[index2];
                index2++;
                continue;
            }
            if(index2 == len2){
                arr[i] = nums1[index1];
                index1++;
                continue;
            }
            if(nums1[index1] < nums2[index2]){
                arr[i] = nums1[index1];
                index1++;
            }else{
                arr[i] = nums2[index2];
                index2++;
            }
        }
        return arr;
    }
}
