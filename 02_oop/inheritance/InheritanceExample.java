/**
 * 継承の基本
 *
 * - extends による継承
 * - super によるコンストラクタ呼び出し
 * - メソッドのオーバーライド
 * - protected アクセス修飾子
 */
public class InheritanceExample {
    public static void main(String[] args) {

        Developer dev = new Developer("中嶋", "開発部", 400000, "Java");
        Manager mgr = new Manager("佐藤", "営業部", 500000, 10);

        dev.showInfo();
        dev.code();

        mgr.showInfo();
        mgr.manage();
    }
}

/** 基底クラス */
class Staff {
    protected String name;
    protected String department;
    protected int salary;

    Staff(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void showInfo() {
        System.out.println(name + " / " + department + " / " + salary + "円");
    }
}

/** 開発者（Staffを継承） */
class Developer extends Staff {
    private String language;

    Developer(String name, String department, int salary, String language) {
        super(name, department, salary); // 親のコンストラクタを呼び出し
        this.language = language;
    }

    @Override
    void showInfo() {
        super.showInfo(); // 親のメソッドも実行
        System.out.println("  主要言語: " + language);
    }

    void code() {
        System.out.println(name + "が" + language + "でコーディング中...");
    }
}

/** マネージャー（Staffを継承） */
class Manager extends Staff {
    private int teamSize;

    Manager(String name, String department, int salary, int teamSize) {
        super(name, department, salary);
        this.teamSize = teamSize;
    }

    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("  チーム人数: " + teamSize + "名");
    }

    void manage() {
        System.out.println(name + "が" + teamSize + "名のチームをマネジメント中...");
    }
}
