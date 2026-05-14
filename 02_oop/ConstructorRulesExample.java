/**
 * コンストラクタのルール詳細
 *
 * - コンストラクタの条件（クラス名と同名、戻り値なし）
 * - 引数付きコンストラクタと制約
 * - this() による同クラス内の別コンストラクタ呼び出し
 * - デフォルトコンストラクタの自動生成ルール
 */
public class ConstructorRulesExample {
    public static void main(String[] args) {

        // 引数ありコンストラクタが定義されている場合
        // → 引数なしの new Hero() はエラーになる（デフォルトコンストラクタが消える）
        Hero hero1 = new Hero("勇者アオイ");
        hero1.showStatus();

        // this() で別コンストラクタを呼び出してデフォルト値を設定
        Hero hero2 = new Hero();
        hero2.showStatus();

        // 複数引数のコンストラクタ
        Hero hero3 = new Hero("闇の勇者", 200);
        hero3.showStatus();
    }
}

class Hero {
    private String name;
    private int hp;

    /**
     * コンストラクタの条件：
     * 1. クラス名と同名
     * 2. 戻り値の型を書かない（void も書かない）
     */

    // 引数付きコンストラクタ（名前のみ）
    public Hero(String name) {
        this.hp = 100;      // デフォルトHP
        this.name = name;
    }

    // 引数付きコンストラクタ（名前とHP）
    public Hero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    /**
     * 引数なしコンストラクタ
     * this("ダミー") で同クラス内の別コンストラクタを呼び出す
     *
     * NG例: this.Hero("ダミー") → コンパイルエラー
     * OK例: this("ダミー")      → 同クラスのコンストラクタを呼び出せる
     */
    public Hero() {
        this("ダミー勇者"); // Hero(String name) を呼び出す
    }

    public void showStatus() {
        System.out.println("名前: " + name + ", HP: " + hp);
    }
}

/**
 * デフォルトコンストラクタの自動生成ルール
 *
 * - クラス内にコンストラクタが1つもない場合
 *   → JVMが「引数なし・処理なし」のコンストラクタを自動生成
 *   → new クラス名() でインスタンス化できる
 *
 * - コンストラクタを1つでも定義した場合
 *   → デフォルトコンストラクタは自動生成されない
 *   → 引数なしのインスタンス化が必要なら明示的に定義する
 */
class Slime {
    // コンストラクタなし → デフォルトコンストラクタが自動生成される
    String name = "スライム";
    int hp = 10;
}
