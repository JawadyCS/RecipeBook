
/**
 * Write a description of class DrinkRecipe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DrinkRecipe extends Recipe
{
    private String flavour; 
    private boolean isAlcoholic;
 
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
    
    public boolean getAlcoholic() {
        return isAlcoholic;
    }
    
    public void setAlcoholic(boolean isAlcoholic) {
        this.isAlcoholic = isAlcoholic;
    }
    
    public String getSpecialInfo() {
        String text = " - Flavour: " + flavour + "\n";
        text += " - Alcoholic: " + isAlcoholic;
        
        return text;
    }
}

