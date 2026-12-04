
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
    
    public Ingredient(String name,double quantity,Unit unit)
    {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }
}
public String getname()
{
    return name;
}
public double getquantity
{
    return quantity;
}
public void setname(String name){
    this.name = name;
}
public void setquantity(double quantity){
    this.quantity = quantity;
}