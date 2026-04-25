import java.util.HashMap;
import java.util.Map;

/**
 * Map / HashMap の基本操作
 *
 * - put / get / remove / containsKey
 * - ループ（entrySet, keySet, values）
 * - getOrDefault / putIfAbsent
 * - Map.of() による不変Map
 */
public class MapExample {
    public static void main(String[] args) {

        // === 基本操作 ===
        Map<String, Integer> scores = new HashMap<>();
        scores.put("国語", 80);
        scores.put("数学", 95);
        scores.put("英語", 70);

        System.out.println("数学: " + scores.get("数学"));
        System.out.println("サイズ: " + scores.size());
        System.out.println("数学あり: " + scores.containsKey("数学"));

        // 存在しないキー
        System.out.println("理科: " + scores.getOrDefault("理科", 0));

        // 削除
        scores.remove("英語");
        System.out.println("英語削除後: " + scores);

        // putIfAbsent: キーが存在しない場合のみ追加
        scores.putIfAbsent("数学", 100); // 既に存在するので変更されない
        scores.putIfAbsent("理科", 85);  // 追加される
        System.out.println("putIfAbsent後: " + scores);

        // === ループ ===
        System.out.println("--- entrySet ---");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + "点");
        }

        System.out.println("--- forEach + ラムダ ---");
        scores.forEach((subject, score) ->
            System.out.println(subject + ": " + score + "点")
        );

        // === 不変Map（Java 9+） ===
        Map<String, String> config = Map.of(
            "host", "localhost",
            "port", "8080"
        );
        System.out.println("不変Map: " + config);
    }
}
