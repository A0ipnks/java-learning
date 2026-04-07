import java.util.Arrays;

/**
 * 配列の基本操作
 *
 * - 宣言・初期化
 * - 要素のアクセスと更新
 * - Arrays ユーティリティ
 * - 多次元配列
 */
public class ArraysExample {
    public static void main(String[] args) {

        // === 宣言と初期化 ===
        int[] numbers = {10, 30, 20, 50, 40};
        String[] names = new String[3];
        names[0] = "田中";
        names[1] = "鈴木";
        names[2] = "佐藤";

        // === 要素へのアクセス ===
        System.out.println("先頭: " + numbers[0]);
        System.out.println("長さ: " + numbers.length);

        // === ループでの走査 ===
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();

        // === Arrays ユーティリティ ===
        // ソート
        Arrays.sort(numbers);
        System.out.println("ソート後: " + Arrays.toString(numbers));

        // 検索（ソート済み配列に対して二分探索）
        int index = Arrays.binarySearch(numbers, 30);
        System.out.println("30のインデックス: " + index);

        // コピー
        int[] copied = Arrays.copyOf(numbers, 3);
        System.out.println("先頭3要素コピー: " + Arrays.toString(copied));

        // 比較
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("配列の比較: " + Arrays.equals(a, b)); // true

        // === 多次元配列 ===
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("matrix[1][2] = " + matrix[1][2]); // 6
    }
}
