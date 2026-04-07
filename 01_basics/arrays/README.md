# 配列

## 学んだこと

- 配列は固定長。宣言時にサイズが決まり、後から変更できない。可変長が必要なら `ArrayList` を使う
- `Arrays` クラスのユーティリティメソッド（`sort`, `binarySearch`, `copyOf`, `equals`, `toString`）が便利
- `binarySearch` はソート済み配列に対してのみ正しく動作する

## つまずいたポイント

- 配列の比較に `==` を使うと参照の比較になってしまう。内容の比較は `Arrays.equals()` を使う
- `ArrayIndexOutOfBoundsException` は実行時エラー。コンパイル時には検出されない
