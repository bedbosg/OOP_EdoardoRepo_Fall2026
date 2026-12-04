package example11.examples;

import java.util.function.Supplier;

class Point {
    int x = 0;
    int y = 0;
}

class PointUser {
    void execute(Supplier<Point> supplier) {
        Point point = supplier.get();
        point.x = 50;
        point.y = 30;
    }
}

public class SideEffectExample {
    public static void main(String[] args) {
        final Point point = new Point();
        point.x = 20;
        point.y = 10;

        new PointUser().execute(() -> point);

        // prints 50 30
        System.out.println(point.x + " " + point.y);
    }
}
