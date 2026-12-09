import java.util.ArrayList;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook
{
    private ArrayList<Recipe> recipes;
    
    public RecipeBook() {
        recipes = new ArrayList<>();
    }
    
    public boolean addRecipe(Recipe recipe) {
        if (recipes.contains(recipe)) {
            return false;
        }
        
        recipes.add(recipe);
        return true;
    }
    
    public boolean removeRecipe(String title) {
        Recipe recipe = findByTitle(title);
        
        if (recipe == null) {
            return false;
        }
        
        recipes.remove(recipe);
        return true;
    }
    
    public void listAll() {
        if (recipes.isEmpty()) {
            System.out.println("There are no recipes in this book!");
            return;
        }
        
        for (Recipe recipe : recipes) {
            System.out.println(recipe.getTitle() + " (" + recipe.getType() + ")" + " - " + String.format("%.2f", recipe.getAverageRating()) + " stars");
        }
    }
    
    public void listByType(String type) {
        boolean found = false;
        
        for (Recipe recipe : recipes) {
            if (recipe.getType().equalsIgnoreCase(type)) {
                System.out.println(recipe.getTitle() + " - " + String.format("%.2f", recipe.getAverageRating()) + " stars");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No recipes of type '" + type + "'");
        }
    }
    
    public ArrayList<Recipe> searchByTitle(String title) {
        ArrayList<Recipe> matches = new ArrayList<>();
        
        for (Recipe recipe : recipes) {
            if (recipe.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matches.add(recipe);
            }
        }
        
        return matches;
    }
    
    public ArrayList<Recipe> searchByIngredient(String name) {
        ArrayList<Recipe> matches = new ArrayList<>();
        
        for (Recipe recipe : recipes) {
            if (recipe.hasIngredient(name)) {
                matches.add(recipe);
            }
        }
        
        return matches;
    }
    
    public ArrayList<Recipe> searchByTag(Tag tag) {
        ArrayList<Recipe> matches = new ArrayList<>();
        
        for (Recipe recipe : recipes) {
            if (recipe.hasTag(tag)) {
                matches.add(recipe);
            }
        }
        
        return matches;
    }
    
    public Recipe findByTitle(String title) {
        for (Recipe recipe : recipes) {
            if (recipe.getTitle().equalsIgnoreCase(title)) {
                return recipe;
            }
        }
        
        return null;
    }
    
    public ArrayList<Recipe> getTopRated() {
        ArrayList<Recipe> topRated = new ArrayList<>();
        
        for (Recipe recipe : recipes) {
            if (recipe.getAverageRating() >= 4) {
                topRated.add(recipe);
            }
        }
        
        return topRated;
    }
    
    public String toString() {
        int general = 0;
        int dessert = 0;
        int drink = 0;
    
        for (Recipe recipe : recipes) {
            if (recipe.getType().equals("Dessert")) {
                dessert++;
            } else if (recipe.getType().equals("Drink")) {
                drink++;
            } else {
                general++;
            }
        }
        
        String text = "Recipe Book: " + recipes.size() + " recipes" + "\n";
        text += " General: " + general + "\n";
        text += " Dessert: " + dessert + "\n";
        text += " Drink: " + drink + "\n";
    
        return text;
    }
}