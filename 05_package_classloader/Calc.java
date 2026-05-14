// ============================================
// パッケージ化の例
// ファイルパス: calcapp/main/Calc.java
// ============================================
package calcapp.main;

/**
 * パッケージ化とクラスローダーの学習用サンプル
 *
 * パッケージ化の目的：
 * main() の行数増加 → メソッド分割 → クラス分割 → パッケージ化でグループ管理
 *
 * 実行コマンド例（クラスパスを指定してFQCNで実行）:
 *   > javac calcapp/main/Calc.java
 *   > java -cp . calcapp.main.Calc
 *
 * ※ デフォルトパッケージのクラスは import 文で他クラスから呼び出せない
 */
public class Calc {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Calc calc = new Calc();
        System.out.println("足し算: " + calc.add(10, 5));
        System.out.println("引き算: " + calc.subtract(10, 5));
    }
}
