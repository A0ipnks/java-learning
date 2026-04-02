# 変数とデータ型

## 学んだこと

- プリミティブ型（int, double, boolean, char）は値そのものを保持する
- ラッパークラス（Integer, Double）は `null` を扱える。DBからの取得値など、値がない可能性がある場面で使う
- `var` による型推論はローカル変数でのみ使用可能。フィールドやメソッド引数には使えない
- `final` で宣言した変数は再代入不可。定数名は `UPPER_SNAKE_CASE` が慣例

## つまずいたポイント

- `int` → `double` は自動変換されるが、`double` → `int` は明示的キャストが必要（情報が失われるため）
- `Integer` と `int` のオートボクシングは便利だが、`null` の `Integer` を `int` にアンボクシングすると `NullPointerException` になる
