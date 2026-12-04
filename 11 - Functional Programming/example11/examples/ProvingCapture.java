package example11.examples;

public class ProvingCapture {

    interface Eater {
        void eat();
    }

    // With an anonymous class
    static Eater createEater() {
        String[] fruits = {"apple", "orange", "pineapple"};
        int index = 2;
        return new Eater() {
            @Override
            public void eat() {
                System.out.println("Eating " + fruits[index]);
            }
        };
    }

    // With a lambda
    static Eater createEaterWithLambda() {
        String[] fruits = {"apple", "orange", "pineapple"};
        int index = 2;
        return () -> System.out.println("Eating " + fruits[index]);
    }

    public static void main(String[] args) {
        createEater().eat();             // Eating pineapple
        createEaterWithLambda().eat();   // Eating pineapple
    }
}
