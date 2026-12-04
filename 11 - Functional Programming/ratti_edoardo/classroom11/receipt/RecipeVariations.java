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
        private final String name;
        private final double quantity;
        private final String unit;

        Ingredient(String name, double quantity, String unit) {
            this.name = name;
            this.quantity = quantity;
            this.unit = unit;
        }

        Ingredient scaleQuantity(double factor) {
            return new Ingredient(name,quantity * factor, unit);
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
        private final String name;
        private final int numPersons;
        private final List<Ingredient> ingredients;

        Recipe(String name, int numPersons, List<Ingredient> ingredients) {
            this.name = name;
            this.numPersons = numPersons;
            this.ingredients = ingredients;
        }

        Recipe rescaleFor(int guests) {
            double factor = (double) guests / numPersons;
            //numPersons = guests;
            final List<Ingredient> scaledIngredients = ingredients.stream()
                    .map(ingredient -> ingredient.scaleQuantity(factor))
                    .toList();
            return new Recipe(name, guests, scaledIngredients);
        }

        Recipe scaleIngredient(String ingredientName, double factor) {
            List<Ingredient> scaledIngredients = ingredients.stream()
                    .map(ingredient -> ingredient.getName().equals(ingredientName)
                            ? ingredient.scaleQuantity(factor)
                            : ingredient)
                    .toList();
            return new Recipe(name, numPersons, scaledIngredients);
        }

        Recipe addIngredient(Ingredient ingredient) {

            final List<Ingredient> copy = new ArrayList<>(ingredients);
            copy.add(ingredient);

            return new Recipe(getName(), this.getNumPersons(), copy);
        }

        Recipe removeIngredient(String ingredientName) {
            List<Ingredient> removedIngredients = ingredients.stream()
                    .filter(ingredient -> !ingredient.getName().equals(ingredientName))
                    .toList();
            return new Recipe(name, numPersons, removedIngredients);
            //scaledIngredients.removeIf(ingredient -> ingredient.getName().equals(ingredientName));
        }

        Recipe replaceIngredients(Map<String, UnaryOperator<Ingredient>> swaps) {
            List<Ingredient> replacedIngredients = ingredients.stream()
                    .map(ingredient -> swaps.containsKey(ingredient.getName())
                            ? swaps.get(ingredient.getName()).apply(ingredient)
                            : ingredient)
                    .toList();
            return new Recipe(name, numPersons, replacedIngredients);
        }

        Recipe rename(String name) {
            return new Recipe(name, numPersons, ingredients);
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
        Recipe dinnerFor2 = dinner.rescaleFor(2);
        System.out.println("\nDinner for two:\n" + dinnerFor2);
        System.out.println("Original recipe:\n" + recipe);

         //Create light variation
         Recipe light = new Recipe(recipe.getName(), recipe.getNumPersons(), recipe.getIngredients())
                 .rename("Mushroom risotto light")
                 .scaleIngredient("Mushrooms", 0.7)
                 .removeIngredient("Butter");
         System.out.println("\nLight version:\n" + light);

         System.out.println("\nOriginal recipe again:\n" + recipe);

         //Vegan alternative
         Map<String, UnaryOperator<Ingredient>> veganSwaps = Map.of(
                 "Butter", butter -> new Ingredient("Olive oil", butter.getQuantity() * 0.75, "ml"),
                 "Broth", broth -> new Ingredient("Vegetable Broth", broth.getQuantity(), broth.getUnit()),
                 "Parmesan", parmesan -> new Ingredient("Yeast flakes", parmesan.getQuantity() * 0.25, "g"));

         Recipe vegan = new Recipe(recipe.getName(), recipe.getNumPersons(), recipe.getIngredients())
                 .rename("Mushroom risotto vegan")
                 .replaceIngredients(veganSwaps)
                .addIngredient(new Ingredient("Parsley", 10, "g"))
                .rescaleFor(1);

         System.out.println("\nVegan recipe for 1 person:\n" + vegan);
         System.out.println("\nDinner for two again:\n" + dinner);
         System.out.println("\nLight version:\n" + light);
         System.out.println("\nOriginal recipe again:\n" + recipe);
    }
}
