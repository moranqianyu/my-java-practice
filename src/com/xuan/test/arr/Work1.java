package com.xuan.test.arr;

import java.util.Scanner;

public class Work1 {
        public static void main(String[] args) {
            int[] nums = {2, 7, 11, 15};
            int target = 9;
            // 外层循环遍历每个元素（作为第一个数）
            for (int i = 0; i < nums.length; i++) {
                // 内层循环遍历i之后的元素（作为第二个数，避免重复检查）
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[i] + nums[j] == target) {
                        System.out.println(i + ", " + j);
                        // 加break输出第一对，不加break可输出所有

                    }
                }
            }
        }

}
