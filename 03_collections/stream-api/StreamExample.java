import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Stream API の基本
 *
 * - filter / map / sorted / forEach
 * - collect (toList, joining, groupingBy)
 * - reduce
 * - Optional との連携
 */
public class StreamExample {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("田中", "開発部", 400000),
            new Employee("鈴木", "営業部", 350000),
            new Employee("佐藤", "開発部", 450000),
            new Employee("高橋", "人事部", 300000),
            new Employee("中嶋", "開発部", 380000)
        );

        // === filter + map ===
        // 開発部の社員名のみ抽出
        List<String> devNames = employees.stream()
                .filter(e -> e.getDepartment().equals("開発部"))
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println("開発部: " + devNames);

        // === sorted ===
        // 給与の降順でソート
        employees.stream()
                .sorted((a, b) -> b.getSalary() - a.getSalary())
                .forEach(e -> System.out.println(e.getName() + ": " + e.getSalary()));

        // === reduce ===
        // 給与の合計
        int totalSalary = employees.stream()
                .map(Employee::getSalary)
                .reduce(0, Integer::sum);
        System.out.println("給与合計: " + totalSalary);

        // === collect: groupingBy ===
        // 部署ごとにグループ化
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        byDept.forEach((dept, emps) -> {
            System.out.println(dept + ": " + emps.size() + "名");
        });

        // === collect: joining ===
        String nameList = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        System.out.println("全員: " + nameList);

        // === findFirst + Optional ===
        employees.stream()
                .filter(e -> e.getSalary() >= 400000)
                .findFirst()
                .ifPresentOrElse(
                    e -> System.out.println("40万以上の最初の社員: " + e.getName()),
                    () -> System.out.println("該当者なし")
                );
    }

    static class Employee {
        private String name;
        private String department;
        private int salary;

        Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        String getName() { return name; }
        String getDepartment() { return department; }
        int getSalary() { return salary; }
    }
}
