/**
 * カプセル化とアクセス修飾子
 *
 * - private フィールド + getter/setter
 * - バリデーション付きsetter
 * - 不変オブジェクト（Immutable）の考え方
 */
public class EncapsulationExample {
    public static void main(String[] args) {

        // setter でバリデーション
        BankAccount account = new BankAccount("A-001", 10000);
        account.deposit(5000);
        account.withdraw(3000);
        System.out.println("残高: " + account.getBalance() + "円");

        // 不正な操作はブロックされる
        account.withdraw(50000); // 残高不足でエラーメッセージ
        account.deposit(-100);   // 負の金額でエラーメッセージ

        // 不変オブジェクト
        ImmutableUser user = new ImmutableUser("中嶋", "aoi@example.com");
        System.out.println(user.getName() + " / " + user.getEmail());
        // user.name = "別名"; // コンパイルエラー：finalフィールドは変更不可
    }
}

class BankAccount {
    private String accountId;
    private int balance;

    BankAccount(String accountId, int initialBalance) {
        this.accountId = accountId;
        this.balance = initialBalance;
    }

    // getter のみ公開（accountIdは変更不可）
    String getAccountId() { return accountId; }
    int getBalance() { return balance; }

    /** バリデーション付きの入金 */
    void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("エラー: 入金額は正の数を指定してください");
            return;
        }
        balance += amount;
        System.out.println(amount + "円を入金 → 残高: " + balance + "円");
    }

    /** バリデーション付きの出金 */
    void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("エラー: 出金額は正の数を指定してください");
            return;
        }
        if (amount > balance) {
            System.out.println("エラー: 残高不足（残高: " + balance + "円）");
            return;
        }
        balance -= amount;
        System.out.println(amount + "円を出金 → 残高: " + balance + "円");
    }
}

/** 不変オブジェクト：生成後に状態を変更できない */
final class ImmutableUser {
    private final String name;
    private final String email;

    ImmutableUser(String name, String email) {
        this.name = name;
        this.email = email;
    }

    String getName() { return name; }
    String getEmail() { return email; }
}
