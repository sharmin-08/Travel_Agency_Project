package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.UserInfo;
import bd.edu.seu.finalproject.models.UserSession;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class ProfileController implements Initializable {


    @FXML
   public TextField LastNameField;

    @FXML
    public TextField addressField;

    @FXML
    public TextField emailField;

    @FXML
    public TextField firstNameField;

    @FXML
    public TextField nidField;

    @FXML
    public TextField phoneField;

    @FXML
    public TextArea informArearField;

    @FXML
    public TextField contactField;

    @FXML
    public void backButton(ActionEvent event) {
        HelloApplication.sceneSwitch("customer_dashboard");

    }

    @FXML
    public void saveButton(ActionEvent event) {


        String firstName = firstNameField.getText().trim();
        String lastName = LastNameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String nid = nidField.getText().trim();
        String address = addressField.getText().trim();
        String contact = contactField.getText().trim();


        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()
                || phone.isEmpty() || nid.isEmpty() || address.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR,"All filed must be filled up");
            alert.showAndWait();
            return ;
        }

        UserServices userServices = new UserServices();


        UserInfo existingInfo = userServices.getUserInfo(email);

        if (existingInfo == null) {

            userServices.addUserInfo(firstName,lastName,email,phone,nid,address,contact);
        } else {

            userServices.updateUserInfo(firstName,lastName,email,phone,nid,address,contact);
        }

        UserSession.setFirstName(firstName );

        UserSession userSession = new UserSession(firstName,lastName,email);
        HelloApplication.correntUser = userSession;


        }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        firstNameField.requestFocus();


        UserServices userServices = new UserServices();


        UserInfo info = userServices.getUserInfo(UserSession.getEmail());

        if (info != null) {
            firstNameField.setText(info.getFirstName());
            LastNameField.setText(info.getLastName());
            emailField.setText(info.getEmail());
            phoneField.setText(info.getPhone());
            nidField.setText(info.getNid());
            addressField.setText(info.getAddress());
            contactField.setText(info.getContact());

        }
    }
}
