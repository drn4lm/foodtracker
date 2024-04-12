package foodtracker.program.projectgui.Objects;

import java.util.Objects;

public class FoodItem { //fooditem object class
    private String Name;
    private Integer Calories;

    /**
     * Constructor to instantiate foodItem object
     * @param Name fooditem name
     * @param Calories fooditem calories
     */
    public FoodItem(String Name, Integer Calories) {
        this.Name = Name;
        this.Calories = Calories;
    }

    /**
     * Returns the name of the object
     * @return name of object
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Returns the calories of the object
     * @return calories of object
     */
    public Integer getCalories() {
        return this.Calories;
    }

    /**
     * Set calories of object
     * @param newCals new amount of calories to replace the old ones
     */
    public void setCalories(int newCals) {
        this.Calories = newCals;
    }

    /**
     * Turns the current object into string
     * @return string info of a object
     */
    @Override
    public String toString() {
        return (this.getName() + ", " + this.getCalories() + "Cals\n");
    }

    /**
     * Checks if two items are equal
     * @param other other object to compare
     * @return boolean true if they are equal, false otherwise
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other == null) { //if the other object is null, return false
            return false;
        }

        if (this.getClass() != other.getClass()) { //if the other object is not a FoodItem, return false
            return false;
        }

        FoodItem foodOther = (FoodItem) other; //cast other to foodItem

        return Objects.equals(this.Name, foodOther.Name) && Objects.equals(this.Calories, foodOther.Calories); //return whether they are equal or not
    }

    /**
     * Return a hashcode for the FoodItem
     * @return FoodItem hashcode
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.Name, this.Calories);
    }
}
