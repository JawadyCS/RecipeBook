
/**
 * Write a description of class Ingredient here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ingredient
{
    private String name;
    private double quantity;
    private Unit unit;
    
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
    
    public boolean setName(String name) {
        if (name == null || name.trim().equals("")) {
            return false;
        }
    
        this.name = name;
        return true;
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
    
    public boolean equals(Object other) {
        // same object -> equal
        if (this == other) {
            return true;
        }
        
        // different class -> not equal
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        
        // safe conversion because we know they're of the same class
        Ingredient oth = (Ingredient) other;
        
        // different name (case insensitive) -> not equal
        if (!name.equalsIgnoreCase(oth.name)) {
            return false;
        }
        
        // different unit -> not equal
        if (unit != oth.unit) {
            return false;
        }
        
        return true;
    }
    
    public String toString() {
        return quantity + " " + unit + " " + name;
    }
}