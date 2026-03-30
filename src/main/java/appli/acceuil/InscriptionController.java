package appli.acceuil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class InscriptionController {

    @FXML
    private Button retour;

    @FXML
    void retour(ActionEvent event) throws IOException {
        StartApplication.changeScene("acceuil/login");

    }

}

