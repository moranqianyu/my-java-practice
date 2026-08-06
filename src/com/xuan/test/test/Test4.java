package com.xuan.test.test;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
        /*
             学校选举学生会主席，有5个候选人
             全校1000名同学参与投票（每人一票，可以弃权，或者选1-5号）。
             投票使用Random模拟。
                0：弃权
                1 ~ 5：给对应的候选人投票

             要求1：
             	统计每个候选人的得票数和得票率，并找出票最多的候选人？
             要求2：
             	统计弃票数和弃权率是多少？

             利用数组进行统计
         */
        // arr[0]弃权，arr[1]~arr[5] 1~5号候选人
        int[] arr = new int[6];
        Random random = new Random();

        // 1000人投票
        for (int i = 0; i < 1000; i++) {
            int vote = random.nextInt(0, 6); // 0,1,2,3,4,5
            arr[vote]++;
        }

        System.out.println("===== 候选人得票详情 =====");
        int maxVote = arr[1];
        // 遍历候选人 1~5
        for (int i = 1; i < arr.length; i++) {
            int count = arr[i];
            double rate = count / 1000.0 * 100;
            System.out.printf("第%d号候选人：票数=%d，得票率=%.2f%%%n", i, count, rate);

            // 同步找出最高票数
            if (arr[i] > maxVote) {
                maxVote = arr[i];
            }
        }

        System.out.println("\n===== 最高票候选人 =====");
        // 可能多人票数并列第一
        for (int i = 1; i <= 5; i++) {
            if (arr[i] == maxVote) {
                System.out.println(i + "号候选人票数最高，票数：" + maxVote);
            }
        }

        System.out.println("\n===== 弃权信息 =====");
        int abandon = arr[0];
        double abandonRate = abandon / 1000.0 * 100;
        System.out.println("弃票数：" + abandon);
        System.out.printf("弃权率：%.2f%%%n", abandonRate);
    }
}
