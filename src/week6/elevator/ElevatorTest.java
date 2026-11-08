package week6.elevator;

// ============================================================
// 测试类：main 里按 8 步走，全对算过关。
// ============================================================
public class ElevatorTest {

    public static void main(String[] args) {
        Elevator e = new Elevator();
        e.printInfo();

        System.out.println(e.goTo(5));e.printInfo();

        System.out.println(e.goTo(30));e.printInfo();

        System.out.println(e.goTo(0));e.printInfo();

        e.openDoor();e.printInfo();

        e.goTo(8);
        e.printInfo();

        e.closeDoor();e.goTo(8);e.printInfo();

        System.out.println(e.getFloor());
        System.out.println(e.isOpen());
        e.printInfo();
        // 1. printInfo()，期望：当前楼层:1 门:关
        // 2. goTo(5) 并打印返回值，期望 true；再 printInfo() 期望 5 楼
        // 3. goTo(30) 并打印返回值，期望 false，屏幕出现"楼层不存在：30"，楼层仍是 5
        // 4. goTo(0) 并打印返回值，期望 false（0 层不存在）
        // 5. openDoor() 后 printInfo()，期望 门:开
        // 6. 门开着的时候 goTo(8)，期望 false，屏幕出现"请先关门"，楼层仍是 5
        // 7. closeDoor() 后再 goTo(8)，期望 true，printInfo() 期望 8 楼 门:关
        // 8. 打印 getFloor() 和 isOpen()，和 printInfo() 的结果对得上

        // 思考题（不用写代码，想清楚就行）：
        // 如果 floor 不加 private，外面写 e.floor = 99; 会怎样？
        // 你 goTo 里那三行判断，还管得住吗？
    }
}
