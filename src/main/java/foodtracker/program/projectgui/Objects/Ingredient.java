package foodtracker.program.projectgui.Objects;

import java.util.Objects;

public class Ingredient{
    private String ingrName;
    private Integer ingrAmount;

    FoodType type;


    public Ingredient(String ingrName, Integer ingrAmount, FoodType type) {
        this.ingrName = ingrName;
        this.ingrAmount = ingrAmount;
        this.type = type;
    }

    public String getName() {
        return this.ingrName;
    }

    public int getAmount() {
        return this.ingrAmount;
    }

    public FoodType getType() {
        return this.type;
    }

    public void setAmount(int newAmount) {
        this.ingrAmount = newAmount;
    }

    @Override
    public String toString() {
        return (this.ingrAmount + " ounces of " + this.ingrName);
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

        Ingredient otherIngr = (Ingredient) other;

        return Objects.equals(this.ingrName, otherIngr.ingrName) && Objects.equals(this.ingrAmount, otherIngr.ingrAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.ingrName, this.ingrAmount, this.type);
    }
}
