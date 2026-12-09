import java.util.Scanner;
import java.util.ArrayList;

/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    private static RecipeBook book;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        book = new RecipeBook();
        scanner = new Scanner(System.in);
        createSampleData();
    
        int choice = -1;
    
        while (choice != 0) {
            showMenu();
    
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                choice = -1;
            }
    
            scanner.nextLine();
    
            switch (choice) {
                case 1:
                    System.out.println(book);
                    break;
                case 2:
                    book.listAll();
                    break;
                case 3:
                    listByTypeMenu();
                    break;
                case 4:
                    searchMenu();
                    break;
                case 5:
                    printRecipeMenu();
                    break;
                case 6:
                    rateRecipeMenu();
                    break;
                case 7:
                    printResults(book.getTopRated());
                    break;
                case 8:
                    scaleRecipeMenu();
                    break;
                case 9:
                    addRecipeMenu();
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid option (0-9)");
            }
        }
    }
    
    private static void showMenu() {
        System.out.println("");
        System.out.println("----------------------------");
        System.out.println("1. Print book details");
        System.out.println("2. List all recipes");
        System.out.println("3. List by type");
        System.out.println("4. Search by title, ingredient, or tag");
        System.out.println("5. Print recipe details");
        System.out.println("6. Rate a recipe");
        System.out.println("7. List top-rated recipes");
        System.out.println("8. Scale by number of servings");
        System.out.println("9. Add your own recipe");
        System.out.println("0. EXIT");
        System.out.print("Choose an option: ");
    }
    
    private static void createSampleData() {
        Recipe pizza = new Recipe("Pizza", 4);
        pizza.addIngredient(new Ingredient("flour", 300, Unit.GRAM));
        pizza.addIngredient(new Ingredient("tomato sauce", 150, Unit.ML));
        pizza.addIngredient(new Ingredient("mozzarella", 200, Unit.GRAM));
        pizza.addStep("Make the dough and let it rest.");
        pizza.addStep("Spread the sauce and add the cheese.");
        pizza.addStep("Bake at 250C for 12 minutes.");
        pizza.addTag(Tag.VEGETARIAN);
        pizza.addTag(Tag.LUNCH);
        pizza.addTag(Tag.DINNER);
        pizza.rate(4.5);
        pizza.rate(5);
        book.addRecipe(pizza);
    
        Recipe burger = new Recipe("Burger", 1);
        burger.addIngredient(new Ingredient("beef patty", 2, Unit.PIECE));
        burger.addIngredient(new Ingredient("burger bun", 2, Unit.PIECE));
        burger.addIngredient(new Ingredient("cheese slice", 2, Unit.PIECE));
        burger.addStep("Grill the patties for 4 minutes per side.");
        burger.addStep("Add cheese and assemble in the bun.");
        burger.addTag(Tag.LUNCH);
        burger.addTag(Tag.PROTEIN);
        burger.rate(4);
        burger.rate(2);
        burger.rate(2.5);
        book.addRecipe(burger);
    
        DessertRecipe cake = new DessertRecipe("Vanilla Cake", 8, 4);
        cake.addIngredient(new Ingredient("flour", 250, Unit.GRAM));
        cake.addIngredient(new Ingredient("sugar", 200, Unit.GRAM));
        cake.addIngredient(new Ingredient("vanilla extract", 2, Unit.TSP));
        cake.addIngredient(new Ingredient("egg", 3, Unit.PIECE));
        cake.addStep("Mix the dry ingredients.");
        cake.addStep("Add the eggs and vanilla.");
        cake.addStep("Bake at 180C for 35 minutes.");
        cake.addTag(Tag.VEGETARIAN);
        cake.rate(5);
        book.addRecipe(cake);
    
        DrinkRecipe milkshake = new DrinkRecipe("Chocolate Milkshake", 1, "sweet", false);
        milkshake.addIngredient(new Ingredient("milk", 250, Unit.ML));
        milkshake.addIngredient(new Ingredient("chocolate ice cream", 3, Unit.CUP));
        milkshake.addIngredient(new Ingredient("chocolate syrup", 2, Unit.TBSP));
        milkshake.addStep("Blend everything until smooth.");
        milkshake.addTag(Tag.VEGETARIAN);
        milkshake.rate(4.5);
        book.addRecipe(milkshake);
    
        DrinkRecipe mojito = new DrinkRecipe("Mojito", 1, "mint", true);
        mojito.addIngredient(new Ingredient("white rum", 50, Unit.ML));
        mojito.addIngredient(new Ingredient("lime", 1, Unit.PIECE));
        mojito.addIngredient(new Ingredient("mint leaves", 8, Unit.PIECE));
        mojito.addIngredient(new Ingredient("sugar", 2, Unit.TSP));
        mojito.addIngredient(new Ingredient("soda water", 100, Unit.ML));
        mojito.addStep("Blend the mint, lime and sugar.");
        mojito.addStep("Add the rum, ice and soda water.");
        mojito.addTag(Tag.VEGAN);
        mojito.rate(3.5);
        mojito.rate(4.2);
        book.addRecipe(mojito);
    }
    
    private static void listByTypeMenu() {
        System.out.print("Type (General, Dessert, Drink): ");
        String type = scanner.nextLine();
        book.listByType(type);
    }
    
    private static void searchMenu() {
        System.out.print("Search by (1 = title, 2 = ingredient, 3 = tag): ");
        int option = 0;
        
        if (scanner.hasNextInt()) {
            option = scanner.nextInt();   
        }
        
        scanner.nextLine();
        
        if (option == 1) {
            searchTitle();
        } else if (option == 2) {
            searchIngredient();
        } else if (option == 3) {
            searchTag();
        } else {
            System.out.println("Invalid option");
        }
    }
    
    private static void searchTitle() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        printResults(book.searchByTitle(title));
    }
    
    private static void searchIngredient() {
        System.out.print("Ingredient: ");
        String ingredient = scanner.nextLine();
        printResults(book.searchByIngredient(ingredient));
    }
    
    private static void searchTag() {
        System.out.print("Tags:");
        
        for (Tag tag : Tag.values()) {
            System.out.print(" " + tag + ",");
        }
        
        System.out.println();
        
        System.out.print("Tag: ");
        String text = scanner.nextLine();
    
        for (Tag tag : Tag.values()) {
            if (tag.name().equalsIgnoreCase(text)) {
                printResults(book.searchByTag(tag));
                return;
            }
        }
    
        System.out.println("Invalid tag");
    }
    
    private static void printResults(ArrayList<Recipe> results) {
        if (results.isEmpty()) {
            System.out.println("No recipes found");
        } else {
            for (Recipe recipe : results) {
                System.out.println(recipe.getTitle() + " (" + recipe.getType() + ")" + " - " + String.format("%.2f", recipe.getAverageRating()) + " stars");
            }
        }
    }
    
    private static void printRecipeMenu() {
        System.out.print("Recipe title: ");
        Recipe recipe = book.findByTitle(scanner.nextLine());
        
        if (recipe == null) {
            System.out.println("Recipe not found");
        } else {
            System.out.println(recipe);
        }
    }
    
    private static void rateRecipeMenu() {
        System.out.print("Recipe title: ");
        Recipe recipe = book.findByTitle(scanner.nextLine());
        
        if (recipe == null) {
            System.out.println("Recipe not found");
            return;
        }
        
        System.out.print("Rating (0-5): ");
        
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.println("Please enter a valid number!");
            return;
        }
        
        double rating = scanner.nextDouble();
        scanner.nextLine();
        
        if (recipe.rate(rating)) {
            System.out.println("You rated " + recipe.getTitle() + " " + rating + " stars");
        } else {
            System.out.println("Rating must be between 0 and 5");
        }
    }
    
    private static void scaleRecipeMenu() {
        System.out.print("Recipe title: ");
        Recipe recipe = book.findByTitle(scanner.nextLine());
        
        if (recipe == null) {
            System.out.println("Recipe not found");
            return;
        }
        
        System.out.print("New number of servings: ");
        
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Please enter a whole number!");
            return;
        }
        
        int newServings = scanner.nextInt();
        scanner.nextLine();
        
        if (recipe.scaleServings(newServings)) {
            System.out.println(recipe);
        } else {
            System.out.println("Servings must be above 0");
        }
    }
    
    private static void addRecipeMenu() {
        System.out.print("Title: ");
        String title = scanner.nextLine();

        if (title.trim().equals("")) {
            System.out.println("Title is empty");
            return;
        }
        
        if (book.findByTitle(title) != null) {
            System.out.println("Title already exists");
            return; 
        }
        
        System.out.print("Servings: ");

        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Please enter a whole number");
            return;
        }
    
        int servings = scanner.nextInt();
        scanner.nextLine();
    
        if (servings <= 0) {
            System.out.println("Servings must be above 0");
            return;
        }
        
        Recipe recipe = createByType(title, servings);
        
        addIngredientsMenu(recipe);
        addStepsMenu(recipe);
        addTagsMenu(recipe);
        
        book.addRecipe(recipe);
        System.out.println("Recipe " + "'" + title + "'" + " added");
    }
    
    private static Recipe createByType(String title, int servings) {
        System.out.print("Type (1 = General, 2 = Dessert, 3 = Drink): ");
        int type = 1;
    
        if (scanner.hasNextInt()) {
            type = scanner.nextInt();
        }
    
        scanner.nextLine();
    
        if (type == 2) {
            System.out.print("Sweetness (1-5): ");
            int sweetness = 1;
    
            if (scanner.hasNextInt()) {
                sweetness = scanner.nextInt();
            }
    
            scanner.nextLine();
            return new DessertRecipe(title, servings, sweetness);
        }
    
        if (type == 3) {
            System.out.print("Taste: ");
            String taste = scanner.nextLine();
    
            System.out.print("Alcoholic? (yes/no): ");
            boolean alcoholic = scanner.nextLine().equalsIgnoreCase("yes");
    
            return new DrinkRecipe(title, servings, taste, alcoholic);
        }
    
        return new Recipe(title, servings);
    }
    
    private static void addStepsMenu(Recipe recipe) {
        String step = "";
    
        while (!step.equalsIgnoreCase("end")) {
            System.out.print("Step (or end): ");
            step = scanner.nextLine();
    
            if (!step.equalsIgnoreCase("end") && !step.trim().equals("")) {
                recipe.addStep(step);
            }
        }
    }
    
    private static void addIngredientsMenu(Recipe recipe) {
        String name = "";
    
        while (!name.equalsIgnoreCase("end")) {
            System.out.print("Ingredient name (or end): ");
            name = scanner.nextLine();
    
            if (!name.equalsIgnoreCase("end") && !name.trim().equals("")) {
                addIngredientMenu(recipe, name);
            }
        }
    }
    
    private static void addIngredientMenu(Recipe recipe, String name) {
        System.out.print("Quantity: ");
    
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.println("Invalid quantity, ingredient skipped");
            return;
        }
    
        double quantity = scanner.nextDouble();
        scanner.nextLine();
    
        Unit unit = pickUnitMenu();
    
        if (unit == null || quantity <= 0) {
            System.out.println("Invalid quantity or unit, ingredient skipped");
            return;
        }
    
        recipe.addIngredient(new Ingredient(name, quantity, unit));
    }
    
    private static Unit pickUnitMenu() {
        System.out.print("Units:");
    
        for (Unit unit : Unit.values()) {
            System.out.print(" " + unit.name());
        }
    
        System.out.println();
        System.out.print("Unit: ");
        String text = scanner.nextLine().trim();
    
        for (Unit unit : Unit.values()) {
            if (unit.name().equalsIgnoreCase(text)) {
                return unit;
            }
        }
    
        return null;
    }
    
    private static void addTagsMenu(Recipe recipe) {
        String text = "";
    
        while (!text.equalsIgnoreCase("end")) {
            System.out.print("Tags:");
    
            for (Tag tag : Tag.values()) {
                System.out.print(" " + tag.name());
            }
    
            System.out.println();
            System.out.print("Add a tag (or end): ");
            text = scanner.nextLine().trim();
    
            if (!text.equalsIgnoreCase("end") && !text.equals("")) {
                addTagMenu(recipe, text);
            }
        }
    }
    
    private static void addTagMenu(Recipe recipe, String text) {
        for (Tag tag : Tag.values()) {
            if (tag.name().equalsIgnoreCase(text)) {
                recipe.addTag(tag);
                return;
            }
        }
    
        System.out.println("Invalid tag");
    }
}