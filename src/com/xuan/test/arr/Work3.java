package com.xuan.test.arr;

public class Work3 {
    public static void main(String[] args) {
        /*int[] nums = {1, 3, 5, 6};
        System.out.println(searchInsert(nums, 5)); // 输出: 2
        System.out.println(searchInsert(nums, 2)); // 输出: 1
        System.out.println(searchInsert(nums, 7)); // 输出: 4
        System.out.println(searchInsert(nums, 0)); // 输出: 0*/

        // 测试思路二
        int[] nums = {1, 3, 5, 6};
        System.out.println(searchInsert(nums, 5)); // 输出: 2
        System.out.println(searchInsert(nums, 2)); // 输出: 1
        System.out.println(searchInsert(nums, 7)); // 输出: 4

    }
    public  static int searchInsert(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            // 如果找到目标值，直接返回索引
            if (nums[i] == target) {
                return i;
            }
            // 如果当前元素大于目标值，说明目标值应该插入到当前位置
            if (nums[i] > target) {
                return i;
            }
        }
        return nums.length;
    }
    public static int searchInsert1(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
