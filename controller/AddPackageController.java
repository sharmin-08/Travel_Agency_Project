package bd.edu.seu.finalproject.controller;

import bd.edu.seu.finalproject.HelloApplication;
import bd.edu.seu.finalproject.models.TravelPackage;
import bd.edu.seu.finalproject.servises.AdminServices;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;

import java.io.IOException;

import static bd.edu.seu.finalproject.HelloApplication.stage;

public class AddPackageController {
    @FXML
    public TextField destinationField;

    @FXML
    public TextField durationField;

    @FXML
    public TextField idField;

    @FXML
    public TextField nameField;

    @FXML
    public TextField personField;

    @FXML
    public TextField priceField;

    @FXML
    public TextField transportationField;

    @FXML
    public void addPackageField(ActionEvent event) {
        String packageName = nameField.getText();
        String destination = destinationField.getText();
        String transportation = transportationField.getText();
        String priceText = priceField.getText();
        String durationText = durationField.getText();
        String personText = personField.getText();
        String id1 = idField.getText();

        double price = Double.parseDouble(priceText);
        int duration = Integer.parseInt(durationText);
        int maxPerson = Integer.parseInt(personText);
        int id = Integer.parseInt(id1);

        TravelPackage travelPackage = new TravelPackage(id,packageName, destination, duration,
                price, maxPerson, transportation);
        AdminServices adminServices = new AdminServices();
        adminServices.add(travelPackage);


        nameField.clear();
        destinationField.clear();
        transportationField.clear();
        priceField.clear();
        durationField.clear();
        personField.clear();
        idField.clear();

    }

    @FXML
    public void backButton(ActionEvent event) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("package.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 664, 557);
            stage.setScene(scene);
        } catch(IOException e)
        {
            IO.println("Faield to switch");
            e.printStackTrace();
        }

    }
}
