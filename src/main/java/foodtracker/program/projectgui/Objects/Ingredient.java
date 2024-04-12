package foodtracker.program.projectgui.Objects;

import java.util.Objects;

public class Ingredient{ //Ingredient object class
    private String ingrName;
    private Integer ingrAmount;

    FoodType type;

    /**
     * Constructor to create an Ingredient object
     * @param ingrName name of ingredient
     * @param ingrAmount amount of ingredient
     * @param type type of the ingredient (SOLID/LIQUID)
     */
    public Ingredient(String ingrName, Integer ingrAmount, FoodType type) {
        this.ingrName = ingrName;
        this.ingrAmount = ingrAmount;
        this.type = type;
    }

    /**
     * Returns the name of the ingredient
     * @return name of ingredient
     */
    public String getName() {
        return this.ingrName;
    }

    /**
     * Returns the amount of the ingredient
     * @return amount of ingredient
     */
    public int getAmount() {
        return this.ingrAmount;
    }

    /**
     * Returns the type of the object (SOLID/LIQUID)
     * @return type of object (SOLID/LIQUID)
     */

    public FoodType getType() {
        return this.type;
    }

    /**
     * Set amount of the ingredient
     * @param newAmount the amount of the ingredient that should be used
     */
    public void setAmount(int newAmount) {
        this.ingrAmount = newAmount;
    }

    /**
     * Turn the ingredient info into a string
     * @return String information of ingredient
     */
    @Override
    public String toString() {
        return (this.ingrAmount + " ounces of " + this.ingrName);
    }

    /**
     * Equals method to compare if two ingredients are equal
     * @param other ingredient to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other == null) { //if the other object is null, return false
            return false;
        }

        if (this.getClass() != other.getClass()) { //if the other object is not an ingredient, return false
            return false;
        }

        Ingredient otherIngr = (Ingredient) other; //cast the other object to ingredient

        return Objects.equals(this.ingrName, otherIngr.ingrName) && Objects.equals(this.ingrAmount, otherIngr.ingrAmount); //return whether they are equal or not
    }


    /**
     * Get the hashCode of the current ingredient
     * @return ingredient hashCode
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.ingrName, this.ingrAmount, this.type);
    }
}
