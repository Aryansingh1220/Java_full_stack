package inheritance_2;

public class Triangle extends Shape {
    int base;
    int height;

    Triangle(int base, int height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    void display() {
        System.out.println("Area of " + type + " = " + (0.5 * base * height));
    }
}
