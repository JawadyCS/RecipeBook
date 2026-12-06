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
        return null;
    }
    
    // We use String for parameter because..
    public ArrayList<Recipe> searchByIngredient(String name) {
        return null;
    }
    
    public ArrayList<Recipe> searchByTag(Tag tag) {
        return null;
    }
    
    public Recipe findByExactTitle(String title) {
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