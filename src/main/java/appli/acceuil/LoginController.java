package appli.acceuil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField champId;

    @FXML
    private PasswordField champPassword;

    @FXML
    private Label labelBienvenu;

    @FXML
    private Button labelConnexion;

    @FXML
    private Label labelErreur;

    @FXML
    private Label labelId;

    @FXML
    private Button labelInscription;

    @FXML
    private Button labelOublié;

    @FXML
    private Label labelPassword;

    @FXML
    void changerMdp(ActionEvent event) {


    }

    @FXML
    void sInscrire(ActionEvent event) throws IOException {
        StartApplication.changeScene("acceuil/Inscription");
    }

    @FXML
    void seConnecter(ActionEvent event) {
        String email = champId.getText();
        String password = champPassword.getText();

        System.out.println("email: " + email);
        System.out.println("password: " + password);

        if (email.isEmpty() || password.isEmpty()) {
            labelErreur.setText("Tous les champs sont obligatories");
        }else if (!email.equals("abcd@gmail.com") && !password.equals("Azerty1234")) {
            labelErreur.setText("email et ou password incorrecte");
        }else {
            labelErreur.setText("Vous etes connecter");
        }


    }

}
