package week6.phone;

// ============================================================
// week6.phone  —— 第 1 步：先故意不上锁
// 先把下面 5 个方法写完、跑通，再回来做第 2 步"上锁"。
// ============================================================
public class Phone {

    String brand;   // 品牌
    int battery;    // 电量百分比，正常范围 0 ~ 100（第 2 步会把它锁起来）

    public Phone(String brand, int battery) {
        this.brand = brand;
        this.battery = battery;
    }

    // 题目1：读电量。没有参数，返回 int。
    public int getBattery() {
        return 0;               // TODO 改成返回真实电量
    }

    // 题目2：设电量。参数 b 只有落在 0~100 才真的写进去；
    //        越界就打印 "电量不合法：" + b，并保持原来电量不变。
    //        返回 boolean：写成功 true，被拦下 false。
    public boolean setBattery(int b) {
        return false;           // TODO
    }

    // 题目3：充电。每充 1 分钟涨 1%，但最多涨到 100，不能超。
    //        例如电量 95 充 10 分钟 → 结果 100，不是 105。
    public void charge(int minutes) {
        // TODO
    }

    // 题目4：耗电。每用 1 分钟掉 1%，电不够就掉到 0 为止并返回 false；
    //        电够用返回 true。
    public boolean use(int minutes) {
        return false;           // TODO
    }

    // 题目5：打印一行，格式：品牌:小米 电量:60%
    //        要求用 printf，不要用 + 拼接。
    public void printInfo() {
        // TODO
    }
}
