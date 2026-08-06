package com.xuan.test.test;

public class Test3 {
    public static void main(String[] args) {
        /*
            给定两个正序数组arr1和arr2，请先合并数组，并找出合并之后数组的中位数。
            举例：
            1 2 3 4 5 6 7 8 9    	中位数：5
            1 2 3 4 5 6     	  	中位数： （ 3 + 4 ） / 2
        */
        int arr1[]={1,3,5,7,9},arr2[]={2,4};
        double median = findMedianSortedArrays(arr1, arr2);
        System.out.println(median);
    }
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] nums = new int[m+n];
        int i = 0, j = 0, k = 0;
        while(i < m && j < n){
            if(nums1[i] < nums2[j]){
                nums[k++] = nums1[i++];
            }else{
                nums[k++] = nums2[j++];
            }
        }
        if(nums.length%2 == 0){
            return (nums[nums.length/2-1] + nums[nums.length/2]) / 2.0;
        }else {
            return nums[nums.length/2];
        }
    }
}
