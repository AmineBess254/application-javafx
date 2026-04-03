package appli.acceuil;

import appli.StartApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class InscriptionController {

    @FXML
    private PasswordField confirmationField;

    @FXML
    private TextField emailField;

    @FXML
    private Label labelConfirmationMdp;

    @FXML
    private Label labelEmail;

    @FXML
    private Label labelErreur;

    @FXML
    private Label labelInscription;

    @FXML
    private Label labelNom;

    @FXML
    private Label labelPassword;

    @FXML
    private Label labelPrenom;

    @FXML
    private TextField nomField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField prenomField;

    @FXML
        void retour(ActionEvent event) throws IOException {
            StartApplication.changeScene("acceuil/login");
    }
    @FXML
        void sInscrire(ActionEvent event) {
                String nom = nomField.getText();
                String prenom =prenomField .getText();
                String email = emailField.getText();
                String password = passwordField.getText();
                String confirmation = confirmationField.getText();


                System.out.println("Nom : " + nom );
                System.out.println("Prenom : " + prenom);
                System.out.println("Email : " + email);
                System.out.println("Password : " + password);


                if (email.isEmpty() || password.isEmpty() || prenom.isEmpty() || nom.isEmpty()) {
                    labelErreur.setText("Tous les champs sont obligatories");
                }else if (!password.equals(confirmation)) {
                    labelErreur.setText("mot de passe different");
                }else if (email.equals("abcd@gmail.com")) {
                    labelErreur.setText("email deja utilisé");
                }else {
                    labelErreur.setText("Vous êtes inscrit");

        }



    }


}

