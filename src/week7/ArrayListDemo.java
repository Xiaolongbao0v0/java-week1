package week7;

import java.util.ArrayList;

/**
 * week7 · 集合入门：ArrayList 最小可运行例子
 *
 * 跑起来看输出，先感受 ArrayList 能干什么，再讲原理。
 */
public class ArrayListDemo {
    public static void main(String[] args) {
        // 建一个能装字符串的集合（尖括号里写"装什么类型"）
        ArrayList<String> names = new ArrayList<>();

        // 加三个
        names.add("小明");
        names.add("小红");
        names.add("小刚");

        System.out.println("集合内容：" + names);
        System.out.println("一共几个：" + names.size());
        System.out.println("第一个是：" + names.get(0));

        // 删掉一个
        names.remove("小红");
        System.out.println("删掉小红后：" + names);
    }
}
