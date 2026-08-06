package com.xuan.test.ifdemo;

import java.util.Scanner;

public class IfDemo2 {
    public static void main(String[] args) {
        /*
                需求：初始最大生命200，受到X点伤害，技能恢复Y点血，X和Y由键盘录入而来
                假设，游戏人物不会死亡，最少1点血
                问：最终游戏人物血量是多少？
        */
        Scanner sc = new Scanner(System.in);
        double hp = 200;
        System.out.println("请输入伤害：");
        double damage = sc.nextDouble();
        hp = hp - damage;
        if(hp < 0){
            hp=1;
        }
        System.out.println("剩余血量：" + hp);
        System.out.println("请输入技能恢复：");
        double skill = sc.nextDouble();
        hp += skill;
        if(hp > 200){
            hp = 200;
        }
        System.out.println("技能恢复后，游戏人物血量是：" + hp);
    }
}
