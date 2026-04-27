# 例外処理

## 学んだこと

- 検査例外（`Exception` 系）: コンパイル時にハンドリングを強制される。`throws` 宣言 or `try-catch` が必要
- 非検査例外（`RuntimeException` 系）: コンパイル時にはチェックされない。`NullPointerException`, `ArrayIndexOutOfBoundsException` 等
- `finally` ブロックは例外の有無に関わらず必ず実行される。リソース解放に使う
- `try-with-resources`（Java 7+）で `AutoCloseable` なリソースを自動クローズできる

## 例外の階層

```
Throwable
├── Error            （回復不能。OutOfMemoryError等）
└── Exception
    ├── IOException   （検査例外）
    └── RuntimeException（非検査例外）
        ├── NullPointerException
        ├── IllegalArgumentException
        └── ArithmeticException
```

## つまずいたポイント

- カスタム例外を作るとき、検査例外にするか非検査例外にするかは設計判断。呼び出し側に対処を強制したいなら検査例外、プログラミングミスの類なら非検査例外
- `catch` ブロックの順序に注意。親クラスの例外を先に書くと子クラスの `catch` に到達しなくなる
