/**
 * メソッドの基本
 *
 * - メソッドの定義と呼び出し
 * - 引数と戻り値
 * - オーバーロード
 * - 可変長引数
 */
public class MethodsExample {
    public static void main(String[] args) {

        // 基本的なメソッド呼び出し
        greet("Java");

        // 戻り値のあるメソッド
        int result = add(10, 20);
        System.out.println("合計: " + result);

        // オーバーロード（引数の型・数が異なる同名メソッド）
        System.out.println(add(1.5, 2.5));       // double版
        System.out.println(add(1, 2, 3));         // 3引数版

        // 可変長引数
        System.out.println("平均: " + average(80, 90, 70, 85));
    }

    /** 挨拶を出力する（戻り値なし） */
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    /** 2つのintを加算して返す */
    static int add(int a, int b) {
        return a + b;
    }

    /** オーバーロード: 2つのdoubleを加算 */
    static double add(double a, double b) {
        return a + b;
    }

    /** オーバーロード: 3つのintを加算 */
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    /** 可変長引数で平均値を計算 */
    static double average(int... scores) {
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return (double) sum / scores.length;
    }
}
