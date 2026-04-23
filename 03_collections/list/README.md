# List / ArrayList

## 学んだこと

- `ArrayList` は可変長の配列。内部的には配列で、要素数が増えると自動的にリサイズされる
- 変数の型は `List<T>`（インターフェース）で宣言し、実装クラスで `new ArrayList<>()` とするのが基本（プログラミングのベストプラクティス: インターフェースに依存する）
- `List.of()` は不変リストを生成する。追加・削除しようとすると `UnsupportedOperationException`
- `forEach` + ラムダ式で簡潔にループが書ける

## つまずいたポイント

- `remove(int index)` と `remove(Object o)` のオーバーロードに注意。`Integer` のリストで `remove(1)` はインデックス指定になる
- 拡張for文の中で `list.remove()` すると `ConcurrentModificationException`。削除が必要な場合は `Iterator` か `removeIf()` を使う
