package foodtracker.program.projectgui.Objects;

import java.util.ArrayList;

public class Recipe {
    private String recipeName;
    private ArrayList<Ingredient> ingredients;
    public Recipe(String recipeName, ArrayList<Ingredient> ingredients) {
        this.recipeName = recipeName;
        this.ingredients = ingredients;
    }

    public String getRecipeName() {
        return this.recipeName;
    }

    public ArrayList<Ingredient> getIngredients() {
        return this.ingredients;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.recipeName);
        sb.append(": \n");
        for (int i = 0; i < this.ingredients.size(); i++) {
            sb.append(this.ingredients.get(i).toString() + "\n");
        }
        return sb.toString();
    }
}


