package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;


public class RegistrationFormController implements Initializable{


    @FXML
    private Button btnReset;

    @FXML
    private Button btnSubmit;

    @FXML
    private Button btnViewDetails;

    @FXML
    private ComboBox<String> comboCourse;

    @FXML
    private RadioButton femaleChckbox;

    @FXML
    private RadioButton maleChckbox;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    Stage studentInforController = new Stage();

    @FXML
    void resetBtnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Error.");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure to clear the details.");
        alert.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {
                txtFullName.clear();
                txtEmail.clear();
                femaleChckbox.setSelected(false);
                maleChckbox.setSelected(false);
                comboCourse.setValue(null);
            }

        });
    }

    @FXML
    void submitBtnAction(ActionEvent event) {
        String fullName = txtFullName.getText().trim();
        if (fullName.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error.");
            alert.setHeaderText(null);
            alert.setContentText("Full Name is required.");
            alert.showAndWait();

        }
        String email = txtEmail.getText().trim();// trim kiyn eken white space ain krl argnw string ek
        if (email.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Email is required");
            alert.showAndWait();

        }
        String gender = "";
        if (femaleChckbox.isSelected()) {
            gender = "Female";
        } else if (maleChckbox.isSelected()) {
            gender = "Male";
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Gender is required");
            alert.showAndWait();
        }


        Object courseType = comboCourse.getValue();
            if (courseType == null){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Course type is required");
                alert.showAndWait();
            }


            //save students details console
        System.out.println("----Adding data-----");
        System.out.println("Full Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("Course: " + courseType.toString());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        alert.setContentText("Registration Sucess...!");
        alert.showAndWait();
        txtFullName.clear();
        txtEmail.clear();
        femaleChckbox.setSelected(false);
        maleChckbox.setSelected(false);
        comboCourse.setValue(null);


    }

    @FXML
    void viewDetailsBtnAction(ActionEvent event) {
        try {
            studentInforController.setScene(new Scene(FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/view/tableView.fxml")))));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
          studentInforController.show();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String [] items = {"Information Technology","Bussiness Studies","IELTS Certificate Level"};
        comboCourse.getItems().addAll(items);

    }
}
