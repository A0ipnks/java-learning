import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * List / ArrayList の基本操作
 *
 * - 生成と要素の追加・取得・削除
 * - ソートと検索
 * - List.of() による不変リスト
 * - 拡張for文とイテレータ
 */
public class ListExample {
    public static void main(String[] args) {

        // === ArrayList の基本操作 ===
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("TypeScript");
        languages.add("PHP");

        System.out.println("リスト: " + languages);
        System.out.println("サイズ: " + languages.size());
        System.out.println("先頭: " + languages.get(0));

        // 削除
        languages.remove("PHP");
        System.out.println("PHP削除後: " + languages);

        // 含まれているか
        System.out.println("Java含む: " + languages.contains("Java"));

        // === ソート ===
        Collections.sort(languages);
        System.out.println("ソート後: " + languages);

        // === 不変リスト（Java 9+） ===
        List<String> fixedList = List.of("A", "B", "C");
        System.out.println("不変リスト: " + fixedList);
        // fixedList.add("D"); // UnsupportedOperationException

        // === ループ ===
        System.out.println("--- 拡張for ---");
        for (String lang : languages) {
            System.out.println("  " + lang);
        }

        System.out.println("--- forEach + ラムダ ---");
        languages.forEach(lang -> System.out.println("  " + lang));
    }
}
