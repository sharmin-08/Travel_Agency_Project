package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.User;
import bd.edu.seu.finalproject.models.UserSession;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class LoginController {
    @FXML
  public TextField emailField;

    @FXML
    public  PasswordField passordField;
    @FXML
    public Label emailLabel;

    @FXML
    public Label passErrorLabel;

    @FXML
   public  void gotoregister(MouseEvent event) {

        HelloApplication.sceneSwitch("register");
    }

    @FXML
    public void loginButton(ActionEvent event) {

        String email = emailField.getText();
        String password = passordField.getText();

        if (email.isEmpty()) {
            emailLabel.setText("please give valid mail");
            return;
        }

        if (password.isEmpty()) {
            emailLabel.setText("please write your password");
            return;
        }

       if(email.equals("admin@travel.com") && password.equals("111"))
       {
           try{
               FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("admin_dashboard.fxml"));
               Scene scene = new Scene(fxmlLoader.load(), 632, 479);
               stage.setScene(scene);
           } catch(IOException e)
           {
               IO.println("Faield to switch");
               e.printStackTrace();
           }
           return;
       }

        UserServices userServices = new UserServices();
        User usr = userServices.login(email, password);
        if(usr==null)
        {
            Alert alert = new Alert(Alert.AlertType.ERROR,"Invalid");
            alert.showAndWait();
            return ;
        }
       UserSession userSession = new UserSession(email);
        UserSession.setEmail(usr.getEmail());
        HelloApplication.correntUser =userSession;
        HelloApplication.sceneSwitch("customer_dashboard");



    }
}
