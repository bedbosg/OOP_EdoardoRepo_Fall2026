package classroom11.receipt;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RecipeVariations {
    private static class Ingredient {
        private String name;
        private double quantity;
        private String unit;

        Ingredient(String name, double quantity, String unit) {
            this.name = name;
            this.quantity = quantity;
            this.unit = unit;
        }

        void scaleQuantity(double factor) {
            quantity = quantity * factor;
        }

        String getName() {
            return name;
        }

        public double getQuantity() {
            return quantity;
        }

        public String getUnit() {
            return unit;
        }

        @Override
        public String toString() {
            return String.format(Locale.ROOT, "%-15s %5.1f %s", name, quantity, unit);
        }
    }

    private static class Recipe {
        private String name;
        private int numPersons;
        private List<Ingredient> ingredients;

        Recipe(String name, int numPersons, List<Ingredient> ingredients) {
            this.name = name;
            this.numPersons = numPersons;
            this.ingredients = ingredients;
        }

        void rescaleFor(int guests) {
            double factor = (double) guests / numPersons;
            numPersons = guests;
            ingredients.forEach(ingredient -> ingredient.scaleQuantity(factor));
        }

        void scaleIngredient(String ingredientName, double factor) {
            ingredients.stream()
                    .filter(ingredient -> ingredient.getName().equals(ingredientName))
                    .forEach(ingredient -> ingredient.scaleQuantity(factor));
        }

        void addIngredient(Ingredient ingredient) {
            ingredients.add(ingredient);
        }

        void removeIngredient(String ingredientName) {
            ingredients.removeIf(ingredient -> ingredient.getName().equals(ingredientName));
        }

        void replaceIngredients(Map<String, UnaryOperator<Ingredient>> swaps) {
            IntStream.range(0, ingredients.size())
                    .filter(i -> swaps.containsKey(ingredients.get(i).getName()))
                    .forEach(i -> {
                        Ingredient ingredient = ingredients.get(i);
                        ingredients.set(i, swaps.get(ingredient.getName()).apply(ingredient));
                    });
        }

        void rename(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }

        int getNumPersons() {
            return numPersons;
        }

        List<Ingredient> getIngredients() {
            return ingredients;
        }

        @Override
        public String toString() {
            return name + " (" + numPersons + " persons)" + ingredients.stream()
                    .map(ingredient -> "\n  " + ingredient)
                    .collect(Collectors.joining());
        }
    }

    public static void main(String[] args) {
        Recipe recipe = new Recipe("Mushrooms risotto", 4, new ArrayList<>(List.of(
                new Ingredient("Rice", 320, "g"),
                new Ingredient("Mushrooms", 400, "g"),
                new Ingredient("Broth", 1200, "ml"),
                new Ingredient("Parmesan", 80, "g"),
                new Ingredient("Butter", 40, "g"))));

        System.out.println("Original recipe:\n" + recipe);

        // Adapt recipe for 2 guests
        Recipe dinner = new Recipe(recipe.getName(), recipe.getNumPersons(), recipe.getIngredients());
        dinner.rescaleFor(2);
        System.out.println("\nDinner for two:\n" + dinner);
        System.out.println("Original recipe:\n" + recipe);

        // Create light variation
        // Recipe light = new Recipe(recipe.getName(), recipe.getNumPersons(), recipe.getIngredients());
        // light.rename("Mushroom risotto light");
        // light.scaleIngredient("Mushrooms", 0.7);
        // light.removeIngredient("Butter");
        // System.out.println("\nLight version:\n" + light);

        // System.out.println("\nOriginal recipe again:\n" + recipe);

        // Vegan alternative
        // Map<String, UnaryOperator<Ingredient>> veganSwaps = Map.of(
        //         "Butter", butter -> new Ingredient("Olive oil", butter.getQuantity() * 0.75, "ml"),
        //         "Broth", broth -> new Ingredient("Vegetable Broth", broth.getQuantity(), broth.getUnit()),
        //         "Parmesan", parmesan -> new Ingredient("Yeast flakes", parmesan.getQuantity() * 0.25, "g"));
        //
        // Recipe vegan = new Recipe(recipe.getName(), recipe.getNumPersons(), recipe.getIngredients());
        // vegan.rename("Mushroom risotto vegan");
        // vegan.replaceIngredients(veganSwaps);
        // vegan.addIngredient(new Ingredient("Parsley", 10, "g"));
        // vegan.rescaleFor(1);
        //
        // System.out.println("\nVegan recipe for 1 person:\n" + vegan);
        // System.out.println("\nDinner for two again:\n" + dinner);
        // System.out.println("\nLight version:\n" + light);
        // System.out.println("\nOriginal recipe again:\n" + recipe);
    }
}
