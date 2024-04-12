package foodtracker.program.projectgui.Objects;

import java.util.ArrayList;

public class Recipe { //Recipe object class
    private String recipeName;
    private ArrayList<Ingredient> ingredients;

    /**
     * Constructor to create recipe object
     * @param recipeName Name of the recipe
     * @param ingredients Ingredients used to create this recipe
     */
    public Recipe(String recipeName, ArrayList<Ingredient> ingredients) {
        this.recipeName = recipeName;
        this.ingredients = ingredients;
    }

    /**
     * Get the recipes name
     * @return Recipe name
     */
    public String getRecipeName() {
        return this.recipeName;
    }

    /**
     * Get the list of ingredients
     * @return ArrayList of Ingredient objects
     */
    public ArrayList<Ingredient> getIngredients() {
        return this.ingredients;
    }

    /**
     * Turn the recipe object into a string with its information
     * @return string information of the recipe
     */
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


