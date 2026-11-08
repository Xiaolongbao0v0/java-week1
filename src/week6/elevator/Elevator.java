package week6.elevator;

// ============================================================
// week6.elevator —— 电梯（这包一开始就上锁，字段全是 private）
// 因为外部碰不到字段，所以你写的每个方法都是"唯一的门"。
// ============================================================
public class Elevator {
    private int floor;      // 当前楼层，只能是 1 ~ 18
    private boolean open;   // 门是否开着

    public Elevator() {
        this.floor = 1;     // 新电梯停在一楼，门关着
        this.open = false;
    }

    // 题目1：读当前楼层
    public int getFloor() {
        return floor;           // TODO
    }

    // 题目2：读门的状态，返回 boolean
    public boolean isOpen() {
        return open;       // TODO
    }

    // 题目3：去某一层。要按顺序判断三件事：
    //        ① target 不在 1~18 → 打印 "楼层不存在：" + target，返回 false，楼层不变
    //        ② 门还开着 → 打印 "请先关门"，返回 false，楼层不变
    //        ③ 都没问题 → floor = target，返回 true
    public boolean goTo(int target) {
        if (target > 18 || target < 1) {
            System.out.println("楼层不存在：" + target);
            return false;
        } else if (open != false) {
            System.out.println("请先关门");
            return false;
        } else {
            floor = target;
        }
        return true;        // TODO
    }

    // 题目4：开门。已经开着就不要再变（保持开着即可）
    public void openDoor() {
        if (open == true) {

        } else {
            open = true;
        }
        // TODO
    }

    // 题目5：关门
    public void closeDoor() {
        if (open == true) {
            open = false;
        } else {

        }
        // TODO
    }

    //              if (open) { state = "开"; } else { state = "关"; }
    //              然后 printf("当前楼层:%d 门:%s\n", floor, sta
    // 题目6：打印一行，格式：当前楼层:5 门:关
    //        提示：printf 里不能用 ? : 你还没学，所以先在方法里准备好一个字符串：
    //              String state;te);
    public void printInfo() {
        String state;
        if (open) {
            state = "开";
        } else {
            state = "关";
        }
        System.out.printf("当前楼层:%d 门:%s\n", floor, state);
    }
}
