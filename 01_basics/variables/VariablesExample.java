/**
 * 変数とデータ型の基本
 *
 * - プリミティブ型とラッパークラスの違い
 * - 型推論 (var) の使い方
 * - 定数 (final) の宣言
 */
public class VariablesExample {
    public static void main(String[] args) {

        // プリミティブ型
        int age = 28;
        double height = 172.5;
        boolean isActive = true;
        char initial = 'A';

        // ラッパークラス（null を扱える）
        Integer nullableAge = null;
        System.out.println("nullableAge: " + nullableAge);

        // 型推論（Java 10+）
        var message = "Hello, Java!";
        var count = 100;

        // 定数
        final double TAX_RATE = 0.10;

        // 文字列の結合
        String greeting = "年齢: " + age + ", 身長: " + height;
        System.out.println(greeting);

        // 型変換（キャスト）
        int truncated = (int) height; // 172（小数点切り捨て）
        double promoted = age;        // 28.0（自動拡張）

        System.out.println("切り捨て: " + truncated);
        System.out.println("拡張: " + promoted);
        System.out.println("税率: " + TAX_RATE);
    }
}
