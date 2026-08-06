package com.xuan.test.controllerloop;

import java.util.Scanner;

public class BreakDemo2 {
    public static void main(String[] args) {
        /*
           需求：初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
                假设，游戏人物不会死亡，最少1点血
                问：最终游戏人物血量是多少？

           要考虑的情况：键盘录入必须大于0，否则需要重新输入

        */
        int maxBlood = 200;
        int damage = 0;
        int skill = 0;
        Scanner sc = new Scanner(System.in);
        damage = sc.nextInt();
        skill = sc.nextInt();
        while (damage <= 0 || skill <= 0) {
            System.out.println("输入的数值必须大于0，请重新输入：");
            damage = sc.nextInt();
            skill = sc.nextInt();
        }
        maxBlood -= damage;
        if(maxBlood <= 0){
            maxBlood = 1;
        }
        System.out.println("最终游戏人物血量是：" + maxBlood);
        maxBlood += skill;
        if(maxBlood > 200)
            maxBlood = 200;
        System.out.println("技能恢复后，游戏人物血量是：" + maxBlood);
    }
}
