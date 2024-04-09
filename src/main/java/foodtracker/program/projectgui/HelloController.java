package foodtracker.program.projectgui;

// imports
import foodtracker.program.projectgui.Objects.*;
import foodtracker.program.projectgui.Program.Data;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.ArrayList;
import static foodtracker.program.projectgui.Program.Data.*;

public class HelloController extends Data {

    // variables
    @FXML
    private RadioButton addFood, selectFood, addRecipe, selectRecipe, addIngr, removeIngr, solid, liquid; // selection buttons

    @FXML
    private TextField foodAddItem, calories, recipeName, ingrName, ounces, changeCalories, ingrName2; //input boxes

    @FXML
    private ChoiceBox<String> selectFoodItem; //drop down menu for fooditems;

    @FXML
    private ChoiceBox<String> selectRecipeItem;

    @FXML
    private Label status, foodItemList, foodItemOutput, recipeOutput;

    @FXML
    private Label status2;

    @FXML
    public void initialize() {
        ToggleGroup foodSelect = new ToggleGroup();
        ToggleGroup recipeSelect = new ToggleGroup();
        ToggleGroup ingrSelect = new ToggleGroup();
        ToggleGroup type = new ToggleGroup();
        addFood.setToggleGroup(foodSelect);
        selectFood.setToggleGroup(foodSelect);
        addRecipe.setToggleGroup(recipeSelect);
        selectRecipe.setToggleGroup(recipeSelect);
        addIngr.setToggleGroup(ingrSelect);
        removeIngr.setToggleGroup(ingrSelect);
        solid.setToggleGroup(type);
        liquid.setToggleGroup(type);
    }

    @FXML
    public void addFood() {
        if (addFood.isSelected()) {
            FoodItem temp = new FoodItem(foodAddItem.getText(), Integer.parseInt(calories.getText()));
            foodItems.add(temp);
            selectFoodItem.getItems().add(temp.getName());
            status.setText("Successfully added!");
            foodItemList.setText(foodItems.toString());
        } else {
            status.setText("Failed!");
        }
    }

    @FXML
    public void removeFoodItem() {
        if (selectFood.isSelected()) {
            String name = selectFoodItem.getValue();
            choiceThree(name);
            selectFoodItem.getItems().remove(name);
            status.setText("Successfully removed!");
            foodItemList.setText(foodItems.toString());

        } else {
            status.setText("Failed!");
        }
    }

    @FXML
    public void printCalories() {
        foodItemOutput.setText("Calories: " + Data.getTotal(Data.getFoodItems()));
        status.setText("Success!");
    }

    @FXML
    public void printAvgCalories() {
        foodItemOutput.setText("Average Calories: " + (Data.getTotal(Data.getFoodItems())/Data.getFoodItems().size()));
        status.setText("Success!");
    }

    @FXML
    public void changeCals() {
        if (selectFood.isSelected()) {
            String name = selectFoodItem.getValue();
            for (FoodItem I: foodItems) {
                if (I.getName().equals(name)) {
                    I.setCalories(Integer.parseInt(changeCalories.getText()));
                }
            }
        }
        status.setText("Success!");
        foodItemList.setText(foodItems.toString());
    }

    @FXML
    void addRecipe() {
        if (addRecipe.isSelected()) {
            Recipe newRecipe = new Recipe(recipeName.getText(), new ArrayList<Ingredient>());
            recipes.add(newRecipe);
            selectRecipeItem.getItems().add(recipeName.getText());
            status2.setText("Success!");
        }
    }

    @FXML
    void addIngredient() {
        if (selectRecipe.isSelected()) {
            Ingredient temp = null;
            String name = selectRecipeItem.getValue();
            if (addIngr.isSelected()) {
                if (solid.isSelected()) {
                     temp = new Ingredient(ingrName.getText(), Integer.parseInt(ounces.getText()), FoodType.SOLID);
                } else if (liquid.isSelected()) {
                     temp = new Ingredient(ingrName.getText(), Integer.parseInt(ounces.getText()), FoodType.LIQUID);
                }
                for (Recipe r: recipes) {
                    if (r.getRecipeName().equals(name)) {
                        r.getIngredients().add(temp);
                        status2.setText("Successfully added!");
                    }
                }
            }
        }
    }

    @FXML
    void removeIngredient() {
        if (selectRecipe.isSelected()) {
            Ingredient temp = null;
            String name = selectRecipeItem.getValue();
            if (removeIngr.isSelected()) {
                if (solid.isSelected()) {
                    temp = new Ingredient(ingrName2.getText(), Integer.parseInt(ounces.getText()), FoodType.SOLID);
                } else if (liquid.isSelected()) {
                    temp = new Ingredient(ingrName2.getText(), Integer.parseInt(ounces.getText()), FoodType.LIQUID);
                }
                for (Recipe r: recipes) {
                    if (r.getRecipeName().equals(name)) {
                        r.getIngredients().remove(temp);
                        status2.setText("Successfully removed!");
                    }
                }
            }
        }
    }

    @FXML
    void printIngredients() {
        recipeOutput.setText( recipes.toString());
    }

    @FXML
    void leastDry() {
        recipeOutput.setText(choiceNineLeast());
    }

    @FXML
    void mostDry() {
        recipeOutput.setText(choiceNineMost());
    }

    // uses platform.exit() to close out of the program when the quit option is chosen in file
    @FXML
    void quit() {
        Platform.exit();
    }
}