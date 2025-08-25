package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginFormController {

    @FXML
    private Button btnLoginForm;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserName;
    Stage registrationFormController = new Stage();

    @FXML
    void loginFormAction(ActionEvent event) {
        String username = txtUserName.getText();
        String password = txtPassword.getText();
        if (username.equals("admin") && password.equals("123")) {
            //Alert alert = new Alert(Alert.AlertType.INFORMATION);
//            alert.setTitle("Login Success");
//            alert.setHeaderText(null);
//            alert.setContentText("Welcome, Admin!");
//            alert.showAndWait();
            try {
                registrationFormController.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/stRegistrationForm.fxml"))));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
                registrationFormController.show();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setHeaderText(null);
            alert.setContentText("Invalid username or password.");
            alert.showAndWait();
        }
    }

}
