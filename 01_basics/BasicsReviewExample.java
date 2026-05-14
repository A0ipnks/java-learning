/**
 * 代入・オーバーロード・プリミティブ型と参照型
 *
 * - 代入演算子の評価順序
 * - オーバーロードの条件と制限
 * - 値渡し（プリミティブ型）と参照渡し（参照型）の違い
 */
public class BasicsReviewExample {
    public static void main(String[] args) {

        // ============================================
        // 1. 代入演算子：右辺を評価してから代入される
        // ============================================
        int x = 5;
        x = x + 3; // 右辺 (x + 3) = 8 を評価してから x に代入
        System.out.println("x = " + x); // 8

        // ============================================
        // 2. オーバーロード
        // ============================================
        // 型が異なる → OK
        System.out.println(add(1, 2));         // int版
        System.out.println(add(1.0, 2.0));     // double版

        // 引数の順序が異なる（型の組み合わせが違う）→ OK
        System.out.println(describe("Java", 30));  // String, int版
        System.out.println(describe(30, "Java"));  // int, String版

        // 引数の数が異なる → OK
        System.out.println(add(1, 2, 3));

        // ============================================
        // 3. 値渡し vs 参照渡し
        // ============================================

        // プリミティブ型：値渡し（呼び出し元に影響しない）
        int num = 10;
        incrementPrimitive(num);
        System.out.println("プリミティブ型（値渡し）: " + num); // 10のまま

        // 参照型：参照渡し（アドレスを渡すため呼び出し元に影響する）
        int[] arr = {1, 2, 3};
        modifyArray(arr);
        System.out.println("参照型（参照渡し）: " + arr[0]); // 100に変わる
    }

    // --- オーバーロード: 型が異なる ---
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    // --- オーバーロード: 引数の数が異なる ---
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // --- オーバーロード: 引数の型の順序が異なる ---
    static String describe(String name, int version) {
        return name + " version " + version;
    }

    static String describe(int version, String name) {
        return "version " + version + " of " + name;
    }

    // --- 値渡し: プリミティブ型はコピーが渡される ---
    static void incrementPrimitive(int n) {
        n = n + 1; // ローカルのコピーを変更するだけ
    }

    // --- 参照渡し: 配列のアドレスが渡されるため元データが変わる ---
    static void modifyArray(int[] array) {
        array[0] = 100; // 参照先のデータを直接変更
    }
}
