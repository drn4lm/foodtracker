package foodtracker.program.projectgui.Objects;

import java.util.Objects;

public class FoodItem {
    private String Name;
    private Integer Calories;

    public FoodItem(String Name, Integer Calories) {
        this.Name = Name;
        this.Calories = Calories;
    }

    public String getName() {
        return this.Name;
    }

    public Integer getCalories() {
        return this.Calories;
    }

    public void setCalories(int newCals) {
        this.Calories = newCals;
    }

    @Override
    public String toString() {
        return (this.getName() + ", " + this.getCalories() + "Cals" + "\n");
    }
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other == null) {
            return false;
        }

        if (this.getClass() != other.getClass()) {
            return false;
        }

        FoodItem foodOther = (FoodItem) other;

        return Objects.equals(this.Name, foodOther.Name) && Objects.equals(this.Calories, foodOther.Calories);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.Name, this.Calories);
    }
}
