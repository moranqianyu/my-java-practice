package com.xuan.test.looploop;

public class Test8 {
    /*
            %d   十进制整数
            %f      浮点数
            %s    字符串
            %c    字符
            %b    布尔值
         */
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("a%saa%da".formatted(a,b));

        String name = """
                        aouiwhefpuwhefsfwgwegweg""";

        System.out.println("---");
        System.out.println(name);
        System.out.println("---");


        boolean[] arr = new boolean[3];
        System.out.println("-" + arr[0] + "-");
        System.out.println("-" + arr[1] + "-");
        System.out.println("-" + arr[2] + "-");
    }
}
