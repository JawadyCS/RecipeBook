
/**
 * Write a description of class DrinkRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DrinkRecipe extends Recipe
{
    String flavour; 
    boolean isAlcoholic;
 
    public DrinkRecipe(String title, int servings, String flavour, boolean isAlcoholic)
    {
        super(title, servings);
        this.flavour = flavour;
        this.isAlcoholic = isAlcoholic;
    }
    
    public String getFlavour() {
        return flavour;
    }
    
    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }
    
    public String getType() {
        return "Drink";
    }
    
    public String getSpecialInfo() {
        String text = " - Flavour: " + flavour + "\n";
        text += " - Alcholic: " + isAlcoholic;
        
        return text;
    }
}

