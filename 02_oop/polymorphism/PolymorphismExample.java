/**
 * ポリモーフィズムの基本
 *
 * - 親クラス型の変数でサブクラスのインスタンスを扱う
 * - 実行時に実際の型のメソッドが呼ばれる（動的ディスパッチ）
 * - instanceof による型チェック
 */
public class PolymorphismExample {
    public static void main(String[] args) {

        // 親クラス型の配列にサブクラスのインスタンスを格納
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Circle(3.0)
        };

        // ポリモーフィズム：同じメソッド呼び出しで異なる振る舞い
        for (Shape shape : shapes) {
            shape.printArea();
        }

        // instanceof による型チェック（Java 16+ パターンマッチング）
        Shape s = new Circle(10.0);
        if (s instanceof Circle c) {
            System.out.println("半径: " + c.getRadius());
        }
    }
}

abstract class Shape {
    abstract double area();

    void printArea() {
        System.out.println(getClass().getSimpleName() + "の面積: " + area());
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    double getRadius() { return radius; }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}
