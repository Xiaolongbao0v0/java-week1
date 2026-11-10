package week6.locker;

// ============================================================
// 测试类：main 里按 9 步走，全对算过关。
// ============================================================
public class LockerTest {

    public static void main(String[] args) {
        Locker a = new Locker(3);
        Locker b = new Locker(300);   // 格口号越界，构造方法里应该自动纠正成 1
        a.printInfo();

        b.printInfo();

        System.out.println(a.store("8888"));
        a.printInfo();

        System.out.println(a.store("6666"));

        System.out.println(a.pickUp("0000"));

        System.out.println(a.pickUp("8888"));
        a.printInfo();

        System.out.println(a.pickUp("8888"));

        System.out.println(a.isOccupied());
        System.out.println(b.isOccupied());

        System.out.println(a.getBoxNo());
        System.out.println(b.getBoxNo());
        // 1. a.printInfo()，期望：格口:3 状态:空闲
        // 2. b.printInfo()，期望格口是 1（说明构造方法把 300 纠正了）
        // 3. 打印 a.store("8888")，期望 true；再 a.printInfo() 期望 状态:占用 取件码:8888
        // 4. 再打印一次 a.store("6666")，期望 false，屏幕出现"这个柜子已经有人用了"
        // 5. 打印 a.pickUp("0000")，期望 false，屏幕出现"取件码错误"，柜子还是占用
        // 6. 打印 a.pickUp("8888")，期望 true；再 a.printInfo() 期望 状态:空闲
        // 7. 打印 a.pickUp("8888")，期望 false，屏幕出现"柜子是空的"
        //      （这一步就是在测 null 那个坑：空柜时 code 是 null）
        // 8. 打印 a.isOccupied() 和 b.isOccupied()，一个 false 一个 false
        // 9. 打印 a.getBoxNo() 和 b.getBoxNo()，期望 3 和 1

        // 思考题：第 7 步如果写成 code.equals(c)，会报什么错？
        // 谁应该放在左边？（回想 pet 那题你是怎么被 null 坑的）
    }
}
