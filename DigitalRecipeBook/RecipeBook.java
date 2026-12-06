import java.util.ArrayList;

/**
 * Write a description of class RecipeBook here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RecipeBook
{
    ArrayList<Recipe> recipes = new ArrayList<>();
    
    public boolean addRecipe(Recipe recipe) {
        if (recipes.contains(recipe)) {
            return false;
        }
        
        recipes.add(recipe);
        return true;
    }
    
    public void removeRecipe(String name) {
        
    }
    
    public void listAll() {
        
    }
    
    public void listByType(String type) {
        
    }
    
    public ArrayList<Recipe> searchByTitle(String title) {
        ArrayList<Recipe> matches = new ArrayList<>();
        
        for (Recipe recipe : recipes) {
            if (recipe.getTitle().equalsIgnoreCase(title)) {
                matches.add(recipe);
            }
        }
        
        return matches;
    }
    
    // We use String for parameter because..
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
}