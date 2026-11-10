package week6.phone;

// ============================================================
// 测试类：main 里按下面 9 步走一遍，全对就算第 1 步过关。
// 每一步都要求"打印出来看"，别只靠脑补。
// ============================================================
public class PhoneTest {

    public static void main(String[] args) {
        Phone p = new Phone("小米", 60);
        p.printInfo();

        p.charge(10);
        p.printInfo();

        p.charge(100);
        p.printInfo();

        System.out.println(p.use(30));

        System.out.println(p.use(500));

        System.out.println(p.setBattery(50));

        System.out.println(p.setBattery(200));

        System.out.println(p.getBattery());
        p.printInfo();

        


        // 第9步已实验完毕：字段加 private 之前 p.battery = -999 能跑（打印 -999%）；
        // 加 private 之后这行编译报 "battery 在 Phone 中是 private 访问控制"。
        // 实验目的已达成，故不保留这两行代码。

        // 1. 打印一次，期望：品牌:小米 电量:60%
        // 2. charge(10) 后再打印，期望 70%
        // 3. charge(100) 后再打印，期望 100%（不是 170%）
        // 4. 打印 use(30) 的返回值，期望 true，之后电量 70%
        // 5. 打印 use(500) 的返回值，期望 false，之后电量 0%
        // 6. 打印 setBattery(50)，期望 true，之后电量 50%
        // 7. 打印 setBattery(200)，期望 false，且屏幕出现"电量不合法：200"，电量仍是 50%
        // 8. 拿 getBattery() 打印一次，和 printInfo 的结果对得上

        // 9. 故意搞事：直接绕过所有方法，硬改字段
        //    p.battery = -999;
        //    p.printInfo();
        //    先跑一次看结果——这一行现在能改成功，这就是"没锁"的世界。
        //    （做完第 2 步再加回来，它会变红）
    }
}
