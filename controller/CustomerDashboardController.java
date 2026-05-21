package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.UserInfo;
import bd.edu.seu.finalproject.models.UserSession;
import bd.edu.seu.finalproject.servises.UserServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class CustomerDashboardController implements Initializable {

    @FXML
    public Label titalTripLabel;

    @FXML
    public Label totalSpentLabel;

    @FXML
    public Label userNameLabel;

    @FXML
    public TextArea spentAreaField;


    @FXML
    public VBox vboxField;

    @FXML
    public void packagesButton(MouseEvent event) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("viewpackage.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 666, 531);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }

    }

    @FXML
    public void mybookingButton(MouseEvent event) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("booking.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 657, 448);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }

    }

    @FXML
    public void profileButton(MouseEvent event) {
     HelloApplication.sceneSwitch("profile");
    }

    @FXML
    public void singoutButton(ActionEvent event) {
        HelloApplication.sceneSwitch("login");

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        UserServices userServices = new UserServices();
        UserInfo info = userServices.getUserInfo(UserSession.getEmail());
        String email = UserSession.getEmail();

        if (info != null) {
            String fullName = info.getFirstName() + " " + info.getLastName();
            userNameLabel.setText(fullName);
        }

        int totalTrips = userServices.getTotalTripCount(email);
        titalTripLabel.setText(String.valueOf(totalTrips));

        double totalSpent = userServices.getTotalSpent(email);
        totalSpentLabel.setText(totalSpent + " Tk");
    }

}
