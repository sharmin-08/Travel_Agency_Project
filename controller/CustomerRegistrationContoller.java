package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class CustomerRegistrationContoller {


    @FXML
    public TextField emailField;
    @FXML
    public PasswordField passField;
    @FXML
    public Label emailErrorLabel;
    @FXML
    public Label passErrorLabel;



    @FXML
    public void registerButton(ActionEvent event) {


        String email = emailField.getText();
        String password = passField.getText();

        if (password.isEmpty()) {
            passErrorLabel.setText("Please write your password");
            return;
        }

        if ( email.isEmpty()) {
            emailErrorLabel.setText("Please give a valid email");
            return;
        }
        UserServices userServices = new UserServices();
        userServices.addUser(email, password);



        emailField.clear();
        passField.clear();


        HelloApplication.sceneSwitch("login");

    }

    @FXML
    void loginAction(MouseEvent event) {
        HelloApplication.sceneSwitch("login");

    }
}
