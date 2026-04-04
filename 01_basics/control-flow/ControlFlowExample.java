/**
 * 制御構文の基本
 *
 * - if / else if / else
 * - switch式（Java 14+）
 * - for / 拡張for / while
 * - break / continue
 */
public class ControlFlowExample {
    public static void main(String[] args) {

        // === if-else ===
        int score = 75;
        String grade;

        if (score >= 90) {
            grade = "A";
        } else if (score >= 70) {
            grade = "B";
        } else {
            grade = "C";
        }
        System.out.println("成績: " + grade);

        // === switch式（Java 14+） ===
        String day = "MONDAY";
        String type = switch (day) {
            case "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY" -> "平日";
            case "SATURDAY", "SUNDAY" -> "休日";
            default -> "不明";
        };
        System.out.println(day + " は " + type);

        // === for文 ===
        System.out.println("--- for文 ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("カウント: " + i);
        }

        // === 拡張for文 ===
        System.out.println("--- 拡張for文 ---");
        String[] fruits = {"りんご", "みかん", "ぶどう"};
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // === while + break / continue ===
        System.out.println("--- while + continue ---");
        int num = 0;
        while (num < 10) {
            num++;
            if (num % 2 == 0) {
                continue; // 偶数はスキップ
            }
            if (num > 7) {
                break; // 7を超えたら終了
            }
            System.out.println("奇数: " + num);
        }
    }
}
