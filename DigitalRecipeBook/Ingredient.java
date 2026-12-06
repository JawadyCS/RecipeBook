
/**
 * Write a description of class Ingredient here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredient
{
    String name;
    double quantity;
    Unit unit;
    
    public Ingredient(String name, double quantity, Unit unit)
    {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }
    
    public String getName() {
        return name;
    }
    
    public double getQuantity() {
        return quantity;
    }
    
    public Unit getUnit() {
        return unit;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setQuantity(double quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }
    
    public void setUnit(Unit unit) {
        this.unit = unit;
    }
    
    public boolean scale(double factor) {
        if (factor > 0) {
            quantity *= factor;
            return true;
        }
        
        return false;
    }
}