# Stream API

## 学んだこと

- Stream は「データの流れ」を表す。元のコレクションを変更せず、パイプラインで加工する
- 中間操作（`filter`, `map`, `sorted`）は遅延評価。終端操作（`collect`, `forEach`, `reduce`）が呼ばれるまで実行されない
- `Collectors.groupingBy()` は SQL の `GROUP BY` に相当。部署別集計などに便利
- `Optional` と組み合わせると null チェックが不要になる

## よく使うパターン

| やりたいこと | メソッド |
|-----------|--------|
| 条件で絞り込み | `filter()` |
| 値の変換 | `map()` |
| 並び替え | `sorted()` |
| リストに変換 | `collect(Collectors.toList())` |
| カンマ区切り文字列 | `collect(Collectors.joining(", "))` |
| グループ化 | `collect(Collectors.groupingBy())` |
| 合計・集約 | `reduce()` |

## つまずいたポイント

- Stream は1回しか使えない。再利用しようとすると `IllegalStateException`
- `map()` と `flatMap()` の違い: `map` は1対1変換、`flatMap` は1対多変換（ネストされたコレクションを平坦化）
- 並列ストリーム（`parallelStream()`）は順序が保証されない。副作用のある操作には使わない
