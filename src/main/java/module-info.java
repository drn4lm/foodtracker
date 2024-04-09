module foodtracker.program.projectgui {
    requires javafx.controls;
    requires javafx.fxml;


    opens foodtracker.program.projectgui to javafx.fxml;
    exports foodtracker.program.projectgui;
}