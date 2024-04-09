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
    private RadioButton addFood, selectFood, addRecipe, selectRecipe, addIngr, removeIngr; // selection buttons

    @FXML
    private TextField foodAddItem, calories, recipeName, ingrName, ounces, changeCalories; //input boxes

    @FXML
    private ChoiceBox<String> selectFoodItem; //drop down menu for fooditems;

    @FXML
    private Label status, foodItemList, foodItemOutput;

    @FXML
    private Label status2;

    @FXML
    public void initialize() {
        ToggleGroup foodSelect = new ToggleGroup();
        ToggleGroup recipeSelect = new ToggleGroup();
        ToggleGroup ingrSelect = new ToggleGroup();
        addFood.setToggleGroup(foodSelect);
        selectFood.setToggleGroup(foodSelect);
        addRecipe.setToggleGroup(recipeSelect);
        selectRecipe.setToggleGroup(recipeSelect);
        addIngr.setToggleGroup(ingrSelect);
        addIngr.setToggleGroup(ingrSelect);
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
            status2.setText("Success! ");
        }
    }

    @FXML
    void addIngredient() {
        if (addIngr.isSelected()) {

        }
    }

    // uses platform.exit() to close out of the program when the quit option is chosen in file
    @FXML
    void quit() {
        Platform.exit();
    }
}