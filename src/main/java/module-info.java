module appli.acceuil {
    requires javafx.controls;
    requires javafx.fxml;


    opens appli to javafx.fxml;
    exports appli;
    exports appli.acceuil;
    opens appli.acceuil to javafx.fxml;

}