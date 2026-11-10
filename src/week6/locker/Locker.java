package week6.locker;

// ============================================================
// week6.locker —— 快递柜（同样是上锁的：字段全 private）
// 这包重点练两件事：① 状态方法（存/取要判空柜）② 字符串比较用 equals
// ============================================================
public class Locker {

    private int boxNo;          // 格口号，合法范围 1 ~ 100
    private boolean occupied;   // 柜子里有没有东西
    private String code;
    // 取件码，空柜时是 null

    public Locker(int boxNo) {
        if (boxNo < 1 || boxNo > 100) {
            this.boxNo = 1;
            System.out.println("格口号不合法，已默认 1 号柜");
        }else {
            this.boxNo = boxNo;
        }
        // 格口号不在 1~100：打印 "格口号不合法，已默认 1 号柜"，并把 boxNo 设成 1
        // 合法就直接用传进来的
        // TODO
    }

    // 题目1：读格口号
    public int getBoxNo() {
        return boxNo;               // TODO
    }

    // 题目2：读柜子有没有东西
    public boolean isOccupied() {
        return occupied;           // TODO
    }

    // 题目3：存件。参数 c 是取件码。
    //        柜子已经占用了 → 打印 "这个柜子已经有人用了"，返回 false
    //        空柜 → code = c; occupied = true; 返回 true
    public boolean store(String c) {
        if (occupied) {
            System.out.println("柜子有人使用");
            return false;
        } else {
            code = c;
            occupied = true;
        }
        return true; // TODO
    }

    // 题目4：取件。参数 c 是用户输入的取件码。
    //        空柜 → 打印 "柜子是空的"，返回 false
    //        码不对 → 打印 "取件码错误"，返回 false
    //        码对 → code = null; occupied = false; 返回 true
    //        注意：比较字符串必须用 .equals()，不能写 ==
    //        还要注意：code 可能是 null，null.equals(...) 会崩，想想谁该放在左边
    public boolean pickUp(String c) {
        if (!occupied) {
            System.out.println("柜子是空的");
            return false;
        } else if (!c.equals(code)) {
            System.out.println("取件码错误");
            return false;
        } else {
            code = null;
            occupied = false;
            return true;
        }// TODO
    }

    // 题目5：打印一行，两种格式二选一：
    //        空柜  → 格口:3 状态:空闲
    //        有件  → 格口:3 状态:占用 取件码:8888
    public void printInfo() {
        if (occupied) {
            System.out.println("格口:" + boxNo + " 状态:占用 取件码:" + code);
        } else {
            System.out.println("格口:" + boxNo + " 状态:空闲");
        }
    }

}
