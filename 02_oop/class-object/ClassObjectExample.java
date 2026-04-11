/**
 * クラスとオブジェクトの基本
 *
 * - クラスの定義とインスタンス化
 * - フィールドとメソッド
 * - コンストラクタ
 * - thisキーワード
 * - toStringのオーバーライド
 */
public class ClassObjectExample {
    public static void main(String[] args) {

        // インスタンス化
        Employee emp1 = new Employee("田中", "開発部", 350000);
        Employee emp2 = new Employee("鈴木", "営業部", 300000);

        // メソッド呼び出し
        emp1.showInfo();
        emp2.showInfo();

        // 昇給
        emp1.raise(20000);
        System.out.println(emp1.getName() + "の昇給後: " + emp1.getSalary() + "円");
        System.out.println(emp1); // toString
    }
}

class Employee {
    private String name;
    private String department;
    private int salary;

    /** コンストラクタ */
    Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    /** 情報を表示 */
    void showInfo() {
        System.out.println(name + " / " + department + " / " + salary + "円");
    }

    /** 昇給 */
    void raise(int amount) {
        this.salary += amount;
    }

    // --- getter ---
    String getName() { return name; }
    int getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', dept='" + department + "', salary=" + salary + "}";
    }
}
