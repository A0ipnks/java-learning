/**
 * インターフェースと抽象クラス
 *
 * - interface の定義と実装
 * - default メソッド
 * - 複数インターフェースの実装
 * - 抽象クラスとの使い分け
 */
public class InterfaceExample {
    public static void main(String[] args) {

        // インターフェース型で受け取る
        Printable doc = new Report("月次レポート", 15);
        doc.print();
        doc.printHeader(); // defaultメソッド

        // 複数インターフェースを実装したクラス
        ExportableReport report = new ExportableReport("売上分析", 30);
        report.print();
        report.export("PDF");
    }
}

/** 印刷可能であることを表すインターフェース */
interface Printable {
    void print(); // 抽象メソッド

    /** defaultメソッド（デフォルト実装を持てる） */
    default void printHeader() {
        System.out.println("=== ドキュメント出力 ===");
    }
}

/** エクスポート可能であることを表すインターフェース */
interface Exportable {
    void export(String format);
}

/** 抽象クラス：共通のフィールドと処理を持てる */
abstract class Document {
    protected String title;
    protected int pages;

    Document(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    abstract String summary(); // サブクラスで実装を強制
}

/** Printable を実装 */
class Report extends Document implements Printable {
    Report(String title, int pages) {
        super(title, pages);
    }

    @Override
    public void print() {
        System.out.println("印刷: " + title + " (" + pages + "ページ)");
    }

    @Override
    String summary() {
        return title + " - " + pages + "ページの報告書";
    }
}

/** Printable + Exportable の両方を実装 */
class ExportableReport extends Document implements Printable, Exportable {
    ExportableReport(String title, int pages) {
        super(title, pages);
    }

    @Override
    public void print() {
        System.out.println("印刷: " + title + " (" + pages + "ページ)");
    }

    @Override
    public void export(String format) {
        System.out.println(title + "を" + format + "形式でエクスポート");
    }

    @Override
    String summary() {
        return title + " - エクスポート可能な報告書";
    }
}
