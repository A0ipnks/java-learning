# Map / HashMap

## 学んだこと

- `Map` はキーと値のペアを管理するデータ構造。キーは一意（重複不可）
- `HashMap` は順序を保証しない。順序が必要なら `LinkedHashMap`、ソート順なら `TreeMap`
- `getOrDefault()` でキーが存在しない場合のデフォルト値を指定できる。NullPointerException回避に有効
- `putIfAbsent()` は既にキーが存在する場合は上書きしない

## つまずいたポイント

- `Map.of()` で生成した不変Mapは `null` をキー・値ともに許容しない
- `HashMap` はキーに `null` を1つだけ許容するが、可読性の観点からは避けるべき
