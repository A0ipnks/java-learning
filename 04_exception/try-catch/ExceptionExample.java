/**
 * 例外処理の基本
 *
 * - try-catch-finally
 * - 検査例外と非検査例外
 * - カスタム例外
 * - try-with-resources
 */
public class ExceptionExample {
    public static void main(String[] args) {

        // === 基本的な try-catch ===
        try {
            int result = divide(10, 0);
            System.out.println("結果: " + result);
        } catch (ArithmeticException e) {
            System.out.println("エラー: " + e.getMessage());
        } finally {
            System.out.println("finally は常に実行される");
        }

        // === 複数の例外をキャッチ ===
        try {
            String[] arr = {"100", "abc", "200"};
            int value = Integer.parseInt(arr[1]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("変換/配列エラー: " + e.getMessage());
        }

        // === カスタム例外 ===
        try {
            validateAge(-5);
        } catch (InvalidAgeException e) {
            System.out.println("バリデーションエラー: " + e.getMessage());
        }

        // === 例外の伝播 ===
        try {
            processData();
        } catch (Exception e) {
            System.out.println("processDataで例外: " + e.getMessage());
        }
    }

    static int divide(int a, int b) {
        return a / b; // b=0 で ArithmeticException
    }

    /** カスタム例外をスローするメソッド */
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("年齢は0以上である必要があります: " + age);
        }
        System.out.println("年齢: " + age + " → OK");
    }

    /** 例外が呼び出し元に伝播する例 */
    static void processData() throws Exception {
        throw new Exception("データ処理中にエラーが発生しました");
    }
}

/** カスタム検査例外 */
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
