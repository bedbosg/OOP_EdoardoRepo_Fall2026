package example11.examples;

import java.util.ArrayList;
import java.util.List;

public class FinalFieldsExample {
    public static void main(String[] args) {
        final List<String> moons = new ArrayList<>();
        moons.add("Io");          // allowed: the object changes
        System.out.println(moons);  // [Io]
        // moons = new ArrayList<>();  // does not compile
    }
}
